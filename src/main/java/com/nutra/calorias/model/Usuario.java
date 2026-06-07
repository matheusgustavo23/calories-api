package com.nutra.calorias.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String nome;

    @Email
    @Column(unique = true, nullable = false)
    private String email;

    @Min(1) @Max(300)
    @Column(nullable = false)
    private Double peso;        // kg

    @Min(1) @Max(300)
    @Column(nullable = false)
    private Double altura;      // cm

    @Min(1) @Max(120)
    @Column(nullable = false)
    private Integer idade;

    @Column(nullable = false)
    private String sexo;        // "M" ou "F"

    @Column(nullable = false)
    private String nivelAtividade; // sedentario, leve, moderado, intenso, muito_intenso

    @Column
    private Double metaCalorica; // meta diária de calorias
}