package com.example.portal.exam.dto;

import com.example.portal.exam.ApplicationType;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de pesquisa de solicitações de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamApplicationSearchRequest {
    private String userId;
    private String certificationId;
    private ExamAssignmentStatus status;
    private PaymentStatus paymentStatus;
    private ApplicationType applicationType;
    private String sortBy;
    private String sortDirection;
    private int page;
    private int size;
}