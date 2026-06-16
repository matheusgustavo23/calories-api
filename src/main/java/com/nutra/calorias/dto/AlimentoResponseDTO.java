package com.nutra.calorias.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlimentoResponseDTO {

    private Long id;
    private String nome;
    private Double caloriasPor100g;
    private Double proteinas;
    private Double carboidratos;
    private Double gorduras;
    private Double fibras;
    private String tipo;
    private Double densidadeGPorMl;
}