package com.nutra.calorias.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private Double peso;
    private Double altura;
    private Integer idade;
    private String sexo;
    private String nivelAtividade;
    private Double metaCalorica;
    private Double tmb;
    private Double tdee;
}