package com.example.portal.exam.dto;

import com.example.portal.exam.ExamAssignmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

/**
 * DTO para resposta de progresso de certificação do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCertificationProgressResponse {
    private String assignmentId;
    private String applicationCode;
    
    // Informações da certificação
    private String certificationId;
    private String certificationCode;
    private String certificationTitle;
    private String certificationLevel;
    
    // Status da candidatura
    private ExamAssignmentStatus status;
    private String statusDisplay;
    
    // Informações de pagamento
    private BigDecimal price;
    private Boolean memberPricingApplied;
    private String paymentStatus;
    
    // Informações de agendamento
    private String sessionId;
    private OffsetDateTime scheduledDateTime;
    
    // Datas importantes
    private Instant appliedAt;
    private Instant approvedAt;
    private LocalDateTime expireDate;
    
    // Próxima ação
    private String nextAction;
    private String nextActionDescription;
}
