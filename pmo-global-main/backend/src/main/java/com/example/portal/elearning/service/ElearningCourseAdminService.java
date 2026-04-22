package com.example.portal.elearning.service;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.elearning.ElearningCourse;
import com.example.portal.elearning.ElearningCourseStatus;
import com.example.portal.elearning.ElearningLesson;
import com.example.portal.elearning.dto.*;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface ElearningCourseAdminService {

    ElearningCourseStatsResponse getCourseStats();

    PageResponse<ElearningCourseSummaryResponse> listCourses(String search,
                                                             String certificationId,
                                                             ElearningCourseStatus status,
                                                             Pageable pageable);

    ElearningCourseDetailResponse getCourseById(String courseId);

    ElearningCourseDetailResponse createCourse(ElearningCourseRequest request);

    ElearningCourseDetailResponse updateCourse(String courseId, ElearningCourseUpdateRequest request);

    ElearningCourseDetailResponse publishCourse(String courseId);

    ElearningCourseDetailResponse unpublishCourse(String courseId);

    ElearningCourseDetailResponse archiveCourse(String courseId);

    void deleteCourse(String courseId);

    // Module Management
    ElearningModuleResponse createModule(String courseId, ElearningModuleRequest request);

    ElearningModuleResponse updateModule(String courseId, String moduleId, ElearningModuleRequest request);

    void deleteModule(String courseId, String moduleId);

    ElearningCourseDetailResponse reorderModules(String courseId, List<String> moduleIds);

    // Lesson Management
    ElearningLessonResponse createLesson(String courseId, String moduleId, ElearningLessonRequest request);

    ElearningLessonResponse updateLesson(String courseId, String moduleId, String lessonId, ElearningLessonUpdateRequest request);

    void deleteLesson(String courseId, String moduleId, String lessonId);
    
    /**
     * Busca lição por ID (para upload de vídeo)
     */
    Optional<ElearningLesson> getLessonById(String lessonId);
    
    /**
     * Atualiza lição com metadados de vídeo
     */
    void updateLesson(ElearningLesson lesson);

    ElearningModuleResponse reorderLessons(String courseId, String moduleId, List<String> lessonIds);
}
