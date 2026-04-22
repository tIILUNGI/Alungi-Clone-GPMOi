package com.example.portal.insight.service;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.insight.*;
import com.example.portal.insight.dto.*;
import com.example.portal.insight.mapper.InsightMapper;
import com.example.portal.insight.repository.AuthorRepository;
import com.example.portal.insight.repository.InsightRepository;
import com.example.portal.insight.repository.InsightTagRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class InsightService {

    private final InsightRepository insightRepository;
    private final InsightTagRepository insightTagRepository;
    private final AuthorRepository authorRepository;

    // ======================== Public endpoints ========================

    @Transactional(readOnly = true)
    public InsightPublicListResponse getPublishedInsights(int page, int limit, String type, String category,
                                                          String tag, String search, Boolean featured, String sort) {
        limit = Math.min(Math.max(limit, 1), 50);
        page = Math.max(page, 1);

        Sort springSort = resolveSort(sort);
        Pageable pageable = PageRequest.of(page - 1, limit, springSort);
        Instant now = Instant.now();

        Specification<Insight> spec = buildPublicSpecification(type, category, tag, search, featured, now);
        Page<Insight> resultPage = insightRepository.findAll(spec, pageable);

        List<InsightSummaryResponse> data = resultPage.getContent().stream()
                .map(InsightMapper::toSummaryResponse)
                .toList();

        // Build faceted filter counts considering active filters
        List<InsightPublicListResponse.FilterOption> typeCounts = buildTypeCounts(category, tag, search, featured, now);
        List<InsightPublicListResponse.FilterOption> categoryCounts = buildCategoryCounts(type, tag, search, featured, now);

        return InsightPublicListResponse.builder()
                .data(data)
                .meta(InsightPublicListResponse.PaginationMeta.builder()
                        .currentPage(page)
                        .totalPages(resultPage.getTotalPages())
                        .totalItems(resultPage.getTotalElements())
                        .itemsPerPage(limit)
                        .build())
                .filters(InsightPublicListResponse.FilterCounts.builder()
                        .types(typeCounts)
                        .categories(categoryCounts)
                        .build())
                .build();
    }

    @Transactional(readOnly = true)
    public InsightPublicDetailResponse getPublishedInsightBySlug(String slug) {
        Insight insight = insightRepository.findBySlugWithDetails(slug)
                .orElseThrow(() -> new NotFoundException("Insight not found"));

        if (insight.getStatus() != InsightStatus.PUBLISHED || insight.getPublishedAt() == null
                || insight.getPublishedAt().isAfter(Instant.now())) {
            throw new NotFoundException("Insight not found");
        }

        InsightDetailResponse detail = InsightMapper.toDetailResponse(insight);
        List<InsightSummaryResponse> related = findRelatedInsights(insight, 3);

        return InsightPublicDetailResponse.builder()
                .data(detail)
                .related(related)
                .build();
    }

    @Transactional(readOnly = true)
    public List<String> getAllPublishedTags() {
        return insightRepository.findAllPublishedTags(Instant.now());
    }

    // ======================== Admin endpoints ========================

    @Transactional(readOnly = true)
    public PageResponse<InsightSummaryResponse> listAllInsights(String search, String type, String category,
                                                                 String status, Pageable pageable) {
        Specification<Insight> spec = buildAdminSpecification(search, type, category, status);
        Page<Insight> page = insightRepository.findAll(spec, pageable);
        Page<InsightSummaryResponse> mapped = page.map(InsightMapper::toSummaryResponse);
        return new PageResponse<>(mapped);
    }

    @Transactional(readOnly = true)
    public InsightDetailResponse getInsightById(String id) {
        Insight insight = insightRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new NotFoundException("Insight não encontrado"));
        return InsightMapper.toDetailResponse(insight);
    }

    public InsightDetailResponse createInsight(InsightRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new NotFoundException("Autor não encontrado"));

        String slug = resolveSlug(request.getSlug(), request.getTitle(), null);

        InsightType insightType = request.getType();
        InsightCategory insightCategory = request.getCategory();
        InsightStatus insightStatus = resolveStatus(request.getStatus());

        Integer readTime = request.getReadTimeMinutes();
        if (readTime == null || readTime <= 0) {
            readTime = calculateReadTime(request.getContent());
        }

        Insight insight = Insight.builder()
                .slug(slug)
                .type(insightType)
                .category(insightCategory)
                .title(request.getTitle())
                .excerpt(request.getExcerpt())
                .content(sanitizeHtml(request.getContent()))
                .author(author)
                .publishedAt(request.getPublishedAt())
                .readTimeMinutes(readTime)
                .featuredImage(request.getFeaturedImage())
                .featured(request.getIsFeatured() != null && request.getIsFeatured())
                .status(insightStatus)
                .downloadUrl(request.getDownloadUrl())
                .metrics(request.getMetrics())
                .build();

        if (request.getInterviewee() != null) {
            insight.setIntervieweeName(request.getInterviewee().getName());
            insight.setIntervieweeRole(request.getInterviewee().getRole());
            insight.setIntervieweeCompany(request.getInterviewee().getCompany());
        }

        Insight saved = insightRepository.save(insight);

        if (request.getTags() != null) {
            for (String tagName : request.getTags()) {
                saved.addTag(tagName.toLowerCase().trim());
            }
            saved = insightRepository.save(saved);
        }

        log.info("Insight criado: {} (ID: {})", saved.getTitle(), saved.getId());
        return InsightMapper.toDetailResponse(
                insightRepository.findByIdWithDetails(saved.getId()).orElse(saved));
    }

    public InsightDetailResponse updateInsight(String id, InsightRequest request) {
        Insight insight = insightRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new NotFoundException("Insight não encontrado"));

        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new NotFoundException("Autor não encontrado"));

        String slug = resolveSlug(request.getSlug(), request.getTitle(), insight.getId());

        insight.setSlug(slug);
        insight.setType(request.getType());
        insight.setCategory(request.getCategory());
        insight.setTitle(request.getTitle());
        insight.setExcerpt(request.getExcerpt());
        insight.setContent(sanitizeHtml(request.getContent()));
        insight.setAuthor(author);
        insight.setPublishedAt(request.getPublishedAt());
        insight.setFeaturedImage(request.getFeaturedImage());
        insight.setFeatured(request.getIsFeatured() != null && request.getIsFeatured());
        insight.setDownloadUrl(request.getDownloadUrl());
        insight.setMetrics(request.getMetrics());

        if (request.getStatus() != null) {
            insight.setStatus(resolveStatus(request.getStatus()));
        }

        Integer readTime = request.getReadTimeMinutes();
        if (readTime != null && readTime > 0) {
            insight.setReadTimeMinutes(readTime);
        } else {
            insight.setReadTimeMinutes(calculateReadTime(request.getContent()));
        }

        if (request.getInterviewee() != null) {
            insight.setIntervieweeName(request.getInterviewee().getName());
            insight.setIntervieweeRole(request.getInterviewee().getRole());
            insight.setIntervieweeCompany(request.getInterviewee().getCompany());
        } else {
            insight.setIntervieweeName(null);
            insight.setIntervieweeRole(null);
            insight.setIntervieweeCompany(null);
        }

        // Update tags
        insight.clearTags();
        insightRepository.save(insight);
        if (request.getTags() != null) {
            for (String tagName : request.getTags()) {
                insight.addTag(tagName.toLowerCase().trim());
            }
        }

        Insight saved = insightRepository.save(insight);
        log.info("Insight atualizado: {} (ID: {})", saved.getTitle(), saved.getId());
        return InsightMapper.toDetailResponse(
                insightRepository.findByIdWithDetails(saved.getId()).orElse(saved));
    }

    public InsightDetailResponse updateStatus(String id, String statusStr) {
        Insight insight = insightRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new NotFoundException("Insight não encontrado"));
        InsightStatus newStatus = resolveStatus(statusStr);
        insight.setStatus(newStatus);

        if (newStatus == InsightStatus.PUBLISHED && insight.getPublishedAt() == null) {
            insight.setPublishedAt(Instant.now());
        }

        Insight saved = insightRepository.save(insight);
        log.info("Insight status atualizado: {} -> {} (ID: {})", insight.getTitle(), newStatus, id);
        return InsightMapper.toDetailResponse(
                insightRepository.findByIdWithDetails(saved.getId()).orElse(saved));
    }

    public InsightDetailResponse updateFeatured(String id, boolean isFeatured) {
        Insight insight = insightRepository.findByIdWithDetails(id)
                .orElseThrow(() -> new NotFoundException("Insight não encontrado"));
        insight.setFeatured(isFeatured);
        Insight saved = insightRepository.save(insight);
        log.info("Insight featured atualizado: {} -> {} (ID: {})", insight.getTitle(), isFeatured, id);
        return InsightMapper.toDetailResponse(
                insightRepository.findByIdWithDetails(saved.getId()).orElse(saved));
    }

    public void deleteInsight(String id) {
        Insight insight = insightRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Insight não encontrado"));
        log.info("Eliminando insight: {} (ID: {})", insight.getTitle(), id);
        insightRepository.delete(insight);
    }

    @Transactional(readOnly = true)
    public InsightStatsResponse getStats() {
        long total = insightRepository.count();
        long published = insightRepository.countByStatus(InsightStatus.PUBLISHED);
        long draft = insightRepository.countByStatus(InsightStatus.DRAFT);
        long archived = insightRepository.countByStatus(InsightStatus.ARCHIVED);
        long authors = authorRepository.count();
        long subscribers = 0;
        long featured = insightRepository.count(); // Will be refined

        // Count featured published insights
        Specification<Insight> featuredSpec = (root, query, cb) ->
                cb.and(cb.isTrue(root.get("featured")), cb.equal(root.get("status"), InsightStatus.PUBLISHED));
        featured = insightRepository.count(featuredSpec);

        return InsightStatsResponse.builder()
                .totalInsights(total)
                .publishedInsights(published)
                .draftInsights(draft)
                .archivedInsights(archived)
                .totalAuthors(authors)
                .totalSubscribers(subscribers)
                .featuredInsights(featured)
                .build();
    }

    // ======================== Helper methods ========================

    private Sort resolveSort(String sortParam) {
        if (sortParam == null || sortParam.isBlank()) {
            return Sort.by(Sort.Direction.DESC, "publishedAt");
        }
        String[] parts = sortParam.split(":");
        String field = parts[0].trim();
        Sort.Direction direction = parts.length > 1 && "asc".equalsIgnoreCase(parts[1].trim())
                ? Sort.Direction.ASC : Sort.Direction.DESC;

        return switch (field) {
            case "publishedAt" -> Sort.by(direction, "publishedAt");
            case "readTimeMinutes" -> Sort.by(direction, "readTimeMinutes");
            case "title" -> Sort.by(direction, "title");
            case "createdAt" -> Sort.by(direction, "createdAt");
            default -> Sort.by(Sort.Direction.DESC, "publishedAt");
        };
    }

    private Specification<Insight> buildPublicSpecification(String type, String category, String tag,
                                                             String search, Boolean featured, Instant now) {
        return (root, query, cb) -> {
            if (query != null) query.distinct(true);
            List<Predicate> predicates = new ArrayList<>();

            // Must be published and publishedAt <= now
            predicates.add(cb.equal(root.get("status"), InsightStatus.PUBLISHED));
            predicates.add(cb.lessThanOrEqualTo(root.get("publishedAt"), now));

            if (StringUtils.hasText(type)) {
                try {
                    InsightType insightType = InsightType.valueOf(InsightMapper.toEnumCase(type));
                    predicates.add(cb.equal(root.get("type"), insightType));
                } catch (IllegalArgumentException ignored) {}
            }

            if (StringUtils.hasText(category)) {
                try {
                    InsightCategory insightCategory = InsightCategory.valueOf(InsightMapper.toEnumCase(category));
                    predicates.add(cb.equal(root.get("category"), insightCategory));
                } catch (IllegalArgumentException ignored) {}
            }

            if (StringUtils.hasText(tag)) {
                Join<Insight, InsightTag> tagJoin = root.join("insightTags", JoinType.INNER);
                predicates.add(cb.equal(cb.lower(tagJoin.get("tag")), tag.toLowerCase().trim()));
            }

            if (StringUtils.hasText(search)) {
                String like = "%" + search.toLowerCase() + "%";
                Join<Insight, InsightTag> searchTagJoin = root.join("insightTags", JoinType.LEFT);
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("title")), like),
                        cb.like(cb.lower(root.get("excerpt")), like),
                        cb.like(cb.lower(searchTagJoin.get("tag")), like)
                ));
            }

            if (featured != null && featured) {
                predicates.add(cb.isTrue(root.get("featured")));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    private Specification<Insight> buildAdminSpecification(String search, String type, String category, String status) {
        return (root, query, cb) -> {
            if (query != null) query.distinct(true);
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(search)) {
                String like = "%" + search.toLowerCase() + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("title")), like),
                        cb.like(cb.lower(root.get("excerpt")), like)
                ));
            }

            if (StringUtils.hasText(type)) {
                try {
                    InsightType insightType = InsightType.valueOf(InsightMapper.toEnumCase(type));
                    predicates.add(cb.equal(root.get("type"), insightType));
                } catch (IllegalArgumentException ignored) {}
            }

            if (StringUtils.hasText(category)) {
                try {
                    InsightCategory insightCategory = InsightCategory.valueOf(InsightMapper.toEnumCase(category));
                    predicates.add(cb.equal(root.get("category"), insightCategory));
                } catch (IllegalArgumentException ignored) {}
            }

            if (StringUtils.hasText(status)) {
                try {
                    InsightStatus insightStatus = InsightStatus.valueOf(status.toUpperCase());
                    predicates.add(cb.equal(root.get("status"), insightStatus));
                } catch (IllegalArgumentException ignored) {}
            }

            if (predicates.isEmpty()) return cb.conjunction();
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    private List<InsightSummaryResponse> findRelatedInsights(Insight currentInsight, int limit) {
        List<String> currentTags = currentInsight.getTagNames();
        if (currentTags.isEmpty()) return List.of();

        Instant now = Instant.now();
        Specification<Insight> spec = (root, query, cb) -> {
            if (query != null) query.distinct(true);
            Join<Insight, InsightTag> tagJoin = root.join("insightTags", JoinType.INNER);
            return cb.and(
                    cb.equal(root.get("status"), InsightStatus.PUBLISHED),
                    cb.lessThanOrEqualTo(root.get("publishedAt"), now),
                    cb.notEqual(root.get("id"), currentInsight.getId()),
                    tagJoin.get("tag").in(currentTags)
            );
        };

        List<Insight> candidates = insightRepository.findAll(spec);

        // Calculate match scores and sort
        return candidates.stream()
                .collect(Collectors.toMap(
                        i -> i,
                        i -> i.getTagNames().stream().filter(currentTags::contains).count(),
                        (a, b) -> a
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<Insight, Long>comparingByValue().reversed())
                .limit(limit)
                .map(e -> InsightMapper.toSummaryResponse(e.getKey()))
                .toList();
    }

    private List<InsightPublicListResponse.FilterOption> buildTypeCounts(String category, String tag,
                                                                         String search, Boolean featured, Instant now) {
        Map<String, String> typeLabels = Map.of(
                "article", "Article",
                "case-study", "Case Study",
                "whitepaper", "Whitepaper",
                "interview", "Interview",
                "report", "Report"
        );

        List<InsightPublicListResponse.FilterOption> options = new ArrayList<>();
        for (InsightType t : InsightType.values()) {
            Specification<Insight> spec = buildPublicSpecification(
                    InsightMapper.toKebabCase(t.name()), category, tag, search, featured, now);
            long count = insightRepository.count(spec);
            if (count > 0) {
                String kebab = InsightMapper.toKebabCase(t.name());
                options.add(InsightPublicListResponse.FilterOption.builder()
                        .value(kebab)
                        .label(typeLabels.getOrDefault(kebab, kebab))
                        .count(count)
                        .build());
            }
        }
        return options;
    }

    private List<InsightPublicListResponse.FilterOption> buildCategoryCounts(String type, String tag,
                                                                             String search, Boolean featured, Instant now) {
        Map<String, String> categoryLabels = Map.of(
                "governance", "Governance",
                "benefits-realization", "Benefits Realization",
                "cultural-adaptability", "Cultural Adaptability",
                "esg", "ESG & Sustainability",
                "ai-innovation", "AI & Innovation",
                "public-sector", "Public Sector",
                "leadership", "Leadership",
                "transformation", "Transformation"
        );

        List<InsightPublicListResponse.FilterOption> options = new ArrayList<>();
        for (InsightCategory c : InsightCategory.values()) {
            Specification<Insight> spec = buildPublicSpecification(
                    type, InsightMapper.toKebabCase(c.name()), tag, search, featured, now);
            long count = insightRepository.count(spec);
            if (count > 0) {
                String kebab = InsightMapper.toKebabCase(c.name());
                options.add(InsightPublicListResponse.FilterOption.builder()
                        .value(kebab)
                        .label(categoryLabels.getOrDefault(kebab, kebab))
                        .count(count)
                        .build());
            }
        }
        return options;
    }

    private String resolveSlug(String requestedSlug, String title, String excludeId) {
        String baseSlug;
        if (StringUtils.hasText(requestedSlug)) {
            baseSlug = requestedSlug;
        } else {
            baseSlug = generateSlug(title);
        }

        String slug = baseSlug;
        int suffix = 2;
        while (true) {
            Optional<Insight> existing = insightRepository.findBySlug(slug);
            if (existing.isEmpty() || (excludeId != null && existing.get().getId().equals(excludeId))) {
                break;
            }
            slug = baseSlug + "-" + suffix;
            suffix++;
        }
        return slug;
    }

    private String generateSlug(String title) {
        if (title == null) return "";
        return title.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
    }

    private InsightStatus resolveStatus(String statusStr) {
        if (statusStr == null || statusStr.isBlank()) return InsightStatus.DRAFT;
        try {
            return InsightStatus.valueOf(statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid status: " + statusStr);
        }
    }

    private int calculateReadTime(String content) {
        if (content == null || content.isBlank()) return 1;
        String textOnly = content.replaceAll("<[^>]*>", " ").replaceAll("\\s+", " ").trim();
        int wordCount = textOnly.split("\\s+").length;
        int minutes = (int) Math.ceil(wordCount / 200.0);
        return Math.max(1, Math.min(minutes, 120));
    }

    private String sanitizeHtml(String html) {
        // Basic sanitization - allow only safe tags
        if (html == null) return null;
        return html.replaceAll("<script[^>]*>.*?</script>", "")
                .replaceAll("<style[^>]*>.*?</style>", "")
                .replaceAll("on\\w+\\s*=", "");
    }
}
