package com.nttdata.mediquarkus.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Entity
@Table(name = "diagnosticos")
public class Diagnostico {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "cita_id", nullable = false, unique = true)
  public Cita cita;

  @NotBlank
  @Column(nullable = false, length = 1000)
  public String descripcion;

  @NotBlank
  @Column(nullable = false, length = 1000)
  public String tratamiento;

  public String medicamentos;

  @Column(name = "fecha_creacion", nullable = false)
  public LocalDateTime fechaCreacion = LocalDateTime.now();
}
