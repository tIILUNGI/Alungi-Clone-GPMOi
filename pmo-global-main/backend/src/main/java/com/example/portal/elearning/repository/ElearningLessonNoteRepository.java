package com.example.portal.elearning.repository;

import com.example.portal.elearning.ElearningLessonNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ElearningLessonNoteRepository extends JpaRepository<ElearningLessonNote, String> {

    @Query("SELECT n FROM ElearningLessonNote n WHERE n.lesson.id = :lessonId AND n.deleted = false")
    List<ElearningLessonNote> findActiveByLessonId(@Param("lessonId") String lessonId);

    @Query("SELECT n FROM ElearningLessonNote n WHERE n.user.id = :userId AND n.lesson.id = :lessonId AND n.deleted = false")
    Optional<ElearningLessonNote> findActiveByUserIdAndLessonId(@Param("userId") String userId,
                                                                @Param("lessonId") String lessonId);

    @Query("SELECT n FROM ElearningLessonNote n WHERE n.user.id = :userId AND n.deleted = false")
    List<ElearningLessonNote> findActiveByUserId(@Param("userId") String userId);

    long countByLessonIdAndDeletedFalse(String lessonId);
}
