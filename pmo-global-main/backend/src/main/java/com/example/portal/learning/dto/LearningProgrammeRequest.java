package com.example.portal.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(name = "LearningProgrammeRequest", description = "Solicitação de informações sobre programas de pós-graduação")
public record LearningProgrammeRequest(
        @NotBlank
        @Size(max = 150)
        @Schema(description = "Nome completo do candidato", example = "João Carvalho")
        String fullName,

        @NotBlank
        @Email
        @Size(max = 180)
        @Schema(description = "Email de contacto", example = "joao.carvalho@example.com")
        String email,

        @NotBlank
        @Size(max = 40)
        @Schema(description = "Telefone de contacto", example = "+44 20 7946 0958")
        String phone,

        @NotBlank
        @Size(max = 80)
        @Schema(description = "País de residência", example = "Reino Unido")
        String country,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Cidade ou região de residência", example = "Londres")
        String residence,

        @NotBlank
        @Size(max = 80)
        @Schema(description = "Anos de experiência profissional", example = "12")
        String yearsOfExperience,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Empresa atual", example = "PMO Solutions Ltd")
        String company,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Indústria em que atua", example = "Consultoria")
        String industry,

        @NotBlank
        @Size(max = 80)
        @Schema(description = "Nível de senioridade", example = "Program Director")
        String seniorityLevel
) {
}
