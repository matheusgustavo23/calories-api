package com.nutra.calorias.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class
RegistroRefeicaoResponseDTO {

    private Long id;
    private Long usuarioId;
    private String usuarioNome;
    private Long alimentoId;
    private String alimentoNome;
    private Double quantidadeGramas;
    private LocalDate data;
    private String tipoRefeicao;
    private Double caloriasConsumidas;
}
