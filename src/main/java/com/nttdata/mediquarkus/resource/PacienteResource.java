package com.nttdata.mediquarkus.resource;

import com.nttdata.mediquarkus.dto.request.PacienteRequest;
import com.nttdata.mediquarkus.dto.response.PacienteResponse;
import com.nttdata.mediquarkus.service.PacienteService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/pacientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Pacientes")
public class PacienteResource {

  @Inject
  PacienteService service;

  @POST
  @Operation(summary = "Registrar paciente")
  public Response crear(@Valid PacienteRequest req) {
    return Response.status(201).entity(service.crear(req)).build();
  }

  @GET
  @Operation(summary = "Listar pacientes")
  public List<PacienteResponse> listar() {
    return service.listar();
  }

  @GET
  @Path("/{id}")
  @Operation(summary = "Obtener paciente por ID")
  public PacienteResponse obtener(@PathParam("id") Long id) {
    return service.obtener(id);
  }

  @PUT
  @Path("/{id}")
  @Operation(summary = "Actualizar paciente")
  public PacienteResponse actualizar(@PathParam("id") Long id, @Valid PacienteRequest req) {
    return service.actualizar(id, req);
  }

  @DELETE
  @Path("/{id}")
  @Operation(summary = "Eliminar paciente")
  public Response eliminar(@PathParam("id") Long id) {
    service.eliminar(id);
    return Response.noContent().build();
  }

}
