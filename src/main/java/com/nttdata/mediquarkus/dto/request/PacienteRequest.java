package com.nttdata.mediquarkus.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class PacienteRequest {
  @NotBlank(message = "El nombre es obligatorio")
  public String nombre;
  @NotBlank(message = "El apellido es obligatorio")
  public String apellido;
  @NotNull
  @Email(message = "Email inválido")
  public String email;
  @NotBlank(message = "El teléfono es obligatorio")
  public String telefono;
  public String fechaNacimiento;
  public String pais;
}
