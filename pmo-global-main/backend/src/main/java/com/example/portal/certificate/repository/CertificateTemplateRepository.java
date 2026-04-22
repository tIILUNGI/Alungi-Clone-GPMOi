package com.example.portal.certificate.repository;

import com.example.portal.certificate.CertificateTemplate;
import com.example.portal.certification.Certification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório para operações de CRUD e consultas personalizadas em modelos de certificado
 */
@Repository
public interface CertificateTemplateRepository extends JpaRepository<CertificateTemplate, String> {
    
    /**
     * Busca templates por certificação
     */
        @EntityGraph(attributePaths = "certification")
        List<CertificateTemplate> findByCertification(Certification certification);
    
    /**
     * Busca templates ativos por certificação
     */
        @EntityGraph(attributePaths = "certification")
        List<CertificateTemplate> findByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Busca template ativo por certificação e nome
     */
    Optional<CertificateTemplate> findByCertificationAndNameAndActiveTrue(
            Certification certification,
            String name);
    
    /**
     * Busca o template ativo mais recente para uma certificação
     */
    @Query("SELECT t FROM CertificateTemplate t WHERE t.certification = :certification " +
           "AND t.active = true ORDER BY t.createdAt DESC")
    List<CertificateTemplate> findLatestActiveByCertification(
            @Param("certification") Certification certification);
    
    /**
     * Conta templates ativos por certificação
     */
    long countByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Verifica se existe algum template ativo para a certificação
     */
    boolean existsByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Busca o primeiro template ativo para uma certificação, ordenado por data de criação decrescente
     */
        @EntityGraph(attributePaths = "certification")
        Optional<CertificateTemplate> findFirstByCertificationAndActiveTrueOrderByCreatedAtDesc(Certification certification);

        /**
         * Busca todos os templates carregando a certificação associada
         */
        @EntityGraph(attributePaths = "certification")
        @Query("SELECT t FROM CertificateTemplate t")
        List<CertificateTemplate> findAllWithCertification();

        /**
         * Busca template por id carregando a certificação associada
         */
        @EntityGraph(attributePaths = "certification")
        @Query("SELECT t FROM CertificateTemplate t WHERE t.id = :id")
        Optional<CertificateTemplate> findByIdWithCertification(@Param("id") String id);
}