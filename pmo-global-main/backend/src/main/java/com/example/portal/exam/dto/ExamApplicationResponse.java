package com.example.portal.exam.dto;

import com.example.portal.certification.CertificationLevel;
import com.example.portal.exam.ApplicationType;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.PaymentMethod;
import com.example.portal.exam.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

/**
 * DTO para resposta de solicitação de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamApplicationResponse {
    private String id;
    private String userId;
    private String userName;
    private String applicationCode; // Código único da candidatura
    private String certificationId;
    private String certificationTitle;
    private String sessionId;
    private String sessionName;
    private OffsetDateTime scheduledDate;
    private ApplicationType applicationType;
    private ExamAssignmentStatus status;
    private PaymentStatus paymentStatus;
    private PaymentMethod paymentMethod;
    private Double price; // Preço da modalidade escolhida
    private Boolean memberPricingApplied; // Se preço de membro foi aplicado
    private Double paidAmount;
    private String paymentReference;
    private LocalDateTime expireDate;
    private String notes;
    private String rejectionReason; // Motivo de rejeição (quando aplicável)
    private Instant createdAt;
    private Instant updatedAt;
    
    // Informações expandidas do candidato
    private CandidateInfo candidate;
    
    // Informações expandidas da certificação
    private CertificationInfo certification;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CandidateInfo {
        private String id;
        private String name;
        private String email;
        private String avatarUrl;
        private String phone;
        private String linkedin;
        private String personalWebsite;
        private String currentJobTitle;
        private String currentCompany;
        private String industry;
        private Integer yearsOfExperience;
        private String currentPMORole;
        private String areasOfInterest;
        private String targetCertifications;
        private Boolean profileCompleted;
        private Instant memberSince;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CertificationInfo {
        private String id;
        private String code;
        private String title;
        private String description;
        private CertificationLevel level; // Corrigido para usar o enum
        private Integer validityYears; // Corrigido para validityYears
        private Boolean active;
    }
}