package com.example.portal.elearning.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningCourseRequest {

    @NotBlank(message = "O título do curso é obrigatório")
    @Size(max = 200, message = "O título deve ter no máximo 200 caracteres")
    private String title;

    private String description;

    @NotBlank(message = "A certificação é obrigatória")
    private String certificationId;

    private String thumbnailUrl;

    @Builder.Default
    private boolean sequential = true;
}
