<template>
  <Modal
    v-model="isOpen"
    :title="t('simulator.practiceHistory')"
    size="xl"
  >
    <div class="space-y-6">
      <!-- Cabeçalho com estatísticas gerais -->
      <div class="grid grid-cols-1 md:grid-cols-4 gap-4 p-4 bg-gray-50 dark:bg-gray-800/50 rounded-lg">
        <div class="text-center">
          <div class="text-2xl font-bold text-brand-primary">{{ stats.total }}</div>
          <div class="text-xs text-gray-600 dark:text-gray-400">{{ t('simulator.history.totalAttempts') }}</div>
        </div>
        <div class="text-center">
          <div class="text-2xl font-bold text-emerald-600">{{ stats.passed }}</div>
          <div class="text-xs text-gray-600 dark:text-gray-400">{{ t('simulator.history.passed') }}</div>
        </div>
        <div class="text-center">
          <div class="text-2xl font-bold text-red-600">{{ stats.failed }}</div>
          <div class="text-xs text-gray-600 dark:text-gray-400">{{ t('simulator.history.failed') }}</div>
        </div>
        <div class="text-center">
          <div class="text-2xl font-bold text-blue-600">{{ stats.avgScore }}%</div>
          <div class="text-xs text-gray-600 dark:text-gray-400">{{ t('simulator.history.avgScore') }}</div>
        </div>
      </div>

      <!-- Loading State -->
      <div v-if="loading" class="flex items-center justify-center py-12">
        <LoadingSpinner size="lg" />
      </div>

      <!-- Empty State -->
      <div
        v-else-if="!loading && attempts.length === 0"
        class="text-center py-12 px-6"
      >
        <!-- Ícone animado -->
        <div class="inline-flex items-center justify-center w-24 h-24 rounded-full bg-gradient-to-br from-brand-primary/10 to-brand-secondary/10 mb-6">
          <svg class="w-12 h-12 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-3 7h3m-3 4h3m-6-4h.01M9 16h.01" />
          </svg>
        </div>

        <!-- Título e descrição -->
        <h3 class="text-xl font-semibold text-gray-900 dark:text-white mb-2">
          {{ t('simulator.history.noHistory') }}
        </h3>
        <p class="text-gray-600 dark:text-gray-400 mb-8 max-w-md mx-auto">
          {{ t('simulator.history.noHistoryDesc') }}
        </p>

        <!-- Benefícios de praticar -->
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4 mb-8 max-w-2xl mx-auto">
          <div class="p-4 rounded-lg bg-blue-50 dark:bg-blue-900/10 border border-blue-100 dark:border-blue-900/30">
            <div class="inline-flex items-center justify-center w-10 h-10 rounded-full bg-blue-100 dark:bg-blue-900/30 mb-3">
              <svg class="w-5 h-5 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z" />
              </svg>
            </div>
            <h4 class="font-medium text-gray-900 dark:text-white mb-1">{{ t('simulator.history.benefits.practice') }}</h4>
            <p class="text-sm text-gray-600 dark:text-gray-400">{{ t('simulator.history.benefits.practiceDesc') }}</p>
          </div>

          <div class="p-4 rounded-lg bg-emerald-50 dark:bg-emerald-900/10 border border-emerald-100 dark:border-emerald-900/30">
            <div class="inline-flex items-center justify-center w-10 h-10 rounded-full bg-emerald-100 dark:bg-emerald-900/30 mb-3">
              <svg class="w-5 h-5 text-emerald-600 dark:text-emerald-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
              </svg>
            </div>
            <h4 class="font-medium text-gray-900 dark:text-white mb-1">{{ t('simulator.history.benefits.track') }}</h4>
            <p class="text-sm text-gray-600 dark:text-gray-400">{{ t('simulator.history.benefits.trackDesc') }}</p>
          </div>

          <div class="p-4 rounded-lg bg-purple-50 dark:bg-purple-900/10 border border-purple-100 dark:border-purple-900/30">
            <div class="inline-flex items-center justify-center w-10 h-10 rounded-full bg-purple-100 dark:bg-purple-900/30 mb-3">
              <svg class="w-5 h-5 text-purple-600 dark:text-purple-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.663 17h4.673M12 3v1m6.364 1.636l-.707.707M21 12h-1M4 12H3m3.343-5.657l-.707-.707m2.828 9.9a5 5 0 117.072 0l-.548.547A3.374 3.374 0 0014 18.469V19a2 2 0 11-4 0v-.531c0-.895-.356-1.754-.988-2.386l-.548-.547z" />
              </svg>
            </div>
            <h4 class="font-medium text-gray-900 dark:text-white mb-1">{{ t('simulator.history.benefits.learn') }}</h4>
            <p class="text-sm text-gray-600 dark:text-gray-400">{{ t('simulator.history.benefits.learnDesc') }}</p>
          </div>
        </div>

        <!-- Call to action -->
        <button
          @click="isOpen = false"
          class="inline-flex items-center gap-2 px-6 py-3 bg-brand-primary hover:bg-brand-primary-dark text-white font-medium rounded-lg transition-colors duration-200"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14.752 11.168l-3.197-2.132A1 1 0 0010 9.87v4.263a1 1 0 001.555.832l3.197-2.132a1 1 0 000-1.664z" />
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          {{ t('simulator.history.startFirstSession') }}
        </button>
      </div>

      <!-- Lista de Tentativas -->
      <div v-else class="space-y-3 max-h-[500px] overflow-y-auto">
        <div
          v-for="attempt in attempts"
          :key="attempt.id"
          class="flex items-center justify-between p-4 bg-white dark:bg-gray-800 border border-gray-200 dark:border-gray-700 rounded-lg hover:shadow-md transition-all duration-200"
        >
          <!-- Informações principais -->
          <div class="flex-1 min-w-0">
            <div class="flex items-center gap-3 mb-2">
              <h4 class="font-semibold text-gray-900 dark:text-white truncate">
                {{ attempt.certificationTitle }}
              </h4>
              <span
                class="inline-flex items-center px-2 py-0.5 rounded text-xs font-medium"
                :class="getStatusBadgeClass(attempt.status)"
              >
                {{ t(`simulator.history.status.${attempt.status.toLowerCase()}`) }}
              </span>
            </div>
            
            <div class="flex flex-wrap items-center gap-4 text-sm text-gray-600 dark:text-gray-400">
              <div class="flex items-center gap-1">
                <CalendarIcon class="w-4 h-4" />
                <span>{{ formatDate(attempt.startTime) }}</span>
              </div>
              <div class="flex items-center gap-1">
                <ClockIcon class="w-4 h-4" />
                <span>{{ formatDuration(attempt.startTime, attempt.endTime) }}</span>
              </div>
              <div v-if="attempt.attemptType === 'SIMULATION'" class="flex items-center gap-1">
                <BeakerIcon class="w-4 h-4" />
                <span>{{ t('simulator.history.simulation') }}</span>
              </div>
            </div>
          </div>

          <!-- Score e Resultado -->
          <div v-if="attempt.score !== null" class="text-right ml-4">
            <div
              class="text-2xl font-bold mb-1"
              :class="attempt.passed ? 'text-emerald-600' : 'text-red-600'"
            >
              {{ Math.round(attempt.score) }}%
            </div>
            <div class="flex items-center gap-1 text-xs font-medium">
              <CheckCircleIcon v-if="attempt.passed" class="w-4 h-4 text-emerald-600" />
              <XCircleIcon v-else class="w-4 h-4 text-red-600" />
              <span :class="attempt.passed ? 'text-emerald-600' : 'text-red-600'">
                {{ attempt.passed ? t('simulator.history.passed') : t('simulator.history.failed') }}
              </span>
            </div>
          </div>
          
          <!-- Status sem score -->
          <div v-else class="text-right ml-4">
            <span class="text-sm text-gray-500 dark:text-gray-400">
              {{ t(`simulator.history.status.${attempt.status.toLowerCase()}`) }}
            </span>
          </div>
        </div>
      </div>

      <!-- Paginação -->
      <div v-if="totalPages > 1" class="flex items-center justify-between pt-4 border-t border-gray-200 dark:border-gray-700">
        <div class="text-sm text-gray-600 dark:text-gray-400">
          {{ t('common.showing') }} {{ attempts.length }} {{ t('common.of') }} {{ totalElements }} {{ t('simulator.history.attempts') }}
        </div>
        <div class="flex gap-2">
          <button
            :disabled="currentPage === 0"
            @click="loadPage(currentPage - 1)"
            class="px-3 py-1 text-sm border border-gray-300 dark:border-gray-600 rounded hover:bg-gray-50 dark:hover:bg-gray-700 disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {{ t('common.previous') }}
          </button>
          <button
            :disabled="currentPage >= totalPages - 1"
            @click="loadPage(currentPage + 1)"
            class="px-3 py-1 text-sm border border-gray-300 dark:border-gray-600 rounded hover:bg-gray-50 dark:hover:bg-gray-700 disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {{ t('common.next') }}
          </button>
        </div>
      </div>
    </div>
  </Modal>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import Modal from '@/components/Modal.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import {
  CalendarIcon,
  ClockIcon,
  BeakerIcon,
  CheckCircleIcon,
  XCircleIcon
} from '@heroicons/vue/24/outline'
import api from '@/services/api'
import { formatDateTimeDisplay, toDayjs } from '@/utils/temporal'

const { t } = useI18n()

// Props
const props = defineProps({
  modelValue: {
    type: Boolean,
    required: true
  }
})

// Emits
const emit = defineEmits(['update:modelValue'])

// Computed
const isOpen = computed({
  get: () => props.modelValue,
  set: (value) => emit('update:modelValue', value)
})

// State
const loading = ref(false)
const attempts = ref([])
const currentPage = ref(0)
const totalPages = ref(0)
const totalElements = ref(0)

// Estatísticas calculadas
const stats = computed(() => {
  const completedAttempts = attempts.value.filter(a => a.score !== null)
  const passed = completedAttempts.filter(a => a.passed).length
  const failed = completedAttempts.filter(a => !a.passed).length
  const avgScore = completedAttempts.length > 0
    ? Math.round(completedAttempts.reduce((sum, a) => sum + a.score, 0) / completedAttempts.length)
    : 0

  return {
    total: attempts.value.length,
    passed,
    failed,
    avgScore
  }
})

// Methods
const loadPage = async (page = 0) => {
  try {
    loading.value = true
    const response = await api.myExamAttempts({
      page,
      size: 10
    })

    // Filtrar apenas simulações
    const allAttempts = response.content || []
    attempts.value = allAttempts.filter(a => a.attemptType === 'SIMULATION')
    
    currentPage.value = response.pageNumber
    totalPages.value = response.totalPages
    totalElements.value = response.totalElements
  } catch (error) {
    console.error('Error loading practice history:', error)
  } finally {
    loading.value = false
  }
}

const formatDate = (dateString) => formatDateTimeDisplay(dateString, 'DD MMM YYYY HH:mm')

const formatDuration = (startTime, endTime) => {
  if (!startTime || !endTime) return '-'
  const start = toDayjs(startTime)
  const end = toDayjs(endTime)
  if (!start || !end) return '-'

  const durationSeconds = Math.max(0, end.diff(start, 'second'))
  const minutes = Math.floor(durationSeconds / 60)
  const seconds = durationSeconds % 60
  
  return seconds > 0 ? `${minutes}m ${seconds}s` : `${minutes}m`
}

const getStatusBadgeClass = (status) => {
  const classes = {
    CREATED: 'bg-gray-100 text-gray-800 dark:bg-gray-700 dark:text-gray-300',
    IN_PROGRESS: 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400',
    SUBMITTED: 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-400',
    GRADED: 'bg-emerald-100 text-emerald-800 dark:bg-emerald-900/30 dark:text-emerald-400',
    EXPIRED: 'bg-orange-100 text-orange-800 dark:bg-orange-900/30 dark:text-orange-400',
    ABANDONED: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400',
    CANCELLED: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400'
  }
  return classes[status] || classes.CREATED
}

// Watch for modal open
watch(() => props.modelValue, (isOpen) => {
  if (isOpen) {
    loadPage(0)
  }
})
</script>
