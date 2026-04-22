package com.example.portal.user;

import com.example.portal.common.entity.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "email_verification_tokens", indexes = {
    @Index(name = "idx_email_verification_token", columnList = "token", unique = true),
    @Index(name = "idx_email_verification_user", columnList = "user_id"),
    @Index(name = "idx_email_verification_expires", columnList = "expiresAt"),
    @Index(name = "idx_email_verification_used", columnList = "used"),
    @Index(name = "idx_email_verification_cleanup", columnList = "expiresAt,used")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmailVerificationToken extends AuditableEntity {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false, unique = true, length = 255)
    private String token;
    
    @Column(nullable = false)
    private Instant expiresAt;
    
    @Builder.Default
    @Column(nullable = false)
    private boolean used = false;
    
    /**
     * Helper method to check if token is expired
     */
    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }
    
    /**
     * Helper method to check if token is valid (not expired and not used)
     */
    public boolean isValid() {
        return !isExpired() && !used;
    }
    
    /**
     * Helper method to mark token as used
     */
    public void markAsUsed() {
        this.used = true;
    }
}
