package com.example.Zartmann_SpringBoot.Controlador;

import com.example.Zartmann_SpringBoot.Dto.CrearPedidoDto;
import com.example.Zartmann_SpringBoot.Dto.PedidoDetalleDto;
import com.example.Zartmann_SpringBoot.Service.RestauranteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Tag(name = "Pedidos", description = "Operaciones para crear y consultar pedidos")
public class PedidoControlador {

    private final RestauranteService restauranteService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear pedido", description = "Registra un nuevo pedido y devuelve su detalle.")
    public PedidoDetalleDto crearPedido(@Valid @RequestBody CrearPedidoDto crearPedidoDto) {
        return restauranteService.crearPedido(crearPedidoDto);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de pedido", description = "Busca un pedido por id y devuelve su detalle.")
    public PedidoDetalleDto obtenerDetallePedido(@PathVariable Long id) {
        return restauranteService.obtenerDetallePedido(id);
    }
}
