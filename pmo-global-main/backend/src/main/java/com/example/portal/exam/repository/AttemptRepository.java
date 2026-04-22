package com.example.portal.exam.repository;

import com.example.portal.certification.Certification;
import com.example.portal.exam.Attempt;
import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.AttemptType;
import com.example.portal.exam.ExamAssignment;
import com.example.portal.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositório para operações de CRUD e consultas personalizadas em tentativas de exame
 */
@Repository
public interface AttemptRepository extends JpaRepository<Attempt, String>, AttemptRepositoryCustom {
    
    /**
     * Busca tentativas por usuário
     */
    List<Attempt> findByUser(User user);
    
    /**
     * Busca tentativas por usuário e tipo
     */
    List<Attempt> findByUserAndAttemptType(User user, AttemptType attemptType);
    
    /**
     * Busca tentativas por usuário e certificação
     */
    List<Attempt> findByUserAndCertification(User user, Certification certification);
    
    /**
     * Busca tentativas por atribuição
     */
    List<Attempt> findByAssignment(ExamAssignment assignment);
    
    /**
     * Busca tentativas por usuário, certificação e tipo
     */
    List<Attempt> findByUserAndCertificationAndAttemptType(
            User user, 
            Certification certification, 
            AttemptType attemptType);
    
    /**
     * Busca tentativas por status
     */
    List<Attempt> findByStatus(AttemptStatus status);
    
    /**
     * Busca tentativas em andamento que podem ter expirado
     */
    @Query("SELECT a FROM Attempt a WHERE a.status = :status " +
           "AND a.expiryTime < :now")
    List<Attempt> findExpiredAttempts(
            @Param("status") AttemptStatus status,
            @Param("now") LocalDateTime now);
    
    /**
     * Busca tentativas expiradas com questões carregadas (fetch join)
     * Para processamento de expiração automática
     * Primeira query: carrega com selectedOptions
     */
    @Query("SELECT DISTINCT a FROM Attempt a " +
           "LEFT JOIN FETCH a.questions q " +
           "LEFT JOIN FETCH q.question qst " +
           "LEFT JOIN FETCH q.selectedOptions " +
           "WHERE a.status = :status AND a.expiryTime < :now")
    List<Attempt> findExpiredAttemptsWithQuestions(
            @Param("status") AttemptStatus status,
            @Param("now") LocalDateTime now);
    
    /**
     * Busca tentativas expiradas carregando opções das questions
     * Segunda query: carrega options das Questions
     * Nota: NÃO faz JOIN FETCH de a.questions para evitar MultipleBagFetchException
     * As questions já estão no cache da primeira query
     */
    @Query("SELECT DISTINCT q FROM AttemptQuestion q " +
           "JOIN FETCH q.question qst " +
           "JOIN FETCH qst.options " +
           "WHERE q.attempt.status = :status AND q.attempt.expiryTime < :now")
    List<com.example.portal.exam.AttemptQuestion> findExpiredAttemptsQuestionOptions(
            @Param("status") AttemptStatus status,
            @Param("now") LocalDateTime now);
    
    /**
     * Busca tentativas por status com questões carregadas (fetch join)
     * Primeira query: carrega com selectedOptions
     */
    @Query("SELECT DISTINCT a FROM Attempt a " +
           "LEFT JOIN FETCH a.questions q " +
           "LEFT JOIN FETCH q.question qst " +
           "LEFT JOIN FETCH q.selectedOptions " +
           "WHERE a.status = :status")
    List<Attempt> findByStatusWithQuestions(@Param("status") AttemptStatus status);
    
    /**
     * Busca tentativas por status carregando opções das questions
     * Segunda query: carrega options das Questions
     * Nota: NÃO faz JOIN FETCH de a.questions para evitar MultipleBagFetchException
     * As questions já estão no cache da primeira query
     */
    @Query("SELECT DISTINCT q FROM AttemptQuestion q " +
           "JOIN FETCH q.question qst " +
           "JOIN FETCH qst.options " +
           "WHERE q.attempt.status = :status")
    List<com.example.portal.exam.AttemptQuestion> findByStatusQuestionOptions(@Param("status") AttemptStatus status);
    
    /**
     * Busca tentativas paginadas por usuário
     */
    Page<Attempt> findByUser(User user, Pageable pageable);
    
    /**
     * Busca tentativas paginadas por certificação
     */
    Page<Attempt> findByCertification(Certification certification, Pageable pageable);
    
    /**
     * Busca tentativas paginadas por status
     */
    Page<Attempt> findByStatus(AttemptStatus status, Pageable pageable);
    
    /**
     * Busca tentativas paginadas por usuário e status
     */
    Page<Attempt> findByUserAndStatus(User user, AttemptStatus status, Pageable pageable);
    
    /**
     * Busca tentativas por usuário com relações carregadas (fetch join)
     * Carrega User, Certification e Assignment de forma eager para evitar LazyInitializationException
     */
    @Query(value = "SELECT a FROM Attempt a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.assignment " +
           "WHERE a.user = :user",
           countQuery = "SELECT COUNT(a) FROM Attempt a WHERE a.user = :user")
    Page<Attempt> findByUserWithRelations(@Param("user") User user, Pageable pageable);
    
    /**
     * Busca tentativas por usuário e tipo com relações carregadas (fetch join)
     * Carrega User, Certification e Assignment de forma eager para evitar LazyInitializationException
     */
    @Query(value = "SELECT a FROM Attempt a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.assignment " +
           "WHERE a.user = :user AND a.attemptType = :attemptType",
           countQuery = "SELECT COUNT(a) FROM Attempt a WHERE a.user = :user AND a.attemptType = :attemptType")
    Page<Attempt> findByUserAndAttemptTypeWithRelations(
            @Param("user") User user, 
            @Param("attemptType") AttemptType attemptType, 
            Pageable pageable);
    
    /**
     * Busca tentativas por certificação com relações carregadas (fetch join)
     */
    @Query(value = "SELECT a FROM Attempt a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.assignment " +
           "WHERE a.certification = :certification",
           countQuery = "SELECT COUNT(a) FROM Attempt a WHERE a.certification = :certification")
    Page<Attempt> findByCertificationWithRelations(
            @Param("certification") Certification certification, 
            Pageable pageable);
    
    /**
     * Busca tentativas por status com relações carregadas (fetch join)
     */
    @Query(value = "SELECT a FROM Attempt a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.assignment " +
           "WHERE a.status = :status",
           countQuery = "SELECT COUNT(a) FROM Attempt a WHERE a.status = :status")
    Page<Attempt> findByStatusWithRelations(@Param("status") AttemptStatus status, Pageable pageable);
    
    /**
     * Busca tentativa por ID com relações carregadas (fetch join)
     * Carrega User, Certification e Assignment de forma eager para evitar LazyInitializationException
     */
    @Query("SELECT a FROM Attempt a " +
           "LEFT JOIN FETCH a.user " +
           "LEFT JOIN FETCH a.certification " +
           "LEFT JOIN FETCH a.assignment " +
           "WHERE a.id = :id")
    java.util.Optional<Attempt> findByIdWithRelations(@Param("id") String id);
    
    /**
     * Busca tentativas aprovadas por usuário e certificação
     */
    @Query("SELECT a FROM Attempt a WHERE a.user = :user " +
           "AND a.certification = :certification " +
           "AND a.passed = true " +
           "AND a.status = 'GRADED'")
    List<Attempt> findPassedAttempts(
            @Param("user") User user,
            @Param("certification") Certification certification);
    
    /**
     * Busca a tentativa mais recente por usuário e certificação
     */
    @Query("SELECT a FROM Attempt a WHERE a.user = :user " +
           "AND a.certification = :certification " +
           "ORDER BY a.startTime DESC")
    List<Attempt> findLatestByUserAndCertification(
            @Param("user") User user,
            @Param("certification") Certification certification,
            Pageable pageable);
    
    /**
     * Conta tentativas por usuário e certificação
     */
    long countByUserAndCertification(User user, Certification certification);
    
    /**
     * Conta tentativas por usuário, certificação e status
     */
    long countByUserAndCertificationAndStatus(User user, Certification certification, AttemptStatus status);
    
    /**
     * Conta tentativas aprovadas
     */
    long countByStatusAndPassed(AttemptStatus status, boolean passed);
    
    /**
     * Busca tentativas por usuário, certificação e status
     */
    List<Attempt> findByUserAndCertificationAndStatus(
            User user,
            Certification certification,
            AttemptStatus status);
    
    /**
     * Conta tentativas por usuário, certificação e tipo
     */
    long countByUserAndCertificationAndAttemptType(
            User user,
            Certification certification,
            AttemptType attemptType);

    /**
     * Conta tentativas por atribuição e tipo de tentativa
     */
    long countByAssignmentAndAttemptType(
           ExamAssignment assignment,
           AttemptType attemptType);
            
    /**
     * Busca tentativas por usuário e certificação com paginação
     */
    Page<Attempt> findByUserAndCertification(User user, Certification certification, Pageable pageable);
            
    /**
     * Pesquisa avançada de tentativas com múltiplos filtros
     */
    @Query("SELECT a FROM Attempt a WHERE " +
           "(:userId IS NULL OR a.user.id = :userId) AND " +
           "(:certificationId IS NULL OR a.certification.id = :certificationId) AND " +
           "(:status IS NULL OR a.status = :status) AND " +
           "(:attemptType IS NULL OR a.attemptType = :attemptType) AND " +
           "(:passed IS NULL OR a.passed = :passed)")
    Page<Attempt> searchAttempts(
            @Param("userId") String userId,
            @Param("certificationId") String certificationId,
            @Param("status") AttemptStatus status,
            @Param("attemptType") AttemptType attemptType,
            @Param("passed") Boolean passed,
            Pageable pageable);
    
    /**
     * Busca um Attempt com suas questões carregadas (fetch join)
     * Para evitar LazyInitializationException ao acessar a coleção questions
     * Usa abordagem em duas etapas para evitar MultipleBagFetchException
     * Primeira query: carrega Attempt com questions e selectedOptions
     */
    @Query("SELECT DISTINCT a FROM Attempt a " +
           "LEFT JOIN FETCH a.questions q " +
           "LEFT JOIN FETCH q.question qst " +
           "LEFT JOIN FETCH q.selectedOptions " +
           "WHERE a.id = :attemptId")
    java.util.Optional<Attempt> findByIdWithQuestions(@Param("attemptId") String attemptId);
    
    /**
     * Busca AttemptQuestions carregando apenas as opções das questions
     * Segunda query: carrega as options das Questions para evitar MultipleBagFetchException
     * Nota: NÃO faz JOIN FETCH de a.questions para evitar MultipleBagFetchException
     * As questions já estão no cache da primeira query
     */
    @Query("SELECT DISTINCT q FROM AttemptQuestion q " +
           "JOIN FETCH q.question qst " +
           "JOIN FETCH qst.options " +
           "WHERE q.attempt.id = :attemptId")
    List<com.example.portal.exam.AttemptQuestion> findAttemptQuestionOptions(@Param("attemptId") String attemptId);
    
    /**
     * Verifica se uma questão foi usada em algum exame
     */
    @Query("SELECT COUNT(aq) > 0 FROM AttemptQuestion aq " +
           "WHERE aq.question.id = :questionId")
    boolean existsByQuestionId(@Param("questionId") String questionId);
}