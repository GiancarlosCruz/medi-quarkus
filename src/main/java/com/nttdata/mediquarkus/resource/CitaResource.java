package com.nttdata.mediquarkus.resource;

import com.nttdata.mediquarkus.dto.request.CitaRequest;
import com.nttdata.mediquarkus.dto.request.CompletarCitaRequest;
import com.nttdata.mediquarkus.dto.response.CitaResponse;
import com.nttdata.mediquarkus.service.CitaService;
import jakarta.enterprise.inject.Default;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/citas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Citas")
public class CitaResource {

  @Inject
  CitaService service;

  @POST
  @Operation(summary = "Agendar cita")
  public Response agendar(@Valid CitaRequest req) {
    return Response.status(201).entity(service.agendar(req)).build();
  }

  @GET
  @Operation(summary = "Listar citas")
  public List<CitaResponse> listar() {
    return service.listar();
  }

  @GET
  @Path("/{id}")
  @Operation(summary = "Obtener cita por ID")
  public CitaResponse obtener(@PathParam("id") Long id) {
    return service.obtener(id);
  }

  @GET
  @Path("/paciente/{pacienteId}")
  @Operation(summary = "Citas de un paciente")
  public List<CitaResponse> porPaciente(@PathParam("pacienteId") Long pacienteId) {
    return service.listarPorPaciente(pacienteId);
  }

  @PUT
  @Path("/{id}/completar")
  @Operation(summary = "Completar cita")
  public CitaResponse completar(@PathParam("id") Long id,
                                @Valid CompletarCitaRequest req) {
    return service.completar(id, req);
  }

  @PUT
  @Path("/{id}/cancelar")
  @Operation(summary = "Cancelar cita")
  public CitaResponse cancelar(@PathParam("id") Long id) {
    return service.cancelar(id);
  }

  @GET
  @Path("/medicamento")
  @Operation(summary = "Consultar medicamento en OpenFDA")
  public Response medicamento(@QueryParam("nombre") String nombre, @DefaultValue("1") @QueryParam("limite") Integer limite) {
    return Response.ok(service.consultarMedicamento(nombre, limite)).build();
  }
}
