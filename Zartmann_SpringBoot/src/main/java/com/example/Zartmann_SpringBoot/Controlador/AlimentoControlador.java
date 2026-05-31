package com.example.Zartmann_SpringBoot.Controlador;

import com.example.Zartmann_SpringBoot.Dto.AlimentoDto;
import com.example.Zartmann_SpringBoot.Service.RestauranteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/alimentos")
@RequiredArgsConstructor
@Tag(name = "Alimentos", description = "Operaciones para consultar alimentos")
public class AlimentoControlador {

    private final RestauranteService restauranteService;

    @GetMapping
    @Operation(summary = "Listar alimentos", description = "Obtiene todos los alimentos disponibles.")
    public List<AlimentoDto> obtenerAlimentos() {
        return restauranteService.obtenerAlimentos();
    }
}
