package com.nttdata.mediquarkus.repository;

import com.nttdata.mediquarkus.entity.Medico;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class MedicoRepository implements PanacheRepository<Medico> {
  public  List<Medico> findByEspecialidad(String especialidad) {
    return list("especialidad", especialidad);
  }
}
