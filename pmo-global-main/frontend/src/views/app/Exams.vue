<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <ClipboardDocumentCheckIcon class="w-8 h-8 text-brand-primary" />
          {{ $t('exams.title') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ $t('exams.subtitle') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <ActionButton
          :text="$t('common.refresh')"
          variant="outline"
          size="sm"
          :left-icon="ArrowPathIcon"
          @click="refreshData"
          :loading="loading"
        />
      </div>
    </div>

    <!-- Statistics Cards -->
    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="stats.scheduledCount"
        :label="$t('exams.stats.scheduled')"
        :description="$t('exams.stats.scheduledDesc')"
        :icon-component="CalendarDaysIcon"
        variant="primary"
      />
      
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="stats.completedCount"
        :label="$t('exams.stats.completed')"
        :description="$t('exams.stats.completedDesc')"
        :icon-component="CheckCircleIcon"
        variant="success"
      />
      
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="stats.passedCount"
        :label="$t('exams.stats.passed')"
        :description="$t('exams.stats.passedDesc')"
        :icon-component="AcademicCapIcon"
        variant="info"
      />
      
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="`${stats.passRate}%`"
        :label="$t('exams.stats.passRate')"
        :description="$t('exams.stats.passRateDesc')"
        :icon-component="ChartBarIcon"
        variant="secondary"
      />
    </div>

    <!-- Exames Agendados -->
    <section>
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-2xl font-bold text-gray-900 dark:text-white flex items-center gap-2">
          <CalendarDaysIcon class="w-6 h-6 text-blue-600" />
          {{ $t('exams.scheduledExams') }}
          <span class="text-sm font-normal text-gray-500 dark:text-gray-400">({{ scheduledExams.length }})</span>
        </h2>
      </div>

      <!-- Loading -->
      <div v-if="loadingScheduled" class="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        <div v-for="i in 3" :key="`skeleton-${i}`" class="card overflow-hidden animate-pulse">
          <!-- Status Bar Skeleton -->
          <div class="h-2 bg-gray-300 dark:bg-gray-700"></div>
          
          <div class="p-5 space-y-4">
            <!-- Header Skeleton -->
            <div class="space-y-2">
              <div class="flex items-start justify-between">
                <div class="h-6 bg-gray-300 dark:bg-gray-700 rounded w-32"></div>
                <div class="h-6 bg-gray-300 dark:bg-gray-700 rounded w-20"></div>
              </div>
              <div class="h-4 bg-gray-300 dark:bg-gray-700 rounded w-full"></div>
              <div class="h-3 bg-gray-300 dark:bg-gray-700 rounded w-3/4"></div>
            </div>

            <!-- Countdown Skeleton -->
            <div class="h-16 bg-gray-200 dark:bg-gray-800 rounded-xl"></div>

            <!-- Details Skeleton -->
            <div class="space-y-2">
              <div class="h-12 bg-gray-200 dark:bg-gray-800 rounded-lg"></div>
              <div class="h-12 bg-gray-200 dark:bg-gray-800 rounded-lg"></div>
              <div class="h-12 bg-gray-200 dark:bg-gray-800 rounded-lg"></div>
            </div>

            <!-- Button Skeleton -->
            <div class="h-10 bg-gray-300 dark:bg-gray-700 rounded-lg w-full"></div>
          </div>
        </div>
      </div>

      <!-- Scheduled Exams Grid -->
      <div v-else-if="scheduledExams.length > 0" class="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        <div v-for="exam in scheduledExams" :key="exam.sessionId" 
             class="card hover:shadow-lg transition-all duration-200 overflow-hidden flex flex-col"
             :class="getExamCardClasses(exam)">
          
          <!-- Status Bar -->
          <div class="h-2" :class="getExamStatusBarColor(exam)"></div>
          
          <div class="p-5 flex-1 flex flex-col">
            <!-- Header -->
            <div class="mb-4">
              <div class="flex items-start justify-between mb-2">
                <h3 class="text-lg font-bold text-gray-900 dark:text-white">
                  {{ exam.certificationCode }}
                </h3>
                <span class="inline-flex items-center px-2.5 py-1 rounded-full text-xs font-semibold whitespace-nowrap ml-2"
                      :class="getExamStatusBadgeClass(exam)">
                  {{ getExamStatusLabel(exam) }}
                </span>
              </div>
              
              <p class="text-sm text-gray-700 dark:text-gray-300 font-medium line-clamp-2 mb-1">
                {{ exam.certificationTitle }}
              </p>
              
              <p class="text-xs text-gray-500 dark:text-gray-400">
                {{ $t('exams.sessionName') }}: {{ exam.sessionName }}
              </p>
            </div>

            <!-- Countdown Timer -->
            <div v-if="exam.canStart || exam.isUpcoming" class="mb-4">
              <div class="bg-gradient-to-br from-blue-50 to-blue-100 dark:from-blue-900/20 dark:to-blue-800/20 rounded-xl p-3 text-center">
                <div class="text-2xl font-bold text-blue-600 dark:text-blue-400">
                  <span v-if="exam.hoursUntilExam > 0">{{ exam.hoursUntilExam }}h</span>
                  <span v-else>{{ exam.minutesUntilExam }}m</span>
                </div>
                <p class="text-xs text-gray-600 dark:text-gray-400 font-medium">
                  {{ $t('exams.timeRemaining') }}
                </p>
              </div>
            </div>

            <!-- Detalhes do Agendamento -->
            <div class="space-y-2 mb-4">
              <div class="flex items-center gap-2 p-2 bg-gray-50 dark:bg-gray-800/50 rounded-lg">
                <CalendarIcon class="w-4 h-4 text-gray-500 dark:text-gray-400 flex-shrink-0" />
                <div class="min-w-0 flex-1">
                  <p class="text-xs text-gray-500 dark:text-gray-400">{{ $t('exams.date') }}</p>
                  <p class="text-sm font-semibold text-gray-900 dark:text-white truncate">
                    {{ formatDate(exam.scheduledDateTime) }}
                  </p>
                </div>
              </div>
              
              <div class="flex items-center gap-2 p-2 bg-gray-50 dark:bg-gray-800/50 rounded-lg">
                <ClockIcon class="w-4 h-4 text-gray-500 dark:text-gray-400 flex-shrink-0" />
                <div class="min-w-0 flex-1">
                  <p class="text-xs text-gray-500 dark:text-gray-400">{{ $t('exams.time') }}</p>
                  <p class="text-sm font-semibold text-gray-900 dark:text-white">
                    {{ formatTime(exam.scheduledDateTime) }}
                  </p>
                </div>
              </div>
              
              <div class="flex items-center gap-2 p-2 bg-gray-50 dark:bg-gray-800/50 rounded-lg">
                <svg class="w-4 h-4 text-gray-500 dark:text-gray-400 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                </svg>
                <div class="min-w-0 flex-1">
                  <p class="text-xs text-gray-500 dark:text-gray-400">{{ $t('exams.duration') }}</p>
                  <p class="text-sm font-semibold text-gray-900 dark:text-white">
                    {{ exam.durationMinutes }} {{ $t('exams.minutes') }}
                  </p>
                </div>
              </div>
            </div>

            <!-- Alerta de Disponibilidade -->
            <div v-if="exam.canStart" class="mb-4 bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-lg p-3">
              <div class="flex items-start gap-2">
                <CheckCircleIcon class="w-5 h-5 text-green-600 dark:text-green-400 flex-shrink-0 mt-0.5" />
                <div class="flex-1 min-w-0">
                  <p class="text-sm font-semibold text-green-900 dark:text-green-100">
                    {{ $t('exams.readyToStart') }}
                  </p>
                  <p class="text-xs text-green-700 dark:text-green-300 mt-0.5">
                    {{ $t('exams.startWindowMessage', { minutes: exam.startWindowMinutes || 30 }) }}
                  </p>
                </div>
              </div>
            </div>

            <!-- Info de Proximidade -->
            <div v-else-if="exam.isUpcoming && exam.hoursUntilExam <= 24" class="mb-4 bg-blue-50 dark:bg-blue-900/20 border border-blue-200 dark:border-blue-800 rounded-lg p-3">
              <div class="flex items-start gap-2">
                <InformationCircleIcon class="w-5 h-5 text-blue-600 dark:text-blue-400 flex-shrink-0 mt-0.5" />
                <div class="flex-1 min-w-0">
                  <p class="text-sm font-semibold text-blue-900 dark:text-blue-100">
                    {{ $t('exams.upcomingSoon') }}
                  </p>
                  <p class="text-xs text-blue-700 dark:text-blue-300 mt-0.5">
                    {{ $t('exams.upcomingSoonMessage') }}
                  </p>
                </div>
              </div>
            </div>

            <!-- Action Buttons -->
            <div class="mt-auto space-y-2">
              <ActionButton
                v-if="exam.canStart"
                :text="$t('exams.startExam')"
                variant="primary"
                size="md"
                :left-icon="PlayIcon"
                @click="startExam(exam)"
                class="w-full"
              />
              <ActionButton
                v-else-if="exam.isUpcoming"
                :text="$t('exams.notAvailableYet')"
                variant="outline"
                size="md"
                :left-icon="ClockIcon"
                disabled
                class="w-full"
              />
              <ActionButton
                v-if="!exam.canStart"
                :text="$t('exams.viewDetails')"
                variant="outline"
                size="sm"
                :left-icon="EyeIcon"
                @click="router.push({ name: 'my-applications' })"
                class="w-full"
              />
            </div>
          </div>
        </div>
      </div>

      <!-- Empty State -->
      <EmptyState
        v-else-if="!loadingScheduled"
        :title="$t('exams.noScheduled')"
        :description="$t('exams.noScheduledDesc')"
        :icon-component="CalendarDaysIcon"
        :primary-action="$t('exams.viewApplications')"
        @primary-action="$router.push('/app/my-applications')"
      />
    </section>

    <!-- Histórico de Tentativas -->
    <section class="bg-white dark:bg-gray-900 rounded-xl shadow-sm border border-gray-200 dark:border-gray-700">
      <div class="p-6 border-b border-gray-200 dark:border-gray-700">
        <div class="flex items-center justify-between">
          <div>
            <h2 class="text-xl font-bold text-gray-900 dark:text-white flex items-center gap-2">
              <svg class="w-6 h-6 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              {{ $t('exams.history.title') }}
            </h2>
            <p class="mt-1 text-sm text-gray-600 dark:text-gray-400">
              {{ $t('exams.historyDesc') }}
            </p>
          </div>
          <ActionButton
            v-if="attemptHistory.content && attemptHistory.content.length > 0"
            :text="$t('common.refresh')"
            variant="outline"
            size="sm"
            @click="loadAttemptHistory"
          >
            <template #leftIcon>
              <ArrowPathIcon class="w-4 h-4" />
            </template>
          </ActionButton>
        </div>
      </div>

      <div class="p-3">
        <DataTable
          :columns="historyColumns"
          :data="attemptHistory.content || []"
          :loading="loadingHistory"
          :current-page="currentPage + 1"
          :total-items="attemptHistory.totalElements"
          :page-size="pageSize"
          :server-pagination="true"
          @page-change="handlePageChange"
        >
          <!-- Custom cell for status -->
          <template #cell-status="{ row }">
            <span 
              class="px-2.5 py-1 text-xs font-medium rounded-full"
              :class="getAttemptStatusClass(row)"
            >
              {{ getAttemptStatusLabel(row) }}
            </span>
          </template>

          <!-- Custom cell for actions -->
          <template #cell-actions="{ row }">
            <div class="flex items-center justify-end gap-2">
              <ActionButton
                v-if="isInProgress(row)"
                :text="$t('exams.history.resume')"
                variant="primary"
                size="sm"
                @click="resumeExam(row.id)"
              />
              <ActionButton
                v-else-if="hasResultAvailable(row)"
                :text="$t('exams.history.viewResult')"
                variant="secondary"
                size="sm"
                @click="viewAttemptResult(row)"
              />
              <span v-else class="text-xs text-gray-400 dark:text-gray-500">
                -
              </span>
            </div>
          </template>

          <template #empty>
            <EmptyState
              :title="$t('exams.history.noHistory')"
              :description="$t('exams.history.noHistoryDesc')"
              :icon-component="ClipboardDocumentCheckIcon"
            />
          </template>
        </DataTable>
      </div>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { formatDateDisplay, formatDateTimeDisplay, toDayjs } from '@/utils/temporal'

// Heroicons
import {
  ClipboardDocumentCheckIcon,
  CalendarDaysIcon,
  CalendarIcon,
  ClockIcon,
  PlayIcon,
  EyeIcon,
  CheckCircleIcon,
  InformationCircleIcon,
  ArrowPathIcon,
  AcademicCapIcon,
  ChartBarIcon
} from '@heroicons/vue/24/outline'

// Components
import ActionButton from '@/components/ActionButton.vue'
import EmptyState from '@/components/EmptyState.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import TableSkeleton from '@/components/TableSkeleton.vue'
import DataTable from '@/components/DataTable.vue'

// Composables
const { t } = useI18n()
const router = useRouter()
const { showToast } = useToast()

// State
const loading = ref(false)
const loadingScheduled = ref(false)
const loadingHistory = ref(false)
const scheduledExams = ref([])
const attemptHistory = ref({
  content: [],
  totalElements: 0,
  totalPages: 0,
  pageNumber: 0,
  pageSize: 10
})
const currentPage = ref(0)
const pageSize = ref(10)

let refreshInterval = null

// Computed Statistics - only from OFFICIAL exams
const COMPLETED_STATUSES = ['COMPLETED', 'GRADED']

const stats = computed(() => {
  const scheduled = scheduledExams.value.length
  const completed = attemptHistory.value.totalElements || 0
  const passed = attemptHistory.value.content?.filter(a => a.passed && COMPLETED_STATUSES.includes(a.status)).length || 0
  const passRate = completed > 0 ? Math.round((passed / completed) * 100) : 0

  return {
    scheduledCount: scheduled,
    completedCount: completed,
    passedCount: passed,
    passRate
  }
})

// Table columns for exam history
const historyColumns = computed(() => [
  {
    key: 'certificationTitle',
    label: t('exams.history.certification'),
    sortable: true
  },
  {
    key: 'questionCount',
    label: t('exams.history.questions'),
    sortable: true,
    align: 'center',
    formatter: (value) => value || '-'
  },
  {
    key: 'timeLimit',
    label: t('exams.history.timeLimit'),
    sortable: true,
    align: 'center',
    formatter: (value) => value ? `${value} min` : '-'
  },
  {
    key: 'status',
    label: t('common.status'),
    sortable: true
  },
  {
    key: 'startTime',
    label: t('exams.history.startTime'),
    sortable: true,
    formatter: (value) => {
      const parsed = toDayjs(value)
      if (!parsed) return '-'
      const options = { dateStyle: 'short', timeStyle: 'short' }
      try {
        const locale = t('common.locale') || undefined
        return new Intl.DateTimeFormat(locale, options).format(parsed.toDate())
      } catch (error) {
        console.error('Error formatting date:', error)
        return new Intl.DateTimeFormat(undefined, options).format(parsed.toDate())
      }
    }
  },
  {
    key: 'score',
    label: t('exams.history.score'),
    sortable: true,
    align: 'right',
    formatter: (value, row) => {
      if (!row || !COMPLETED_STATUSES.includes(row.status)) return '-'

      const scoreValue = row.score !== null && row.score !== undefined ? row.score : value

      if (scoreValue === null || scoreValue === undefined) return '-'

      return `${Number(scoreValue).toFixed(1)}%`
    }
  },
  {
    key: 'actions',
    label: t('common.actions'),
    align: 'right'
  }
])

// Helper functions for status
const getAttemptStatusClass = (row) => {
  const statusConfig = {
    'IN_PROGRESS': 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400',
    'COMPLETED': row.passed 
      ? 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400'
      : 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400',
    'GRADED': row.passed 
      ? 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400'
      : 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400',
    'ABANDONED': 'bg-gray-100 text-gray-800 dark:bg-gray-700 dark:text-gray-400',
    'EXPIRED': 'bg-orange-100 text-orange-800 dark:bg-orange-900/30 dark:text-orange-400'
  }
  return statusConfig[row.status] || statusConfig['ABANDONED']
}

const getAttemptStatusLabel = (row) => {
  if (COMPLETED_STATUSES.includes(row.status)) {
    return row.passed ? t('exams.result.passed') : t('exams.result.failed')
  }
  const statusLabels = {
    'IN_PROGRESS': t('exams.status.inProgress'),
    'ABANDONED': t('exams.status.abandoned'),
    'EXPIRED': t('exams.status.expired')
  }
  return statusLabels[row.status] || row.status
}

const isInProgress = (row) => row?.status === 'IN_PROGRESS'
const hasResultAvailable = (row) => COMPLETED_STATUSES.includes(row?.status)

// Load Data
async function loadScheduledExams() {
  try {
    loadingScheduled.value = true
    const response = await api.getUserScheduledExams()
    scheduledExams.value = response || []
  } catch (error) {
    console.error('Error loading scheduled exams:', error)
    showToast(t('exams.errors.loadScheduled'), 'error')
  } finally {
    loadingScheduled.value = false
  }
}

async function loadAttemptHistory() {
  try {
    loadingHistory.value = true
    // Use getUserOfficialAttempts to get ONLY official exam attempts, not simulator
    const response = await api.getUserOfficialAttempts(currentPage.value, pageSize.value)
    attemptHistory.value = response || {
      content: [],
      totalElements: 0,
      totalPages: 0,
      pageNumber: 0,
      pageSize: 10
    }
  } catch (error) {
    console.error('Error loading attempt history:', error)
    showToast(t('exams.errors.loadHistory'), 'error')
  } finally {
    loadingHistory.value = false
  }
}

async function refreshData() {
  loading.value = true
  await Promise.all([
    loadScheduledExams(),
    loadAttemptHistory()
  ])
  loading.value = false
}

// Pagination
const handlePageChange = (page) => {
  // DataTable uses 1-indexed pages, but backend uses 0-indexed
  currentPage.value = page - 1
  loadAttemptHistory()
}

// Format Functions
function formatDate(dateTime) {
  if (!dateTime) return 'N/A'
  return formatDateDisplay(dateTime, 'dddd, DD [de] MMMM YYYY')
}

function formatTime(dateTime) {
  if (!dateTime) return 'N/A'
  const parsed = toDayjs(dateTime)
  if (!parsed) return 'N/A'
  return formatDateTimeDisplay(parsed, 'HH:mm')
}

// Style Functions
function getExamCardClasses(exam) {
  return 'border-t-4 ' + (
    exam.canStart ? 'border-green-500' :
    exam.isUpcoming ? 'border-blue-500' :
    'border-gray-300 dark:border-gray-600'
  )
}

function getExamStatusBarColor(exam) {
  if (exam.canStart) return 'bg-gradient-to-r from-green-500 to-emerald-500'
  if (exam.isUpcoming) return 'bg-gradient-to-r from-blue-500 to-indigo-500'
  return 'bg-gradient-to-r from-gray-400 to-gray-500'
}

function getExamStatusBadgeClass(exam) {
  if (exam.canStart) return 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400'
  if (exam.isUpcoming) return 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400'
  return 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-400'
}

function getExamStatusLabel(exam) {
  if (exam.canStart) return t('exams.status.available')
  if (exam.isUpcoming) return t('exams.status.upcoming')
  return t('exams.status.scheduled')
}

// Actions
function startExam(exam) {
  router.push({
    name: 'exam-play',
    query: {
      assignmentId: exam.assignmentId,
      certId: exam.certificationId
    }
  })
}

function resumeExam(attemptId) {
  router.push({ name: 'exam-play', params: { attemptId } })
}

function viewAttemptResult(attempt) {
  router.push({
    name: 'exam-result',
    params: { id: attempt.id }
  })
}

// Lifecycle
onMounted(() => {
  refreshData()
  
  // Refresh every minute for upcoming exams
  refreshInterval = setInterval(() => {
    const hasUpcoming = scheduledExams.value.some(e => e.isUpcoming || e.canStart)
    if (hasUpcoming) {
      loadScheduledExams()
    }
  }, 60000)
})

onUnmounted(() => {
  if (refreshInterval) {
    clearInterval(refreshInterval)
  }
})
</script>

<style scoped lang="postcss">
.card {
  @apply bg-white dark:bg-gray-900 rounded-xl border border-gray-200 dark:border-gray-700 shadow-sm;
}
</style>
