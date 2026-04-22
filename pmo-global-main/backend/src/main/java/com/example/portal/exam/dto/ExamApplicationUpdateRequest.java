package com.example.portal.exam.dto;

import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.PaymentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para aprovação/rejeição de solicitação de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamApplicationUpdateRequest {
    @NotBlank(message = "O ID da atribuição é obrigatório")
    private String assignmentId;
    
    @NotNull(message = "O status é obrigatório")
    private ExamAssignmentStatus status;
    
    private PaymentStatus paymentStatus;
    
    @Size(max = 500, message = "As notas devem ter no máximo 500 caracteres")
    private String notes;
    
    private String sessionId;
    private LocalDateTime expireDate;
}