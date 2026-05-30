package com.example.Zartmann_SpringBoot.Repository;

import com.example.Zartmann_SpringBoot.Modelo.Alimento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlimentoRepository extends JpaRepository<Alimento, Long> {
}
