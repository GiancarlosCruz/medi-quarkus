package com.nttdata.mediquarkus.client;

import com.nttdata.mediquarkus.dto.response.OpenFdaClientResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;


/**
 * Cliente REST para la API pública de OpenFDA.
 */
@RegisterRestClient(configKey = "OpenFdaApi-external")
@Path("/drug/label.json")
public interface OpenFdaClient {

  @GET
  OpenFdaClientResponse buscarMedicamento(
          @QueryParam("search") String search,
          @QueryParam("limit") int limit
  );
}
