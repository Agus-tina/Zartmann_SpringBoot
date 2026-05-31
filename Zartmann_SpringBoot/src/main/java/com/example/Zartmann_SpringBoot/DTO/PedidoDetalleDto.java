package com.example.Zartmann_SpringBoot.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
@AllArgsConstructor
public class PedidoDetalleDto {
    private Long id;
    private LocalDate fechaPedido;
    private double precioTotal;
    private MeseroDto mesero;
    private ClientePedidoDto cliente;
    private List<String> alimentos;
}
