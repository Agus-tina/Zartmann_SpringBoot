package com.example.Zartmann_SpringBoot.Repositorio;

import com.example.Zartmann_SpringBoot.Modelo.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredienteRepositorio extends JpaRepository<Ingrediente, Long> {
}
