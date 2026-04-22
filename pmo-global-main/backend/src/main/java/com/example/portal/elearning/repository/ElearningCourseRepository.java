package com.example.portal.elearning.repository;

import com.example.portal.elearning.ElearningCourse;
import com.example.portal.elearning.ElearningCourseStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElearningCourseRepository extends JpaRepository<ElearningCourse, String>,
        JpaSpecificationExecutor<ElearningCourse> {

    @Query("SELECT c FROM ElearningCourse c WHERE c.certification.id = :certificationId")
    List<ElearningCourse> findByCertificationId(@Param("certificationId") String certificationId);

    @Query("SELECT c FROM ElearningCourse c WHERE c.certification.id = :certificationId AND c.status = :status")
    List<ElearningCourse> findByCertificationIdAndStatus(@Param("certificationId") String certificationId,
                                                         @Param("status") ElearningCourseStatus status);

    boolean existsByCertificationIdAndStatus(String certificationId, ElearningCourseStatus status);

    long countByStatus(ElearningCourseStatus status);

    List<ElearningCourse> findByStatus(ElearningCourseStatus status);

    @EntityGraph(attributePaths = {"modules"})
    @Query("SELECT c FROM ElearningCourse c WHERE c.id = :id")
    Optional<ElearningCourse> findDetailedById(@Param("id") String id);

    long countByCertificationId(String certificationId);

    long countByCertificationIsNull();
}
