package com.nttdata.mediquarkus.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

public class CitaRequest {
  @NotNull(message = "El pacienteId es obligatorio")
  public Long pacienteId;
  @NotNull(message = "El medicoId es obligatorio")
  public Long medicoId;
  @NotNull
  @Future(message = "La fecha debe ser futura")
  public LocalDate fecha;
  @NotNull(message = "La hora es obligatoria")
  public LocalTime hora;
  @NotBlank(message = "El motivo es obligatorio")
  public String motivo;
}
