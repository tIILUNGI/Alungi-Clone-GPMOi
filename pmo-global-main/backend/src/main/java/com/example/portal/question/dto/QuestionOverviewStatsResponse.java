package com.example.portal.question.dto;

import com.example.portal.question.QuestionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO de resposta com métricas consolidadas do banco de questões
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOverviewStatsResponse {
    private long totalQuestions;
    private long activeQuestions;
    private long inactiveQuestions;
    private double activePercentage;
    private long taggedQuestions;
    private double taggedPercentage;
    private long multipleChoiceQuestions;
    private double multipleChoicePercentage;
    private Map<QuestionType, Long> typeDistribution;
}
