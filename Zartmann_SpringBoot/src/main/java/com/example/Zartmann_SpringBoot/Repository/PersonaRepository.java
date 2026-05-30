package com.example.Zartmann_SpringBoot.Repository;

import com.example.Zartmann_SpringBoot.Modelo.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
}
