package com.example.Zartmann_SpringBoot.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalTime;

@Getter
@AllArgsConstructor
public class MeseroDto {
    private Long id;
    private String nombre;
    private String apellido;
    private double salario;
    private LocalTime horaIngreso;
}
