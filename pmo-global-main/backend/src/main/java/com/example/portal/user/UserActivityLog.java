package com.example.portal.user;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

/**
 * Registro de atividades do usuário para auditoria
 */
@Entity
@Table(name = "user_activity_logs", indexes = {
    @Index(name = "idx_activity_user", columnList = "user_id"),
    @Index(name = "idx_activity_type", columnList = "activity_type"),
    @Index(name = "idx_activity_timestamp", columnList = "timestamp")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserActivityLog {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "activity_type")
    private ActivityType activityType;
    
    @Column(nullable = false)
    private String description;
    
    @Column(nullable = false)
    private String ipAddress;
    
    @Column(length = 500)
    private String details;
    
    @Column(nullable = false)
    private Instant timestamp;
    
    @PrePersist
    protected void onCreate() {
        timestamp = Instant.now();
    }
    
    /**
     * Tipos de atividade
     */
    public enum ActivityType {
        LOGIN,
        LOGOUT,
        PASSWORD_CHANGE,
        PASSWORD_RESET_REQUEST,
        PASSWORD_RESET_COMPLETE,
        EMAIL_VERIFICATION,
        PROFILE_UPDATE,
        ACCOUNT_LOCKED,
        ACCOUNT_UNLOCKED,
        EXAM_START,
        EXAM_SUBMIT,
        PAYMENT,
        CERTIFICATE_VIEW,
        ADMIN_ACTION
    }
}