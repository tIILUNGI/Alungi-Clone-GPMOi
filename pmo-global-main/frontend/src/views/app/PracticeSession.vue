<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <!-- Loading State -->
    <div v-if="loading" class="max-w-7xl mx-auto px-6 py-10">
      <div class="flex flex-col items-center justify-center py-20">
        <div class="h-16 w-16 bg-brand-primary/10 dark:bg-brand-primary/20 rounded-full flex items-center justify-center">
          <svg class="animate-spin h-8 w-8 text-brand-primary" fill="none" viewBox="0 0 24 24">
            <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
            <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
          </svg>
        </div>
        <h2 class="mt-6 text-xl font-semibold text-gray-900 dark:text-white">
          {{ t('simulator.loadingSession') }}
        </h2>
        <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
          {{ t('common.pleaseWait') }}
        </p>
      </div>
    </div>

    <!-- Error State -->
    <div v-else-if="error" class="flex items-center justify-center min-h-screen px-4">
      <div class="max-w-md w-full text-center">
        <svg class="w-16 h-16 text-red-500 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
        </svg>
        <h2 class="text-2xl font-bold text-gray-900 dark:text-white mb-2">{{ t('common.error') }}</h2>
        <p class="text-gray-600 dark:text-gray-400 mb-6">{{ error }}</p>
        <ActionButton
          :text="t('common.back')"
          variant="primary"
          @click="router.push({ name: 'simulator' })"
        />
      </div>
    </div>

    <!-- Session Content -->
    <div v-else-if="attempt" class="flex flex-col h-screen">
      <!-- Header -->
      <header class="bg-white dark:bg-gray-800 border-b border-gray-200 dark:border-gray-700 sticky top-0 z-10">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div class="flex items-center justify-between h-16">
            <!-- Left: Cert Info -->
            <div class="flex items-center gap-4">
              <button
                @click="handleExit"
                class="p-2 text-gray-500 hover:text-gray-700 dark:text-gray-400 dark:hover:text-gray-200 rounded-lg hover:bg-gray-100 dark:hover:bg-gray-700 transition-colors"
                :title="t('common.back')"
              >
                <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 19l-7-7m0 0l7-7m-7 7h18" />
                </svg>
              </button>
              <div>
                <h1 class="text-lg font-semibold text-gray-900 dark:text-white">
                  {{ attempt.certificationTitle }}
                </h1>
                <p class="text-sm text-gray-500 dark:text-gray-400">
                  {{ t('simulator.practiceMode') }}
                </p>
              </div>
            </div>

            <!-- Center: Timer -->
            <div class="flex items-center gap-2 px-4 py-2 bg-blue-50 dark:bg-blue-900/20 rounded-lg">
              <svg class="w-5 h-5 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              <span class="text-lg font-semibold" :class="timeRemaining < 300 ? 'text-red-600 dark:text-red-400' : 'text-blue-900 dark:text-blue-100'">
                {{ formattedTime }}
              </span>
            </div>

            <!-- Right: Progress -->
            <div class="flex items-center gap-4">
              <div class="text-right">
                <p class="text-sm font-medium text-gray-900 dark:text-white">
                  {{ answeredCount }} / {{ attempt.questionCount }}
                </p>
                <p class="text-xs text-gray-500 dark:text-gray-400">
                  {{ t('simulator.answered') }}
                </p>
              </div>
              <ActionButton
                :text="t('simulator.submitTest')"
                variant="primary"
                size="sm"
                @click="handleSubmitClick"
                :disabled="submitting"
              />
            </div>
          </div>
        </div>
      </header>

      <!-- Main Content Wrapper -->
      <div class="flex-1 overflow-hidden">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 h-full">
          <div class="flex h-full">
            <!-- Questions Sidebar -->
            <aside class="w-64 bg-white dark:bg-gray-800 border-r border-gray-200 dark:border-gray-700 overflow-y-auto">
              <div class="p-4">
            <h2 class="text-sm font-semibold text-gray-900 dark:text-white mb-3">
              {{ t('simulator.questionNavigation') }}
            </h2>
            <div class="grid grid-cols-4 gap-2">
              <button
                v-for="(question, index) in attempt.questions"
                :key="question.id"
                @click="currentQuestionIndex = index"
                class="aspect-square flex items-center justify-center rounded-lg text-sm font-medium transition-all"
                :class="getQuestionButtonClass(index)"
              >
                {{ index + 1 }}
              </button>
            </div>

            <!-- Legend -->
            <div class="mt-6 space-y-2">
              <div class="flex items-center gap-2 text-xs text-gray-600 dark:text-gray-400">
                <div class="w-6 h-6 rounded-lg bg-emerald-100 dark:bg-emerald-900/30 border-2 border-emerald-500"></div>
                {{ t('simulator.answered') }}
              </div>
              <div class="flex items-center gap-2 text-xs text-gray-600 dark:text-gray-400">
                <div class="w-6 h-6 rounded-lg bg-amber-100 dark:bg-amber-900/30 border-2 border-amber-500"></div>
                {{ t('simulator.flagged') }}
              </div>
              <div class="flex items-center gap-2 text-xs text-gray-600 dark:text-gray-400">
                <div class="w-6 h-6 rounded-lg bg-gray-100 dark:bg-gray-700 border-2 border-gray-300 dark:border-gray-600"></div>
                {{ t('simulator.remaining') }}
              </div>
            </div>
          </div>
        </aside>

        <!-- Question Area -->
        <main class="flex-1 overflow-y-auto p-6">
          <div v-if="currentQuestion">
            <!-- Question Header -->
            <div class="flex items-center justify-between mb-6">
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
                {{ t('simulator.question') }} {{ currentQuestionIndex + 1 }} {{ t('common.of') }} {{ attempt.questionCount }}
              </h2>
              <button
                @click="toggleFlag"
                class="flex items-center gap-2 px-4 py-2 rounded-lg transition-colors"
                :class="currentQuestion.flagged 
                  ? 'bg-amber-100 dark:bg-amber-900/30 text-amber-700 dark:text-amber-300 hover:bg-amber-200 dark:hover:bg-amber-900/50'
                  : 'bg-gray-100 dark:bg-gray-700 text-gray-600 dark:text-gray-400 hover:bg-gray-200 dark:hover:bg-gray-600'"
              >
                <svg class="w-5 h-5" fill="currentColor" viewBox="0 0 20 20">
                  <path d="M3 6a3 3 0 013-3h10a1 1 0 01.8 1.6L14.25 8l2.55 3.4A1 1 0 0116 13H6a1 1 0 00-1 1v3a1 1 0 11-2 0V6z" />
                </svg>
                {{ currentQuestion.flagged ? t('simulator.flagged') : t('simulator.markForReview') }}
              </button>
            </div>

            <!-- Question Content -->
            <div class="card p-6 mb-6">
              <p class="text-lg text-gray-900 dark:text-white leading-relaxed whitespace-pre-wrap">
                {{ currentQuestion.content }}
              </p>
            </div>

            <!-- Options -->
            <div class="space-y-3">
              <label
                v-for="option in currentQuestion.options"
                :key="option.id"
                class="card p-4 cursor-pointer transition-all border-2 flex items-start gap-3"
                :class="isOptionSelected(option.id)
                  ? 'border-brand-primary bg-brand-primary/5 dark:bg-brand-primary/10'
                  : 'border-gray-200 dark:border-gray-700 hover:border-gray-300 dark:hover:border-gray-600'"
              >
                <input
                  :type="currentQuestion.type === 'SINGLE_CHOICE' ? 'radio' : 'checkbox'"
                  :name="currentQuestion.type === 'SINGLE_CHOICE' ? `question-${currentQuestion.id}` : undefined"
                  :value="option.id"
                  :checked="isOptionSelected(option.id)"
                  @change="toggleOption(option.id)"
                  class="mt-1 w-5 h-5 border-gray-300 text-brand-primary focus:ring-brand-primary cursor-pointer"
                  :class="currentQuestion.type === 'SINGLE_CHOICE' ? 'rounded-full' : 'rounded'"
                />
                <span class="flex-1 text-gray-900 dark:text-white select-none">
                  {{ option.text }}
                </span>
              </label>
            </div>

            <!-- Navigation -->
            <div class="flex items-center justify-between mt-8">
              <ActionButton
                :text="t('simulator.previous')"
                variant="outline"
                :disabled="currentQuestionIndex === 0"
                @click="previousQuestion"
              />
              <ActionButton
                :text="currentQuestionIndex === attempt.questionCount - 1 ? t('simulator.submitTest') : t('simulator.next')"
                variant="primary"
                @click="currentQuestionIndex === attempt.questionCount - 1 ? handleSubmitClick() : nextQuestion()"
              />
            </div>
          </div>
        </main>
          </div>
        </div>
      </div>
    </div>

    <!-- Submit Confirmation Modal -->
    <Modal v-model="showSubmitModal" :title="t('simulator.submitConfirmation')">
      <div class="space-y-4">
        <p class="text-gray-600 dark:text-gray-400">
          {{ t('simulator.submitWarningDesc') }}
        </p>

        <div class="grid grid-cols-3 gap-4 p-4 bg-gray-50 dark:bg-gray-800 rounded-lg">
          <div class="text-center">
            <p class="text-2xl font-bold text-gray-900 dark:text-white">{{ answeredCount }}</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('simulator.questionsAnswered') }}</p>
          </div>
          <div class="text-center">
            <p class="text-2xl font-bold text-gray-900 dark:text-white">{{ flaggedCount }}</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('simulator.questionsFlagged') }}</p>
          </div>
          <div class="text-center">
            <p class="text-2xl font-bold text-gray-900 dark:text-white">{{ unansweredCount }}</p>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('simulator.remaining') }}</p>
          </div>
        </div>

        <div class="flex gap-3 justify-end">
          <ActionButton
            :text="t('common.cancel')"
            variant="outline"
            @click="showSubmitModal = false"
          />
          <ActionButton
            :text="t('simulator.submitFinal')"
            variant="primary"
            :loading="submitting"
            @click="handleSubmit"
          />
        </div>
      </div>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onBeforeUnmount, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useToast } from '@/composables/useToast'
import { useConfirm } from '@/composables/useConfirm'
import api from '@/services/api'
import ActionButton from '@/components/ActionButton.vue'
import Modal from '@/components/Modal.vue'
import dayjs from 'dayjs'
import { toDayjs } from '@/utils/temporal'

const route = useRoute()
const router = useRouter()
const { t } = useI18n()
const { showToast } = useToast()
const { confirm } = useConfirm()

// State
const attempt = ref(null)
const loading = ref(true)
const error = ref(null)
const attemptId = ref(null) // Guardar attemptId para uso mesmo após navegação
const currentQuestionIndex = ref(0)
const answers = ref(new Map()) // Map<attemptQuestionId, Set<optionIds>>
const flags = ref(new Set()) // Set<attemptQuestionId>
const timeRemaining = ref(0)
const timerInterval = ref(null)
const showSubmitModal = ref(false)
const submitting = ref(false)
const questionStartTime = ref(Date.now()) // Track tempo por questão
const questionTimeSpent = ref(new Map()) // Map<attemptQuestionId, seconds>
const saveTimeout = ref(null)

// Computed
const currentQuestion = computed(() => {
  if (!attempt.value?.questions) return null
  const q = attempt.value.questions[currentQuestionIndex.value]
  return {
    ...q,
    selectedOptionIds: answers.value.get(q.id) || new Set(),
    flagged: flags.value.has(q.id)
  }
})

const answeredCount = computed(() => {
  if (!attempt.value?.questions) return 0
  return attempt.value.questions.filter(q => {
    const selectedOptions = answers.value.get(q.id)
    return selectedOptions && selectedOptions.size > 0
  }).length
})

const flaggedCount = computed(() => flags.value.size)

const unansweredCount = computed(() => {
  if (!attempt.value) return 0
  return attempt.value.questionCount - answeredCount.value
})

const formattedTime = computed(() => {
  const minutes = Math.floor(timeRemaining.value / 60)
  const seconds = timeRemaining.value % 60
  return `${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`
})

// Methods
const getLocalStorageKey = (suffix) => `attempt-${attemptId.value}-${suffix}`

const saveToLocalStorage = () => {
  try {
    // Salva respostas
    const answersObj = {}
    answers.value.forEach((optionSet, questionId) => {
      answersObj[questionId] = Array.from(optionSet)
    })
    localStorage.setItem(getLocalStorageKey('answers'), JSON.stringify(answersObj))
    
    // Salva flags
    const flagsArray = Array.from(flags.value)
    localStorage.setItem(getLocalStorageKey('flags'), JSON.stringify(flagsArray))
    
    // Salva tempo gasto por questão
    const timeSpentObj = {}
    questionTimeSpent.value.forEach((time, questionId) => {
      timeSpentObj[questionId] = time
    })
    localStorage.setItem(getLocalStorageKey('timeSpent'), JSON.stringify(timeSpentObj))
    
    // Salva tempo restante
    localStorage.setItem(getLocalStorageKey('time'), timeRemaining.value.toString())
    
    // Salva índice da questão atual
    localStorage.setItem(getLocalStorageKey('currentIndex'), currentQuestionIndex.value.toString())
  } catch (err) {
    console.warn('Falha ao salvar no localStorage:', err)
  }
}

const restoreFromLocalStorage = () => {
  try {
    // Restaura respostas
    const savedAnswers = localStorage.getItem(getLocalStorageKey('answers'))
    if (savedAnswers) {
      const answersObj = JSON.parse(savedAnswers)
      Object.keys(answersObj).forEach(questionId => {
        answers.value.set(questionId, new Set(answersObj[questionId]))
      })
    }
    
    // Restaura flags
    const savedFlags = localStorage.getItem(getLocalStorageKey('flags'))
    if (savedFlags) {
      const flagsArray = JSON.parse(savedFlags)
      flags.value = new Set(flagsArray)
    }
    
    // Restaura tempo gasto por questão
    const savedTimeSpent = localStorage.getItem(getLocalStorageKey('timeSpent'))
    if (savedTimeSpent) {
      const timeSpentObj = JSON.parse(savedTimeSpent)
      Object.keys(timeSpentObj).forEach(questionId => {
        questionTimeSpent.value.set(questionId, timeSpentObj[questionId])
      })
    }
    
    // Restaura índice da questão atual
    const savedIndex = localStorage.getItem(getLocalStorageKey('currentIndex'))
    if (savedIndex && !isNaN(parseInt(savedIndex))) {
      currentQuestionIndex.value = parseInt(savedIndex)
    }
  } catch (err) {
    console.warn('Falha ao restaurar do localStorage:', err)
  }
}

const clearLocalStorage = () => {
  try {
    localStorage.removeItem(getLocalStorageKey('answers'))
    localStorage.removeItem(getLocalStorageKey('flags'))
    localStorage.removeItem(getLocalStorageKey('timeSpent'))
    localStorage.removeItem(getLocalStorageKey('time'))
    localStorage.removeItem(getLocalStorageKey('currentIndex'))
  } catch (err) {
    console.warn('Falha ao limpar localStorage:', err)
  }
}

const loadAttempt = async () => {
  try {
    loading.value = true
    attemptId.value = route.params.attemptId
    
    const response = await api.getAttemptById(attemptId.value)
    attempt.value = response
    
    // Initialize timer
    if (response.expiryTime) {
      const expiry = toDayjs(response.expiryTime)
      if (expiry) {
        const diff = expiry.diff(dayjs(), 'second')
        timeRemaining.value = Math.max(0, diff)
        startTimer()
      }
    }
    
    // Initialize answers from attempt if they exist (backend)
    if (response.questions) {
      response.questions.forEach(q => {
        if (q.selectedOptionIds && q.selectedOptionIds.length > 0) {
          answers.value.set(q.id, new Set(q.selectedOptionIds))
        }
        if (q.flagged) {
          flags.value.add(q.id)
        }
      })
    }
    
    // Restore from localStorage (sobrescreve com dados locais se existirem)
    restoreFromLocalStorage()
  } catch (err) {
    console.error('Error loading attempt:', err)
    error.value = err.response?.data?.message || t('common.genericError')
  } finally {
    loading.value = false
  }
}

const startTimer = () => {
  if (timerInterval.value) clearInterval(timerInterval.value)
  
  timerInterval.value = setInterval(() => {
    if (timeRemaining.value > 0) {
      timeRemaining.value--
    } else {
      clearInterval(timerInterval.value)
      handleAutoSubmit()
    }
  }, 1000)
}

const toggleOption = (optionId) => {
  const questionId = currentQuestion.value.id
  
  if (!answers.value.has(questionId)) {
    answers.value.set(questionId, new Set())
  }
  
  const selected = answers.value.get(questionId)
  
  // Se for single choice (radio), limpa seleções anteriores
  if (currentQuestion.value.type === 'SINGLE_CHOICE') {
    selected.clear()
    selected.add(optionId)
  } else {
    // Multiple choice (checkbox) - toggle normal
    if (selected.has(optionId)) {
      selected.delete(optionId)
    } else {
      selected.add(optionId)
    }
  }
  
  // Força reatividade
  answers.value = new Map(answers.value)
  
  // Salva localmente
  saveToLocalStorage()
  
  // Auto-save no backend
  debouncedSave()
}

const isOptionSelected = (optionId) => {
  const questionId = currentQuestion.value?.id
  if (!questionId) return false
  return answers.value.get(questionId)?.has(optionId) || false
}

const toggleFlag = () => {
  const questionId = currentQuestion.value.id
  
  if (flags.value.has(questionId)) {
    flags.value.delete(questionId)
  } else {
    flags.value.add(questionId)
  }
  
  // Força reatividade
  flags.value = new Set(flags.value)
  
  // Salva localmente
  saveToLocalStorage()
  
  // Auto-save no backend
  debouncedSave()
}

// Debounced auto-save - salva 2 segundos após última mudança
const debouncedSave = () => {
  // Não agenda auto-save se a tentativa já foi finalizada
  if (!attempt.value || attempt.value.status !== 'IN_PROGRESS') {
    return
  }
  
  if (saveTimeout.value) {
    clearTimeout(saveTimeout.value)
  }
  
  saveTimeout.value = setTimeout(async () => {
    await saveCurrentAnswer()
  }, 2000)
}

// Salva a resposta atual no backend
const saveCurrentAnswer = async () => {
  if (!currentQuestion.value) return
  
  // Não tenta salvar se a tentativa já foi finalizada
  if (!attempt.value || attempt.value.status !== 'IN_PROGRESS') {
    return
  }
  
  // Verifica se o attemptId está definido
  if (!attemptId.value) {
    console.warn('attemptId não definido, não é possível salvar no backend')
    return
  }
  
  try {
    const questionId = currentQuestion.value.id
    const selectedOptions = Array.from(answers.value.get(questionId) || [])
    const flagged = flags.value.has(questionId)
    const timeSpent = questionTimeSpent.value.get(questionId) || 0
    
    // Salva localmente primeiro (sempre funciona)
    saveToLocalStorage()
    
    // Tenta salvar no backend
    await api.saveQuestionAnswer({
      attemptId: attemptId.value,
      attemptQuestionId: questionId,
      selectedOptionIds: selectedOptions,
      flagged,
      timeSpent
    })
  } catch (err) {
    // Falha silenciosa no auto-save para não interromper o usuário
    console.warn('Auto-save no backend falhou:', err)
    console.warn('Detalhes do erro:', {
      status: err.response?.status,
      statusText: err.response?.statusText,
      message: err.response?.data?.message || err.message,
      attemptId: attemptId.value,
      questionId: currentQuestion.value?.id
    })
  }
}

const getQuestionButtonClass = (index) => {
  const question = attempt.value.questions[index]
  const isAnswered = answers.value.get(question.id)?.size > 0
  const isFlagged = flags.value.has(question.id)
  const isCurrent = index === currentQuestionIndex.value

  if (isCurrent) {
    return 'bg-brand-primary text-white border-2 border-brand-primary'
  }
  
  if (isFlagged) {
    return 'bg-amber-100 dark:bg-amber-900/30 text-amber-700 dark:text-amber-300 border-2 border-amber-500'
  }
  
  if (isAnswered) {
    return 'bg-emerald-100 dark:bg-emerald-900/30 text-emerald-700 dark:text-emerald-300 border-2 border-emerald-500'
  }
  
  return 'bg-gray-100 dark:bg-gray-700 text-gray-600 dark:text-gray-400 border-2 border-gray-300 dark:border-gray-600 hover:bg-gray-200 dark:hover:bg-gray-600'
}

const previousQuestion = () => {
  if (currentQuestionIndex.value > 0) {
    currentQuestionIndex.value--
  }
}

const nextQuestion = () => {
  if (currentQuestionIndex.value < attempt.value.questionCount - 1) {
    currentQuestionIndex.value++
  }
}

const handleSubmitClick = () => {
  showSubmitModal.value = true
}

const handleSubmit = async () => {
  try {
    submitting.value = true
    
    // Cancela qualquer auto-save pendente
    if (saveTimeout.value) {
      clearTimeout(saveTimeout.value)
    }
    
    // Coleta todas as respostas usando o Map de respostas (não as questões do attempt)
    const submittedAnswers = attempt.value.questions.map(q => {
      // Pega as opções selecionadas do Map de respostas
      const selectedOptions = answers.value.get(q.id)
      const selectedOptionIds = selectedOptions ? Array.from(selectedOptions) : []
      
      // Pega o tempo gasto do Map de tempo
      const timeSpent = questionTimeSpent.value.get(q.id) || 0
      
      // Verifica se está marcada como flag
      const flagged = flags.value.has(q.id)
      
      return {
        attemptQuestionId: q.id,
        selectedOptionIds: selectedOptionIds,
        flagged: flagged,
        timeSpent: timeSpent
      }
    })

    // Submete o exame (backend avalia imediatamente)
    await api.submitAttempt({
      attemptId: attemptId.value,
      answers: submittedAnswers
    })

    // Limpa localStorage após submissão bem-sucedida
    clearLocalStorage()

    showToast(t('simulator.submitted'), 'success')
    
    // Redireciona para página de resultado
    router.push({ name: 'practice-result', params: { id: attemptId.value } })
  } catch (err) {
    console.error('Erro ao submeter exame:', err)
    showToast(err.response?.data?.message || t('simulator.submitError'), 'error')
  } finally {
    submitting.value = false
    showSubmitModal.value = false
  }
}

const handleAutoSubmit = async () => {
  try {
    // Cancela qualquer auto-save pendente
    if (saveTimeout.value) {
      clearTimeout(saveTimeout.value)
    }
    
    // Marca como expirado no backend (não submete)
    await api.expireAttempt(attemptId.value)
    
    // Limpa localStorage após expiração
    clearLocalStorage()
    
    showToast(t('simulator.timeExpired'), 'warning')
    
    // Redireciona para página de resultado
    router.push({ name: 'practice-result', params: { id: attemptId.value } })
  } catch (err) {
    console.error('Erro ao expirar exame:', err)
    showToast(t('simulator.submitError'), 'error')
  }
}

const handleExit = async () => {
  const confirmed = await confirm({
    title: t('simulator.exitTitle', 'Exit practice?'),
    message: t('simulator.exitMessage', 'Your progress will be saved. You can continue later.'),
    confirmText: t('common.exit', 'Exit'),
    cancelText: t('common.cancel')
  })
  
  if (confirmed) {
    router.push({ name: 'simulator' })
  }
}

// Lifecycle
onMounted(() => {
  loadAttempt()
})

onBeforeUnmount(() => {
  // Limpa timer
  if (timerInterval.value) {
    clearInterval(timerInterval.value)
  }
  
  // Limpa timeout de save
  if (saveTimeout.value) {
    clearTimeout(saveTimeout.value)
  }
  
  // Salva estado atual antes de sair (localStorage + backend)
  if (currentQuestion.value && attempt.value?.status === 'IN_PROGRESS') {
    saveToLocalStorage()
    saveCurrentAnswer()
  }
})

// Watchers

// Tracking de tempo por questão
watch(currentQuestionIndex, (newIndex, oldIndex) => {
  if (oldIndex !== undefined && attempt.value?.questions[oldIndex]) {
    // Calcula tempo gasto na questão anterior
    const oldQuestionId = attempt.value.questions[oldIndex].id
    const timeSpent = Math.floor((Date.now() - questionStartTime.value) / 1000)
    const currentTime = questionTimeSpent.value.get(oldQuestionId) || 0
    questionTimeSpent.value.set(oldQuestionId, currentTime + timeSpent)
  }
  
  // Reseta contador para nova questão
  questionStartTime.value = Date.now()
  
  // Salva índice atual no localStorage
  saveToLocalStorage()
  
  // Salva estado ao mudar de questão
  if (oldIndex !== undefined) {
    debouncedSave()
  }
})

// Watch para mudanças em flags
watch(flags, () => {
  debouncedSave()
}, { deep: true })

</script>

<style scoped>
.card {
  @apply bg-white dark:bg-gray-900 rounded-xl border border-gray-200 dark:border-gray-700 shadow-sm;
}
</style>