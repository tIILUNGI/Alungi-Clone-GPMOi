package com.example.portal.exam.repository;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.portal.exam.ExamSession;
import com.example.portal.exam.ExamSessionStatus;

/**
 * Interface de extensão para métodos personalizados do ExamSessionRepository
 */
public interface ExamSessionRepositoryCustom {

    /**
     * Conta exames entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Número de exames no período
     */
    long countByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Conta exames por data entre um período
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa de exames por data
     */
    Map<LocalDate, Long> countExamsByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Conta exames por certificação
     * @return Mapa de exames por certificação
     */
    Map<String, Long> countExamsByCertification();

    /**
     * Busca sessões com filtros e paginação
     * @param status status opcional para filtrar
     * @param certificationId certificação opcional
     * @param search termo de busca opcional
     * @param pageable informações de paginação e ordenação
     * @return página contendo as sessões encontradas
     */
    Page<ExamSession> searchSessions(ExamSessionStatus status, String certificationId, String search, Pageable pageable);
}