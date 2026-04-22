package com.example.portal.exam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para envio de respostas completas
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmitAttemptRequest {
    @NotBlank(message = "O ID da tentativa é obrigatório")
    private String attemptId;
    
    @NotNull(message = "As respostas são obrigatórias")
    private List<QuestionAnswerRequest> answers;
}