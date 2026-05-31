package com.example.Zartmann_SpringBoot.Repositorio;

import com.example.Zartmann_SpringBoot.Modelo.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepositorio extends JpaRepository<Pedido, Long> {
}
