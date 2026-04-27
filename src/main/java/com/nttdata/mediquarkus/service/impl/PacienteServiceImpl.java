package com.nttdata.mediquarkus.service.impl;

import com.nttdata.mediquarkus.client.OpenFdaClient;
import com.nttdata.mediquarkus.dto.request.PacienteRequest;
import com.nttdata.mediquarkus.dto.response.OpenFdaClientResponse;
import com.nttdata.mediquarkus.dto.response.PacienteResponse;
import com.nttdata.mediquarkus.entity.Paciente;
import com.nttdata.mediquarkus.repository.PacienteRepository;
import com.nttdata.mediquarkus.service.PacienteService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.jboss.logging.Logger;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class PacienteServiceImpl implements PacienteService{
  private static final Logger LOG = Logger.getLogger(PacienteServiceImpl.class);

  @Inject
  PacienteRepository pacienteRepository;

  @Override
  @Transactional
  public PacienteResponse crear(PacienteRequest req) {
    if (pacienteRepository.findByEmail(req.email) != null) {
      throw new IllegalArgumentException("Ya existe un paciente con el email: " + req.email);
    }

    Paciente p = new Paciente();
    mapear(req, p);
    pacienteRepository.persist(p);
    LOG.infof("Paciente creado : nombre=%s, email=%s", p.nombre, p.email);
    return PacienteResponse.from(p);
  }

  @Override
  public PacienteResponse obtener(Long id) {
    Paciente p = pacienteRepository.findById(id);
    if (p == null) throw new NotFoundException("Paciente no encontrado: " + id);
    return PacienteResponse.from(p);
  }

  @Override
  public List<PacienteResponse> listar() {
    return pacienteRepository.listAll().stream()
            .map(PacienteResponse::from)
            .collect(Collectors.toList());
  }

  @Override
  @Transactional
  public PacienteResponse actualizar(Long id, PacienteRequest req) {
    Paciente p = pacienteRepository.findById(id);
    if (p == null) throw new NotFoundException("Paciente no encontrado: " + id);
    mapear(req, p);
    return PacienteResponse.from(p);
  }

  @Override
  @Transactional
  public void eliminar(Long id) {
    if (!pacienteRepository.deleteById(id))
      throw new NotFoundException("Paciente no encontrado: " + id);
  }

  private void mapear(PacienteRequest req, Paciente p) {
    p.nombre = req.nombre;
    p.apellido = req.apellido;
    p.email = req.email;
    p.telefono = req.telefono;
    p.fechaNacimiento = parseFecha(req.fechaNacimiento);
    p.pais = req.pais;
  }

  private LocalDate parseFecha(String fechaStr) {
    try {
      return LocalDate.parse(fechaStr);
    } catch (Exception e) {
      throw new IllegalArgumentException("Fecha de nacimiento inválida: " + fechaStr);
    }
  }
}

