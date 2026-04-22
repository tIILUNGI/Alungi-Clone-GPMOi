package com.example.portal.elearning.repository;

import com.example.portal.elearning.ElearningModule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElearningModuleRepository extends JpaRepository<ElearningModule, String> {

    @Query("SELECT m FROM ElearningModule m WHERE m.course.id = :courseId ORDER BY m.displayOrder ASC")
    List<ElearningModule> findByCourseId(@Param("courseId") String courseId);

    @Query("SELECT m FROM ElearningModule m WHERE m.course.id = :courseId AND m.id = :moduleId")
    Optional<ElearningModule> findByCourseIdAndId(@Param("courseId") String courseId,
                                                  @Param("moduleId") String moduleId);

    boolean existsByCourseIdAndTitleIgnoreCase(String courseId, String title);

    @Query("SELECT COALESCE(MAX(m.displayOrder), 0) FROM ElearningModule m WHERE m.course.id = :courseId")
    Integer findMaxDisplayOrderByCourseId(@Param("courseId") String courseId);

    long countByCourseId(String courseId);
}
