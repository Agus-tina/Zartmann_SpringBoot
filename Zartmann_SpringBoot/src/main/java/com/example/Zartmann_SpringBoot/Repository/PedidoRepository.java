package com.example.Zartmann_SpringBoot.Repository;

import com.example.Zartmann_SpringBoot.Modelo.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
