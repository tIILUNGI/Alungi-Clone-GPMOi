package com.example.portal.elearning.service;

import com.example.portal.certification.Certification;
import com.example.portal.certification.CertificationLevel;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.elearning.*;
import com.example.portal.elearning.dto.ElearningLessonRequest;
import com.example.portal.elearning.dto.ElearningLessonResponse;
import com.example.portal.elearning.repository.ElearningCourseProgressRepository;
import com.example.portal.elearning.repository.ElearningCourseRepository;
import com.example.portal.elearning.repository.ElearningLessonRepository;
import com.example.portal.elearning.repository.ElearningModuleRepository;
import com.example.portal.elearning.service.impl.ElearningCourseAdminServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ElearningLessonCreationIT {

    @Autowired
    private ElearningCourseRepository courseRepository;

    @Autowired
    private ElearningModuleRepository moduleRepository;

    @Autowired
    private ElearningLessonRepository lessonRepository;

    @Autowired
    private ElearningCourseProgressRepository courseProgressRepository;

    @Autowired
    private CertificationRepository certificationRepository;

    private ElearningCourseAdminServiceImpl service;

    private ElearningCourse course;
    private ElearningModule module;

    @BeforeEach
    void setUp() {
        service = new ElearningCourseAdminServiceImpl(
                courseRepository,
                moduleRepository,
                lessonRepository,
                courseProgressRepository,
                certificationRepository
        );

        Certification certification = Certification.builder()
                .code("TEST-CODE")
                .title("Test Certification")
                .level(CertificationLevel.BASIC)
                .validityYears(2)
                .passingScore(new BigDecimal("70"))
                .build();
        certification = certificationRepository.saveAndFlush(certification);

        course = new ElearningCourse();
        course.setTitle("Test Course");
        course.setDescription("Course description");
        course.setStatus(ElearningCourseStatus.DRAFT);
        course.setSequential(true);
        course.setCertification(certification);
        course = courseRepository.saveAndFlush(course);

        module = new ElearningModule();
        module.setTitle("Module 1");
        module.setDescription("Module description");
        module.setCourse(course);
        module.setDisplayOrder(1);
        module = moduleRepository.saveAndFlush(module);
    }

    @Test
    void createLessonPersistsSingleRecord() {
        ElearningLessonRequest request = ElearningLessonRequest.builder()
                .title("Lesson 1")
                .description("Lesson description")
                .lessonType(ElearningLessonType.VIDEO)
                .required(true)
                .build();

        ElearningLessonResponse response = service.createLesson(course.getId(), module.getId(), request);

        assertThat(response.getId()).isNotBlank();
        assertThat(lessonRepository.count()).isEqualTo(1);
        assertThat(lessonRepository.findById(response.getId())).isPresent();
    }
}
