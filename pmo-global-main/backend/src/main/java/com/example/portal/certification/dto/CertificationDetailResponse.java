package com.example.portal.certification.dto;

import com.example.portal.certification.CertificationLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * DTO para resposta com informações detalhadas de certificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationDetailResponse {
    private String id;
    private String code;
    private String title;
    private String description;
    private String objectives;
    private String prerequisites;
    private CertificationLevel level;
    private Double passingScore;
    private Integer validityYears;
    private List<DomainDto> domains;
    private Double examOnlyPrice;
    private Double examWithTrainingPrice;
    private Double memberExamOnlyPrice;
    private Double memberExamWithTrainingPrice;
    private Boolean featured;
    private Boolean active;
    private Boolean publiclyVisible;
    private LocalDate launchDate;
    private LocalDate retirementDate;
    
    // Estatísticas adicionais - removidas temporariamente
    // Serão implementadas em uma fase futura
    // private Long totalCertifiedUsers;
    // private Long availableMaterials;
    // private Long totalExamSessions;
}