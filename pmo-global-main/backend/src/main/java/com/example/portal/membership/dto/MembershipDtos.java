package com.example.portal.membership.dto;

import com.example.portal.membership.MembershipStatus;
import com.example.portal.membership.MembershipType;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTOs para o módulo de Membership
 */
public class MembershipDtos {

    // ===== Requests =====

    /**
     * Request para o usuário solicitar um plano de membership
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MembershipRequest {
        @NotNull(message = "Membership type is required")
        private MembershipType type;
        
        // Apenas para CORPORATE
        @Size(max = 200, message = "Company name must be at most 200 characters")
        private String companyName;
    }

    /**
     * Request do admin para aprovar/rejeitar membership
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MembershipAdminAction {
        @NotNull(message = "Action is required")
        private AdminAction action;
        
        // Motivo da rejeição (obrigatório quando action = REJECT)
        @Size(max = 2000, message = "Rejection reason must be at most 2000 characters")
        private String rejectionReason;
    }

    public enum AdminAction {
        APPROVE,
        REJECT
    }

    // ===== Responses =====

    /**
     * Resposta com dados completos de um membership
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MembershipResponse {
        private String id;
        private String userId;
        private String userName;
        private String userEmail;
        private MembershipType type;
        private MembershipStatus status;
        private BigDecimal price;
        private String currency;
        private Instant startDate;
        private Instant endDate;
        private String companyName;
        private String companyLogoUrl;
        private String rejectionReason;
        private String approvedBy;
        private Instant approvedAt;
        private Instant createdAt;
        private Instant updatedAt;
        // Dados calculados
        private Long daysRemaining;
        private boolean expired;
    }

    /**
     * Resposta com dados resumidos para listagens
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MembershipSummaryResponse {
        private String id;
        private String userId;
        private String userName;
        private String userEmail;
        private MembershipType type;
        private MembershipStatus status;
        private BigDecimal price;
        private String currency;
        private Instant startDate;
        private Instant endDate;
        private String companyName;
        private Instant createdAt;
        private Long daysRemaining;
    }

    /**
     * Resposta com estatísticas de memberships para o admin
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MembershipStatsResponse {
        private long totalMembers;
        private long activeMembers;
        private long pendingMembers;
        private long individualMembers;
        private long corporateMembers;
        private long expiredMembers;
    }

    /**
     * Resposta com os planos disponíveis para o usuário
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MembershipPlanResponse {
        private MembershipType type;
        private String name;
        private String description;
        private BigDecimal price;
        private String currency;
        private String period;
        private java.util.List<String> benefits;
    }

    /**
     * Resposta do status de membership do usuário atual
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MyMembershipResponse {
        private boolean isMember;
        private MembershipType membershipType;
        private MembershipStatus membershipStatus;
        private MembershipResponse currentMembership;
        private boolean hasPendingRequest;
    }
}
