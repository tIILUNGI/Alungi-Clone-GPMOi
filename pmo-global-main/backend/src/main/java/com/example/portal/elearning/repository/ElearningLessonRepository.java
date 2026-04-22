package com.example.portal.elearning.repository;

import com.example.portal.elearning.ElearningLesson;
import com.example.portal.elearning.ElearningLessonType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElearningLessonRepository extends JpaRepository<ElearningLesson, String> {

    @Query("SELECT l FROM ElearningLesson l WHERE l.module.id = :moduleId ORDER BY l.displayOrder ASC")
    List<ElearningLesson> findByModuleId(@Param("moduleId") String moduleId);

    @Query("SELECT l FROM ElearningLesson l WHERE l.module.course.id = :courseId ORDER BY l.displayOrder ASC")
    List<ElearningLesson> findByCourseId(@Param("courseId") String courseId);

    @Query("SELECT l FROM ElearningLesson l WHERE l.module.id = :moduleId AND l.id = :lessonId")
    Optional<ElearningLesson> findByModuleIdAndId(@Param("moduleId") String moduleId,
                                                  @Param("lessonId") String lessonId);

    boolean existsByModuleIdAndTitleIgnoreCase(String moduleId, String title);

    @Query("SELECT COALESCE(MAX(l.displayOrder), 0) FROM ElearningLesson l WHERE l.module.id = :moduleId")
    Integer findMaxDisplayOrderByModuleId(@Param("moduleId") String moduleId);

    long countByModuleId(String moduleId);

    long countByModuleCourseId(String courseId);

    long countByLessonType(ElearningLessonType lessonType);
}
