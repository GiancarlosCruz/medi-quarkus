package com.nttdata.mediquarkus.resource;

import com.nttdata.mediquarkus.dto.request.MedicoRequest;
import com.nttdata.mediquarkus.dto.response.MedicoResponse;
import com.nttdata.mediquarkus.service.MedicoService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.time.LocalDate;
import java.util.List;

@Path("/api/medicos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Médicos")
public class MedicoResource {

  @Inject
  MedicoService service;

  @POST
  @Operation(summary = "Registrar médico")
  public Response crear(@Valid MedicoRequest req) {
    return Response.status(201).entity(service.crear(req)).build();
  }

  @GET
  @Operation(summary = "Listar médicos")
  public List<MedicoResponse> listar() {
    return service.listar();
  }

  @GET
  @Path("/{id}")
  @Operation(summary = "Obtener médico por ID")
  public MedicoResponse obtener(@PathParam("id") Long id) {
    return service.obtener(id);
  }

  @GET
  @Path("/disponibles")
  @Operation(summary = "Médicos disponibles por fecha (YYYY-MM-DD)")
  public List<MedicoResponse> disponibles(@QueryParam("fecha") String fecha) {
    return service.listarDisponibles(LocalDate.parse(fecha));
  }

  @GET
  @Path("/especialidad/{especialidad}")
  @Operation(summary = "Médicos por especialidad")
  public List<MedicoResponse> porEspecialidad(@PathParam("especialidad") String especialidad) {
    return service.listarPorEspecialidad(especialidad);
  }

  @PUT
  @Path("/{id}")
  @Operation(summary = "Actualizar médico")
  public MedicoResponse actualizar(@PathParam("id") Long id, @Valid MedicoRequest req) {
    return service.actualizar(id, req);
  }

  @DELETE
  @Path("/{id}")
  @Operation(summary = "Eliminar médico")
  public Response eliminar(@PathParam("id") Long id) {
    service.eliminar(id);
    return Response.noContent().build();
  }
}
