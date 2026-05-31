package com.example.Zartmann_SpringBoot.Repositorio;

import com.example.Zartmann_SpringBoot.Modelo.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlimentoRepositorio extends JpaRepository<Alimento, Long> {
}
