package com.example.portal.elearning.service;

import com.example.portal.certification.Certification;
import com.example.portal.certification.CertificationLevel;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.elearning.*;
import com.example.portal.elearning.dto.ElearningLearnerCourseResponse;
import com.example.portal.elearning.dto.ElearningLearnerLessonResponse;
import com.example.portal.elearning.repository.*;
import com.example.portal.elearning.service.impl.ElearningLearnerServiceImpl;
import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import com.example.portal.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ElearningLessonNotesIT {

    @Autowired
    private ElearningCourseRepository courseRepository;

    @Autowired
    private ElearningModuleRepository moduleRepository;

    @Autowired
    private ElearningLessonRepository lessonRepository;

    @Autowired
    private ElearningLessonProgressRepository lessonProgressRepository;

    @Autowired
    private ElearningCourseProgressRepository courseProgressRepository;

    @Autowired
    private ElearningLessonNoteRepository lessonNoteRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CertificationRepository certificationRepository;

    private ElearningLearnerServiceImpl learnerService;

    private ElearningCourse course;
    private ElearningModule module;
    private ElearningLesson lesson;
    private User learner;

    @BeforeEach
    void setUp() {
        learnerService = new ElearningLearnerServiceImpl(
                courseRepository,
                courseProgressRepository,
                lessonRepository,
                lessonProgressRepository,
                lessonNoteRepository,
                userRepository,
                new PermitAllAccessService()
        );

        learner = userRepository.save(User.builder()
                .name("Test User")
                .email("user@example.com")
                .password("secret")
                .role(UserRole.USER)
                .emailVerified(true)
                .build());

        Certification certification = certificationRepository.save(Certification.builder()
                .code("CERT-1")
                .title("Certification")
                .level(CertificationLevel.BASIC)
                .validityYears(2)
                .passingScore(new BigDecimal("70"))
                .build());

        course = ElearningCourse.builder()
                .title("Course")
                .description("Description")
                .status(ElearningCourseStatus.PUBLISHED)
                .sequential(false)
                .certification(certification)
                .build();
        course = courseRepository.save(course);

        module = ElearningModule.builder()
                .course(course)
                .title("Module 1")
                .description("Module description")
                .displayOrder(1)
                .build();
        module = moduleRepository.save(module);
        course.addModule(module);
        courseRepository.save(course);

        lesson = ElearningLesson.builder()
                .module(module)
                .title("Lesson 1")
                .description("Lesson description")
                .lessonType(ElearningLessonType.VIDEO)
                .displayOrder(1)
                .required(true)
                .build();
        lesson = lessonRepository.save(lesson);
        module.addLesson(lesson);
        moduleRepository.save(module);

        lessonNoteRepository.save(ElearningLessonNote.builder()
                .lesson(lesson)
                .user(learner)
                .content("Remember key point")
                .build());
    }

    @Test
    void learnerCourseResponseContainsNoteContent() {
        ElearningLearnerCourseResponse response = learnerService.getLearnerCourse(course.getId(), learner.getId());

        assertThat(response.getModules()).hasSize(1);
        ElearningLearnerLessonResponse lessonResponse = response.getModules().get(0).getLessons().get(0);

        assertThat(lessonResponse.getNote()).isNotNull();
        assertThat(lessonResponse.getNote().getContent()).isEqualTo("Remember key point");
    }

    private static final class PermitAllAccessService implements ElearningAccessService {
        @Override
        public boolean userHasCourseAccess(String userId, ElearningCourse course) {
            return true;
        }

        @Override
        public boolean userHasCertificationAccess(String userId, String certificationId) {
            return true;
        }

        @Override
        public void assertUserHasCourseAccess(String userId, ElearningCourse course) {
            // No-op for tests
        }
    }
}
