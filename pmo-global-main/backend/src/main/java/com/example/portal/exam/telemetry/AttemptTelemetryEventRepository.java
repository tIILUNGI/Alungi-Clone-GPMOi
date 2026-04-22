package com.example.portal.exam.telemetry;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AttemptTelemetryEventRepository extends JpaRepository<AttemptTelemetryEvent, String> {

    Page<AttemptTelemetryEvent> findByAttemptIdOrderByCreatedAtDesc(String attemptId, Pageable pageable);

    long countByAttemptIdAndSuspiciousIsTrue(String attemptId);

    @Query("SELECT e.severity, COUNT(e) FROM AttemptTelemetryEvent e WHERE e.attempt.id = :attemptId GROUP BY e.severity")
    List<Object[]> countBySeverity(@Param("attemptId") String attemptId);

    long countByAttemptId(String attemptId);
}
