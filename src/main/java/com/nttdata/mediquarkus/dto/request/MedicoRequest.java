package com.nttdata.mediquarkus.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class MedicoRequest {
  @NotBlank(message = "El nombre es obligatorio")
  public String nombre;
  @NotBlank(message = "El apellido es obligatorio")
  public String apellido;
  @NotBlank(message = "La especialidad es obligatoria")
  public String especialidad;
  @NotBlank
  @Email(message = "Email inválido")
  public String email;
  public String telefono;
}
