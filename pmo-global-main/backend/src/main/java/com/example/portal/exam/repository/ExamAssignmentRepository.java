package com.example.portal.exam.repository;

import com.example.portal.exam.ApplicationType;
import com.example.portal.exam.ExamAssignment;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.ExamSession;
import com.example.portal.exam.ExamSessionStatus;
import com.example.portal.exam.PaymentStatus;
import com.example.portal.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Repositório para operações de CRUD e consultas personalizadas em atribuições de exame
 */
@Repository
public interface ExamAssignmentRepository extends JpaRepository<ExamAssignment, String>, ExamAssignmentRepositoryCustom {
    
    /**
     * Busca atribuições por usuário e status
     */
    List<ExamAssignment> findByUserAndStatus(User user, ExamAssignmentStatus status);
    
    /**
     * Busca atribuições por usuário e sessão
     */
    Optional<ExamAssignment> findByUserAndSession(User user, ExamSession session);
    
    /**
     * Busca atribuições por sessão
     */
    List<ExamAssignment> findBySession(ExamSession session);
    
    /**
     * Busca atribuições por sessão e status
     */
    List<ExamAssignment> findBySessionAndStatus(ExamSession session, ExamAssignmentStatus status);
    
    /**
     * Busca atribuições por status de pagamento
     */
    List<ExamAssignment> findByPaymentStatus(PaymentStatus paymentStatus);
    
    /**
     * Busca atribuições por status de pagamento e tipo de aplicação
     */
    List<ExamAssignment> findByPaymentStatusAndApplicationType(
            PaymentStatus paymentStatus, 
            ApplicationType applicationType);
    
    /**
     * Busca atribuições aguardando aprovação
     */
    List<ExamAssignment> findByStatus(ExamAssignmentStatus status);
    
    /**
     * Busca atribuições paginadas por status
     */
    Page<ExamAssignment> findByStatus(ExamAssignmentStatus status, Pageable pageable);
    
    /**
     * Busca atribuições paginadas por usuário
     */
    Page<ExamAssignment> findByUser(User user, Pageable pageable);
    
    /**
     * Busca atribuições paginadas por usuário e status
     */
    Page<ExamAssignment> findByUserAndStatus(User user, ExamAssignmentStatus status, Pageable pageable);
    
    /**
     * Busca todas atribuições com relações carregadas (fetch join) para evitar LazyInitializationException
     * Carrega User, Certification e Session.Certification de forma eager
     */
    @Query(value = "SELECT a FROM ExamAssignment a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.session s " +
           "LEFT JOIN FETCH s.certification",
           countQuery = "SELECT COUNT(a) FROM ExamAssignment a")
    Page<ExamAssignment> findAllWithUserAndCertification(Pageable pageable);
    
    /**
     * Busca atribuições por status com relações carregadas (fetch join)
     */
    @Query(value = "SELECT a FROM ExamAssignment a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.session s " +
           "LEFT JOIN FETCH s.certification " +
           "WHERE a.status = :status",
           countQuery = "SELECT COUNT(a) FROM ExamAssignment a WHERE a.status = :status")
    Page<ExamAssignment> findByStatusWithUserAndCertification(
            @Param("status") ExamAssignmentStatus status, 
            Pageable pageable);
    
    /**
     * Busca atribuições por usuário com relações carregadas (fetch join)
     */
    @Query(value = "SELECT a FROM ExamAssignment a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "WHERE a.user = :user",
           countQuery = "SELECT COUNT(a) FROM ExamAssignment a WHERE a.user = :user")
    Page<ExamAssignment> findByUserWithUserAndCertification(
            @Param("user") User user, 
            Pageable pageable);
    
    /**
     * Busca atribuições que estão próximas de expirar
     */
    @Query("SELECT a FROM ExamAssignment a WHERE a.status = :status " +
           "AND a.expireDate BETWEEN :startDate AND :endDate")
    List<ExamAssignment> findAboutToExpire(
            @Param("status") ExamAssignmentStatus status,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);
    
    /**
     * Busca atribuições expiradas que precisam ser atualizadas
     */
    @Query("SELECT a FROM ExamAssignment a WHERE a.status = :status " +
           "AND a.expireDate < :now")
    List<ExamAssignment> findExpired(
            @Param("status") ExamAssignmentStatus status,
            @Param("now") LocalDateTime now);
    
    /**
     * Conta atribuições por status
     */
    long countByStatus(ExamAssignmentStatus status);
    
    /**
     * Conta atribuições por sessão
     */
    long countBySession(ExamSession session);
    
    /**
     * Conta atribuições por usuário
     */
    long countByUser(User user);
    
    /**
     * Conta atribuições por usuário e status
     */
    long countByUserAndStatus(User user, ExamAssignmentStatus status);
    
    /**
     * Conta atribuições por sessão de exame e status
     */
    long countBySessionAndStatus(ExamSession session, ExamAssignmentStatus status);
    
    /**
     * Verifica se existe atribuição para usuário e sessão de exame
     */
    boolean existsByUserAndSession(User user, ExamSession session);
    
    /**
     * Busca uma atribuição por ID com fetch join das relações User, Certification e Session
     */
    @Query("SELECT a FROM ExamAssignment a " +
           "LEFT JOIN FETCH a.user u " +
           "LEFT JOIN FETCH u.profile " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.session s " +
           "LEFT JOIN FETCH s.certification " +
           "WHERE a.id = :id")
    Optional<ExamAssignment> findByIdWithUserAndCertification(@Param("id") String id);

    /**
     * Busca atribuições por usuário, certificação e tipo de aplicação
     * Usado para validar acesso ao e-learning (requer COURSE_PLUS_EXAM)
     */
    List<ExamAssignment> findByUserIdAndCertificationIdAndApplicationType(
            String userId,
            String certificationId,
            ApplicationType applicationType);

    /**
     * Busca aplicações com filtros e fetch joins para evitar LazyInitializationException
     */
    @Query("SELECT a FROM ExamAssignment a " +
           "LEFT JOIN FETCH a.user u " +
           "LEFT JOIN FETCH u.profile " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.session s " +
           "LEFT JOIN FETCH s.certification " +
           "WHERE (:status IS NULL OR a.status = :status) " +
           "AND (:paymentStatus IS NULL OR a.paymentStatus = :paymentStatus) " +
           "AND (:certificationId IS NULL OR a.certification.id = :certificationId) " +
           "AND (:applicationType IS NULL OR a.applicationType = :applicationType) " +
           "AND (:userId IS NULL OR a.user.id = :userId)")
    Page<ExamAssignment> searchApplicationsWithFetchJoins(
            @Param("status") ExamAssignmentStatus status,
            @Param("paymentStatus") PaymentStatus paymentStatus,
            @Param("certificationId") String certificationId,
            @Param("applicationType") ApplicationType applicationType,
            @Param("userId") String userId,
            Pageable pageable);

       @Query("SELECT DISTINCT a FROM ExamAssignment a " +
           "JOIN FETCH a.session s " +
           "JOIN FETCH s.certification " +
           "WHERE a.user.id = :userId " +
           "AND a.status IN :statuses " +
           "AND s.status = :sessionStatus " +
           "AND (s.scheduledDate IS NULL OR s.scheduledDate >= :from)")
    List<ExamAssignment> findUpcomingAssignmentsForUser(
            @Param("userId") String userId,
            @Param("statuses") Collection<ExamAssignmentStatus> statuses,
            @Param("sessionStatus") ExamSessionStatus sessionStatus,
            @Param("from") OffsetDateTime from);
}