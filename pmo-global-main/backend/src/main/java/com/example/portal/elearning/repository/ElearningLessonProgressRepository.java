package com.example.portal.elearning.repository;

import com.example.portal.elearning.ElearningLessonProgress;
import com.example.portal.elearning.ElearningLessonProgressStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElearningLessonProgressRepository extends JpaRepository<ElearningLessonProgress, String> {

    @Query("SELECT lp FROM ElearningLessonProgress lp WHERE lp.user.id = :userId")
    List<ElearningLessonProgress> findByUserId(@Param("userId") String userId);

    @Query("SELECT lp FROM ElearningLessonProgress lp WHERE lp.lesson.id = :lessonId")
    List<ElearningLessonProgress> findByLessonId(@Param("lessonId") String lessonId);

    Optional<ElearningLessonProgress> findByUserIdAndLessonId(String userId, String lessonId);

    long countByLessonId(String lessonId);

    long countByLessonIdAndStatus(String lessonId, ElearningLessonProgressStatus status);

    long countByCourseProgressId(String courseProgressId);

    List<ElearningLessonProgress> findByCourseProgressId(String courseProgressId);

    @EntityGraph(attributePaths = {"lesson", "lesson.module", "courseProgress", "user"})
    @Query("SELECT lp FROM ElearningLessonProgress lp WHERE lp.id = :id")
    Optional<ElearningLessonProgress> findDetailedById(@Param("id") String id);
}
