package com.example.portal.user;

import com.example.portal.membership.MembershipType;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.Collections;
import java.util.Set;

@Entity
@Table(name = "users", indexes = {
    @Index(name = "idx_user_email", columnList = "email", unique = true),
    @Index(name = "idx_user_role", columnList = "role"),
    @Index(name = "idx_user_email_verified", columnList = "emailVerified"),
    @Index(name = "idx_user_locked", columnList = "locked"),
    @Index(name = "idx_user_created_at", columnList = "created_at")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(unique = true, nullable = false, length = 255)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;
    
    @Column(length = 10)
    private String locale;
    
    @Column(length = 50)
    private String timezone;
    
    private String avatarUrl;
    
    @Builder.Default
    @Column(nullable = false)
    private boolean emailVerified = false;
    
    @Builder.Default
    @Column(nullable = false)
    private boolean locked = false;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    
    @Column(name = "updated_at")
    private Instant updatedAt;
    
    @Version
    private Long version;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
    
    @Builder.Default
    @Column(nullable = false)
    private boolean deleted = false;
    
    @Column(name = "deleted_at")
    private Instant deletedAt;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "membership_type", nullable = false)
    @Builder.Default
    private MembershipType membershipType = MembershipType.NONE;
    
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private UserProfile profile;
    
    /**
     * Obtém os papéis (roles) do usuário para uso no sistema de segurança
     */
    public Set<UserRole> getRoles() {
        return Collections.singleton(role);
    }
    
    /**
     * Verifica se o usuário está habilitado
     */
    public boolean isEnabled() {
        return emailVerified && !locked && !deleted;
    }
    
    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
