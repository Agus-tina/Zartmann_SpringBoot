package com.example.Zartmann_SpringBoot.Repositorio;

import com.example.Zartmann_SpringBoot.Modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
}
