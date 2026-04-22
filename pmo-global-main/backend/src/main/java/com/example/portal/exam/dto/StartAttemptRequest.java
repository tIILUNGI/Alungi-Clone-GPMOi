package com.example.portal.exam.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para iniciar um exame ou simulação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StartAttemptRequest {
    @NotBlank(message = "O ID da certificação é obrigatório")
    private String certificationId;
    
    private String assignmentId; // Opcional para simulações
    
    @Min(value = 1, message = "O número de questões deve ser pelo menos 1")
    @Max(value = 200, message = "O número máximo de questões é 200")
    private Integer count;
    
    @Min(value = 10, message = "A duração mínima é 10 minutos")
    @Max(value = 360, message = "A duração máxima é 360 minutos (6 horas)")
    private Integer durationMinutes;
}