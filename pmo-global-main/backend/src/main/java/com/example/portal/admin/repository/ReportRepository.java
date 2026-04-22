package com.example.portal.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.portal.admin.entity.Report;

/**
 * Repositório para relatórios
 */
@Repository
public interface ReportRepository extends JpaRepository<Report, String> {

    /**
     * Encontra relatórios por status
     * @param status O status do relatório
     * @return Lista de relatórios com o status informado
     */
    List<Report> findByStatus(String status);
    
    /**
     * Encontra relatórios recorrentes
     * @return Lista de relatórios recorrentes
     */
    List<Report> findByScheduleRecurringTrue();
}