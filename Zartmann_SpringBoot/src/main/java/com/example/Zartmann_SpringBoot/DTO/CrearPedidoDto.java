package com.example.Zartmann_SpringBoot.Dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CrearPedidoDto {

    @Valid
    @NotNull(message = "Los datos del cliente son obligatorios")
    private ClientePedidoDto cliente;

    @NotNull(message = "Debe seleccionar un mesero")
    private Long meseroId;

    @Size(min = 1, message = "Debe seleccionar al menos 1 alimento")
    private List<Long> alimentosIds;
}
