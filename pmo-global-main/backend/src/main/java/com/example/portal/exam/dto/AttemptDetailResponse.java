package com.example.portal.exam.dto;

import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.AttemptType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * DTO para resposta de detalhes completos de uma tentativa (para sessão de prática)
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptDetailResponse {
    private String attemptId;
    private String certificationId;
    private String certificationTitle;
    private AttemptType attemptType;
    private AttemptStatus status;
    private OffsetDateTime startTime;
    private OffsetDateTime endTime;
    private OffsetDateTime expiryTime;
    private Integer questionCount;
    private Integer timeLimit; // em minutos
    private Double score; // Pontuação percentual (0-100)
    private Double passingScore; // Pontuação mínima para aprovação
    private Boolean passed; // Se passou ou não
    private List<AttemptQuestionResponse> questions;
    private Boolean allowReview;
    private Boolean allowFlagging;
    private Boolean randomizeQuestions;
    private Boolean randomizeOptions;
    
    /**
     * DTO para questão da tentativa
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AttemptQuestionResponse {
        private String id; // AttemptQuestion ID
        private String questionId;
        private String content;
        private String domain;
        private String type; // SINGLE_CHOICE ou MULTIPLE_CHOICE
        private List<QuestionOptionResponse> options;
        private List<String> selectedOptionIds;
        private Boolean flagged;
    }
    
    /**
     * DTO para opção de resposta
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class QuestionOptionResponse {
        private String id;
        private String text;
    }
}
