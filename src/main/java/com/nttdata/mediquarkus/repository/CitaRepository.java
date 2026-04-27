package com.nttdata.mediquarkus.repository;

import com.nttdata.mediquarkus.entity.Cita;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class CitaRepository implements PanacheRepository<Cita> {
  public List<Cita> findByMedicoAndFecha(Long medicoId, LocalDate fecha) {
    return list("medico.id = ?1 and fecha = ?2", medicoId, fecha);
  }

  public List<Cita> findByPaciente(Long pacienteId) {
    return list("paciente.id", pacienteId);
  }
}
