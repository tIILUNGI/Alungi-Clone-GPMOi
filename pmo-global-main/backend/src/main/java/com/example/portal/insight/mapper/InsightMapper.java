package com.example.portal.insight.mapper;

import com.example.portal.insight.Author;
import com.example.portal.insight.Insight;
import com.example.portal.insight.dto.*;

public final class InsightMapper {

    private InsightMapper() {}

    public static AuthorSummary toAuthorSummary(Author author) {
        if (author == null) return null;
        return AuthorSummary.builder()
                .id(author.getId())
                .name(author.getName())
                .role(author.getRole())
                .avatar(author.getAvatar())
                .build();
    }

    public static AuthorResponse toAuthorResponse(Author author) {
        if (author == null) return null;
        return AuthorResponse.builder()
                .id(author.getId())
                .name(author.getName())
                .role(author.getRole())
                .avatar(author.getAvatar())
                .bio(author.getBio())
                .insightCount(author.getInsights() != null ? author.getInsights().size() : 0)
                .build();
    }

    public static InsightSummaryResponse toSummaryResponse(Insight insight) {
        if (insight == null) return null;
        return InsightSummaryResponse.builder()
                .id(insight.getId())
                .slug(insight.getSlug())
                .type(insight.getType().name())
                .category(insight.getCategory().name())
                .title(insight.getTitle())
                .excerpt(insight.getExcerpt())
                .author(toAuthorSummary(insight.getAuthor()))
                .publishedAt(insight.getPublishedAt())
                .readTimeMinutes(insight.getReadTimeMinutes())
                .featuredImage(insight.getFeaturedImage())
                .tags(insight.getTagNames())
                .isFeatured(insight.isFeatured())
                .status(insight.getStatus().name())
                .createdAt(insight.getCreatedAt())
                .updatedAt(insight.getUpdatedAt())
                .build();
    }

    public static InsightDetailResponse toDetailResponse(Insight insight) {
        if (insight == null) return null;
        IntervieweeDto interviewee = null;
        if (insight.getIntervieweeName() != null && !insight.getIntervieweeName().isBlank()) {
            interviewee = IntervieweeDto.builder()
                    .name(insight.getIntervieweeName())
                    .role(insight.getIntervieweeRole())
                    .company(insight.getIntervieweeCompany())
                    .build();
        }
        return InsightDetailResponse.builder()
                .id(insight.getId())
                .slug(insight.getSlug())
                .type(insight.getType().name())
                .category(insight.getCategory().name())
                .title(insight.getTitle())
                .excerpt(insight.getExcerpt())
                .content(insight.getContent())
                .author(toAuthorSummary(insight.getAuthor()))
                .publishedAt(insight.getPublishedAt())
                .readTimeMinutes(insight.getReadTimeMinutes())
                .featuredImage(insight.getFeaturedImage())
                .tags(insight.getTagNames())
                .isFeatured(insight.isFeatured())
                .status(insight.getStatus().name())
                .downloadUrl(insight.getDownloadUrl())
                .metrics(insight.getMetrics())
                .interviewee(interviewee)
                .createdAt(insight.getCreatedAt())
                .updatedAt(insight.getUpdatedAt())
                .build();
    }

    /**
     * Convert ENUM_STYLE to kebab-case (e.g. CASE_STUDY -> case-study)
     */
    public static String toKebabCase(String enumName) {
        if (enumName == null) return null;
        return enumName.toLowerCase().replace('_', '-');
    }

    /**
     * Convert kebab-case to ENUM_STYLE (e.g. case-study -> CASE_STUDY)
     */
    public static String toEnumCase(String kebab) {
        if (kebab == null) return null;
        return kebab.toUpperCase().replace('-', '_');
    }
}
