package com.example.portal.certification.dto;

import com.example.portal.certification.CertificationLevel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

/**
 * DTO para criação de uma nova certificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationRequest {
    @NotBlank(message = "O código é obrigatório")
    @Pattern(regexp = "^[A-Z0-9\\-]{2,20}$", message = "O código deve conter apenas letras maiúsculas, números e hífen, com 2-20 caracteres")
    private String code;
    
    @NotBlank(message = "O título é obrigatório")
    @Size(min = 3, max = 100, message = "O título deve ter entre 3 e 100 caracteres")
    private String title;
    
    @Size(max = 5000, message = "A descrição deve ter no máximo 5000 caracteres")
    private String description;
    
    @Size(max = 5000, message = "Os objetivos devem ter no máximo 5000 caracteres")
    private String objectives;
    
    @Size(max = 5000, message = "Os pré-requisitos devem ter no máximo 5000 caracteres")
    private String prerequisites;
    
    @NotNull(message = "O nível é obrigatório")
    private CertificationLevel level;
    
    @NotNull(message = "A validade em anos é obrigatória")
    @Min(value = 1, message = "A validade deve ser de pelo menos 1 ano")
    @Max(value = 10, message = "A validade não pode exceder 10 anos")
    private Integer validityYears;
    
    @NotNull(message = "A nota de aprovação é obrigatória")
    @DecimalMin(value = "50.0", message = "A nota de aprovação deve ser pelo menos 50.0")
    @DecimalMax(value = "100.0", message = "A nota de aprovação não pode exceder 100.0")
    private Double passingScore;
    
    @Valid
    private Set<DomainDto> domains;
    
    private Boolean active;
    private Boolean featured;
    private Boolean publiclyVisible;
    
    @DecimalMin(value = "0.0", message = "O preço não pode ser negativo")
    private Double examOnlyPrice;
    
    @DecimalMin(value = "0.0", message = "O preço não pode ser negativo")
    private Double examWithTrainingPrice;
    
    @DecimalMin(value = "0.0", message = "O preço para membro não pode ser negativo")
    private Double memberExamOnlyPrice;
    
    @DecimalMin(value = "0.0", message = "O preço para membro não pode ser negativo")
    private Double memberExamWithTrainingPrice;
    
    private LocalDate launchDate;
    private LocalDate retirementDate;
}