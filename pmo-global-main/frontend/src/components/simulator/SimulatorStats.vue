<template>
  <div class="grid gap-6 md:grid-cols-4">
    <!-- Loading Skeletons -->
    <template v-if="loading">
      <StatsCardSkeleton v-for="i in 4" :key="i" />
    </template>

    <!-- Actual Stats -->
    <template v-else>
      <StatsCard
        :value="stats.totalAttempts"
        :label="t('simulator.stats.totalAttempts')"
        :description="t('simulator.stats.totalAttemptsDesc')"
        variant="primary"
        :icon-component="CheckIcon"
      />
      
      <StatsCard
        :value="stats.averageScore"
        :label="t('simulator.stats.averageScore')"
        :description="t('simulator.stats.averageScoreDesc')"
        suffix="%"
        variant="secondary"
        :progress="stats.averageScore"
        :icon-component="ChartBarIcon"
      />
      
      <StatsCard
        :value="stats.totalPassed"
        :label="t('simulator.stats.totalPassed')"
        :description="t('simulator.stats.totalPassedDesc')"
        variant="success"
        :icon-component="CheckCircleIcon"
      />
      
      <StatsCard
        :value="stats.totalFailed"
        :label="t('simulator.stats.totalFailed')"
        :description="t('simulator.stats.totalFailedDesc')"
        variant="danger"
        :icon-component="XCircleIcon"
      />
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import {
  CheckIcon,
  ChartBarIcon,
  CheckCircleIcon,
  XCircleIcon
} from '@heroicons/vue/24/outline'
import api from '@/services/api'

const { t } = useI18n()

// State
const loading = ref(true)
const stats = ref({
  totalAttempts: 0,
  averageScore: 0,
  totalPassed: 0,
  totalFailed: 0
})

// Methods
const loadStats = async () => {
  try {
    loading.value = true
    
    // Busca estatísticas diretamente do backend (cálculo feito no servidor)
    const statsData = await api.getSimulationStats()
    
    stats.value = {
      totalAttempts: statsData.totalAttempts || 0,
      averageScore: Math.round(statsData.averageScore || 0),
      totalPassed: statsData.totalPassed || 0,
      totalFailed: statsData.totalFailed || 0
    }
  } catch (error) {
    console.error('Error loading stats:', error)
    // Em caso de erro, manter valores zerados
    stats.value = {
      totalAttempts: 0,
      averageScore: 0,
      totalPassed: 0,
      totalFailed: 0
    }
  } finally {
    loading.value = false
  }
}

// Expor método para permitir atualização externa
defineExpose({
  loadStats
})

// Lifecycle
onMounted(() => {
  loadStats()
})
</script>
