package com.nttdata.mediquarkus.dto.response;

import com.nttdata.mediquarkus.entity.Medico;

public class MedicoResponse {
  public Long id;
  public String nombre;
  public String apellido;
  public String especialidad;
  public String email;
  public String telefono;

  public static MedicoResponse from(Medico m) {
    MedicoResponse r = new MedicoResponse();
    r.id = m.id;
    r.nombre = m.nombre;
    r.apellido = m.apellido;
    r.especialidad = m.especialidad;
    r.email = m.email;
    r.telefono = m.telefono;
    return r;
  }
}
