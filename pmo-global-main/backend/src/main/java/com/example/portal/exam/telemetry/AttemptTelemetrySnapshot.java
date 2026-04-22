package com.example.portal.exam.telemetry;

import com.example.portal.exam.AttemptStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;

/**
 * Maintains a denormalised, fast-to-query view for live monitoring of an attempt.
 */
@Entity
@Table(name = "attempt_telemetry_snapshots")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptTelemetrySnapshot {

    @Id
    @Column(name = "attempt_id", nullable = false, length = 36)
    private String attemptId;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    @Column(name = "user_email", length = 180)
    private String userEmail;

    @Column(name = "user_name", length = 180)
    private String userName;

    @Column(name = "certification_id", length = 36)
    private String certificationId;

    @Column(name = "certification_code", length = 50)
    private String certificationCode;

    @Column(name = "certification_title", length = 180)
    private String certificationTitle;

    @Column(name = "status", length = 32, nullable = false)
    private String status;

    @Column(name = "question_count")
    private Integer questionCount;

    @Column(name = "answered_count")
    private Integer answeredCount;

    @Column(name = "flagged_count")
    private Integer flaggedCount;

    @Column(name = "progress_percent")
    private Double progressPercent;

    @Column(name = "remaining_seconds")
    private Integer remainingSeconds;

    @Column(name = "active_question_ref", length = 64)
    private String activeQuestionRef;

    @Column(name = "network_quality", length = 40)
    private String networkQuality;

    @Column(name = "client_fingerprint", length = 500)
    private String clientFingerprint;

    @Column(name = "last_ip", length = 100)
    private String lastIp;

    @Column(name = "score")
    private Double score;

    @Column(name = "passing_score")
    private Double passingScore;

    @Column(name = "passed")
    private Boolean passed;

    @Column(name = "attempt_type", length = 32)
    private String attemptType;

    @Column(name = "submitted_at")
    private Instant submittedAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name = "duration_seconds")
    private Integer durationSeconds;

    @Column(name = "focus_lost_count")
    private Integer focusLostCount;

    @Column(name = "multiple_tab_count")
    private Integer multipleTabCount;

    @Column(name = "suspicious_count")
    private Integer suspiciousCount;

    @Column(name = "suspicious_notes", length = 1000)
    private String suspiciousNotes;

    @Column(name = "last_event_type", length = 100)
    private String lastEventType;

    @Column(name = "last_event_severity", length = 32)
    private String lastEventSeverity;

    @Column(name = "last_event_message", length = 500)
    private String lastEventMessage;

    @Column(name = "last_event_at")
    private Instant lastEventAt;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public AttemptStatus getStatusEnum() {
        return status != null ? AttemptStatus.valueOf(status) : AttemptStatus.IN_PROGRESS;
    }

    public void setStatusEnum(AttemptStatus status) {
        this.status = status.name();
    }

    public void incrementFocusLost() {
        this.focusLostCount = (this.focusLostCount == null ? 0 : this.focusLostCount) + 1;
    }

    public void incrementMultipleTab() {
        this.multipleTabCount = (this.multipleTabCount == null ? 0 : this.multipleTabCount) + 1;
    }

    public void incrementSuspicious(String note) {
        this.suspiciousCount = (this.suspiciousCount == null ? 0 : this.suspiciousCount) + 1;
        if (note != null) {
            this.suspiciousNotes = (this.suspiciousNotes == null || this.suspiciousNotes.isBlank())
                    ? note
                    : this.suspiciousNotes + " | " + note;
        }
    }

    public void touch(Instant at) {
        this.updatedAt = at;
        if (this.createdAt == null) {
            this.createdAt = at;
        }
    }
}
