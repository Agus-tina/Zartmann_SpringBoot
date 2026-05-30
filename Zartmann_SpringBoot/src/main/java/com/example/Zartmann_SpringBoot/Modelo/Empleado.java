package com.example.Zartmann_SpringBoot.Modelo;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//@Audited

@MappedSuperclass
@Table(name = "Empleado")
public class Empleado extends Persona {
    @Column(name = "fecha_vinculacion", nullable = false)
    private LocalDate fechaVinculacion;

    @Column(name = "hora_ingreso", nullable = false)
    private LocalTime horaIngreso;

    @Column(name = "hora_Salida", nullable = false)
    private LocalTime horaSalida;

    @Column(nullable = false)
    private double salario;
}
