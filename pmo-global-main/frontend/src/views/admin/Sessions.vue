<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <section class="flex flex-col gap-6 md:flex-row md:items-start md:gap-8">
      <div class="flex-1 min-w-0 space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <CalendarDaysIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.examSessions.title', 'Exam Sessions') }}
        </h1>
        <p class="text-gray-600 dark:text-gray-400">
          {{ t('admin.examSessions.subtitle', 'Monitor and track exam sessions. Sessions are automatically created when candidates schedule their exams, with one individual session per candidate.') }}
        </p>
      </div>
      <div class="flex flex-wrap items-center justify-start gap-3 md:flex-nowrap md:justify-end md:flex-shrink-0">
        <ActionButton
          :text="t('common.refresh', 'Refresh')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowPathIcon"
          :loading="sessionsStore.loading"
          @click="refresh"
        />
      </div>
    </section>

    <!-- Stats Cards -->
    <section class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="sessionsStore.overview.totalSessions"
        :label="t('admin.examSessions.stats.total', 'Total Sessions')"
        :description="t('admin.examSessions.stats.totalDesc', 'All exam sessions created')"
        :icon-component="CalendarDaysIcon"
        variant="primary"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="sessionsStore.overview.inProgressSessions"
        :label="t('admin.examSessions.stats.inProgress', 'In Progress Sessions')"
        :description="t('admin.examSessions.stats.inProgressDesc', 'Currently running sessions')"
        :icon-component="PlayIcon"
        variant="secondary"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="sessionsStore.overview.scheduledSessions"
        :label="t('admin.examSessions.stats.scheduled', 'Scheduled')"
        :description="t('admin.examSessions.stats.scheduledDesc', 'Upcoming sessions')"
        :icon-component="ClockIcon"
        variant="info"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="formatPercentage(sessionsStore.overview.capacityUtilization)"
        :label="t('admin.examSessions.stats.utilization', 'Capacity Usage')"
        :description="t('admin.examSessions.stats.utilizationDesc', 'Average capacity utilization')"
        :icon-component="ChartBarSquareIcon"
        variant="warning"
        :format-number="false"
      />
    </section>

    <!-- Quick Stats Panels -->
    <section class="grid gap-6 md:grid-cols-2">
      <article class="card space-y-4 p-6">
        <header class="flex items-center justify-between">
          <div class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
            <ChartBarIcon class="h-6 w-6 text-brand-primary" />
            <span>{{ t('admin.examSessions.statsByStatus.title', 'Sessions by Status') }}</span>
          </div>
          <span class="text-sm text-slate-500 dark:text-slate-300">
            {{ t('admin.examSessions.statsByStatus.total', '{count} sessions', { count: statusTotal }) }}
          </span>
        </header>
        <ul class="space-y-3">
          <li
            v-for="entry in statusStats"
            :key="entry.key"
            class="flex items-center justify-between rounded-xl bg-slate-50 px-4 py-3 text-sm text-slate-700 dark:bg-slate-800 dark:text-slate-200"
          >
            <div class="flex items-center gap-2">
              <div :class="getStatusDotClass(entry.key)" class="h-2 w-2 rounded-full"></div>
              <span>{{ entry.label }}</span>
            </div>
            <span class="font-semibold">{{ entry.value }}</span>
          </li>
        </ul>
      </article>
      <article class="card space-y-4 p-6">
        <header class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <AcademicCapIcon class="h-6 w-6 text-brand-primary" />
          <span>{{ t('admin.examSessions.statsByCertification.title', 'Sessions by Certification') }}</span>
        </header>
        <ul v-if="certificationStats.length > 0" class="space-y-3">
          <li
            v-for="entry in certificationStats"
            :key="entry.key"
            class="flex items-center justify-between rounded-xl bg-slate-50 px-4 py-3 text-sm text-slate-700 dark:bg-slate-800 dark:text-slate-200"
          >
            <span class="truncate">{{ entry.label }}</span>
            <span class="font-semibold">{{ entry.value }}</span>
          </li>
        </ul>
        <div v-else class="flex flex-col items-center justify-center py-12 text-center text-gray-500 dark:text-gray-400">
          <AcademicCapIcon class="h-16 w-16 mb-3 text-gray-300 dark:text-gray-600" />
          <p class="text-sm font-medium">{{ t('admin.examSessions.statsByCertification.noData', 'No sessions data available yet') }}</p>
          <p class="text-xs mt-1 text-gray-400 dark:text-gray-500">{{ t('admin.examSessions.statsByCertification.noDataHint', 'Sessions will appear here when candidates schedule their exams') }}</p>
        </div>
      </article>
    </section>

    <!-- Filters Section -->
    <section class="card space-y-6 p-6">
      <header class="flex flex-col gap-3 md:flex-row md:items-center md:justify-between">
        <div class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <FunnelIcon class="h-6 w-6 text-brand-primary" />
          <span>{{ t('admin.examSessions.filters.title', 'Filters') }}</span>
        </div>
        <div class="flex items-center gap-2">
          <ActionButton :text="t('common.clear', 'Clear')" variant="ghost" size="sm" @click="clearFilters" />
          <ActionButton :text="t('common.apply', 'Apply')" variant="primary" size="sm" @click="applyFilters" />
        </div>
      </header>
      <div class="grid gap-4 md:grid-cols-2 lg:grid-cols-4">
        <FormField :label="t('admin.examSessions.filters.search', 'Search sessions')">
          <input
            v-model="filterState.query"
            :placeholder="t('admin.examSessions.filters.searchPlaceholder', 'Search by session name or description')"
            class="input"
          />
        </FormField>
        <FormField :label="t('admin.examSessions.filters.status', 'Status')">
          <select v-model="filterState.status" class="input">
            <option value="">{{ t('admin.examSessions.filters.allStatuses', 'All statuses') }}</option>
            <option value="SCHEDULED">{{ t('admin.examSessions.status.scheduled', 'Scheduled') }}</option>
            <option value="IN_PROGRESS">{{ t('admin.examSessions.status.inProgress', 'In Progress') }}</option>
            <option value="COMPLETED">{{ t('admin.examSessions.status.completed', 'Completed') }}</option>
            <option value="CANCELLED">{{ t('admin.examSessions.status.cancelled', 'Cancelled') }}</option>
            <option value="EXPIRED">{{ t('admin.examSessions.status.expired', 'Expired') }}</option>
          </select>
        </FormField>
        <FormField :label="t('admin.examSessions.filters.certification', 'Certification')">
          <select v-model="filterState.certificationId" class="input">
            <option value="">{{ t('admin.examSessions.filters.allCertifications', 'All certifications') }}</option>
            <option v-for="option in certificationOptions" :key="option.value" :value="option.value">
              {{ option.label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.examSessions.filters.dateRange', 'Date Range')">
          <select v-model="filterState.dateRange" class="input">
            <option value="">{{ t('admin.examSessions.filters.allDates', 'All dates') }}</option>
            <option value="today">{{ t('admin.examSessions.filters.today', 'Today') }}</option>
            <option value="week">{{ t('admin.examSessions.filters.thisWeek', 'This week') }}</option>
            <option value="month">{{ t('admin.examSessions.filters.thisMonth', 'This month') }}</option>
            <option value="upcoming">{{ t('admin.examSessions.filters.upcoming', 'Upcoming') }}</option>
          </select>
        </FormField>
      </div>
    </section>

    <!-- Sessions Data Table -->
    <section class="card space-y-6 p-6">
      <header class="flex flex-col gap-4 md:flex-row md:items-start md:gap-6">
        <div class="flex-1 min-w-0 space-y-1">
          <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
            {{ t('admin.examSessions.table.title', 'Session Catalog') }}
          </h2>
          <p class="text-sm text-gray-500 dark:text-gray-400">
            {{ t('admin.examSessions.table.subtitle', 'Monitor individual exam sessions created automatically when candidates schedule their exams.') }}
          </p>
        </div>
        <!-- REMOVIDO: Select de ordenação e bulk operations -->
      </header>

      <DataTable
        :data="sessionsStore.items"
        :columns="tableColumns"
        :loading="sessionsStore.loading"
        :pagination="true"
        :empty-title="t('admin.examSessions.table.emptyTitle', 'No sessions found')"
        :empty-text="t('admin.examSessions.table.emptyText', 'Sessions will appear here when candidates schedule their exams.')"
        :server-pagination="true"
        :current-page="sessionsStore.currentPage + 1"
        :page-size="sessionsStore.pageSize"
        :total-items="sessionsStore.totalElements"
        @row-click="viewSession"
        @page-change="handlePageChange"
        @sort-change="handleSort"
      >
        <template #cell-name="{ row }">
          <div class="flex flex-col">
            <span class="font-medium text-gray-900 dark:text-white">{{ row?.name }}</span>
            <span v-if="row?.description" class="text-sm text-gray-500 dark:text-gray-400 truncate max-w-xs">
              {{ row.description }}
            </span>
          </div>
        </template>

        <template #cell-certification="{ row }">
          <div class="flex items-center gap-2">
            <div class="flex-shrink-0 w-8 h-8 bg-gradient-to-r from-brand-primary to-brand-secondary rounded-md flex items-center justify-center text-white text-xs font-bold">
              {{ getCertificationInitials(row) }}
            </div>
            <div class="flex flex-col min-w-0">
              <span class="font-medium text-gray-900 dark:text-white text-sm">{{ row?.certificationCode }}</span>
              <span class="text-xs text-gray-500 dark:text-gray-400 truncate">{{ row?.certificationTitle }}</span>
            </div>
          </div>
        </template>

        <template #cell-status="{ row }">
          <span
            class="inline-flex items-center gap-1.5 rounded-full px-2.5 py-1 text-xs font-medium"
            :class="getStatusBadgeClass(row?.status)"
          >
            <component :is="getStatusIcon(row?.status)" class="h-3 w-3" />
            {{ getStatusLabel(row?.status) }}
          </span>
        </template>

        <template #cell-scheduledDate="{ row }">
          <div class="flex flex-col">
            <span class="text-sm font-medium text-gray-900 dark:text-white">
              {{ formatDate(row?.scheduledDate) }}
            </span>
            <span class="text-xs text-gray-500 dark:text-gray-400">
              {{ formatTime(row?.scheduledDate) }}
            </span>
          </div>
        </template>

        <template #cell-registrations="{ row }">
          <div class="flex flex-col space-y-1">
            <div class="flex items-center justify-between text-sm">
              <span class="font-medium text-gray-900 dark:text-white">
                {{ (row?.currentRegistrations || 0) }}{{ row?.maxCapacity ? `/${row.maxCapacity}` : '' }}
              </span>
              <span class="text-xs text-gray-500 dark:text-gray-400">
                {{ getCapacityPercentage(row) }}%
              </span>
            </div>
            <div v-if="row?.maxCapacity" class="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-1.5">
              <div
                class="h-1.5 rounded-full transition-all duration-300"
                :class="getCapacityProgressColor(row)"
                :style="{ width: `${Math.min(100, getCapacityPercentage(row))}%` }"
              />
            </div>
          </div>
        </template>

        <template #cell-options="{ row }">
          <div class="flex items-center gap-1">
            <!-- REMOVIDO: onDemand e autoStart - Todas as sessões são individuais e não há mais sessões públicas -->
            <span class="text-xs text-gray-400 dark:text-gray-500">
              {{ row?.maxCapacity === 1 ? t('admin.examSessions.individual', 'Individual') : '' }}
            </span>
          </div>
        </template>

        <template #cell-actions="{ row }">
          <div class="flex items-center justify-end gap-2">
            <ActionButton
              variant="ghost"
              size="xs"
              :left-icon="EyeIcon"
              :text="t('common.view', 'View')"
              :stop-propagation="true"
              @click="viewSession(row)"
            />
            <ActionButton
              v-if="row && canCancelSession(row)"
              variant="danger"
              size="xs"
              :left-icon="XCircleIcon"
              :text="t('admin.examSessions.cancel', 'Cancel')"
              :stop-propagation="true"
              @click="confirmCancelSession(row)"
            />
          </div>
        </template>
      </DataTable>
    </section>

    <!-- Modals -->
    <!-- REMOVIDO: ExamSessionModal - Sessões não são criadas manualmente -->
    <!-- REMOVIDO: QuickScheduleModal - Sessões não são criadas manualmente -->
    <!-- REMOVIDO: AssignUsersModal - Sessões são individuais -->
    
    <ExamSessionPreview
      v-if="showPreview"
      :session="selectedSession"
      @close="closePreview"
    />
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import { useToast } from '@/composables/useToast'
import { useExamSessionsStore } from '@/stores/examSessions'
import { useNumberFormat } from '@/composables/useNumberFormat'
import { useUiStore } from '@/stores/ui'
import http from '@/services/http'
import { toDayjs } from '@/utils/temporal'

// Components
import ActionButton from '@/components/ActionButton.vue'
import DataTable from '@/components/DataTable.vue'
import EmptyState from '@/components/EmptyState.vue'
import FormField from '@/components/FormField.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import TableSkeleton from '@/components/TableSkeleton.vue'
import Toaster from '@/components/Toaster.vue'

// Modals
import ExamSessionPreview from '@/components/admin/ExamSessionPreview.vue'

// Icons
import {
  AcademicCapIcon,
  AdjustmentsHorizontalIcon,
  ArrowPathIcon,
  CalendarDaysIcon,
  ChartBarIcon,
  ChartBarSquareIcon,
  CheckCircleIcon,
  ClockIcon,
  PlayIcon,
  EyeIcon,
  FunnelIcon,
  XCircleIcon
} from '@heroicons/vue/24/outline'

// Composables
const { t } = useI18n()
const toast = useToast()
const { formatNumber, formatPercentage } = useNumberFormat()
const uiStore = useUiStore()

// Stores
const sessionsStore = useExamSessionsStore()

// State local para certificações
const certifications = ref([])

// Reactive state
const loading = ref(false)
const statsLoading = ref(false)

// REMOVIDO: selectedSessions - Não há mais seleção múltipla

// Filter state
const filterState = reactive({
  query: '',
  status: '',
  certificationId: '',
  dateRange: '',
  sortBy: 'scheduledDate',
  sortOrder: 'desc'
})

// Modal state
const showPreview = ref(false)
const selectedSession = ref(null)

// REMOVIDO: showModal, showAssignUsers, showQuickSchedule
// REMOVIDO: modalMode

// Computed properties
const certificationOptions = computed(() => {
  return certifications.value.map(cert => ({
    value: cert.id,
    label: `${cert.code} - ${cert.title}`
  }))
})

const statusStats = computed(() => {
  const stats = sessionsStore.statusStats
  return [
    {
      key: 'SCHEDULED',
      label: t('admin.examSessions.status.scheduled', 'Scheduled'),
      value: stats.scheduled || 0
    },
    {
      key: 'IN_PROGRESS',
      label: t('admin.examSessions.status.inProgress', 'In Progress'),
      value: stats.inProgress || 0
    },
    {
      key: 'COMPLETED',
      label: t('admin.examSessions.status.completed', 'Completed'),
      value: stats.completed || 0
    },
    {
      key: 'CANCELLED',
      label: t('admin.examSessions.status.cancelled', 'Cancelled'),
      value: stats.cancelled || 0
    },
    {
      key: 'EXPIRED',
      label: t('admin.examSessions.status.expired', 'Expired'),
      value: stats.expired || 0
    }
  ].sort((a, b) => b.value - a.value)
})

const statusTotal = computed(() => {
  return statusStats.value.reduce((total, stat) => total + stat.value, 0)
})

const certificationStats = computed(() => {
  return sessionsStore.certificationStats.slice(0, 5) || []
})

const tableColumns = computed(() => [
  {
    key: 'name',
    label: t('admin.examSessions.columns.name', 'Session'),
    sortable: true,
    class: 'min-w-[250px]'
  },
  {
    key: 'certification',
    label: t('admin.examSessions.columns.certification', 'Certification'),
    sortable: true,
    class: 'min-w-[200px]'
  },
  {
    key: 'status',
    label: t('admin.examSessions.columns.status', 'Status'),
    sortable: true,
    class: 'min-w-[120px]'
  },
  {
    key: 'scheduledDate',
    label: t('admin.examSessions.columns.scheduledDate', 'Scheduled'),
    sortable: true,
    class: 'min-w-[130px]'
  },
  {
    key: 'registrations',
    label: t('admin.examSessions.columns.registrations', 'Registrations'),
    sortable: false,
    class: 'min-w-[120px]'
  },
  {
    key: 'options',
    label: t('admin.examSessions.columns.options', 'Options'),
    class: 'min-w-[100px]'
  },
  {
    key: 'actions',
    label: t('admin.examSessions.columns.actions', 'Actions'),
    class: 'min-w-[150px] text-right'
  }
])

const tablePagination = computed(() => ({
  page: sessionsStore.currentPage,
  size: sessionsStore.pageSize,
  totalElements: sessionsStore.totalElements,
  totalPages: sessionsStore.totalPages,
  first: sessionsStore.currentPage === 0,
  last: sessionsStore.currentPage >= sessionsStore.totalPages - 1
}))

// Methods
// Função para carregar certificações (apenas uma vez)
const loadCertifications = async () => {
  if (certifications.value.length > 0) return // Já carregadas
  
  try {
    const response = await http.get('/api/admin/certifications', {
      params: { page: 0, size: 1000 } // Carregar todas para dropdown
    })
    certifications.value = response.data.content || []
  } catch (error) {
    console.error('Erro ao carregar certificações:', error)
  }
}

const loadSessions = async (override = {}, { silent = false } = {}) => {
  loading.value = true
  try {
    const page = override.page ?? sessionsStore.currentPage ?? 0
    const size = override.size ?? sessionsStore.pageSize ?? 20
    const status = override.status ?? filterState.status
    const certificationId = override.certificationId ?? filterState.certificationId
    const searchSource = override.search !== undefined ? override.search : filterState.query
    const normalizedSearch = typeof searchSource === 'string' ? searchSource.trim() : ''
    const sortBy = override.sortBy ?? filterState.sortBy
    const sortOrder = override.sortOrder ?? filterState.sortOrder

    await sessionsStore.fetchSessions({
      page,
      size,
      status,
      certificationId,
      search: normalizedSearch || undefined,
      sortBy,
      sortOrder
    })
  } catch (error) {
    console.error('Erro ao carregar sessões de exame:', error)
    if (!silent) {
      toast.showToast(t('errors.loadData', 'Error loading data'), 'error')
    }
    throw error
  } finally {
    loading.value = false
  }
}

const refresh = async () => {
  statsLoading.value = true
  try {
    await Promise.all([
      loadSessions({}, { silent: true }),
      sessionsStore.fetchOverview(),
      sessionsStore.fetchStatusStats(),
      sessionsStore.fetchCertificationStats()
    ])
  } catch (error) {
    toast.showToast(t('errors.loadData', 'Error loading data'), 'error')
  } finally {
    statsLoading.value = false
  }
}

const applyFilters = async () => {
  filterState.sortBy = filterState.sortBy || 'scheduledDate'
  filterState.sortOrder = filterState.sortOrder || 'desc'
  try {
    await loadSessions({ page: 0 })
  } catch (error) {
    // toast already handled inside loadSessions
  }
}

const clearFilters = () => {
  Object.assign(filterState, {
    query: '',
    status: '',
    certificationId: '',
    dateRange: '',
    sortBy: 'scheduledDate',
    sortOrder: 'desc'
  })
  applyFilters()
}

const handlePageChange = async (page) => {
  const normalizedPage = Math.max(0, (page || 1) - 1)
  const previousPage = sessionsStore.currentPage
  sessionsStore.setPage(normalizedPage)
  try {
    await loadSessions({ page: normalizedPage }, { silent: true })
  } catch (error) {
    sessionsStore.setPage(previousPage)
    toast.showToast(t('errors.loadData', 'Error loading data'), 'error')
  }
}

const handleSort = async ({ key, order }) => {
  if (!key) return
  const previousSortBy = filterState.sortBy
  const previousSortOrder = filterState.sortOrder
  filterState.sortBy = key
  filterState.sortOrder = order
  sessionsStore.setSorting(key, order)
  try {
    await loadSessions({ page: 0, sortBy: key, sortOrder: order }, { silent: true })
  } catch (error) {
    filterState.sortBy = previousSortBy
    filterState.sortOrder = previousSortOrder
    sessionsStore.setSorting(previousSortBy, previousSortOrder)
    toast.showToast(t('errors.loadData', 'Error loading data'), 'error')
  }
}

// Session management methods
const viewSession = (session) => {
  selectedSession.value = session
  showPreview.value = true
}

// REMOVIDO: editSession - Sessões não são editáveis
// REMOVIDO: openCreateModal - Sessões não são criadas manualmente
// REMOVIDO: openQuickSchedule - Sessões não são criadas manualmente
// REMOVIDO: closeModal
// REMOVIDO: closeQuickScheduleModal
// REMOVIDO: handleSessionSaved
// REMOVIDO: handleSessionScheduled

const closePreview = () => {
  showPreview.value = false
  selectedSession.value = null
}

// REMOVIDO: openAssignUsersModal - Sessões são individuais
// REMOVIDO: closeAssignUsersModal
// REMOVIDO: handleUsersAssigned
// REMOVIDO: confirmCloseSession - Fechamento automático

// Session actions
const confirmCancelSession = async (session) => {
  const confirmed = await uiStore.confirm({
    title: t('admin.examSessions.confirm.cancelTitle', 'Cancel exam session?'),
    message: t(
      'admin.examSessions.confirm.cancelMessage',
      'Are you sure you want to cancel this session? Registered users will be notified.'
    ),
    confirmText: t('admin.examSessions.cancel', 'Cancel Session'),
    cancelText: t('common.keep', 'Keep session')
  })

  if (!confirmed) {
    return
  }

  try {
    await sessionsStore.cancelSession(session.id)
    refresh()
    toast.showToast(t('admin.examSessions.messages.cancelled', 'Session cancelled successfully'), 'success')
  } catch (error) {
    console.error('Erro ao cancelar sessão:', error)
    toast.showToast(t('admin.examSessions.errors.cancel', 'Error cancelling session'), 'error')
  }
}

// REMOVIDO: bulkCancelSessions - Não há mais bulk operations
// REMOVIDO: duplicateSession - Sessões não são duplicadas

const canCancelSession = (session) => {
  return ['SCHEDULED'].includes(session.status)
}

const getStatusIcon = (status) => {
  const iconMap = {
    SCHEDULED: ClockIcon,
    IN_PROGRESS: PlayIcon,
    COMPLETED: CheckCircleIcon,
    CANCELLED: XCircleIcon,
    EXPIRED: XCircleIcon
  }
  return iconMap[status] || ClockIcon
}

const getStatusLabel = (status) => {
  const labelMap = {
    SCHEDULED: t('admin.examSessions.status.scheduled', 'Scheduled'),
    IN_PROGRESS: t('admin.examSessions.status.inProgress', 'In Progress'),
    COMPLETED: t('admin.examSessions.status.completed', 'Completed'),
    CANCELLED: t('admin.examSessions.status.cancelled', 'Cancelled'),
    EXPIRED: t('admin.examSessions.status.expired', 'Expired')
  }
  return labelMap[status] || status
}

const getStatusBadgeClass = (status) => {
  const classMap = {
    SCHEDULED: 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-300',
    IN_PROGRESS: 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-300',
    COMPLETED: 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-300',
    CANCELLED: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-300',
    EXPIRED: 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-300'
  }
  return classMap[status] || classMap.SCHEDULED
}

const getStatusDotClass = (status) => {
  const classMap = {
    SCHEDULED: 'bg-blue-500',
    ACTIVE: 'bg-green-500',
    IN_PROGRESS: 'bg-yellow-500',
    COMPLETED: 'bg-purple-500',
    CANCELLED: 'bg-red-500'
  }
  return classMap[status] || classMap.SCHEDULED
}

const getCertificationInitials = (sessionLike) => {
  const code = typeof sessionLike === 'string' ? sessionLike : sessionLike?.certificationCode
  const title = typeof sessionLike === 'object' ? sessionLike?.certificationTitle : undefined

  if (code && code.trim()) {
    const normalized = code.trim().replace(/[^A-Za-z0-9]/g, '')
    if (normalized.length >= 2) return normalized.substring(0, 2).toUpperCase()
    if (normalized.length === 1) return normalized.toUpperCase()
  }

  if (title && title.trim()) {
    const words = title.trim().split(/\s+/).filter(Boolean)
    if (words.length === 1) {
      const single = words[0].replace(/[^A-Za-z0-9]/g, '')
      if (single.length >= 2) return single.substring(0, 2).toUpperCase()
      if (single.length === 1) return single.toUpperCase()
    }
    if (words.length > 1) {
      const initials = words
        .slice(0, 2)
        .map(word => word[0]?.toUpperCase())
        .filter(Boolean)
        .join('')
      if (initials) return initials
    }
  }

  return '??'
}

const getCapacityPercentage = (session) => {
  if (!session || !session.maxCapacity || session.maxCapacity === 0) return 0
  return Math.round(((session.currentRegistrations || 0) / session.maxCapacity) * 100)
}

const getCapacityProgressColor = (session) => {
  const percentage = getCapacityPercentage(session)
  if (percentage >= 90) return 'bg-red-500'
  if (percentage >= 75) return 'bg-yellow-500'
  return 'bg-brand-primary'
}

const sessionDateFormatter = new Intl.DateTimeFormat('pt-PT', {
  day: '2-digit',
  month: '2-digit',
  year: 'numeric'
})

const sessionTimeFormatter = new Intl.DateTimeFormat('pt-PT', {
  hour: '2-digit',
  minute: '2-digit'
})

const formatDate = (dateString) => {
  if (!dateString) return '—'
  const parsed = toDayjs(dateString)
  if (!parsed) return '—'
  return sessionDateFormatter.format(parsed.toDate())
}

const formatTime = (dateString) => {
  if (!dateString) return '—'
  const parsed = toDayjs(dateString)
  if (!parsed) return '—'
  return sessionTimeFormatter.format(parsed.toDate())
}

// Lifecycle
onMounted(async () => {
  await loadCertifications() // Carregar certificações primeiro (apenas uma vez)
  refresh() // Depois carregar resto dos dados
})

// Watchers
watch(
  () => filterState.query,
  (newValue, oldValue) => {
    if (newValue !== oldValue) {
      // Debounce search
      clearTimeout(searchTimeout)
      searchTimeout = setTimeout(() => {
        loadSessions({ page: 0 }, { silent: true }).catch(() => {
          toast.showToast(t('errors.loadData', 'Error loading data'), 'error')
        })
      }, 300)
    }
  }
)

let searchTimeout = null
</script>