package com.example.Zartmann_SpringBoot.Repositorio;

import com.example.Zartmann_SpringBoot.Modelo.Mesero;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MeseroRepositorio extends JpaRepository<Mesero, Long> {
}
