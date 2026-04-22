package com.example.portal.admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.portal.admin.entity.FilterPreset;

/**
 * Repositório para presets de filtros
 */
@Repository
public interface FilterPresetRepository extends JpaRepository<FilterPreset, String> {

    /**
     * Remove o sinalizador de default de todos os presets
     */
    @Modifying
    @Query("UPDATE FilterPreset fp SET fp.isDefault = false")
    void unsetAllDefaultPresets();
    
    /**
     * Encontra o preset padrão
     * @return O preset padrão, se existir
     */
    FilterPreset findByIsDefaultTrue();
}