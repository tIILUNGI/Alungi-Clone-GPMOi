package com.example.portal.elearning;

import com.example.portal.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

/**
 * Progresso individual de uma lição.
 */
@Entity
@Table(name = "elearning_lesson_progress", indexes = {
        @Index(name = "idx_el_lesson_progress_user", columnList = "user_id"),
        @Index(name = "idx_el_lesson_progress_lesson", columnList = "lesson_id"),
        @Index(name = "idx_el_lesson_progress_unique", columnList = "user_id, lesson_id", unique = true)
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLessonProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lesson_id", nullable = false)
    private ElearningLesson lesson;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_progress_id")
    private ElearningCourseProgress courseProgress;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ElearningLessonProgressStatus status = ElearningLessonProgressStatus.NOT_STARTED;

    // Para VIDEO: progresso percentual (0-100)
    // Para DOCUMENT/IMAGE: apenas viewed (null = not viewed, timestamp = viewed)
    @Column(name = "progress_percent", nullable = true)
    private Integer progressPercent;

    // Tempo gasto apenas para VIDEO (em segundos)
    @Column(name = "time_spent_seconds")
    private Long timeSpentSeconds;

    // Para VIDEO: primeira vez que viu
    @Column(name = "first_viewed_at")
    private Instant firstViewedAt;

    // Para VIDEO: última vez que viu
    @Column(name = "last_viewed_at")
    private Instant lastViewedAt;

    // Para DOCUMENT/IMAGE: marca quando foi visualizado
    // Para VIDEO: marca quando foi completado
    @Column(name = "viewed_or_completed_at")
    private Instant viewedOrCompletedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    /**
     * Registra progresso de uma lição.
     * Para VIDEO: rastreia progresso percentual e tempo gasto
     * Para DOCUMENT/IMAGE: apenas marca como visualizado
     */
    public void registerProgress(int newProgressPercent, long timeDeltaSeconds, boolean markCompleted) {
        ElearningLessonType lessonType = this.lesson.getLessonType();
        
        // Tratamento para DOCUMENT e IMAGE: apenas "viewed" ou "not viewed"
        if (lessonType == ElearningLessonType.DOCUMENT || lessonType == ElearningLessonType.IMAGE) {
            if (this.viewedOrCompletedAt == null) {
                this.viewedOrCompletedAt = Instant.now();
                this.status = ElearningLessonProgressStatus.COMPLETED; // Marcar como completo na primeira visualização
            }
            this.progressPercent = 100;
            return;
        }
        
        // Tratamento para VIDEO: rastreia progresso, tempo e status
        if (this.firstViewedAt == null) {
            this.firstViewedAt = Instant.now();
        }
        this.lastViewedAt = Instant.now();
        this.timeSpentSeconds = (this.timeSpentSeconds == null ? 0 : this.timeSpentSeconds) + timeDeltaSeconds;
        int normalized = Math.min(100, Math.max(0, newProgressPercent));
        this.progressPercent = Math.max(this.progressPercent == null ? 0 : this.progressPercent, normalized);
        
        if (markCompleted && this.status != ElearningLessonProgressStatus.COMPLETED) {
            this.status = ElearningLessonProgressStatus.COMPLETED;
            this.progressPercent = 100;
            this.viewedOrCompletedAt = Instant.now();
        } else if (this.progressPercent > 0 && this.status == ElearningLessonProgressStatus.NOT_STARTED) {
            this.status = ElearningLessonProgressStatus.IN_PROGRESS;
        }
    }
}
