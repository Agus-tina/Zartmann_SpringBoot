package com.example.Zartmann_SpringBoot.Modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "Pedido")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Cliente cliente;

    @ManyToOne(optional = false)
    private Mesero mesero;

    @ManyToMany
    @JoinTable(
            name = "pedido_alimento",
            joinColumns = @JoinColumn(name = "pedido_id"),
            inverseJoinColumns = @JoinColumn(name = "alimento_id")
    )
    private List<Alimento> alimentosAdquiridos;

    @Column(nullable = false)
    private LocalDate fechaPedido;
    @Column(nullable = false)
    private LocalTime horaPedido;
    @Column(nullable = false)
    private double precioTotalPedido;
    @Column(nullable = false)
    private boolean estado;
}
