package com.example.portal.exam.dto;

import com.example.portal.question.QuestionDifficulty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO para criação/atualização de template de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamTemplateRequest {
    @NotBlank(message = "O ID da certificação é obrigatório")
    private String certificationId;
    
    @NotBlank(message = "O nome do template é obrigatório")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    private String name;
    
    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres")
    private String description;
    
    @NotBlank(message = "O número da versão é obrigatório")
    @Size(min = 1, max = 20, message = "O número da versão deve ter entre 1 e 20 caracteres")
    private String versionNumber;
    
    @NotNull(message = "O número total de questões é obrigatório")
    @Min(value = 1, message = "O exame deve ter pelo menos 1 questão")
    @Max(value = 200, message = "O exame não pode exceder 200 questões")
    private Integer totalQuestions;
    
    @NotNull(message = "A duração do exame é obrigatória")
    @Min(value = 10, message = "A duração mínima é de 10 minutos")
    @Max(value = 360, message = "A duração máxima é de 360 minutos (6 horas)")
    private Integer durationMinutes;
    
    // Distribuição de questões por domínio
    private Map<String, Integer> domainDistribution;
    
    // Distribuição de questões por dificuldade
    private Map<QuestionDifficulty, Integer> difficultyDistribution;
    
    // Configurações do exame
    private Boolean randomizeQuestions;
    private Boolean randomizeOptions;
    private Boolean allowReview;
    private Boolean allowFlagging;
    
    @Min(value = 1, message = "O número mínimo de tentativas é 1")
    @Max(value = 10, message = "O número máximo de tentativas é 10")
    private Integer maxAttempts;
    
    private Boolean active;
}