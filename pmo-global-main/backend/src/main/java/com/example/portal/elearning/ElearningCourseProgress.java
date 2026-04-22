package com.example.portal.elearning;

import com.example.portal.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Agregado de progresso de um utilizador num curso de e-learning.
 */
@Entity
@Table(name = "elearning_course_progress", indexes = {
        @Index(name = "idx_el_course_progress_user", columnList = "user_id"),
        @Index(name = "idx_el_course_progress_course", columnList = "course_id"),
        @Index(name = "idx_el_course_progress_unique", columnList = "user_id, course_id", unique = true)
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningCourseProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private ElearningCourse course;

    @Column(name = "progress_percent", nullable = false)
    @Builder.Default
    private Integer progressPercent = 0;

    @Column(name = "completed_lessons", nullable = false)
    @Builder.Default
    private Integer completedLessons = 0;

    @Column(name = "total_lessons", nullable = false)
    @Builder.Default
    private Integer totalLessons = 0;

    @Column(name = "is_completed", nullable = false)
    @Builder.Default
    private boolean completed = false;

    @Column(name = "last_accessed_at")
    private Instant lastAccessedAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name = "total_time_spent_seconds")
    @Builder.Default
    private Long totalTimeSpentSeconds = 0L;

    @OneToMany(mappedBy = "courseProgress", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ElearningLessonProgress> lessonProgresses = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
        lastAccessedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    public void registerProgress(int completedLessons, int totalLessons, long timeSpentSeconds) {
        this.completedLessons = completedLessons;
        this.totalLessons = totalLessons;
        this.totalTimeSpentSeconds = (this.totalTimeSpentSeconds == null ? 0 : this.totalTimeSpentSeconds) + timeSpentSeconds;
        if (totalLessons > 0) {
            this.progressPercent = Math.min(100, Math.round((completedLessons * 100f) / totalLessons));
        }
        this.lastAccessedAt = Instant.now();
        if (this.progressPercent >= 100 && !this.completed) {
            this.completed = true;
            this.completedAt = Instant.now();
        }
    }

    public void addLessonProgress(ElearningLessonProgress progress) {
        progress.setCourseProgress(this);
        this.lessonProgresses.add(progress);
    }

    public void removeLessonProgress(ElearningLessonProgress progress) {
        progress.setCourseProgress(null);
        this.lessonProgresses.remove(progress);
    }
}
