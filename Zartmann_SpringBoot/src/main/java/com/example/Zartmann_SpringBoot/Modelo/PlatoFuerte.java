package com.example.Zartmann_SpringBoot.Modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
//@Audited

@Entity
@Table(name = "Plato fuerte")
public class PlatoFuerte extends Alimento {
}
