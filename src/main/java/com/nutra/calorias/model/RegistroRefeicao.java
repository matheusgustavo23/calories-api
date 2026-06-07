package com.nutra.calorias.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "registros_refeicao")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistroRefeicao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "alimento_id", nullable = false)
    private Alimento alimento;

    @Min(1)
    @Column(nullable = false)
    private Double quantidadeGramas;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private String tipoRefeicao; // "cafe", "almoco", "lanche", "jantar"

    // Calculado automaticamente antes de salvar
    @Column
    private Double caloriasConsumidas;

    @PreUpdate
    public void calcularCalorias() {
        if (alimento != null) {
            this.caloriasConsumidas = (alimento.getCaloriasPor100g() / 100) * quantidadeGramas;
        }
    }
}