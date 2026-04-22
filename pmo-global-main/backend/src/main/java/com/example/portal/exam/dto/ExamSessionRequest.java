package com.example.portal.exam.dto;

import com.example.portal.exam.ExamSessionStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * DTO para criação/atualização de sessão de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamSessionRequest {
    @NotBlank(message = "O ID da certificação é obrigatório")
    private String certificationId;
    
    @NotBlank(message = "O ID do template de exame é obrigatório")
    private String templateId;
    
    @NotBlank(message = "O nome da sessão é obrigatório")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    private String name;
    
    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres")
    private String description;
    
    private OffsetDateTime scheduledDate;
    
    private Integer durationMinutes;
    
    @Min(value = 0, message = "A janela de início não pode ser negativa")
    @Max(value = 1440, message = "A janela de início não pode exceder 1440 minutos (24 horas)")
    private Integer startWindowMinutes;
    
    private Boolean onDemand;
    
    private ExamSessionStatus status;
    
    @Min(value = 0, message = "A capacidade não pode ser negativa")
    private Integer maxCapacity;
}