package com.example.portal.elearning;

import com.example.portal.certification.Certification;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um curso de e-learning associado a uma certificação.
 */
@Entity
@Table(name = "elearning_courses", indexes = {
        @Index(name = "idx_el_course_certification", columnList = "certification_id"),
        @Index(name = "idx_el_course_status", columnList = "status")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ElearningCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "certification_id", nullable = false)
    private Certification certification;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    @Builder.Default
    private ElearningCourseStatus status = ElearningCourseStatus.DRAFT;

    @Column(name = "is_sequential", nullable = false)
    @Builder.Default
    private boolean sequential = true;

    @Column(name = "estimated_minutes")
    private Integer estimatedMinutes;

    @Column(name = "total_lessons")
    private Integer totalLessons;

    @Column(name = "published_at")
    private Instant publishedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @Version
    private Long version;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("displayOrder ASC")
    @Builder.Default
    private List<ElearningModule> modules = new ArrayList<>();

    public void addModule(ElearningModule module) {
        module.setCourse(this);
        this.modules.add(module);
    }

    public void removeModule(ElearningModule module) {
        module.setCourse(null);
        this.modules.remove(module);
    }

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    public boolean isPublished() {
        return status == ElearningCourseStatus.PUBLISHED;
    }

    public void publish() {
        this.status = ElearningCourseStatus.PUBLISHED;
        this.publishedAt = Instant.now();
    }

    public void unpublish() {
        this.status = ElearningCourseStatus.DRAFT;
        this.publishedAt = null;
    }

    public void archive() {
        this.status = ElearningCourseStatus.ARCHIVED;
    }
}
