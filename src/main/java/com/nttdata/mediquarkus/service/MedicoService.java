package com.nttdata.mediquarkus.service;

import com.nttdata.mediquarkus.dto.request.MedicoRequest;
import com.nttdata.mediquarkus.dto.response.MedicoResponse;

import java.time.LocalDate;
import java.util.List;

public interface MedicoService {

  MedicoResponse crear(MedicoRequest req);

  List<MedicoResponse> listar();

  MedicoResponse obtener(Long id);

  List<MedicoResponse> listarDisponibles(LocalDate fecha);

  List<MedicoResponse> listarPorEspecialidad(String especialidad);

  MedicoResponse actualizar(Long id, MedicoRequest req);

  void eliminar(Long id);
}
