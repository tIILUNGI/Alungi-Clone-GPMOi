package com.example.portal.elearning.service;

import com.example.portal.elearning.dto.*;

import java.util.List;

public interface ElearningLearnerService {

    List<ElearningLearnerCourseSummaryResponse> listLearnerCourses(String userId);

    ElearningLearnerCourseResponse getLearnerCourse(String courseId, String userId);

    ElearningCourseProgressResponse getCourseProgress(String courseId, String userId);

    ElearningLessonProgressResponse updateLessonProgress(String userId, ElearningLessonProgressRequest request);

    ElearningLessonNoteResponse upsertLessonNote(String userId, ElearningLessonNoteRequest request);

    void deleteLessonNote(String userId, String noteId);
}
