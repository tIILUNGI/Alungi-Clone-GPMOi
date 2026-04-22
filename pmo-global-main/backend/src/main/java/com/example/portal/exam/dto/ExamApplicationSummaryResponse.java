package com.example.portal.exam.dto;

import com.example.portal.exam.ApplicationType;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

/**
 * DTO para resposta resumida de solicitação de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamApplicationSummaryResponse {
    private String id;
    private String applicationCode; // Código único da candidatura
    private String userName;
    
    // Campos do usuário para interface admin
    private UserInfo user;
    
    private String certificationTitle;
    
    // Campos da certificação para interface admin
    private CertificationInfo certification;
    
    private ApplicationType applicationType;
    private ExamAssignmentStatus status;
    private PaymentStatus paymentStatus;
    private BigDecimal price; // Preço da candidatura
    private Boolean memberPricingApplied; // Se preço de membro foi aplicado
    private String currency; // Moeda (padrão EUR)
    private OffsetDateTime scheduledDate;
    private LocalDateTime expireDate;
    private String rejectionReason; // Motivo de rejeição (quando aplicável)
    private Instant createdAt;
    private Integer examDurationMinutes;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserInfo {
        private String id;
        private String fullName;
        private String email;
        private String avatar;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CertificationInfo {
        private String id;
        private String code;
        private String title;
    }
}