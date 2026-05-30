package com.example.Zartmann_SpringBoot.Repository;

import com.example.Zartmann_SpringBoot.Modelo.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {
}
