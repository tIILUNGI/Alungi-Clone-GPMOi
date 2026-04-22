package com.example.portal.certificate.repository;

import java.time.LocalDate;
import java.util.Map;

/**
 * Interface de extensão para métodos personalizados do CertificateRepository
 */
public interface CertificateRepositoryCustom {

    /**
     * Conta certificados emitidos entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Número de certificados emitidos no período
     */
    long countByIssueDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Conta certificados ativos
     * @return Número de certificados ativos
     */
    long countActiveCertificates();
    
    /**
     * Conta certificados expirados
     * @return Número de certificados expirados
     */
    long countExpiredCertificates();
    
    /**
     * Conta certificados revogados
     * @return Número de certificados revogados
     */
    long countRevokedCertificates();
    
    /**
     * Conta certificados por data de emissão entre um período
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa de certificados por data
     */
    Map<LocalDate, Long> countCertificatesByIssueDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Conta certificados por mês entre um período
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa de certificados por mês
     */
    Map<String, Long> countCertificatesByMonthBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Conta certificados por certificação
     * @return Mapa de certificados por certificação
     */
    Map<String, Long> countCertificatesByCertification();
    
    /**
     * Conta certificados por nível
     * @return Mapa de certificados por nível
     */
    Map<String, Long> countCertificatesByLevel();
}