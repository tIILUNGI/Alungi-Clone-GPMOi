package com.example.portal.elearning.service.impl;

import com.example.portal.elearning.ElearningCourse;
import com.example.portal.elearning.service.ElearningAccessService;
import com.example.portal.exam.ApplicationType;
import com.example.portal.exam.ExamAssignment;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.PaymentStatus;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.exception.ForbiddenException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.EnumSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ElearningAccessServiceImpl implements ElearningAccessService {

    private static final EnumSet<ExamAssignmentStatus> ELIGIBLE_STATUSES = EnumSet.of(
            ExamAssignmentStatus.PAYMENT_CONFIRMED,
            ExamAssignmentStatus.ASSIGNED,
            ExamAssignmentStatus.COMPLETED
    );

    private static final EnumSet<PaymentStatus> ELIGIBLE_PAYMENT_STATUSES = EnumSet.of(
            PaymentStatus.PAID,
            PaymentStatus.CONFIRMED,
            PaymentStatus.WAIVED,
            PaymentStatus.NOT_REQUIRED
    );

    private final ExamAssignmentRepository examAssignmentRepository;

    @Override
    public boolean userHasCourseAccess(String userId, ElearningCourse course) {
        if (course == null || course.getCertification() == null) {
            return false;
        }
        return userHasCertificationAccess(userId, course.getCertification().getId());
    }

    @Override
    public boolean userHasCertificationAccess(String userId, String certificationId) {
        if (userId == null || certificationId == null) {
            return false;
        }
        // Verifica se user tem ExamAssignment elegível para esta certificação
        // Deve ter: status elegível + pagamento confirmado + modalidade EXAM_WITH_TRAINING
        List<ExamAssignment> assignments = examAssignmentRepository
                .findByUserIdAndCertificationIdAndApplicationType(
                        userId,
                        certificationId,
                        ApplicationType.EXAM_WITH_TRAINING
                );
        
        return assignments.stream()
                .anyMatch(this::isAssignmentEligibleForTraining);
    }

    @Override
    public void assertUserHasCourseAccess(String userId, ElearningCourse course) {
        if (!userHasCourseAccess(userId, course)) {
            throw new ForbiddenException("O utilizador não possui acesso a este curso de formação");
        }
    }

    private boolean isAssignmentEligibleForTraining(ExamAssignment assignment) {
        if (assignment == null) {
            return false;
        }
        ExamAssignmentStatus status = assignment.getStatus();
        PaymentStatus paymentStatus = assignment.getPaymentStatus();
        return status != null && paymentStatus != null
                && ELIGIBLE_STATUSES.contains(status)
                && ELIGIBLE_PAYMENT_STATUSES.contains(paymentStatus);
    }
}
