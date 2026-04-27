package com.nttdata.mediquarkus.service.impl;

import com.nttdata.mediquarkus.client.OpenFdaClient;
import com.nttdata.mediquarkus.dto.request.CitaRequest;
import com.nttdata.mediquarkus.dto.request.CompletarCitaRequest;
import com.nttdata.mediquarkus.dto.response.CitaResponse;
import com.nttdata.mediquarkus.dto.response.OpenFdaClientResponse;
import com.nttdata.mediquarkus.entity.Cita;
import com.nttdata.mediquarkus.entity.Diagnostico;
import com.nttdata.mediquarkus.entity.Medico;
import com.nttdata.mediquarkus.entity.Paciente;
import com.nttdata.mediquarkus.repository.CitaRepository;
import com.nttdata.mediquarkus.repository.DiagnosticoRepository;
import com.nttdata.mediquarkus.repository.MedicoRepository;
import com.nttdata.mediquarkus.repository.PacienteRepository;
import com.nttdata.mediquarkus.service.CitaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class CitaServiceImpl implements CitaService{

  private static final Logger LOG = Logger.getLogger(CitaServiceImpl.class);

  @Inject
  PacienteRepository pacienteRepository;

  @Inject
  MedicoRepository medicoRepository;

  @Inject
  DiagnosticoRepository diagnosticoRepository;

  @Inject
  CitaRepository citaRepository;

  @Inject
  @RestClient
  OpenFdaClient openFdaClient;

  // ─── Agendar

  @Override
  @Transactional
  public CitaResponse agendar(CitaRequest req) {
    Paciente paciente = pacienteRepository.findById(req.pacienteId);
    if (paciente == null) throw new NotFoundException("Paciente no encontrado: " + req.pacienteId);

    Medico medico = medicoRepository.findById(req.medicoId);
    if (medico == null) throw new NotFoundException("Médico no encontrado: " + req.medicoId);

    boolean ocupado = citaRepository.find(
            "medico.id = ?1 and fecha = ?2 and hora = ?3 and estado = ?4",
            req.medicoId, req.fecha, req.hora, Cita.EstadoCita.PENDIENTE
    ).firstResult() != null;

    if (ocupado) throw new BadRequestException(
            "El médico ya tiene cita a esa fecha y hora.");

    Cita cita = new Cita();
    cita.paciente = paciente;
    cita.medico = medico;
    cita.fecha = req.fecha;
    cita.hora = req.hora;
    cita.motivo = req.motivo;
    cita.estado = Cita.EstadoCita.PENDIENTE;
    citaRepository.persist(cita);

    LOG.infof("Cita agendada → paciente=%s, medico=%s, fecha=%s, hora=%s",
            paciente.nombre, medico.nombre, cita.fecha, cita.hora);

    return CitaResponse.from(cita);
  }

  // ─── Completar

  @Override
  @Transactional
  public CitaResponse completar(Long id, CompletarCitaRequest req) {
    Cita cita = citaRepository.findById(id);
    if (cita == null) throw new NotFoundException("Cita no encontrada: " + id);
    if (cita.estado != Cita.EstadoCita.PENDIENTE)
      throw new BadRequestException("La cita ya fue " + cita.estado.name().toLowerCase());

    Diagnostico diag = new Diagnostico();
    diag.cita = cita;
    diag.descripcion = req.diagnostico;
    diag.tratamiento = req.tratamiento;
    diag.medicamentos = req.medicamentos;
    diagnosticoRepository.persist(diag);

    cita.estado = Cita.EstadoCita.COMPLETADA;
    cita.diagnostico = diag;

    return CitaResponse.from(cita);
  }

  // ─── Cancelar

  @Override
  @Transactional
  public CitaResponse cancelar(Long id) {
    Cita cita = citaRepository.findById(id);
    if (cita == null) throw new NotFoundException("Cita no encontrada: " + id);
    if (cita.estado != Cita.EstadoCita.PENDIENTE)
      throw new BadRequestException("Solo se pueden cancelar citas en estado PENDIENTE.");
    cita.estado = Cita.EstadoCita.CANCELADA;
    return CitaResponse.from(cita);
  }

  // ─── Consultas

  @Override
  public CitaResponse obtener(Long id) {
    Cita cita = citaRepository.findById(id);
    if (cita == null) throw new NotFoundException("Cita no encontrada: " + id);
    return CitaResponse.from(cita);
  }

  @Override
  public List<CitaResponse> listar() {
    return citaRepository.listAll().stream()
            .map(CitaResponse::from)
            .collect(Collectors.toList());
  }

  @Override
  public List<CitaResponse> listarPorPaciente(Long pacienteId) {
    return citaRepository.findByPaciente(pacienteId).stream()
            .map(CitaResponse::from)
            .collect(Collectors.toList());
  }

  /**
   * Consulta información de un medicamento en OpenFDA (para diagnósticos).
   */
  @Override
  public OpenFdaClientResponse consultarMedicamento(String nombre, Integer limite) {
    return openFdaClient.buscarMedicamento("openfda.generic_name:" + nombre, limite);
  }
}
