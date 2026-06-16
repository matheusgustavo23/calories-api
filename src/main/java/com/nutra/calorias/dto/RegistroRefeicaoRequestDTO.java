package com.nutra.calorias.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistroRefeicaoRequestDTO {

    @NotNull(message = "ID do usuário é obrigatório")
    private Long usuarioId;

    @NotNull(message = "ID do alimento é obrigatório")
    private Long alimentoId;

    @NotNull(message = "Quantidade em gramas é obrigatória")
    @Min(value = 1, message = "Quantidade deve ser maior que 0")
    private Double quantidadeGramas;

    @NotNull(message = "Data é obrigatória")
    private LocalDate data;

    @NotBlank(message = "Tipo de refeição é obrigatório")
    @Pattern(regexp = "^(cafe|almoco|lanche|jantar)$",
            message = "Tipo deve ser: cafe, almoco, lanche ou jantar")
    private String tipoRefeicao;

    @NotNull(message = "Quantidade em ml é obrigatória")
    @Min(value = 1, message = "Quantidade deve ser maior que 0")
    private Double quantidadeMl;
}