package com.example.portal.insight.repository;

import com.example.portal.insight.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Repository
public interface InsightRepository extends JpaRepository<Insight, String>, JpaSpecificationExecutor<Insight> {

    Optional<Insight> findBySlug(String slug);

    boolean existsBySlug(String slug);

    @Query("SELECT i FROM Insight i LEFT JOIN FETCH i.author LEFT JOIN FETCH i.insightTags WHERE i.slug = :slug")
    Optional<Insight> findBySlugWithDetails(@Param("slug") String slug);

    @Query("SELECT i FROM Insight i LEFT JOIN FETCH i.author LEFT JOIN FETCH i.insightTags WHERE i.id = :id")
    Optional<Insight> findByIdWithDetails(@Param("id") String id);

    @Query("SELECT i FROM Insight i WHERE i.status = :status AND i.publishedAt <= :now")
    Page<Insight> findPublished(@Param("status") InsightStatus status, @Param("now") Instant now, Pageable pageable);

    @Query("SELECT COUNT(i) FROM Insight i WHERE i.status = :status")
    long countByStatus(@Param("status") InsightStatus status);

    @Query("SELECT COUNT(i) FROM Insight i WHERE i.type = :type AND i.status = 'PUBLISHED' AND i.publishedAt <= :now")
    long countPublishedByType(@Param("type") InsightType type, @Param("now") Instant now);

    @Query("SELECT COUNT(i) FROM Insight i WHERE i.category = :category AND i.status = 'PUBLISHED' AND i.publishedAt <= :now")
    long countPublishedByCategory(@Param("category") InsightCategory category, @Param("now") Instant now);

    @Query("SELECT DISTINCT t.tag FROM InsightTag t JOIN t.insight i WHERE i.status = 'PUBLISHED' AND i.publishedAt <= :now ORDER BY t.tag")
    List<String> findAllPublishedTags(@Param("now") Instant now);

    long countByAuthorId(String authorId);
}
