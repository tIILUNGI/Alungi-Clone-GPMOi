<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Loading State -->
    <div v-if="loading" class="flex flex-col items-center justify-center py-20">
      <LoadingSpinner />
      <h2 class="mt-6 text-xl font-semibold text-gray-900 dark:text-white">
        {{ t('simulator.loadingResult') }}
      </h2>
      <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
        {{ t('common.pleaseWait') }}
      </p>
    </div>

    <!-- Error State -->
    <div v-else-if="error" class="card p-12">
      <EmptyState
        :title="t('common.error')"
        :message="error"
        icon="error"
      >
        <button @click="router.push('/app/simulator')" class="btn btn-primary">
          {{ t('simulator.backToList') }}
        </button>
      </EmptyState>
    </div>

    <!-- Result Content -->
    <div v-else-if="result" class="space-y-6">
      <!-- Header with Pass/Fail Status -->
      <div class="card p-8">
        <div class="text-center">
          <div class="mx-auto h-20 w-20 rounded-full flex items-center justify-center"
               :class="result.passed ? 'bg-green-100 dark:bg-green-900/20' : 'bg-red-100 dark:bg-red-900/20'">
            <svg class="h-10 w-10" :class="result.passed ? 'text-green-600 dark:text-green-400' : 'text-red-600 dark:text-red-400'"
                 fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path v-if="result.passed" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
              <path v-else stroke-linecap="round" stroke-linejoin="round" stroke-width="2" 
                    d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <h1 class="mt-6 text-3xl font-bold" :class="result.passed ? 'text-green-600 dark:text-green-400' : 'text-red-600 dark:text-red-400'">
            {{ result.passed ? t('simulator.passedTitle', 'Aprovado!') : t('simulator.failedTitle', 'Não Aprovado') }}
          </h1>
          <p class="mt-2 text-lg text-gray-600 dark:text-gray-400">{{ result.feedbackMessage }}</p>
        </div>

        <!-- Score Display -->
        <div class="mt-8 bg-gradient-to-br from-brand-primary/5 to-brand-primary/10 dark:from-brand-primary/10 dark:to-brand-primary/20 rounded-xl p-8">
          <div class="text-center">
            <p class="text-sm font-medium text-gray-600 dark:text-gray-400 mb-2">{{ t('simulator.yourScore', 'Sua Pontuação') }}</p>
            <p class="text-6xl font-bold text-brand-primary mb-2">{{ formatScore(result.score) }}%</p>
            <p class="text-sm text-gray-500 dark:text-gray-500">
              {{ t('simulator.passingScore', 'Nota de Aprovação') }}: {{ formatScore(result.passingScore) }}%
            </p>
          </div>
        </div>
      </div>

      <!-- Statistics Overview -->
      <div class="grid grid-cols-1 md:grid-cols-4 gap-6">
        <StatsCard
          :value="result.totalQuestions"
          :label="t('simulator.totalQuestions', 'Total')"
          :description="t('simulator.totalQuestionsDesc', 'Total questions')"
          :icon-component="DocumentTextIcon"
          variant="primary"
        />

        <StatsCard
          :value="result.correctQuestions"
          :label="t('simulator.correct', 'Corretas')"
          :description="t('simulator.correctDesc', 'Correct answers')"
          :icon-component="CheckCircleIcon"
          variant="success"
        />

        <StatsCard
          :value="result.incorrectQuestions"
          :label="t('simulator.incorrect', 'Incorretas')"
          :description="t('simulator.incorrectDesc', 'Incorrect answers')"
          :icon-component="XCircleIcon"
          variant="danger"
        />

        <StatsCard
          :value="result.unansweredQuestions"
          :label="t('simulator.unanswered', 'Não Respondidas')"
          :description="t('simulator.unansweredDesc', 'Unanswered questions')"
          :icon-component="QuestionMarkCircleIcon"
          variant="warning"
        />
      </div>

      <!-- Performance by Domain -->
      <div v-if="domainScoresArray.length > 0" class="card">
        <div class="p-6 border-b border-gray-200 dark:border-gray-700">
          <h2 class="text-xl font-semibold text-gray-900 dark:text-white flex items-center gap-2">
            <svg class="h-6 w-6 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
            </svg>
            {{ t('simulator.performanceByDomain', 'Desempenho por Domínio') }}
          </h2>
        </div>
        <div class="p-6 space-y-4">
          <div v-for="domain in domainScoresArray" :key="domain.domainName" class="space-y-2">
            <div class="flex items-center justify-between">
              <span class="text-sm font-medium text-gray-900 dark:text-white">{{ domain.domainName }}</span>
              <span class="text-sm font-semibold" :class="getPercentageColor(domain.percentage)">
                {{ domain.correctCount }}/{{ domain.totalCount }} ({{ formatScore(domain.percentage) }}%)
              </span>
            </div>
            <div class="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2.5">
              <div class="h-2.5 rounded-full transition-all duration-500" 
                   :class="getPercentageBarColor(domain.percentage)"
                   :style="{ width: `${domain.percentage}%` }"></div>
            </div>
          </div>
        </div>
      </div>

      <!-- Actions -->
      <div class="flex flex-col sm:flex-row gap-4 justify-center">
        <button @click="router.push('/app/simulator')" class="btn btn-primary">
          {{ t('simulator.backToList', 'Voltar para Simulações') }}
        </button>
        <button @click="router.push(`/app/certifications/${result.certificationId || ''}`)" class="btn btn-secondary">
          {{ t('simulator.viewCertification', 'Ver Certificação') }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import api from '@/services/api'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import EmptyState from '@/components/EmptyState.vue'
import StatsCard from '@/components/StatsCard.vue'
import { 
  DocumentTextIcon, 
  CheckCircleIcon, 
  XCircleIcon, 
  QuestionMarkCircleIcon 
} from '@heroicons/vue/24/outline'

const route = useRoute()
const router = useRouter()
const { t } = useI18n()

const loading = ref(true)
const error = ref(null)
const result = ref(null)

const formatScore = (score) => {
  if (score === null || score === undefined || isNaN(score)) return '0.0'
  return Number(score).toFixed(1)
}

const domainScoresArray = computed(() => {
  if (!result.value?.domainScores) return []
  return Object.values(result.value.domainScores)
    .sort((a, b) => b.percentage - a.percentage)
})

const getPercentageColor = (percentage) => {
  if (percentage >= 70) return 'text-green-600 dark:text-green-400'
  if (percentage >= 50) return 'text-yellow-600 dark:text-yellow-400'
  return 'text-red-600 dark:text-red-400'
}

const getPercentageBarColor = (percentage) => {
  if (percentage >= 70) return 'bg-green-500'
  if (percentage >= 50) return 'bg-yellow-500'
  return 'bg-red-500'
}

const loadResult = async () => {
  try {
    loading.value = true
    error.value = null
    const attemptId = route.params.id
    
    // First check if attempt is graded
    const attemptSummary = await api.getAttemptById(attemptId)
    
    if (attemptSummary.status !== 'GRADED') {
      error.value = t('simulator.notGraded', 'Esta tentativa ainda não foi avaliada.')
      return
    }
    
    // Load detailed result
    const resultData = await api.getAttemptResult(attemptId)
    result.value = resultData
  } catch (err) {
    console.error('Erro ao carregar resultado:', err)
    error.value = err.response?.data?.message || t('simulator.loadError', 'Erro ao carregar resultado')
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadResult()
})
</script>

