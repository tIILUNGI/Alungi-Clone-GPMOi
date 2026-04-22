<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <ClipboardDocumentListIcon class="w-8 h-8 text-brand-primary" />
          {{ $t('myApplications.title') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ $t('myApplications.subtitle') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <ActionButton
          :text="$t('myApplications.browseCertifications')"
          variant="outline"
          size="sm"
          :left-icon="MagnifyingGlassIcon"
          @click="$router.push('/app/available-certifications')"
        />
        <ActionButton
          :text="$t('common.refresh', 'Refresh')"
          variant="primary"
          size="sm"
          :left-icon="ArrowPathIcon"
          @click="loadApplications"
          :loading="loading"
        />
      </div>
    </div>

    <!-- Statistics Cards -->
    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="getStatusCount('PENDING_APPROVAL')"
        :label="$t('myApplications.status.pending')"
        :description="$t('myApplications.stats.pendingDesc')"
        :icon-component="ClockIcon"
        variant="warning"
      />
      
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="getStatusCount('PAYMENT_CONFIRMED')"
        :label="$t('myApplications.status.paymentConfirmed')"
        :description="$t('myApplications.stats.readyDesc')"
        :icon-component="CheckCircleIcon"
        variant="primary"
      />
      
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="getStatusCount('APPROVED')"
        :label="$t('myApplications.status.approved')"
        :description="$t('myApplications.stats.approvedDesc')"
        :icon-component="CheckIcon"
        variant="secondary"
      />
      
      <component :is="loading ? StatsCardSkeleton : StatsCard"
        :value="getStatusCount('COMPLETED')"
        :label="$t('myApplications.status.completed')"
        :description="$t('myApplications.stats.completedDesc')"
        :icon-component="AcademicCapIcon"
        variant="info"
      />
    </div>

    <!-- Filters -->
    <div class="card p-6">
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-2">
          <FunnelIcon class="w-5 h-5 text-gray-500 dark:text-gray-400" />
          {{ $t('myApplications.filters.status') }}
        </h2>
        <div class="flex items-center gap-2">
          <ActionButton
            v-if="statusFilter"
            :text="$t('common.clear', 'Limpar')"
            variant="ghost"
            size="sm"
            @click="clearFilter"
          />
          <span class="text-sm text-gray-500 dark:text-gray-400">
            {{ displayedApplications.length }} de {{ allApplications.length }} candidaturas
          </span>
        </div>
      </div>
      
      <div class="grid gap-4 md:grid-cols-3">
        <!-- Status Filter -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ $t('myApplications.filters.status') }}
          </label>
          <select v-model="statusFilter" @change="applyFilter" class="input">
            <option value="">{{ $t('myApplications.filters.all') }}</option>
            <option value="PENDING_APPROVAL">{{ $t('myApplications.status.pending') }}</option>
            <option value="AWAITING_PAYMENT">{{ $t('myApplications.status.awaitingPayment') }}</option>
            <option value="PAYMENT_CONFIRMED">{{ $t('myApplications.status.paymentConfirmed') }}</option>
            <option value="APPROVED">{{ $t('myApplications.status.approved') }}</option>
            <option value="REJECTED">{{ $t('myApplications.status.rejected') }}</option>
            <option value="COMPLETED">{{ $t('myApplications.status.completed') }}</option>
          </select>
        </div>
      </div>
    </div>

    <!-- Loading State -->
    <TableSkeleton v-if="loading" />

    <!-- Applications List -->
    <div v-else-if="displayedApplications.length > 0" class="space-y-6">
      <!-- Applications Cards -->
      <div class="grid gap-4">
        <div v-for="app in paginatedApplications" :key="app.id" 
             class="card p-6 hover:shadow-md transition-shadow">
          <div class="flex items-start justify-between gap-4">
            <!-- Application Info -->
            <div class="flex-1 space-y-4">
              <div class="flex items-center gap-3 flex-wrap">
                <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
                  {{ app.certificationTitle || 'Certificação' }}
                </h3>
                <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium"
                      :class="getStatusColor(app.status)">
                  {{ getStatusLabel(app.status) }}
                </span>
                <span v-if="app.applicationCode" class="text-xs text-gray-500 dark:text-gray-400 font-mono">
                  {{ app.applicationCode }}
                </span>
              </div>

              <div class="flex flex-wrap gap-x-6 gap-y-2 text-sm text-gray-600 dark:text-gray-400">
                <div class="flex items-center gap-1">
                  <CalendarIcon class="w-4 h-4" />
                  <span>{{ $t('myApplications.applied') }}: {{ formatDate(app.createdAt) }}</span>
                </div>
                <div v-if="app.price !== null && app.price !== undefined" class="flex items-center gap-1">
                  <span class="font-semibold text-green-700 dark:text-green-400">{{ formatPrice(app.price, app.applicationType, 'USD') }}</span>
                </div>
                <div v-if="app.paymentStatus" class="flex items-center gap-1">
                  <CheckCircleIcon class="w-4 h-4" />
                  <span>{{ getPaymentStatusLabel(app.paymentStatus) }}</span>
                </div>
                <div v-if="app.scheduledDate" class="flex items-center gap-1">
                  <CalendarDaysIcon class="w-4 h-4" />
                  <span>{{ $t('myApplications.scheduled') }}: {{ formatDate(app.scheduledDate) }}</span>
                </div>
              </div>

              <!-- Rejection Reason -->
              <div v-if="app.status === 'REJECTED' && app.rejectionReason" 
                   class="p-3 bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800 rounded">
                <div class="flex items-start gap-2">
                  <ExclamationTriangleIcon class="w-4 h-4 text-red-500 mt-0.5 flex-shrink-0" />
                  <div>
                    <p class="text-sm font-medium text-red-700 dark:text-red-300">
                      {{ $t('myApplications.rejectionReason') }}
                    </p>
                    <p class="text-sm text-red-600 dark:text-red-400 mt-1">
                      {{ app.rejectionReason }}
                    </p>
                  </div>
                </div>
              </div>

              <!-- Status Messages -->
              <div v-if="app.status === 'AWAITING_PAYMENT'" 
                   class="p-3 bg-blue-50 dark:bg-blue-900/20 border border-blue-200 dark:border-blue-800 rounded">
                <div class="flex items-start gap-2">
                  <InformationCircleIcon class="w-4 h-4 text-blue-500 mt-0.5 flex-shrink-0" />
                  <p class="text-sm text-blue-700 dark:text-blue-300">
                    {{ $t('myApplications.awaitingPaymentMessage') }}
                  </p>
                </div>
              </div>

              <div v-if="app.status === 'PAYMENT_CONFIRMED'" 
                   class="p-3 bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded">
                <div class="flex items-start gap-2">
                  <CheckCircleIcon class="w-4 h-4 text-green-500 mt-0.5 flex-shrink-0" />
                  <p class="text-sm text-green-700 dark:text-green-300">
                    {{ $t('myApplications.paymentConfirmedMessage') }}
                  </p>
                </div>
              </div>
            </div>

            <!-- Actions -->
            <div class="flex flex-col gap-2">
              <ActionButton
                v-if="app.status === 'PAYMENT_CONFIRMED' && !app.scheduledDate"
                :text="$t('myApplications.scheduleExam')"
                variant="primary"
                size="sm"
                :left-icon="CalendarDaysIcon"
                @click="scheduleExam(app)"
              />
              <ActionButton
                v-if="app.status === 'PAYMENT_CONFIRMED' && app.applicationType === 'EXAM_WITH_TRAINING'"
                :text="$t('myApplications.accessElearning')"
                variant="outline"
                size="sm"
                :left-icon="BookOpenIcon"
                @click="accessElearning()"
              />
            </div>
          </div>
        </div>
      </div>

      <!-- Pagination -->
      <div v-if="totalPages > 1" class="flex items-center justify-between">
        <p class="text-sm text-gray-700 dark:text-gray-300">
          {{ $t('common.showingResults', { 
            from: (currentPage * pageSize) + 1, 
            to: Math.min((currentPage + 1) * pageSize, displayedApplications.length),
            total: displayedApplications.length 
          }) }}
        </p>
        <div class="flex gap-2">
          <ActionButton
            :text="$t('common.previous')"
            variant="outline"
            size="sm"
            :disabled="currentPage === 0"
            @click="previousPage"
          />
          <ActionButton
            :text="$t('common.next')"
            variant="outline"
            size="sm"
            :disabled="currentPage >= totalPages - 1"
            @click="nextPage"
          />
        </div>
      </div>
    </div>

    <!-- Empty State -->
    <EmptyState
      v-else-if="!loading"
      :title="statusFilter ? $t('myApplications.noFilterResults') : $t('myApplications.emptyTitle')"
      :description="statusFilter ? $t('myApplications.noFilterResultsDesc') : $t('myApplications.emptyDescription')"
      :icon-component="statusFilter ? FunnelIcon : ClipboardDocumentListIcon"
      :primary-action="statusFilter ? $t('common.clear', 'Limpar') : $t('myApplications.browseCertifications')"
      @primary-action="statusFilter ? clearFilter() : $router.push('/app/available-certifications')"
    />
    
    <!-- Schedule Exam Modal -->
    <ScheduleExamModal
      :is-open="showScheduleModal"
      :application="selectedApplication"
      :exam-duration="selectedExamDuration"
      @close="closeScheduleModal"
      @confirm="confirmSchedule"
    />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useAuthStore } from '@/stores/auth'
import { useToast } from '@/composables/useToast'
import { usePriceDisplay } from '@/composables/usePriceDisplay'
import api from '@/services/api'
import { formatDateDisplay } from '@/utils/temporal'

// Icons
import { 
  ClipboardDocumentListIcon,
  CalendarIcon,
  TagIcon,
  CurrencyDollarIcon,
  CalendarDaysIcon,
  BookOpenIcon,
  ArrowPathIcon,
  MagnifyingGlassIcon,
  FunnelIcon,
  ClockIcon,
  CheckCircleIcon,
  CheckIcon,
  AcademicCapIcon,
  ExclamationTriangleIcon,
  InformationCircleIcon
} from '@heroicons/vue/24/outline'

// Components
import ActionButton from '@/components/ActionButton.vue'
import EmptyState from '@/components/EmptyState.vue'
import ScheduleExamModal from '@/components/ScheduleExamModal.vue'
import TableSkeleton from '@/components/TableSkeleton.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'

// Composables
const { t } = useI18n()
const authStore = useAuthStore()
const { showToast } = useToast()
const router = useRouter()

// State
const loading = ref(false)
const allApplications = ref([])
const statusFilter = ref('')

// Modal
const showScheduleModal = ref(false)
const selectedApplication = ref(null)
const selectedExamDuration = ref(null)

// Pagination
const currentPage = ref(0)
const pageSize = ref(10)

// Computed properties
const displayedApplications = computed(() => {
  if (!statusFilter.value) return allApplications.value
  return allApplications.value.filter(app => app.status === statusFilter.value)
})

const paginatedApplications = computed(() => {
  const start = currentPage.value * pageSize.value
  const end = start + pageSize.value
  return displayedApplications.value.slice(start, end)
})

const totalPages = computed(() => {
  return Math.ceil(displayedApplications.value.length / pageSize.value)
})

// Statistics
const getStatusCount = (status) => {
  return allApplications.value.filter(app => app.status === status).length
}

// Load applications
const loadApplications = async () => {
  try {
    loading.value = true
    
    const response = await api.getMyApplications()
    
    allApplications.value = response.content || response || []
    
  } catch (error) {
    console.error('Error loading applications:', error)
    showToast(t('myApplications.messages.loadError'), 'error')
    
    // Set empty state on error
    allApplications.value = []
  } finally {
    loading.value = false
  }
}

// Filter methods
const applyFilter = () => {
  currentPage.value = 0 // Reset to first page when filtering
}

const clearFilter = () => {
  statusFilter.value = ''
  currentPage.value = 0
}

// Pagination methods
const nextPage = () => {
  if (currentPage.value < totalPages.value - 1) {
    currentPage.value++
  }
}

const previousPage = () => {
  if (currentPage.value > 0) {
    currentPage.value--
  }
}

// Format date
const formatDate = (value) => formatDateDisplay(value, 'DD/MM/YYYY')

// Format price
const formatPrice = (price, applicationType, currency = 'USD') => {
  if (price === null || price === undefined) return ''
  
  // Handle free price
  if (price === 0) {
    const typeLabel = applicationType === 'EXAM_WITH_TRAINING' 
      ? t('myApplications.applicationType.examWithTraining')
      : t('myApplications.applicationType.examOnly')
    return `${t('common.free')} (${typeLabel})`
  }
  
  // Formatar com separador de milhares
  const formattedPrice = `$${Number(price).toLocaleString('en-US', {
    minimumFractionDigits: 2,
    maximumFractionDigits: 2
  })}`
  
  const typeLabel = applicationType === 'EXAM_WITH_TRAINING' 
    ? t('myApplications.applicationType.examWithTraining')
    : t('myApplications.applicationType.examOnly')
  
  return `${formattedPrice} (${typeLabel})`
}

// Status badge color classes
const getStatusColor = (status) => {
  const colors = {
    'PENDING_APPROVAL': 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/20 dark:text-yellow-300',
    'AWAITING_PAYMENT': 'bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-300',
    'PAYMENT_CONFIRMED': 'bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-300',
    'APPROVED': 'bg-emerald-100 text-emerald-800 dark:bg-emerald-900/20 dark:text-emerald-300',
    'REJECTED': 'bg-red-100 text-red-800 dark:bg-red-900/20 dark:text-red-300',
    'COMPLETED': 'bg-purple-100 text-purple-800 dark:bg-purple-900/20 dark:text-purple-300'
  }
  return colors[status] || 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-300'
}

// Status label
const getStatusLabel = (status) => {
  const labels = {
    'PENDING_APPROVAL': t('myApplications.status.pending'),
    'AWAITING_PAYMENT': t('myApplications.status.awaitingPayment'),
    'PAYMENT_CONFIRMED': t('myApplications.status.paymentConfirmed'),
    'APPROVED': t('myApplications.status.approved'),
    'REJECTED': t('myApplications.status.rejected'),
    'COMPLETED': t('myApplications.status.completed')
  }
  return labels[status] || status
}

// Application type label
const getApplicationTypeLabel = (type) => {
  const labels = {
    'EXAM_ONLY': t('myApplications.applicationType.examOnly'),
    'EXAM_WITH_TRAINING': t('myApplications.applicationType.examWithTraining')
  }
  return labels[type] || type
}

// Payment status label
const getPaymentStatusLabel = (status) => {
  const labels = {
    'PENDING': t('payment.status.pending', 'Pending'),
    'CONFIRMED': t('payment.status.confirmed', 'Confirmed'),
    'FAILED': t('payment.status.failed', 'Failed')
  }
  return labels[status] || status
}

// Schedule exam
const scheduleExam = (application) => {
  selectedApplication.value = application
  selectedExamDuration.value = application.examDurationMinutes ?? null
  showScheduleModal.value = true
}

// Close schedule modal
const closeScheduleModal = () => {
  showScheduleModal.value = false
  selectedApplication.value = null
  selectedExamDuration.value = null
}

// Confirm schedule
const confirmSchedule = async (scheduleData) => {
  try {
    // Chamar a API para agendar o exame
    await api.scheduleExam({
      applicationId: selectedApplication.value.id,
      scheduledDate: scheduleData.scheduledDate,
      notes: scheduleData.notes
    })
    
    showToast(t('scheduleExam.success'), 'success')
    closeScheduleModal()
    
    // Recarregar candidaturas para obter dados atualizados
    await loadApplications()
  } catch (error) {
    console.error('Error scheduling exam:', error)
    
    // Mapear erros específicos do backend para mensagens localizadas
    let errorMessage = t('scheduleExam.errors.generic')
    
    if (error.response?.data?.message) {
      const backendMessage = error.response.data.message.toLowerCase()
      const status = error.response.status
      
      // Mapear mensagens baseadas no conteúdo da mensagem de erro
      if (backendMessage.includes('pagamento confirmado') || 
          backendMessage.includes('payment confirmed')) {
        errorMessage = t('scheduleExam.errors.paymentNotConfirmed')
      } else if (backendMessage.includes('já possui um exame agendado') || 
                 backendMessage.includes('already has a scheduled exam')) {
        errorMessage = t('scheduleExam.errors.alreadyScheduled')
      } else if (backendMessage.includes('sem certificação associada') || 
                 backendMessage.includes('without associated certification')) {
        errorMessage = t('scheduleExam.errors.noCertification')
      } else if (backendMessage.includes('template de exame não encontrado') || 
                 backendMessage.includes('exam template not found')) {
        errorMessage = t('scheduleExam.errors.templateNotFound')
      } else if (backendMessage.includes('assignment não encontrado') || 
                 backendMessage.includes('assignment not found') || 
                 status === 404) {
        errorMessage = t('scheduleExam.errors.notFound')
      } else if (backendMessage.includes('não pertence ao usuário') || 
                 backendMessage.includes('does not belong to user') || 
                 status === 403) {
        errorMessage = t('scheduleExam.errors.forbidden')
      }
    } else if (error.response?.status === 404) {
      errorMessage = t('scheduleExam.errors.notFound')
    } else if (error.response?.status === 403) {
      errorMessage = t('scheduleExam.errors.forbidden')
    }
    
    showToast(errorMessage, 'error')
  }
}

// Access e-learning catalog
const accessElearning = () => {
  // Navigate to learner e-learning area
  router.push({ name: 'elearning' })
}

// Initialize
onMounted(() => {
  loadApplications()
})
</script>
