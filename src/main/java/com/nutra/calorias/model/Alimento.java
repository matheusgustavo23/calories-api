package com.nutra.calorias.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "alimentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    @Min(0)
    @Column(nullable = false)
    private Double caloriasPor100g;

    @Min(0)
    private Double proteinas;     // g por 100g

    @Min(0)
    private Double carboidratos;  // g por 100g

    @Min(0)
    private Double gorduras;      // g por 100g

    @Min(0)
    private Double fibras;        // g por 100g

    @Column(nullable = false)
    private String tipo; // solido ou bebida

    @Column(nullable = false)
    private Double densidadeGPorMl; // padrão 1.0 para sólidos e água

}