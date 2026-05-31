package com.example.Zartmann_SpringBoot.Modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "Gerente")
public class Gerente extends Persona {
}
