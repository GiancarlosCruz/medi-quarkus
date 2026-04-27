package com.nttdata.mediquarkus.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity
@Table(name = "medicos")
public class Medico{

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @NotBlank
  @Column(nullable = false)
  public String nombre;

  @NotBlank
  @Column(nullable = false)
  public String apellido;

  @NotBlank
  public String especialidad;

  @Email
  @Column(nullable = false, unique = true)
  public String email;

  public String telefono;

  @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  public List<Cita> citas;

}
