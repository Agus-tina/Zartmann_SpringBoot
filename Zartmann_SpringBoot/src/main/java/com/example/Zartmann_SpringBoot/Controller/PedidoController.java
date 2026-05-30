package com.example.Zartmann_SpringBoot.Controller;

import com.example.Zartmann_SpringBoot.Modelo.Pedido;
import com.example.Zartmann_SpringBoot.Service.RestauranteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public class PedidoController {

    private RestauranteService restauranteService;

    @GetMapping("/pedido")
    public String mostrarFormulario(Model model) {
        model.addAttribute("meseros",  restauranteService.obtenerMeseros());
        model.addAttribute("alimentos", restauranteService.obtenerAlimentos());
        model.addAttribute("pedido", null);
        return "pedido";
    }

    @PostMapping("/pedido")
    public String procesarPedido(
            @RequestParam String nombre,
            @RequestParam String apellido,
            @RequestParam String cedula,
            @RequestParam String telefono,
            @RequestParam String correo,
            @RequestParam Long meseroId,
            @RequestParam List<Long> alimentoIds,
            Model model) {

        Pedido pedido = restauranteService.guardarPedido(
                nombre, apellido, cedula, telefono, correo,
                meseroId, alimentoIds
        );

        // Recarga las listas para que el formulario siga disponible
        model.addAttribute("meseros", restauranteService.obtenerMeseros());
        model.addAttribute("alimentos", restauranteService.obtenerAlimentos());
        model.addAttribute("pedido", pedido);
        return "pedido";
    }
}
