package com.nttdata.mediquarkus.exception;

import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

@Provider
public class GlobalException implements ExceptionMapper<Exception> {

  @Override
  public Response toResponse(Exception e) {
    if (e instanceof NotFoundException)
      return error(Response.Status.NOT_FOUND, e.getMessage());
    if (e instanceof BadRequestException)
      return error(Response.Status.BAD_REQUEST, e.getMessage());
    if (e instanceof IllegalArgumentException)
      return error(Response.Status.CONFLICT, e.getMessage());
    if (e instanceof ConstraintViolationException cve) {
      String detalle = cve.getConstraintViolations().stream()
              .map(v -> v.getPropertyPath() + ": " + v.getMessage())
              .collect(Collectors.joining(", "));
      return error(Response.Status.BAD_REQUEST, detalle);
    }
    return error(Response.Status.INTERNAL_SERVER_ERROR, "Error interno: " + e.getMessage());
  }

  private Response error(Response.Status status, String mensaje) {
    return Response.status(status).entity(Map.of(
            "estado", status.getStatusCode(),
            "error", status.getReasonPhrase(),
            "mensaje", mensaje,
            "timestamp", LocalDateTime.now().toString()
    )).build();
  }
}
