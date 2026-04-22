package com.example.portal.certificate.repository;

import com.example.portal.certificate.Certificate;
import com.example.portal.certificate.CertificateStatus;
import com.example.portal.certification.Certification;
import com.example.portal.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repositório para operações de CRUD e consultas personalizadas em certificados
 */
@Repository
public interface CertificateRepository extends JpaRepository<Certificate, String>, CertificateRepositoryCustom {
    
    /**
     * Busca certificados por usuário
     */
    List<Certificate> findByUser(User user);
    
    /**
     * Busca certificados por usuário e status
     */
    List<Certificate> findByUserAndStatus(User user, CertificateStatus status);
    
    /**
     * Busca certificados por usuário, certificação e status
     */
    List<Certificate> findByUserAndCertificationAndStatus(
            User user, 
            Certification certification, 
            CertificateStatus status);
    
    /**
     * Busca certificado por número de série
     */
    Optional<Certificate> findBySerialNumber(String serialNumber);
    
    /**
     * Busca certificado por código de verificação
     */
    Optional<Certificate> findByVerificationCode(String verificationCode);
    
    /**
     * Busca certificados por certificação
     */
    List<Certificate> findByCertification(Certification certification);
    
    /**
     * Busca certificados por certificação e status
     */
    List<Certificate> findByCertificationAndStatus(Certification certification, CertificateStatus status);
    
    /**
     * Busca certificados que estão próximos de expirar
     */
    @Query("SELECT c FROM Certificate c WHERE c.status = :status " +
           "AND c.expireDate BETWEEN :startDate AND :endDate")
    List<Certificate> findAboutToExpire(
            @Param("status") CertificateStatus status,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);
    
    /**
     * Busca certificados expirados que precisam ser atualizados
     */
    @Query("SELECT c FROM Certificate c WHERE c.status = :currentStatus " +
           "AND c.expireDate < :today")
    List<Certificate> findExpired(
            @Param("currentStatus") CertificateStatus currentStatus,
            @Param("today") LocalDate today);
    
    /**
     * Busca certificados paginados por usuário
     */
    Page<Certificate> findByUser(User user, Pageable pageable);
    
    /**
     * Busca certificados paginados por status
     */
    Page<Certificate> findByStatus(CertificateStatus status, Pageable pageable);
    
    /**
     * Busca certificados paginados por certificação
     */
    Page<Certificate> findByCertification(Certification certification, Pageable pageable);
    
    /**
     * Conta certificados por usuário e status
     */
    long countByUserAndStatus(User user, CertificateStatus status);
    
    /**
     * Conta certificados por certificação e status
     */
    long countByCertificationAndStatus(Certification certification, CertificateStatus status);
    
    /**
     * Verifica se existe algum certificado ativo para usuário e certificação
     */
    boolean existsByUserAndCertificationAndStatus(User user, Certification certification, CertificateStatus status);

        /**
         * Busca o certificado mais recente associado a uma tentativa específica
         */
        Optional<Certificate> findFirstByAttempt_IdOrderByIssueDateDesc(String attemptId);
    
    /**
     * Verifica se existe algum certificado válido para usuário e certificação (não expirado)
     */
    boolean existsByUserAndCertificationAndStatusAndExpireDateAfter(
            User user, 
            Certification certification, 
            CertificateStatus status, 
            LocalDate date);
            
    /**
     * Conta certificados emitidos num período específico
     */
    @Query("SELECT COUNT(c) FROM Certificate c WHERE c.issueDate BETWEEN :startDate AND :endDate")
    long countByIssueDateBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    /**
     * Encontra certificados que vão expirar dentro de um período específico
     */
    @Query("SELECT c FROM Certificate c WHERE c.status = 'ACTIVE' AND c.expireDate BETWEEN :startDate AND :endDate")
    List<Certificate> findExpiringCertificates(
            @Param("startDate") LocalDate startDate, 
            @Param("endDate") LocalDate endDate);
}