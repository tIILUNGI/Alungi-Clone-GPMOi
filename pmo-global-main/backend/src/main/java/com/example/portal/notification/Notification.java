package com.example.portal.notification;

import com.example.portal.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

/**
 * Representa uma notificação enviada para um usuário dentro da plataforma
 */
@Entity
@Table(name = "notifications", indexes = {
    @Index(name = "idx_notification_user", columnList = "user_id"),
    @Index(name = "idx_notification_type", columnList = "notification_type"),
    @Index(name = "idx_notification_read", columnList = "is_read"),
    @Index(name = "idx_notification_created_at", columnList = "created_at")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    // Informações da notificação
    @Column(nullable = false, length = 200)
    private String title;
    
    @Column(nullable = false, length = 2000)
    private String content;
    
    // Tipo de notificação
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "notification_type")
    private NotificationType notificationType;
    
    // Status de leitura
    @Column(name = "is_read", nullable = false)
    @Builder.Default
    private Boolean read = false;
    
    // Link associado à notificação (opcional)
    @Column(length = 500)
    private String actionUrl;
    
    @Column(length = 100)
    private String actionText;
    
    // Referências a entidades relacionadas
    @Column(name = "reference_type", length = 50)
    private String referenceType; // Ex: "EXAM", "CERTIFICATE", etc.
    
    @Column(name = "reference_id", length = 50)
    private String referenceId; // ID da entidade relacionada
    
    // Dados extras como JSON (opcional)
    @Column(length = 2000)
    private String metadata;
    
    // Informações de criação/atualização
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    
    @Column(name = "read_at")
    private Instant readAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
    }
    
    public void markAsRead() {
        if (!this.read) {
            this.read = true;
            this.readAt = Instant.now();
        }
    }
}