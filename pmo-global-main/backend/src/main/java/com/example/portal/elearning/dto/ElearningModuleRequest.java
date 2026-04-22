package com.example.portal.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningModuleRequest {

    @NotBlank(message = "O título do módulo é obrigatório")
    private String title;

    private String description;

    private Integer displayOrder;

    // Tempo estimado em minutos para o módulo
    private Integer estimatedMinutes;

    // Lições do módulo (opcional para alguns casos)
    private List<ElearningLessonRequest> lessons;
}
