package com.nttdata.mediquarkus.service.impl;

import com.nttdata.mediquarkus.dto.request.MedicoRequest;
import com.nttdata.mediquarkus.dto.response.MedicoResponse;
import com.nttdata.mediquarkus.entity.Cita;
import com.nttdata.mediquarkus.entity.Medico;
import com.nttdata.mediquarkus.repository.CitaRepository;
import com.nttdata.mediquarkus.repository.MedicoRepository;
import com.nttdata.mediquarkus.service.MedicoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class MedicoServiceImpl implements MedicoService {
  @Inject
  MedicoRepository medicoRepository;

  @Inject
  CitaRepository citaRepository;

  @Override
  @Transactional
  public MedicoResponse crear(MedicoRequest req) {
    Medico m = new Medico();
    mapear(req, m);
    medicoRepository.persist(m);
    return MedicoResponse.from(m);
  }

  @Override
  public MedicoResponse obtener(Long id) {
    Medico m = medicoRepository.findById(id);
    if (m == null) throw new NotFoundException("Médico no encontrado: " + id);
    return MedicoResponse.from(m);
  }

  @Override
  public List<MedicoResponse> listar() {
    return medicoRepository.listAll().stream()
            .map(MedicoResponse::from)
            .collect(Collectors.toList());
  }

  @Override
  public List<MedicoResponse> listarPorEspecialidad(String especialidad) {
    return medicoRepository.findByEspecialidad(especialidad).stream()
            .map(MedicoResponse::from)
            .collect(Collectors.toList());
  }

  /**
   * Médicos sin cita PENDIENTE en la fecha dada.
   */
  @Override
  public List<MedicoResponse> listarDisponibles(LocalDate fecha) {
    List<Long> ocupados = citaRepository.find("fecha = ?1 and estado = ?2",
                    fecha, Cita.EstadoCita.PENDIENTE)
            .<Cita>list().stream()
            .map(c -> c.medico.id)
            .distinct()
            .toList();

    return medicoRepository.listAll().stream()
            .filter(m -> !ocupados.contains(m.id))
            .map(MedicoResponse::from)
            .collect(Collectors.toList());
  }

  @Override
  @Transactional
  public MedicoResponse actualizar(Long id, MedicoRequest req) {
    Medico m = medicoRepository.findById(id);
    if (m == null) throw new NotFoundException("Médico no encontrado: " + id);
    mapear(req, m);
    return MedicoResponse.from(m);
  }

  @Override
  @Transactional
  public void eliminar(Long id) {
    if (!medicoRepository.deleteById(id))
      throw new NotFoundException("Médico no encontrado: " + id);
  }

  private void mapear(MedicoRequest req, Medico m) {
    m.nombre = req.nombre;
    m.apellido = req.apellido;
    m.especialidad = req.especialidad;
    m.email = req.email;
    m.telefono = req.telefono;
  }
}

