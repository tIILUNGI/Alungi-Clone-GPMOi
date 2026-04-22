package com.example.portal.exam.repository;

import com.example.portal.certification.Certification;
import com.example.portal.exam.ExamTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório para operações de CRUD e consultas personalizadas em templates de exame
 */
@Repository
public interface ExamTemplateRepository extends JpaRepository<ExamTemplate, String> {

    /**
     * Busca todos os templates carregando certificações para evitar problemas de inicialização tardia
     */
    @Override
    @EntityGraph(attributePaths = "certification")
    @NonNull
    Page<ExamTemplate> findAll(@NonNull Pageable pageable);

    /**
     * Busca todos os templates carregando certificações para evitar lazy loading fora da sessão
     */
    @Override
    @EntityGraph(attributePaths = "certification")
    @NonNull
    List<ExamTemplate> findAll();

    /**
     * Busca template por id garantindo carregamento da certificação associada
     */
    @Override
    @EntityGraph(attributePaths = "certification")
    @NonNull
    Optional<ExamTemplate> findById(@NonNull String id);
    
    /**
     * Busca templates ativos por certificação
     */
    @EntityGraph(attributePaths = "certification")
    List<ExamTemplate> findByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Busca template ativo por certificação e número de versão
     */
    @EntityGraph(attributePaths = "certification")
    Optional<ExamTemplate> findByCertificationAndVersionNumberAndActiveTrue(
            Certification certification, 
            String versionNumber);
    
    /**
     * Busca o template ativo mais recente para uma certificação
     */
    @Query("SELECT t FROM ExamTemplate t JOIN FETCH t.certification WHERE t.certification = :certification " +
           "AND t.active = true ORDER BY t.createdAt DESC")
    List<ExamTemplate> findLatestActiveByCertification(@Param("certification") Certification certification);
    
    /**
     * Conta o número de templates ativos por certificação
     */
    long countByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Verifica se existe algum template ativo para a certificação
     */
    boolean existsByCertificationAndActiveTrue(Certification certification);
    
    /**
     * Busca template ativo por ID da certificação
     * Útil quando temos apenas o ID e não a entidade Certification completa
     */
    @Query("SELECT t FROM ExamTemplate t JOIN FETCH t.certification c " +
           "WHERE c.id = :certificationId AND t.active = true " +
           "ORDER BY t.createdAt DESC")
    Optional<ExamTemplate> findActiveByCertificationId(@Param("certificationId") String certificationId);
}