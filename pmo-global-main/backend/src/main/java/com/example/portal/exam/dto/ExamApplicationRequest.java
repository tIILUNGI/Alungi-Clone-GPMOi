package com.example.portal.exam.dto;

import com.example.portal.exam.ApplicationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para solicitação de exame por um usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamApplicationRequest {
    @NotBlank(message = "O ID da certificação é obrigatório")
    private String certificationId;
    
    @NotNull(message = "O tipo de aplicação é obrigatório")
    private ApplicationType applicationType;
}