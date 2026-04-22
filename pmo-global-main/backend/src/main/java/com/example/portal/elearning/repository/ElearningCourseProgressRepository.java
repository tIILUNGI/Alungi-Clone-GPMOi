package com.example.portal.elearning.repository;

import com.example.portal.elearning.ElearningCourseProgress;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElearningCourseProgressRepository extends JpaRepository<ElearningCourseProgress, String> {

    @EntityGraph(attributePaths = {"course", "course.certification"})
    @Query("SELECT cp FROM ElearningCourseProgress cp WHERE cp.user.id = :userId")
    List<ElearningCourseProgress> findByUserId(@Param("userId") String userId);

    @EntityGraph(attributePaths = {"course", "course.modules"})
    @Query("SELECT cp FROM ElearningCourseProgress cp WHERE cp.user.id = :userId AND cp.course.id = :courseId")
    Optional<ElearningCourseProgress> findDetailedByUserIdAndCourseId(@Param("userId") String userId,
                                                                     @Param("courseId") String courseId);

    Optional<ElearningCourseProgress> findByUserIdAndCourseId(String userId, String courseId);

    long countByCourseId(String courseId);

    long countByUserId(String userId);

    long countByCompleted(boolean completed);
}
