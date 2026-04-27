package com.nttdata.mediquarkus.repository;

import com.nttdata.mediquarkus.entity.Paciente;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PacienteRepository implements PanacheRepository<Paciente> {
  public Paciente findByEmail(String email) {
    return find("email", email).firstResult();
  }
}
