package com.example.portal.exam.repository;

import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.portal.certification.Certification;
import com.example.portal.exam.ExamSession;
import com.example.portal.exam.ExamSessionStatus;
import com.example.portal.exam.ExamTemplate;

/**
 * Repositório para operações de CRUD e consultas personalizadas em sessões de exame
 */
@Repository
public interface ExamSessionRepository extends JpaRepository<ExamSession, String>, ExamSessionRepositoryCustom {
    
    /**
     * Busca sessões por certificação e status
     */
    List<ExamSession> findByCertificationAndStatus(Certification certification, ExamSessionStatus status);
    
    /**
     * Busca sessões por template e status
     */
    List<ExamSession> findByTemplateAndStatus(ExamTemplate template, ExamSessionStatus status);
    
    /**
     * Busca sessões on-demand ativas
     */
    List<ExamSession> findByOnDemandTrueAndStatus(ExamSessionStatus status);
    
    /**
     * Busca sessões on-demand ativas por certificação
     */
    List<ExamSession> findByCertificationAndOnDemandTrueAndStatus(
            Certification certification, 
            ExamSessionStatus status);
    
    /**
     * Busca sessões paginadas por certificação com relações carregadas (fetch join)
     */
    @Query(value = "SELECT s FROM ExamSession s " +
           "LEFT JOIN FETCH s.certification " +
           "LEFT JOIN FETCH s.template " +
           "WHERE s.certification = :certification",
           countQuery = "SELECT COUNT(s) FROM ExamSession s WHERE s.certification = :certification")
    Page<ExamSession> findByCertificationWithRelations(
            @Param("certification") Certification certification,
            Pageable pageable);
    
    /**
     * Busca sessões futuras (agendadas após a data atual)
     */
    @Query("SELECT s FROM ExamSession s WHERE s.scheduledDate > :now " +
           "AND s.status = :status ORDER BY s.scheduledDate ASC")
    List<ExamSession> findFutureSessions(
           @Param("now") OffsetDateTime now, 
            @Param("status") ExamSessionStatus status);
    
    /**
     * Busca sessões que precisam ter seu status atualizado
     * (sessões agendadas que já passaram da data)
     */
    @Query("SELECT s FROM ExamSession s WHERE s.status = :currentStatus " +
           "AND s.scheduledDate < :now")
    List<ExamSession> findSessionsToUpdate(
           @Param("now") OffsetDateTime now, 
            @Param("currentStatus") ExamSessionStatus currentStatus);
    
    /**
     * Busca sessões paginadas por status
     */
    Page<ExamSession> findByStatus(ExamSessionStatus status, Pageable pageable);
    
    /**
     * Busca todas as sessões por status (sem paginação)
     */
    List<ExamSession> findByStatus(ExamSessionStatus status);
    
    /**
     * Busca sessões paginadas por certificação
     */
    Page<ExamSession> findByCertification(Certification certification, Pageable pageable);
    
    /**
     * Busca todas as sessões com relações carregadas (fetch join)
     * Carrega Certification e Template de forma eager para evitar LazyInitializationException
     */
    @Query(value = "SELECT s FROM ExamSession s " +
           "LEFT JOIN FETCH s.certification " +
           "LEFT JOIN FETCH s.template",
           countQuery = "SELECT COUNT(s) FROM ExamSession s")
    Page<ExamSession> findAllWithRelations(Pageable pageable);
    
    /**
     * Busca sessões por status com relações carregadas (fetch join)
     */
    @Query(value = "SELECT s FROM ExamSession s " +
           "LEFT JOIN FETCH s.certification " +
           "LEFT JOIN FETCH s.template " +
           "WHERE s.status = :status",
           countQuery = "SELECT COUNT(s) FROM ExamSession s WHERE s.status = :status")
    Page<ExamSession> findByStatusWithRelations(
            @Param("status") ExamSessionStatus status, 
            Pageable pageable);
    
    /**
     * Busca sessões futuras com relações carregadas (fetch join)
     * Para uso em dashboards e listagens que precisam acessar certification
     */
    @Query("SELECT s FROM ExamSession s " +
           "LEFT JOIN FETCH s.certification " +
           "LEFT JOIN FETCH s.template " +
           "WHERE s.scheduledDate > :now " +
           "AND s.status = :status " +
           "ORDER BY s.scheduledDate ASC")
    List<ExamSession> findFutureSessionsWithRelations(
           @Param("now") OffsetDateTime now, 
            @Param("status") ExamSessionStatus status);
    
    /**
     * Conta sessões por certificação e status
     */
    long countByCertificationAndStatus(Certification certification, ExamSessionStatus status);
    
    /**
     * Conta sessões pelo ID da certificação associada ao template
     */
    @Query("SELECT COUNT(s) FROM ExamSession s WHERE s.template.certification.id = :certificationId")
    long countByTemplateCertificationId(@Param("certificationId") String certificationId);
    
    /**
     * Busca sessões on-demand ativas por certificação
     * @param certification A certificação para buscar sessões on-demand
     * @return A primeira sessão on-demand ativa encontrada ou null
     */
    @Query("SELECT s FROM ExamSession s WHERE s.certification = :certification " +
           "AND s.onDemand = true AND s.status = 'ACTIVE' " +
           "ORDER BY s.createdAt DESC")
    ExamSession findActiveOnDemandSessionsByCertification(@Param("certification") Certification certification);
    
    /**
     * Busca sessões on-demand ativas com relações carregadas (fetch join)
     */
    @Query("SELECT s FROM ExamSession s " +
           "LEFT JOIN FETCH s.certification " +
           "LEFT JOIN FETCH s.template " +
           "WHERE s.onDemand = true AND s.status = :status")
    List<ExamSession> findByOnDemandTrueAndStatusWithRelations(@Param("status") ExamSessionStatus status);
    
    /**
     * Busca sessões on-demand ativas por certificação com relações carregadas (fetch join)
     */
    @Query("SELECT s FROM ExamSession s " +
           "LEFT JOIN FETCH s.certification " +
           "LEFT JOIN FETCH s.template " +
           "WHERE s.certification = :certification " +
           "AND s.onDemand = true AND s.status = :status")
    List<ExamSession> findByCertificationAndOnDemandTrueAndStatusWithRelations(
            @Param("certification") Certification certification,
            @Param("status") ExamSessionStatus status);
}