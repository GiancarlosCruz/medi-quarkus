package com.nttdata.mediquarkus.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "citas")
public class Cita {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "paciente_id", nullable = false)
  public Paciente paciente;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "medico_id", nullable = false)
  public Medico medico;

  @NotNull
  @Column(nullable = false)
  public LocalDate fecha;

  @NotNull
  @Column(nullable = false)
  public LocalTime hora;

  @NotBlank
  public String motivo;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  public EstadoCita estado = EstadoCita.PENDIENTE;

  @OneToOne(mappedBy = "cita", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  public Diagnostico diagnostico;

  public enum EstadoCita {
    PENDIENTE, COMPLETADA, CANCELADA
  }
}
