package com.example.portal.elearning;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Lição pertencente a um módulo de e-learning.
 */
@Entity
@Table(name = "elearning_lessons", indexes = {
        @Index(name = "idx_el_lesson_module", columnList = "module_id"),
        @Index(name = "idx_el_lesson_type", columnList = "lesson_type")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningLesson {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "module_id", nullable = false)
    private ElearningModule module;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "lesson_type", nullable = false, length = 30)
    private ElearningLessonType lessonType;

    @Column(name = "content_url", length = 2000)
    private String contentUrl;

    @Column(name = "thumbnail_url", length = 2000)
    private String thumbnailUrl;

    @Column(name = "duration_seconds")
    private Integer durationSeconds;

    @Column(name = "display_order", nullable = false)
    private Integer displayOrder;

    @Column(name = "is_required", nullable = false)
    @Builder.Default
    private boolean required = true;

    @Column(name = "estimated_minutes")
    private Integer estimatedMinutes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ElearningLessonProgress> progresses = new ArrayList<>();

    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ElearningLessonNote> notes = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    public void addProgress(ElearningLessonProgress progress) {
        progress.setLesson(this);
        this.progresses.add(progress);
    }

    public void removeProgress(ElearningLessonProgress progress) {
        progress.setLesson(null);
        this.progresses.remove(progress);
    }

    public void addNote(ElearningLessonNote note) {
        note.setLesson(this);
        this.notes.add(note);
    }

    public void removeNote(ElearningLessonNote note) {
        note.setLesson(null);
        this.notes.remove(note);
    }
}
