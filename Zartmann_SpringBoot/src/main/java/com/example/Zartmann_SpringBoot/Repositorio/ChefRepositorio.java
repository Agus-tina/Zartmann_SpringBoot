package com.example.Zartmann_SpringBoot.Repositorio;

import com.example.Zartmann_SpringBoot.Modelo.Chef;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChefRepositorio extends JpaRepository<Chef, Long> {
}
