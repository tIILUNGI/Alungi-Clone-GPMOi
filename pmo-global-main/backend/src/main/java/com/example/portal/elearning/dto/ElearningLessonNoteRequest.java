package com.example.portal.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonNoteRequest {

    @NotBlank(message = "A lição é obrigatória")
    private String lessonId;

    @NotBlank(message = "O conteúdo da nota é obrigatório")
    private String content;
}
