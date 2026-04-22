package com.example.portal.exam.dto;

import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.AttemptType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de pesquisa de tentativas
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptSearchRequest {
    private String userId;
    private String certificationId;
    private AttemptStatus status;
    private AttemptType attemptType;
    private Boolean passed;
    private String sortBy;
    private String sortDirection;
    private int page;
    private int size;
}