package com.example.portal.insight.repository;

import com.example.portal.insight.InsightTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InsightTagRepository extends JpaRepository<InsightTag, String> {

    List<InsightTag> findByInsightId(String insightId);

    @Query("SELECT t.tag FROM InsightTag t WHERE t.insight.id = :insightId")
    List<String> findTagNamesByInsightId(@Param("insightId") String insightId);
}
