package com.example.Zartmann_SpringBoot.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AlimentoDto {
    private Long id;
    private String nombre;
    private double precio;
}
