package com.example.portal.exam.repository;

import com.example.portal.exam.AttemptStatus;
import java.time.LocalDate;
import java.util.Map;

/**
 * Interface de extensão para métodos personalizados do AttemptRepository
 */
public interface AttemptRepositoryCustom {
    
    /**
     * Conta usuários distintos com tentativas aprovadas
     * @param status Status da tentativa
     * @param passed Indicador se a tentativa foi aprovada
     * @return Número de usuários distintos com tentativas aprovadas
     */
    long countDistinctUsersByStatusAndPassed(AttemptStatus status, boolean passed);

    /**
     * Conta tentativas aprovadas entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Número de tentativas aprovadas no período
     */
    long countPassedAttemptsByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Conta tentativas reprovadas entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Número de tentativas reprovadas no período
     */
    long countFailedAttemptsByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Calcula a média de pontuação entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Média de pontuação no período
     */
    double calculateAverageScoreByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Calcula a taxa de aprovação por domínio
     * @return Mapa de taxas de aprovação por domínio
     */
    Map<String, Double> calculatePassRateByDomain();
}