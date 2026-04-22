package com.example.portal.insight.dto;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import com.example.portal.insight.InsightCategory;
import com.example.portal.insight.InsightType;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InsightRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 200, message = "Title must be between 5 and 200 characters")
    private String title;

    @Size(max = 300)
    @Pattern(regexp = "^[a-z0-9]+(-[a-z0-9]+)*$", message = "Slug must be lowercase alphanumeric with hyphens")
    private String slug;

    @NotNull(message = "Type is required")
    private InsightType type;

    @NotNull(message = "Category is required")
    private InsightCategory category;

    @NotBlank(message = "Excerpt is required")
    @Size(min = 20, max = 500, message = "Excerpt must be between 20 and 500 characters")
    private String excerpt;

    @NotBlank(message = "Content is required")
    private String content;

    @NotBlank(message = "Author ID is required")
    private String authorId;

    private Instant publishedAt;

    @Min(value = 1, message = "Read time must be at least 1 minute")
    @Max(value = 120, message = "Read time cannot exceed 120 minutes")
    private Integer readTimeMinutes;

    @Size(max = 500)
    private String featuredImage;

    @NotNull(message = "Tags are required")
    @Size(min = 1, max = 10, message = "Must have between 1 and 10 tags")
    private List<String> tags;

    private Boolean isFeatured;

    private String status;

    @Size(max = 500)
    private String downloadUrl;

    private Map<String, String> metrics;

    private IntervieweeDto interviewee;
}
