package com.example.portal.exam.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * DTO para requisição de agendamento de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleExamRequest {
    
    @NotBlank(message = "O ID da candidatura é obrigatório")
    private String applicationId;
    
    @NotNull(message = "A data do exame é obrigatória")
    @Future(message = "A data do exame deve ser futura")
    private OffsetDateTime scheduledDate;
    
    private String notes;
}
