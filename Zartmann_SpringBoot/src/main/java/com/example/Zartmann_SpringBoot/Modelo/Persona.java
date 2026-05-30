package com.example.Zartmann_SpringBoot.Modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//@Audited

@MappedSuperclass
@Table(name = "Persona")
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_persona;

    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "DNI", unique = true, nullable = false)
    private int dni;
    @Column(name = "telefono", nullable = false)
    private int telefono;
    @Column(name = "correo", nullable = false, unique = true)
    private String correo;
    @Column(name = "usuario",unique = true)
    private String usuario;
    @Column(name = "contraseña", nullable = false)
    private String contraseña;
}
