package com.nttdata.mediquarkus.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "pacientes")
public class Paciente{

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  public Long id;

  @NotBlank
  @Column(nullable = false)
  public String nombre;

  @NotBlank
  @Column(nullable = false)
  public String apellido;

  @Email
  @Column(nullable = false, unique = true)
  public String email;

  @Column(nullable = false)
  public String telefono;

  @Column(name = "fecha_nacimiento")
  public LocalDate fechaNacimiento;

  public String pais;

  @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  public List<Cita> citas;

}
