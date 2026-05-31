package com.example.Zartmann_SpringBoot.Modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "PlatoFuerte")
public class PlatoFuerte extends Alimento {
}
