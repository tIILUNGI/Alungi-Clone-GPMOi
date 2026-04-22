package com.example.portal.insight;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "insight_tags", indexes = {
        @Index(name = "idx_insight_tag_tag", columnList = "tag"),
        @Index(name = "idx_insight_tag_insight", columnList = "insight_id")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsightTag {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "insight_id", nullable = false)
    private Insight insight;

    @Column(nullable = false, length = 100)
    private String tag;
}
