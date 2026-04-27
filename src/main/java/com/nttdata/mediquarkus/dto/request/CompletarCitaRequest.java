package com.nttdata.mediquarkus.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CompletarCitaRequest {
  @NotBlank(message = "El diagnóstico es obligatorio")
  public String diagnostico;
  @NotBlank(message = "El tratamiento es obligatorio")
  public String tratamiento;
  public String medicamentos;
}
