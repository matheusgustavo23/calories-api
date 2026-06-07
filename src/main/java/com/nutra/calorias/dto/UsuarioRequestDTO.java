package com.nutra.calorias.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioRequestDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @Email(message = "Email inválido")
    @NotBlank(message = "Email é obrigatório")
    private String email;

    @NotNull(message = "Peso é obrigatório")
    @Min(value = 1, message = "Peso deve ser maior que 0")
    private Double peso;

    @NotNull(message = "Altura é obrigatória")
    @Min(value = 1, message = "Altura deve ser maior que 0")
    private Double altura;

    @NotNull(message = "Idade é obrigatória")
    @Min(value = 1, message = "Idade deve ser maior que 0")
    @Max(value = 120, message = "Idade deve ser menor que 120")
    private Integer idade;

    @NotBlank(message = "Sexo é obrigatório")
    @Pattern(regexp = "^[MF]$", message = "Sexo deve ser M ou F")
    private String sexo;

    @NotBlank(message = "Nível de atividade é obrigatório")
    @Pattern(regexp = "^(sedentario|leve|moderado|intenso|muito_intenso)$",
            message = "Nível de atividade deve ser: sedentario, leve, moderado, intenso ou muito_intenso")
    private String nivelAtividade;

    private Double metaCalorica;
}