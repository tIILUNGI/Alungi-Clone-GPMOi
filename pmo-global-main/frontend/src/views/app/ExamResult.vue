<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <div v-if="loading || pending" class="flex flex-col items-center justify-center py-20 text-center">
      <LoadingSpinner class="w-12 h-12" />
      <h2 class="mt-6 text-xl font-semibold text-gray-900 dark:text-white">
        {{ loadingTitle }}
      </h2>
      <p class="mt-2 text-sm text-gray-600 dark:text-gray-400 max-w-xl">
        {{ loadingSubtitle }}
      </p>
    </div>

    <div v-else-if="error" class="card p-12">
      <EmptyState
        :title="t('common.error', 'An error occurred')"
        :message="error"
        icon="error"
      >
        <button @click="router.push({ name: 'exams' })" class="btn btn-primary">
          {{ t('examResult.backToExams', 'Back to my exams') }}
        </button>
      </EmptyState>
    </div>

    <div v-else-if="result" class="space-y-6">
      <div class="card p-8">
        <div class="text-center">
          <div
            class="mx-auto h-20 w-20 rounded-full flex items-center justify-center"
            :class="result.passed ? 'bg-green-100 dark:bg-green-900/20' : 'bg-red-100 dark:bg-red-900/20'"
          >
            <svg
              class="h-10 w-10"
              :class="result.passed ? 'text-green-600 dark:text-green-400' : 'text-red-600 dark:text-red-400'"
              fill="none"
              stroke="currentColor"
              viewBox="0 0 24 24"
            >
              <path
                v-if="result.passed"
                stroke-linecap="round"
                stroke-linejoin="round"
                stroke-width="2"
                d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"
              />
              <path
                v-else
                stroke-linecap="round"
                stroke-linejoin="round"
                stroke-width="2"
                d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z"
              />
            </svg>
          </div>
          <h1
            class="mt-6 text-3xl font-bold"
            :class="result.passed ? 'text-green-600 dark:text-green-400' : 'text-red-600 dark:text-red-400'"
          >
            {{ resultTitle }}
          </h1>
          <p class="mt-2 text-lg text-gray-600 dark:text-gray-400">
            {{ resultFeedback }}
          </p>
        </div>

        <div class="mt-8 bg-gradient-to-br from-brand-primary/5 to-brand-primary/10 dark:from-brand-primary/10 dark:to-brand-primary/20 rounded-xl p-8">
          <div class="text-center">
            <p class="text-sm font-medium text-gray-600 dark:text-gray-400 mb-2">
              {{ t('examResult.yourScore', 'Your score') }}
            </p>
            <p class="text-6xl font-bold text-brand-primary mb-2">{{ formatScore(result.score) }}%</p>
            <p class="text-sm text-gray-500 dark:text-gray-500">
              {{ t('examResult.passingScore', 'Passing score') }}: {{ formatScore(result.passingScore) }}%
            </p>
          </div>
        </div>
      </div>

      <div class="grid grid-cols-1 md:grid-cols-4 gap-6">
        <StatsCard
          :value="result.totalQuestions ?? result.questionCount ?? '-'"
          :label="t('examResult.totalQuestions', 'Questions')"
          :description="t('examResult.totalQuestionsDesc', 'Total answered')"
          :icon-component="DocumentTextIcon"
          variant="primary"
        />

        <StatsCard
          :value="result.correctQuestions ?? result.correct ?? '-'"
          :label="t('examResult.correct', 'Correct')"
          :description="t('examResult.correctDesc', 'Right answers')"
          :icon-component="CheckCircleIcon"
          variant="success"
        />

        <StatsCard
          :value="result.incorrectQuestions ?? result.incorrect ?? '-'"
          :label="t('examResult.incorrect', 'Incorrect')"
          :description="t('examResult.incorrectDesc', 'Wrong answers')"
          :icon-component="XCircleIcon"
          variant="danger"
        />

        <StatsCard
          :value="result.unansweredQuestions ?? result.unanswered ?? '-'"
          :label="t('examResult.unanswered', 'Unanswered')"
          :description="t('examResult.unansweredDesc', 'Pending questions')"
          :icon-component="QuestionMarkCircleIcon"
          variant="warning"
        />
      </div>

      <div v-if="domainScoresArray.length" class="card">
        <div class="p-6 border-b border-gray-200 dark:border-gray-700">
          <h2 class="text-xl font-semibold text-gray-900 dark:text-white flex items-center gap-2">
            <svg class="h-6 w-6 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
            </svg>
            {{ t('examResult.performanceByDomain', 'Performance by domain') }}
          </h2>
        </div>
        <div class="p-6 space-y-4">
          <div v-for="domain in domainScoresArray" :key="domainKey(domain)" class="space-y-2">
            <div class="flex items-center justify-between">
              <span class="text-sm font-medium text-gray-900 dark:text-white">{{ domainLabel(domain) }}</span>
              <span class="text-sm font-semibold" :class="getPercentageColor(domainPercentage(domain))">
                {{ domainCorrect(domain) }}/{{ domainTotal(domain) }} ({{ formatScore(domainPercentage(domain)) }}%)
              </span>
            </div>
            <div class="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2.5">
              <div
                class="h-2.5 rounded-full transition-all duration-500"
                :class="getPercentageBarColor(domainPercentage(domain))"
                :style="{ width: `${domainPercentage(domain)}%` }"
              ></div>
            </div>
          </div>
        </div>
      </div>

      <div class="flex flex-col sm:flex-row gap-4 justify-center">
        <button @click="router.push({ name: 'exams' })" class="btn btn-primary">
          {{ t('examResult.backToExams', 'Back to my exams') }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onBeforeUnmount } from 'vue'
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
const pending = ref(false)
const pendingReason = ref('')
const currentStatus = ref(null)

const MAX_POLL_ATTEMPTS = 12
const POLL_INTERVAL_MS = 5000
const awaitingStatuses = new Set(['IN_PROGRESS', 'SUBMITTED', 'EXPIRED'])

let pollAttempts = 0
let pollTimer = null

const loadingTitle = computed(() => pending.value
  ? t('examResult.pendingEvaluationTitle', 'We are finalizing your result...')
  : t('examResult.loading', 'Loading official exam result...')
)

const loadingSubtitle = computed(() => {
  if (pending.value) {
    return pendingReason.value && pendingReason.value.trim().length > 0
      ? pendingReason.value
      : t('examResult.pendingEvaluationMessage', 'We are finalizing the evaluation of your exam. This may take a moment.')
  }
  return t('common.pleaseWait', 'Please wait a moment.')
})

const formatScore = (score) => {
  if (score === null || score === undefined || Number.isNaN(Number(score))) return '0.0'
  return Number(score).toFixed(1)
}

const acceptableStatuses = new Set(['COMPLETED', 'GRADED'])

const clearPollTimer = () => {
  if (pollTimer) {
    clearTimeout(pollTimer)
    pollTimer = null
  }
}

const scheduleRetry = (backendMessage) => {
  pollAttempts += 1
  if (pollAttempts > MAX_POLL_ATTEMPTS) {
    clearPollTimer()
    pending.value = false
    loading.value = false
    error.value = t('examResult.loadTimeout', 'We are still finishing your evaluation. Please try again in a few minutes.')
    return
  }

  error.value = null
  pending.value = true
  pendingReason.value = backendMessage && backendMessage.trim().length > 0
    ? backendMessage
    : t('examResult.pendingEvaluationMessage', 'We are finalizing the evaluation of your exam. This may take a moment.')
  loading.value = true

  clearPollTimer()
  pollTimer = setTimeout(() => {
    loadResult(true)
  }, POLL_INTERVAL_MS)
}

const loadResult = async (isRetry = false) => {
  const attemptId = route.params.id
  if (!attemptId) {
    error.value = t('examResult.loadAttemptError', 'We could not identify the exam attempt.')
    loading.value = false
    return
  }

  if (!isRetry) {
    loading.value = true
    pending.value = false
    pendingReason.value = ''
    pollAttempts = 0
    clearPollTimer()
  }

  error.value = null

  let attemptSummary
  try {
    attemptSummary = await api.getAttemptById(attemptId)
    currentStatus.value = attemptSummary.status
  } catch (err) {
    console.error('Erro ao carregar tentativa do exame:', err)
    clearPollTimer()
    pending.value = false
    loading.value = false
    pollAttempts = 0
    error.value = err.response?.data?.message || t('examResult.loadError', "We couldn't load the exam result.")
    return
  }

  if (!acceptableStatuses.has(currentStatus.value)) {
    if (awaitingStatuses.has(currentStatus.value)) {
      scheduleRetry()
      return
    }

    clearPollTimer()
    pending.value = false
    loading.value = false
    pollAttempts = 0
    error.value = t('examResult.notAvailable', 'The result is not available yet for this exam.')
    return
  }

  try {
    const resultData = await api.getAttemptResult(attemptId)
    result.value = {
      ...resultData,
      certificationId: resultData.certificationId || attemptSummary.certificationId,
      passed: Boolean(resultData.passed)
    }
    clearPollTimer()
    pending.value = false
    loading.value = false
    pollAttempts = 0
  } catch (err) {
    const statusCode = err.response?.status
    if ((statusCode === 400 || statusCode === 404) && awaitingStatuses.has(currentStatus.value)) {
      console.info('Resultado ainda não disponível. Tentativa será reavaliada automaticamente.', err.response?.data)
      scheduleRetry(err.response?.data?.message)
      return
    }

    console.error('Erro ao carregar resultado do exame:', err)
    clearPollTimer()
    pending.value = false
    loading.value = false
    pollAttempts = 0
    error.value = err.response?.data?.message || t('examResult.loadError', "We couldn't load the exam result.")
  }
}

const domainScoresArray = computed(() => {
  if (!result.value) return []
  const raw = result.value.domainScores || result.value.domains || []
  if (Array.isArray(raw)) return raw
  return Object.values(raw)
})

const domainKey = (domain) => domain.domainId || domain.domain || domain.domainName || JSON.stringify(domain)
const domainLabel = (domain) => domain.domainName || domain.domain || t('examResult.unknownDomain', 'Unknown domain')
const domainCorrect = (domain) => domain.correctCount ?? domain.correct ?? 0
const domainTotal = (domain) => domain.totalCount ?? domain.total ?? 0
const domainPercentage = (domain) => {
  const percent = domain.percentage ?? domain.percent
  if (percent !== undefined && percent !== null) return Number(percent)
  const total = domainTotal(domain)
  if (!total) return 0
  return Number(((domainCorrect(domain) / total) * 100).toFixed(1))
}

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

const resultTitle = computed(() => {
  if (!result.value) return ''
  return result.value.passed
    ? t('examResult.passedTitle', 'Congratulations, you passed!')
    : t('examResult.failedTitle', 'You did not pass this time')
})

const resultFeedback = computed(() => {
  if (!result.value) return ''
  const message = result.value.feedbackMessage
  if (message && message.trim().length > 0) return message
  if (result.value.passed) {
    return t('examResult.feedbackPassed', 'Excellent work! Review the breakdown below to celebrate your performance.')
  }
  return t('examResult.feedbackFailed', 'You did not reach the required score. Review the results to identify areas for improvement.')
})

onMounted(() => {
  loadResult()
})

onBeforeUnmount(() => {
  clearPollTimer()
})
</script>
