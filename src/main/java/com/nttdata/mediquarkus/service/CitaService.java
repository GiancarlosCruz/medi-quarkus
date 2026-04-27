package com.nttdata.mediquarkus.service;

import com.nttdata.mediquarkus.dto.request.CitaRequest;
import com.nttdata.mediquarkus.dto.request.CompletarCitaRequest;
import com.nttdata.mediquarkus.dto.response.CitaResponse;
import com.nttdata.mediquarkus.dto.response.OpenFdaClientResponse;

import java.util.List;

public interface CitaService {

  CitaResponse agendar(CitaRequest req);

  List<CitaResponse> listar();

  CitaResponse obtener(Long id);

  List<CitaResponse> listarPorPaciente(Long pacienteId);

  CitaResponse completar(Long id, CompletarCitaRequest req);

  CitaResponse cancelar(Long id);

  OpenFdaClientResponse consultarMedicamento(String nombre, Integer limite);
}
