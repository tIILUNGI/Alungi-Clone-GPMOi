package com.example.portal.question.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO para consolidar estatísticas de questões por domínio de certificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDomainStatsResponse {
    private long totalActiveQuestions;
    private Map<String, Long> breakdown;
}
