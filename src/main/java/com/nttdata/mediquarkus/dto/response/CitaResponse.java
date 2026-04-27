package com.nttdata.mediquarkus.dto.response;

import com.nttdata.mediquarkus.entity.Cita;

import java.time.LocalDate;
import java.time.LocalTime;

public class CitaResponse {
  public Long id;
  public String pacienteNombre;
  public Long pacienteId;
  public String medicoNombre;
  public Long medicoId;
  public String medicoEspecialidad;
  public LocalDate fecha;
  public LocalTime hora;
  public String motivo;
  public String estado;

  public static CitaResponse from(Cita c) {
    CitaResponse r = new CitaResponse();
    r.id = c.id;
    r.pacienteId = c.paciente.id;
    r.pacienteNombre = c.paciente.nombre + " " + c.paciente.apellido;
    r.medicoId = c.medico.id;
    r.medicoNombre = c.medico.nombre + " " + c.medico.apellido;
    r.medicoEspecialidad = c.medico.especialidad;
    r.fecha = c.fecha;
    r.hora = c.hora;
    r.motivo = c.motivo;
    r.estado = c.estado.name();
    return r;
  }
}
