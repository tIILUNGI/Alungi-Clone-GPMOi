package com.example.portal.insight;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "insights", indexes = {
        @Index(name = "idx_insight_slug", columnList = "slug", unique = true),
        @Index(name = "idx_insight_type", columnList = "type"),
        @Index(name = "idx_insight_category", columnList = "category"),
        @Index(name = "idx_insight_status", columnList = "status"),
        @Index(name = "idx_insight_published_at", columnList = "published_at"),
        @Index(name = "idx_insight_is_featured", columnList = "is_featured"),
        @Index(name = "idx_insight_author", columnList = "author_id")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Insight {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, unique = true, length = 300)
    private String slug;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private InsightType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private InsightCategory category;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 500)
    private String excerpt;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    @Column(name = "published_at")
    private Instant publishedAt;

    @Column(name = "read_time_minutes", nullable = false)
    private Integer readTimeMinutes;

    @Column(name = "featured_image", length = 500)
    private String featuredImage;

    @OneToMany(mappedBy = "insight", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<InsightTag> insightTags = new ArrayList<>();

    @Column(name = "is_featured", nullable = false)
    @Builder.Default
    private boolean featured = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private InsightStatus status = InsightStatus.DRAFT;

    @Column(name = "download_url", length = 500)
    private String downloadUrl;

    @Column(columnDefinition = "JSON")
    @Convert(converter = JsonMapConverter.class)
    private Map<String, String> metrics;

    @Column(name = "interviewee_name", length = 200)
    private String intervieweeName;

    @Column(name = "interviewee_role", length = 200)
    private String intervieweeRole;

    @Column(name = "interviewee_company", length = 200)
    private String intervieweeCompany;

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

    public void addTag(String tagName) {
        InsightTag tag = new InsightTag();
        tag.setInsight(this);
        tag.setTag(tagName);
        this.insightTags.add(tag);
    }

    public void clearTags() {
        this.insightTags.clear();
    }

    public List<String> getTagNames() {
        return insightTags.stream().map(InsightTag::getTag).toList();
    }

    public boolean isPublished() {
        return status == InsightStatus.PUBLISHED && publishedAt != null && !publishedAt.isAfter(Instant.now());
    }
}
