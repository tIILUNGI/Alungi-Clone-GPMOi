package com.example.portal.exam.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.portal.exam.ExamAssignment;
import com.example.portal.exam.dto.ExamApplicationSearchRequest;

/**
 * Interface de extensão para métodos personalizados do ExamAssignmentRepository
 */
public interface ExamAssignmentRepositoryCustom {

    /**
     * Busca com múltiplos filtros para administradores
     * @param request Critérios de busca
     * @param pageable Configuração de paginação
     * @return Página de atribuições de exame
     */
    Page<ExamAssignment> findByMultipleCriteria(ExamApplicationSearchRequest request, Pageable pageable);

    /**
     * Conta aplicações pendentes
     * @return Número de aplicações pendentes
     */
    long countPendingApplications();
    
    /**
     * Conta pagamentos pendentes
     * @return Número de pagamentos pendentes
     */
    long countPendingPayments();
    
    /**
     * Calcula o valor total de pagamentos pendentes
     * @return Valor total pendente
     */
    BigDecimal calculatePendingPaymentsAmount();
    
    /**
     * Calcula a receita total
     * @return Receita total
     */
    BigDecimal calculateTotalRevenue();
    
    /**
     * Calcula a receita entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Receita no período
     */
    BigDecimal calculateRevenueByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Calcula a receita diária entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa de receitas por data
     */
    Map<LocalDate, BigDecimal> calculateRevenueByDateMap(LocalDate startDate, LocalDate endDate);
    
    /**
     * Calcula a receita mensal entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa de receitas por mês
     */
    Map<String, BigDecimal> calculateRevenueByMonthBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Calcula a receita por certificação
     * @return Mapa de receitas por certificação
     */
    Map<String, BigDecimal> calculateRevenueByCertification();
    
    /**
     * Calcula a receita por método de pagamento
     * @return Mapa de receitas por método de pagamento
     */
    Map<String, BigDecimal> calculateRevenueByPaymentMethod();
}