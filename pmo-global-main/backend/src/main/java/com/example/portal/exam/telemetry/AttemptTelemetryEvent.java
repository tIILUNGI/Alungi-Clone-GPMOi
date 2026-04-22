package com.example.portal.exam.telemetry;

import com.example.portal.exam.Attempt;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

/**
 * Persists granular telemetry events generated while a candidate interacts with an exam attempt.
 */
@Entity
@Table(name = "attempt_telemetry_events", indexes = {
        @Index(name = "idx_attempt_telemetry_attempt", columnList = "attempt_id"),
        @Index(name = "idx_attempt_telemetry_type", columnList = "event_type"),
        @Index(name = "idx_attempt_telemetry_created", columnList = "created_at")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptTelemetryEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attempt_id", nullable = false)
    private Attempt attempt;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false, length = 16)
    private AttemptTelemetrySeverity severity;

    @Column(name = "event_type", nullable = false, length = 100)
    private String eventType;

    @Column(name = "event_stage", length = 100)
    private String stage;

    @Column(name = "message", length = 500)
    private String message;

    @Lob
    @Column(name = "payload", columnDefinition = "TEXT")
    private String payload;

    @Column(name = "suspicious", nullable = false)
    private boolean suspicious;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "created_by", length = 100)
    private String createdBy;

    @PrePersist
    void onPersist() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
