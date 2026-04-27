package com.nttdata.mediquarkus.repository;

import com.nttdata.mediquarkus.entity.Diagnostico;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DiagnosticoRepository implements PanacheRepository<Diagnostico> {
}
