package com.example.portal.learning.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(name = "LearningSessionRequest", description = "Solicitação de informações sobre sessões de treinamento")
public record LearningSessionRequest(
        @NotBlank
        @Size(max = 150)
        @Schema(description = "Nome completo do candidato", example = "Maria Ferreira")
        String fullName,

        @NotBlank
        @Email
        @Size(max = 180)
        @Schema(description = "Email de contacto", example = "maria.ferreira@example.com")
        String email,

        @NotBlank
        @Size(max = 40)
        @Schema(description = "Telefone de contacto", example = "+351912345678")
        String phone,

        @NotBlank
        @Size(max = 80)
        @Schema(description = "País de residência", example = "Portugal")
        String country,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Cidade ou região de residência", example = "Lisboa")
        String residence,

        @NotBlank
        @Size(max = 80)
        @Schema(description = "Anos de experiência profissional", example = "8")
        String yearsOfExperience,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Empresa atual", example = "Innotech Consulting")
        String company,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Indústria em que atua", example = "Tecnologia da Informação")
        String industry,

        @NotBlank
        @Size(max = 80)
        @Schema(description = "Nível de senioridade", example = "Senior Project Manager")
        String seniorityLevel,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Certificação de interesse", example = "PgMP")
        String certificationOfInterest
) {
}
