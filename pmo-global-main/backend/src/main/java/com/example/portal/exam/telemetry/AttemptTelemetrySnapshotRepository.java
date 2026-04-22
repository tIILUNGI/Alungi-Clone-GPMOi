package com.example.portal.exam.telemetry;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface AttemptTelemetrySnapshotRepository extends JpaRepository<AttemptTelemetrySnapshot, String> {

    List<AttemptTelemetrySnapshot> findByStatusInAndAttemptTypeOrderByUpdatedAtDesc(List<String> statuses, String attemptType);

    List<AttemptTelemetrySnapshot> findByUpdatedAtAfterOrderByUpdatedAtDesc(Instant threshold);

    @Query("""
        SELECT s FROM AttemptTelemetrySnapshot s
                WHERE s.status IN :statuses
                    AND s.attemptType = :attemptType
          AND (
                :search IS NULL
                OR LOWER(COALESCE(s.userName, '')) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(COALESCE(s.userEmail, '')) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(COALESCE(s.certificationTitle, '')) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(COALESCE(s.certificationCode, '')) LIKE LOWER(CONCAT('%', :search, '%'))
            )
        ORDER BY s.updatedAt DESC
        """)
        Page<AttemptTelemetrySnapshot> searchByStatuses(
            @Param("statuses") List<String> statuses,
            @Param("search") String search,
            @Param("attemptType") String attemptType,
            Pageable pageable);
}
