package com.example.portal.user;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "refresh_tokens", indexes = {
    @Index(name = "idx_refresh_token_user", columnList = "user_id"),
    @Index(name = "idx_refresh_token_expires", columnList = "expiresAt"),
    @Index(name = "idx_refresh_token_revoked", columnList = "revoked"),
    @Index(name = "idx_refresh_token_cleanup", columnList = "expiresAt,revoked")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RefreshToken {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private Instant expiresAt;
    
    @Builder.Default
    @Column(nullable = false)
    private boolean revoked = false;
    
    /**
     * Helper method to check if token is expired
     */
    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }
    
    /**
     * Helper method to check if token is valid (not expired and not revoked)
     */
    public boolean isValid() {
        return !isExpired() && !revoked;
    }
    
    /**
     * Helper method to revoke the token
     */
    public void revoke() {
        this.revoked = true;
    }
}
