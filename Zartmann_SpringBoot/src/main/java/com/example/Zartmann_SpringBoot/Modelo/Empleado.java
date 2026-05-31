package com.example.Zartmann_SpringBoot.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@MappedSuperclass
public class Empleado extends Persona {

    @Column(name = "hora_ingreso", nullable = false)
    private LocalTime horaIngreso;

    @Column(nullable = false)
    private double salario;
}
