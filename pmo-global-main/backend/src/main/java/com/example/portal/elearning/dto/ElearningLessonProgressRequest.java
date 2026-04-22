package com.example.portal.elearning.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonProgressRequest {

    @NotBlank(message = "A lição é obrigatória")
    private String lessonId;

    @NotNull(message = "O progresso é obrigatório")
    @Min(value = 0, message = "O progresso deve ser no mínimo 0")
    @Max(value = 100, message = "O progresso deve ser no máximo 100")
    private Integer progressPercent;

    @Min(value = 0, message = "O tempo gasto deve ser positivo")
    private Long timeSpentSeconds;

    private Boolean markCompleted;
}
