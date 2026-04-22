package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

/**
 * DTO para resposta de resultado de tentativa
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptResultResponse {
    private String attemptId;
    private Double score;
    private Double passingScore;
    private Boolean passed;
    private Integer totalQuestions;
    private Integer correctQuestions;
    private Integer incorrectQuestions;
    private Integer unansweredQuestions;
    private Map<String, DomainScoreDto> domainScores;
    private String feedbackMessage;
    private Boolean certificateIssued;
    private String certificateId;
    private String certificateSerialNumber;
    private String certificateVerificationCode;
    private String certificatePdfUrl;
    private String certificateImageUrl;
    private LocalDate certificateIssueDate;
    private LocalDate certificateExpireDate;
    // questionResults removido - não é necessário para a página de resultados
}