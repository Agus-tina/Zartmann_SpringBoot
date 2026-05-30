package com.example.Zartmann_SpringBoot.Repository;

import com.example.Zartmann_SpringBoot.Modelo.Chef;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChefRepository extends JpaRepository<Chef, Long> {
}
