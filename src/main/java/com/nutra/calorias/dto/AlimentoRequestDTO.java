package com.nutra.calorias.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlimentoRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotNull(message = "Calorias por 100g é obrigatório")
    @Min(value = 0, message = "Calorias não pode ser negativo")
    private Double caloriasPor100g;

    @Min(value = 0, message = "Proteínas não pode ser negativo")
    private Double proteinas;

    @Min(value = 0, message = "Carboidratos não pode ser negativo")
    private Double carboidratos;

    @Min(value = 0, message = "Gorduras não pode ser negativo")
    private Double gorduras;

    @Min(value = 0, message = "Fibras não pode ser negativo")
    private Double fibras;
}