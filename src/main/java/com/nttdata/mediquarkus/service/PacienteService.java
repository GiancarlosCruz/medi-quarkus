package com.nttdata.mediquarkus.service;

import com.nttdata.mediquarkus.dto.request.PacienteRequest;
import com.nttdata.mediquarkus.dto.response.OpenFdaClientResponse;
import com.nttdata.mediquarkus.dto.response.PacienteResponse;
import java.util.List;

public interface PacienteService {

  PacienteResponse crear(PacienteRequest req);

  List<PacienteResponse> listar();

  PacienteResponse obtener(Long id);

  PacienteResponse actualizar(Long id, PacienteRequest req);

  void eliminar(Long id);

}
