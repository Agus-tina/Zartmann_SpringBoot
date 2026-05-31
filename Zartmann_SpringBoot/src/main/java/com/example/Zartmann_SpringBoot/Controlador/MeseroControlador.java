package com.example.Zartmann_SpringBoot.Controlador;

import com.example.Zartmann_SpringBoot.Dto.MeseroDto;
import com.example.Zartmann_SpringBoot.Service.RestauranteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/meseros")
@RequiredArgsConstructor
@Tag(name = "Meseros", description = "Operaciones para consultar meseros")
public class MeseroControlador {

    private final RestauranteService restauranteService;

    @GetMapping
    @Operation(summary = "Listar meseros", description = "Obtiene todos los meseros registrados.")
    public List<MeseroDto> obtenerMeseros() {
        return restauranteService.obtenerMeseros();
    }
}
