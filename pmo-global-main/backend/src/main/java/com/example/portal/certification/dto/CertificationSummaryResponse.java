package com.example.portal.certification.dto;

import com.example.portal.certification.CertificationLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para resposta com informações resumidas de certificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationSummaryResponse {
    private String id;
    private String code;
    private String title;
    private String description;
    private String prerequisites;
    private CertificationLevel level;
    private Double passingScore;
    private Integer validityYears;
    private Double examOnlyPrice;
    private Double examWithTrainingPrice;
    private Double memberExamOnlyPrice;
    private Double memberExamWithTrainingPrice;
    private Boolean featured;
    private LocalDate launchDate;
}