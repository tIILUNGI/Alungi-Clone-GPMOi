<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <svg class="w-8 h-8 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.663 17h4.673M12 3v1m6.364 1.636l-.707.707M21 12h-1M4 12H3m3.343-5.657l-.707-.707m2.828 9.9a5 5 0 117.072 0l-.548.547A3.374 3.374 0 0014 18.469V19a2 2 0 11-4 0v-.531c0-.895-.356-1.754-.988-2.386l-.548-.547z" />
          </svg>
          {{ t('simulator.title') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ t('simulator.subtitle') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <ActionButton
          :text="t('simulator.studyTips')"
          variant="primary"
          size="sm"
          @click="showTipsModal = true"
        >
          <template #leftIcon>
            <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.663 17h4.673M12 3v1m6.364 1.636l-.707.707M21 12h-1M4 12H3m3.343-5.657l-.707-.707m2.828 9.9a5 5 0 117.072 0l-.548.547A3.374 3.374 0 0014 18.469V19a2 2 0 11-4 0v-.531c0-.895-.356-1.754-.988-2.386l-.548-.547z" />
            </svg>
          </template>
        </ActionButton>
      </div>
    </div>

    <!-- Practice Statistics -->
    <SimulatorStats ref="statsRef" />

    <!-- New Practice Session -->
    <SimulatorConfigForm 
      :preselected-cert-id="preselectedCertId"
      @start="handleStartSimulation" 
    />

    <!-- Practice History Section -->
    <div class="bg-white dark:bg-gray-900 rounded-xl shadow-sm border border-gray-200 dark:border-gray-700">
      <div class="p-6 border-b border-gray-200 dark:border-gray-700">
        <div class="flex items-center justify-between">
          <div>
            <h2 class="text-xl font-bold text-gray-900 dark:text-white flex items-center gap-2">
              <svg class="w-6 h-6 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              {{ t('simulator.history.title') }}
            </h2>
            <p class="mt-1 text-sm text-gray-600 dark:text-gray-400">
              {{ t('simulator.history.description') }}
            </p>
          </div>
          <ActionButton
            v-if="attempts.length > 0"
            :text="t('common.refresh')"
            variant="outline"
            size="sm"
            @click="() => loadAttempts(pagination.currentPage)"
          >
            <template #leftIcon>
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
              </svg>
            </template>
          </ActionButton>
        </div>
      </div>

      <div class="p-3">
        <DataTable
          :columns="historyColumns"
          :data="attempts"
          :loading="loadingAttempts"
          :current-page="pagination.currentPage + 1"
          :total-items="pagination.totalElements"
          :page-size="pagination.pageSize"
          :server-pagination="true"
          @page-change="handlePageChange"
        >
          <!-- Custom cell for status -->
          <template #cell-status="{ row }">
            <span 
              class="px-2 py-1 text-xs font-medium rounded-full"
              :class="getStatusClass(row)"
            >
              {{ getStatusLabel(row) }}
            </span>
          </template>

          <!-- Custom cell for actions -->
          <template #cell-actions="{ row }">
            <div class="flex items-center gap-2">
              <ActionButton
                v-if="row.status === 'IN_PROGRESS'"
                :text="t('simulator.history.resume')"
                variant="primary"
                size="sm"
                @click="handleResumeHistory(row.id)"
              />
              <ActionButton
                v-if="row.status === 'IN_PROGRESS'"
                :text="t('simulator.history.cancel')"
                variant="danger"
                size="sm"
                @click="handleCancelHistory(row.id)"
              />
            <ActionButton
              v-if="row.status === 'GRADED'"
              :text="t('simulator.history.viewResults')"
              variant="secondary"
              size="sm"
              @click="handleViewResults(row.id)"
            />
          </div>
        </template>

        <template #empty>
          <EmptyState
            :title="t('simulator.history.noHistory')"
            :description="t('simulator.history.noHistoryDesc')"
          />
        </template>
      </DataTable>
      </div>
    </div>

    <!-- Study Tips Modal -->
    <Modal v-model="showTipsModal" :title="t('simulator.studyTipsTitle')" size="lg">
      <!-- Intro -->
      <div class="mb-6 p-4 bg-blue-50 dark:bg-blue-900/20 border border-blue-200 dark:border-blue-800 rounded-lg">
        <div class="flex items-start gap-3">
          <svg class="w-6 h-6 text-blue-600 dark:text-blue-400 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <div>
            <h3 class="font-semibold text-blue-900 dark:text-blue-100 mb-1">
              {{ t('simulator.tips.intro') }}
            </h3>
            <p class="text-sm text-blue-800 dark:text-blue-200">
              {{ t('simulator.tips.introDesc') }}
            </p>
          </div>
        </div>
      </div>

      <!-- Tips Grid -->
      <div class="space-y-4">
        <div 
          v-for="(tip, index) in studyTips" 
          :key="index" 
          class="relative p-5 bg-white dark:bg-gray-800 border-2 border-gray-200 dark:border-gray-700 rounded-xl hover:border-brand-primary/50 dark:hover:border-brand-primary/50 transition-all duration-200 group"
        >
          <div class="absolute -top-3 -left-3 w-8 h-8 bg-brand-primary text-white rounded-full flex items-center justify-center font-bold text-sm shadow-lg group-hover:scale-110 transition-transform">
            {{ index + 1 }}
          </div>
          
          <div class="flex items-start gap-4">
            <div class="flex-shrink-0 w-12 h-12 bg-brand-primary/10 dark:bg-brand-primary/20 rounded-lg flex items-center justify-center group-hover:bg-brand-primary/20 dark:group-hover:bg-brand-primary/30 transition-colors">
              <div v-html="tip.icon" class="w-6 h-6 text-brand-primary [&>svg]:w-full [&>svg]:h-full"></div>
            </div>
            
            <div class="flex-1">
              <h4 class="font-semibold text-lg text-gray-900 dark:text-white mb-2 group-hover:text-brand-primary transition-colors">
                {{ tip.title }}
              </h4>
              <p class="text-sm text-gray-600 dark:text-gray-400 leading-relaxed">
                {{ tip.description }}
              </p>
              
              <div v-if="tip.category" class="mt-3">
                <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-gray-100 dark:bg-gray-700 text-gray-800 dark:text-gray-300">
                  {{ tip.category }}
                </span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Footer -->
      <div class="mt-6 p-4 bg-emerald-50 dark:bg-emerald-900/20 border border-emerald-200 dark:border-emerald-800 rounded-lg">
        <div class="flex items-center gap-3">
          <svg class="w-5 h-5 text-emerald-600 dark:text-emerald-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <p class="text-sm text-emerald-800 dark:text-emerald-200">
            <strong>{{ t('simulator.tips.ready') }}</strong> {{ t('simulator.tips.readyDesc') }}
          </p>
        </div>
      </div>
    </Modal>

    <!-- Attempt In Progress Modal -->
    <Modal v-model="showInProgressModal" :title="t('simulator.inProgress.title')" size="md">
      <div class="space-y-4">
        <div class="p-4 bg-amber-50 dark:bg-amber-900/20 border border-amber-200 dark:border-amber-800 rounded-lg">
          <div class="flex items-start gap-3">
            <svg class="w-6 h-6 text-amber-600 dark:text-amber-400 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" />
            </svg>
            <div>
              <h3 class="font-semibold text-amber-900 dark:text-amber-100 mb-1">
                {{ t('simulator.inProgress.message') }}
              </h3>
              <p class="text-sm text-amber-800 dark:text-amber-200">
                {{ t('simulator.inProgress.description') }}
              </p>
            </div>
          </div>
        </div>

        <div class="flex flex-col sm:flex-row gap-3">
          <ActionButton
            variant="primary"
            class="flex-1"
            @click="handleResumeAttempt"
          >
            <template #icon>
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14.752 11.168l-3.197-2.132A1 1 0 0010 9.87v4.263a1 1 0 001.555.832l3.197-2.132a1 1 0 000-1.664z" />
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
            </template>
            {{ t('simulator.inProgress.resume') }}
          </ActionButton>
          
          <ActionButton
            variant="secondary"
            class="flex-1"
            @click="handleCancelAndStartNew"
          >
            <template #icon>
              <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
              </svg>
            </template>
            {{ t('simulator.inProgress.cancelAndNew') }}
          </ActionButton>
        </div>
      </div>
    </Modal>
  </div>
</template>

```

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useRouter, useRoute } from 'vue-router'
import { useExamStore } from '@/stores/exam'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import SimulatorStats from '@/components/simulator/SimulatorStats.vue'
import SimulatorConfigForm from '@/components/simulator/SimulatorConfigForm.vue'
import ActionButton from '@/components/ActionButton.vue'
import Modal from '@/components/Modal.vue'
import DataTable from '@/components/DataTable.vue'
import EmptyState from '@/components/EmptyState.vue'
import { toDayjs } from '@/utils/temporal'

const { t } = useI18n()
const router = useRouter()
const route = useRoute()
const examStore = useExamStore()
const { showToast } = useToast()

// Refs
const statsRef = ref(null)
const showTipsModal = ref(false)
const showInProgressModal = ref(false)
const inProgressAttemptId = ref(null)
// Capturar certId da URL imediatamente (antes do componente filho montar)
const preselectedCertId = ref(route.query.certId || null)

// Practice history refs
const attempts = ref([])
const loadingAttempts = ref(false)
const pagination = ref({
  currentPage: 0,
  totalPages: 0,
  totalElements: 0,
  pageSize: 10
})

// Study tips com ícones SVG inline
const studyTips = [
  {
    title: t('simulator.tips.readCarefully'),
    description: t('simulator.tips.readCarefullyDesc'),
    category: t('simulator.tips.essential'),
    icon: `<svg fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" /></svg>`
  },
  {
    title: t('simulator.tips.timeManagement'),
    description: t('simulator.tips.timeManagementDesc'),
    category: t('simulator.tips.essential'),
    icon: `<svg fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>`
  },
  {
    title: t('simulator.tips.elimination'),
    description: t('simulator.tips.eliminationDesc'),
    category: t('simulator.tips.strategy'),
    icon: `<svg fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-6 9l2 2 4-4" /></svg>`
  },
  {
    title: t('simulator.tips.flagQuestions'),
    description: t('simulator.tips.flagQuestionsDesc'),
    category: t('simulator.tips.technique'),
    icon: `<svg fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 21v-4m0 0V5a2 2 0 012-2h6.586a1 1 0 01.707.293l2.414 2.414a1 1 0 00.707.293H19a2 2 0 012 2v11a2 2 0 01-2 2H5a2 2 0 01-2-2z" /></svg>`
  },
  {
    title: t('simulator.tips.reviewAnswers'),
    description: t('simulator.tips.reviewAnswersDesc'),
    category: t('simulator.tips.technique'),
    icon: `<svg fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>`
  },
  {
    title: t('simulator.tips.stayCalm'),
    description: t('simulator.tips.stayCalmDesc'),
    category: t('simulator.tips.mindset'),
    icon: `<svg fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" /></svg>`
  }
]

// Table columns para histórico de práticas
const historyColumns = computed(() => [
  {
    key: 'certificationTitle',
    label: t('simulator.history.certification'),
    sortable: true
  },
  {
    key: 'questionCount',
    label: t('simulator.history.questions'),
    sortable: true,
    align: 'center',
    formatter: (value) => value || '-'
  },
  {
    key: 'timeLimit',
    label: t('simulator.history.timeLimit'),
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
    label: t('simulator.history.startTime'),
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
    label: t('simulator.history.score'),
    sortable: true,
    align: 'right',
    formatter: (value, row) => {
      if (!row || row.status !== 'GRADED') return '-'
      
      // Usa row.score diretamente em vez de value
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

// Helper functions para status
const getStatusClass = (row) => {
  const statusConfig = {
    'IN_PROGRESS': 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400',
    'GRADED': row.passed 
      ? 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-400'
      : 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400',
    'ABANDONED': 'bg-gray-100 text-gray-800 dark:bg-gray-700 dark:text-gray-400',
    'EXPIRED': 'bg-orange-100 text-orange-800 dark:bg-orange-900/30 dark:text-orange-400'
  }
  return statusConfig[row.status] || statusConfig['ABANDONED']
}

const getStatusLabel = (row) => {
  if (row.status === 'GRADED') {
    return row.passed ? t('simulator.history.statusPassed') : t('simulator.history.statusFailed')
  }
  const statusLabels = {
    'IN_PROGRESS': t('simulator.history.statusInProgress'),
    'ABANDONED': t('simulator.history.statusAbandoned'),
    'EXPIRED': t('simulator.history.statusExpired')
  }
  return statusLabels[row.status] || row.status
}

// Functions para carregar histórico
const loadAttempts = async (page = 0) => {
  try {
    loadingAttempts.value = true
    // Carrega apenas tentativas de simulação (não oficiais)
    const response = await api.getUserSimulations(page, pagination.value.pageSize)
    
    attempts.value = response.content || []
    pagination.value = {
      currentPage: response.pageNumber,
      totalPages: response.totalPages,
      totalElements: response.totalElements,
      pageSize: response.pageSize
    }
  } catch (error) {
    console.error('Error loading practice history:', error)
    showToast(t('simulator.history.loadError'), 'error')
  } finally {
    loadingAttempts.value = false
  }
}

const handlePageChange = (page) => {
  // DataTable usa páginas 1-indexed, mas backend usa 0-indexed
  loadAttempts(page - 1)
}

const handleResumeHistory = (attemptId) => {
  router.push({ name: 'practice-session', params: { attemptId } })
}

const handleCancelHistory = async (attemptId) => {
  try {
    await api.cancelAttempt(attemptId)
    showToast(t('simulator.history.cancelled'), 'success')
    await loadAttempts(pagination.value.currentPage)
    // Atualizar estatísticas
    if (statsRef.value) {
      statsRef.value.loadStats()
    }
  } catch (error) {
    console.error('Error cancelling attempt:', error)
    showToast(t('simulator.history.cancelError'), 'error')
  }
}

const handleViewResults = (attemptId) => {
  router.push({ name: 'practice-result', params: { id: attemptId } })
}

// Lifecycle
onMounted(() => {
  loadAttempts()
})

// Functions

const handleStartSimulation = async ({ certId, count, duration }) => {
  try {
    // Chamar store action e obter o response
    const response = await examStore.startSimulator(
      certId,
      count,
      duration
    )
    
    // Redirecionar para a página dedicada de prática
    if (response?.attemptId) {
      router.push({ name: 'practice-session', params: { attemptId: response.attemptId } })
    } else {
      throw new Error('No attempt ID returned')
    }
  } catch (error) {
    console.error('Error starting simulation:', error)
    
    // Extrair mensagem de erro do backend
    let errorMessage = t('simulator.startError')
    
    if (error.response?.data?.message) {
      const backendMessage = error.response.data.message
      
      // Verificar se já existe uma tentativa em progresso
      if (backendMessage.includes('tentativa em andamento') || 
          backendMessage.includes('attempt in progress') ||
          backendMessage.includes('ID da tentativa:')) {
        // Extrair o ID da tentativa da mensagem
        const match = backendMessage.match(/ID da tentativa:\s*([a-f0-9-]+)/i)
        if (match) {
          inProgressAttemptId.value = match[1]
          showInProgressModal.value = true
          return // Não mostrar toast, mostrar modal
        }
      }
      
      const lowerMessage = backendMessage.toLowerCase()
      
      // Mapear erros específicos do backend para traduções
      if (lowerMessage.includes('nenhum template ativo') || 
          lowerMessage.includes('no active template') ||
          lowerMessage.includes('template ativo encontrado')) {
        errorMessage = t('simulator.errors.noActiveTemplate')
      } else if (lowerMessage.includes('número insuficiente') || 
                 lowerMessage.includes('insufficient') ||
                 lowerMessage.includes('questões disponíveis')) {
        errorMessage = t('simulator.errors.insufficientQuestions')
      } else if (lowerMessage.includes('nenhum template') || 
                 lowerMessage.includes('template não encontrado') ||
                 lowerMessage.includes('no template found')) {
        errorMessage = t('simulator.errors.noTemplate')
      } else {
        // Usar a mensagem do backend se não for um erro mapeado
        errorMessage = backendMessage
      }
    }
    
    showToast(errorMessage, 'error')
  }
}

const handleResumeAttempt = () => {
  if (inProgressAttemptId.value) {
    router.push({ name: 'practice-session', params: { attemptId: inProgressAttemptId.value } })
  }
  showInProgressModal.value = false
}

const handleCancelAndStartNew = async () => {
  if (!inProgressAttemptId.value) return
  
  try {
    // Cancelar a tentativa em progresso
    await api.cancelAttempt(inProgressAttemptId.value)
    showInProgressModal.value = false
    inProgressAttemptId.value = null
    showToast(t('simulator.attemptCancelled'), 'success')
    
    // Tentar iniciar novamente (o componente filho vai reenviar o form)
    // Não fazemos nada aqui, o usuário terá que clicar novamente
  } catch (error) {
    console.error('Error cancelling attempt:', error)
    showToast(t('simulator.cancelError'), 'error')
  }
}
</script>

<style scoped>
.card {
  @apply bg-white dark:bg-gray-900 rounded-xl border border-gray-200 dark:border-gray-700 shadow-sm;
}
</style>
