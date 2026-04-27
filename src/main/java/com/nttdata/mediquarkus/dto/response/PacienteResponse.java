package com.nttdata.mediquarkus.dto.response;

import com.nttdata.mediquarkus.entity.Paciente;

import java.time.LocalDate;

public class PacienteResponse {
  public Long id;
  public String nombre;
  public String apellido;
  public String email;
  public String telefono;
  public LocalDate fechaNacimiento;
  public String pais;

  public static PacienteResponse from(Paciente p) {
    PacienteResponse r = new PacienteResponse();
    r.id = p.id;
    r.nombre = p.nombre;
    r.apellido = p.apellido;
    r.email = p.email;
    r.telefono = p.telefono;
    r.fechaNacimiento = p.fechaNacimiento;
    r.pais = p.pais;
    return r;
  }
}
