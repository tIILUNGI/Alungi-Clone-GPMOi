package com.example.portal.elearning.mapper;

import com.example.portal.certification.Certification;
import com.example.portal.elearning.*;
import com.example.portal.elearning.dto.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class ElearningMapper {

    private ElearningMapper() {
    }

    public static ElearningCourseSummaryResponse toCourseSummary(ElearningCourse course) {
        Certification certification = course.getCertification();
        int totalModules = course.getModules() == null ? 0 : course.getModules().size();
        int totalLessons = course.getModules() == null ? 0 : course.getModules().stream()
                .mapToInt(module -> module.getLessons() == null ? 0 : module.getLessons().size())
                .sum();

        return ElearningCourseSummaryResponse.builder()
                .id(course.getId())
                .certificationId(certification != null ? certification.getId() : null)
                .certificationTitle(certification != null ? certification.getTitle() : null)
                .title(course.getTitle())
                .status(course.getStatus())
                .sequential(course.isSequential())
                .estimatedMinutes(course.getEstimatedMinutes())
                .totalLessons(totalLessons)
                .totalModules(totalModules)
                .publishedAt(course.getPublishedAt())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .build();
    }

    public static ElearningCourseDetailResponse toCourseDetail(ElearningCourse course) {
        Certification certification = course.getCertification();
        List<ElearningModuleResponse> modules = safeModuleStream(course).stream()
                .sorted(Comparator.comparingInt(ElearningModule::getDisplayOrder))
                .map(ElearningMapper::toModuleResponse)
                .collect(Collectors.toList());

        int totalLessons = modules.stream()
                .mapToInt(module -> module.getLessons() == null ? 0 : module.getLessons().size())
                .sum();

        return ElearningCourseDetailResponse.builder()
                .id(course.getId())
                .certificationId(certification != null ? certification.getId() : null)
                .certificationTitle(certification != null ? certification.getTitle() : null)
                .title(course.getTitle())
                .description(course.getDescription())
                .status(course.getStatus())
                .sequential(course.isSequential())
                .estimatedMinutes(course.getEstimatedMinutes())
                .totalLessons(totalLessons)
                .totalModules(modules.size())
                .publishedAt(course.getPublishedAt())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .modules(modules)
                .build();
    }

    private static List<ElearningModule> safeModuleStream(ElearningCourse course) {
        return course.getModules() == null ? List.of() : course.getModules();
    }

    public static ElearningModuleResponse toModuleResponse(ElearningModule module) {
        List<ElearningLessonResponse> lessons = safeLessonStream(module).stream()
                .sorted(Comparator.comparingInt(ElearningLesson::getDisplayOrder))
                .map(ElearningMapper::toLessonResponse)
                .collect(Collectors.toList());

        return ElearningModuleResponse.builder()
                .id(module.getId())
                .courseId(module.getCourse() != null ? module.getCourse().getId() : null)
                .title(module.getTitle())
                .description(module.getDescription())
                .displayOrder(module.getDisplayOrder())
                .estimatedMinutes(module.getEstimatedMinutes())
                .createdAt(module.getCreatedAt())
                .updatedAt(module.getUpdatedAt())
                .lessons(lessons)
                .build();
    }

    private static List<ElearningLesson> safeLessonStream(ElearningModule module) {
        return module.getLessons() == null ? List.of() : module.getLessons();
    }

    public static ElearningLessonResponse toLessonResponse(ElearningLesson lesson) {
        return ElearningLessonResponse.builder()
                .id(lesson.getId())
                .moduleId(lesson.getModule() != null ? lesson.getModule().getId() : null)
                .title(lesson.getTitle())
                .description(lesson.getDescription())
                .lessonType(lesson.getLessonType())
                .contentUrl(lesson.getContentUrl())
                .thumbnailUrl(lesson.getThumbnailUrl())
                .durationSeconds(lesson.getDurationSeconds())
                .displayOrder(lesson.getDisplayOrder())
                .required(lesson.isRequired())
                .estimatedMinutes(lesson.getEstimatedMinutes())
                .createdAt(lesson.getCreatedAt())
                .updatedAt(lesson.getUpdatedAt())
                .build();
    }

    public static ElearningCourseProgressResponse toCourseProgressResponse(ElearningCourseProgress progress) {
        List<ElearningLessonProgressResponse> lessons = progress.getLessonProgresses() == null ? List.of()
                : progress.getLessonProgresses().stream()
                .sorted(Comparator.comparing(lp -> Optional.ofNullable(lp.getLesson())
                        .map(ElearningLesson::getDisplayOrder).orElse(0)))
                .map(ElearningMapper::toLessonProgressResponse)
                .collect(Collectors.toList());

        return ElearningCourseProgressResponse.builder()
                .id(progress.getId())
                .courseId(progress.getCourse() != null ? progress.getCourse().getId() : null)
                .progressPercent(progress.getProgressPercent())
                .completedLessons(progress.getCompletedLessons())
                .totalLessons(progress.getTotalLessons())
                .completed(progress.isCompleted())
                .lastAccessedAt(progress.getLastAccessedAt())
                .completedAt(progress.getCompletedAt())
                .totalTimeSpentSeconds(progress.getTotalTimeSpentSeconds())
                .lessons(lessons)
                .build();
    }

    public static ElearningLessonProgressResponse toLessonProgressResponse(ElearningLessonProgress progress) {
        return ElearningLessonProgressResponse.builder()
                .id(progress.getId())
                .lessonId(progress.getLesson() != null ? progress.getLesson().getId() : null)
                .status(progress.getStatus())
                .progressPercent(progress.getProgressPercent())
                .timeSpentSeconds(progress.getTimeSpentSeconds())
                .firstViewedAt(progress.getFirstViewedAt())
                .lastViewedAt(progress.getLastViewedAt())
                .completedAt(progress.getViewedOrCompletedAt())
                .build();
    }

    public static ElearningLessonNoteResponse toLessonNoteResponse(ElearningLessonNote note) {
        return ElearningLessonNoteResponse.builder()
                .id(note.getId())
                .lessonId(note.getLesson() != null ? note.getLesson().getId() : null)
                .content(note.getContent())
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .build();
    }

    public static ElearningLearnerCourseResponse toLearnerCourseResponse(ElearningCourse course,
                                                                         ElearningCourseProgress progress,
                                                                         Map<String, ElearningLessonProgress> progressByLesson,
                                                                         Map<String, ElearningLessonNote> notesByLesson) {
        Certification certification = course.getCertification();
        List<ElearningLearnerModuleResponse> modules = safeModuleStream(course).stream()
                .sorted(Comparator.comparingInt(ElearningModule::getDisplayOrder))
                .map(module -> toLearnerModuleResponse(module, progressByLesson, notesByLesson))
                .collect(Collectors.toList());

        int totalLessons = modules.stream()
                .mapToInt(m -> m.getLessons() == null ? 0 : m.getLessons().size())
                .sum();

        return ElearningLearnerCourseResponse.builder()
                .id(course.getId())
                .certificationId(certification != null ? certification.getId() : null)
                .certificationTitle(certification != null ? certification.getTitle() : null)
                .title(course.getTitle())
                .status(course.getStatus())
                .sequential(course.isSequential())
                .estimatedMinutes(course.getEstimatedMinutes())
                .totalModules(modules.size())
                .totalLessons(totalLessons)
                .publishedAt(course.getPublishedAt())
                .lastAccessedAt(progress != null ? progress.getLastAccessedAt() : null)
                .progressPercent(progress != null ? progress.getProgressPercent() : 0)
                .completedLessons(progress != null ? progress.getCompletedLessons() : 0)
                .completed(progress != null && progress.isCompleted())
                .totalTimeSpentSeconds(progress != null ? progress.getTotalTimeSpentSeconds() : null)
                .modules(modules)
                .build();
    }

    private static ElearningLearnerModuleResponse toLearnerModuleResponse(ElearningModule module,
                                                                          Map<String, ElearningLessonProgress> progressByLesson,
                                                                          Map<String, ElearningLessonNote> notesByLesson) {
        List<ElearningLearnerLessonResponse> lessons = safeLessonStream(module).stream()
                .sorted(Comparator.comparingInt(ElearningLesson::getDisplayOrder))
                .map(lesson -> toLearnerLessonResponse(lesson, progressByLesson, notesByLesson))
                .collect(Collectors.toList());

        return ElearningLearnerModuleResponse.builder()
                .id(module.getId())
                .courseId(module.getCourse() != null ? module.getCourse().getId() : null)
                .title(module.getTitle())
                .description(module.getDescription())
                .displayOrder(module.getDisplayOrder())
                .estimatedMinutes(module.getEstimatedMinutes())
                .createdAt(module.getCreatedAt())
                .updatedAt(module.getUpdatedAt())
                .lessons(lessons)
                .build();
    }

    private static ElearningLearnerLessonResponse toLearnerLessonResponse(ElearningLesson lesson,
                                                                          Map<String, ElearningLessonProgress> progressByLesson,
                                                                          Map<String, ElearningLessonNote> notesByLesson) {
        ElearningLessonProgress progress = progressByLesson != null ? progressByLesson.get(lesson.getId()) : null;
        ElearningLessonNote note = notesByLesson != null ? notesByLesson.get(lesson.getId()) : null;

        return ElearningLearnerLessonResponse.builder()
                .id(lesson.getId())
                .moduleId(lesson.getModule() != null ? lesson.getModule().getId() : null)
                .title(lesson.getTitle())
                .description(lesson.getDescription())
                .lessonType(lesson.getLessonType())
                .contentUrl(lesson.getContentUrl())
                .thumbnailUrl(lesson.getThumbnailUrl())
                .durationSeconds(lesson.getDurationSeconds())
                .displayOrder(lesson.getDisplayOrder())
                .required(lesson.isRequired())
                .estimatedMinutes(lesson.getEstimatedMinutes())
                .createdAt(lesson.getCreatedAt())
                .updatedAt(lesson.getUpdatedAt())
                .progress(progress != null ? toLessonProgressResponse(progress) : null)
                .note(note != null ? toLessonNoteResponse(note) : null)
                .build();
    }

    public static ElearningLearnerCourseSummaryResponse toLearnerCourseSummary(ElearningCourse course,
                                                                               ElearningCourseProgress progress) {
        Certification certification = course.getCertification();
        int totalLessons = course.getModules() == null ? 0 : course.getModules().stream()
                .mapToInt(module -> module.getLessons() == null ? 0 : module.getLessons().size())
                .sum();

        return ElearningLearnerCourseSummaryResponse.builder()
                .id(course.getId())
                .certificationId(certification != null ? certification.getId() : null)
                .certificationTitle(certification != null ? certification.getTitle() : null)
                .title(course.getTitle())
                .status(course.getStatus())
                .sequential(course.isSequential())
                .totalLessons(totalLessons)
                .progressPercent(progress != null ? progress.getProgressPercent() : 0)
                .completed(progress != null && progress.isCompleted())
                .lastAccessedAt(progress != null ? progress.getLastAccessedAt() : null)
                .build();
    }
}
