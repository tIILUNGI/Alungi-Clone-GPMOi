<template>
  <div class="space-y-6">
    <!-- Session Header -->
    <div class="card p-6">
      <div class="flex items-center justify-between">
        <div>
          <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
            {{ attempt.certification?.title || t('simulator.practiceSession') }}
          </h2>
          <p class="text-sm text-gray-600 dark:text-gray-400">
            {{ attempt.questions?.length }} {{ t('simulator.questions') }}
          </p>
        </div>
        
        <!-- Timer -->
        <div v-if="timeRemaining > 0" class="text-right">
          <div class="text-2xl font-bold text-gray-900 dark:text-white">
            {{ formatTime(timeRemaining) }}
          </div>
          <div class="text-xs text-gray-500">{{ t('simulator.timeRemaining') }}</div>
        </div>
      </div>
    </div>

    <!-- Progress Bar -->
    <div class="card p-4">
      <div class="flex items-center justify-between mb-2">
        <span class="text-sm font-medium text-gray-700 dark:text-gray-300">
          {{ t('simulator.progress') }}
        </span>
        <span class="text-sm text-gray-600 dark:text-gray-400">
          {{ answeredCount }}/{{ attempt.questions?.length || 0 }}
        </span>
      </div>
      <div class="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2">
        <div class="bg-brand-primary h-2 rounded-full transition-all" 
             :style="{ width: progressPercentage + '%' }"></div>
      </div>
    </div>

    <!-- Question Navigation -->
    <div class="card p-6">
      <h3 class="text-sm font-medium text-gray-900 dark:text-white mb-4">
        {{ t('simulator.questionNavigation') }}
      </h3>
      <div class="flex flex-wrap gap-2">
        <button
          v-for="(question, index) in attempt.questions"
          :key="question.id"
          class="w-10 h-10 rounded-lg border-2 text-sm font-medium transition-all"
          :class="getQuestionButtonClasses(index)"
          @click="currentQuestionIndex = index"
        >
          {{ index + 1 }}
        </button>
      </div>
    </div>

    <!-- Current Question -->
    <div v-if="currentQuestion" class="card p-8">
      <div class="flex items-center justify-between mb-6">
        <div class="flex items-center gap-4">
          <span class="inline-flex items-center px-3 py-1 rounded-full text-sm font-medium bg-brand-primary/10 text-brand-primary">
            {{ t('simulator.question') }} {{ currentQuestionIndex + 1 }}
          </span>
        </div>
        
        <div class="flex items-center gap-2">
          <ActionButton
            :text="t('simulator.previous')"
            variant="ghost"
            size="sm"
            left-icon="chevron-left"
            :disabled="currentQuestionIndex === 0"
            @click="previousQuestion"
          />
          <ActionButton
            :text="t('simulator.next')"
            variant="ghost"
            size="sm"
            right-icon="chevron-right"
            :disabled="currentQuestionIndex >= (attempt.questions?.length || 0) - 1"
            @click="nextQuestion"
          />
        </div>
      </div>

      <!-- Question Content -->
      <div class="space-y-6">
        <div class="prose prose-lg dark:prose-invert max-w-none">
          <p class="text-lg font-medium text-gray-900 dark:text-white leading-relaxed">
            {{ currentQuestion.stem }}
          </p>
        </div>

        <!-- Answer Choices -->
        <div class="space-y-3">
          <label 
            v-for="choice in currentQuestion.choices" 
            :key="choice.id"
            class="flex items-start gap-4 p-4 rounded-lg border-2 transition-all cursor-pointer hover:border-brand-primary/30"
            :class="getChoiceClasses(choice.id)"
          >
            <input 
              :type="currentQuestion.type === 'MULTIPLE' ? 'checkbox' : 'radio'"
              :name="`question-${currentQuestion.id}`"
              :value="choice.id"
              v-model="answers[currentQuestion.id]"
              class="mt-1 w-4 h-4 text-brand-primary"
            />
            <span class="flex-1 text-gray-900 dark:text-white">
              {{ choice.text }}
            </span>
          </label>
        </div>
      </div>
    </div>

    <!-- Submit Button -->
    <div class="card p-6">
      <ActionButton
        :text="t('simulator.submitPractice')"
        variant="primary"
        size="lg"
        left-icon="check"
        class="w-full"
        @click="showSubmitConfirmation = true"
      />
    </div>

    <!-- Submit Confirmation Modal -->
    <Modal v-model="showSubmitConfirmation" :title="t('simulator.submitConfirmation')" size="md">
      <div class="space-y-4">
        <div class="p-4 bg-amber-50 dark:bg-amber-900/20 rounded-lg">
          <p class="text-amber-900 dark:text-amber-100">
            {{ t('simulator.submitWarning') }}
          </p>
        </div>
        
        <div class="flex justify-end gap-3">
          <ActionButton
            :text="t('common.cancel')"
            variant="ghost"
            @click="showSubmitConfirmation = false"
          />
          <ActionButton
            :text="t('simulator.submitFinal')"
            variant="primary"
            @click="handleSubmit"
          />
        </div>
      </div>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'
import Modal from '@/components/Modal.vue'

const { t } = useI18n()

// Props
const props = defineProps({
  attempt: {
    type: Object,
    required: true
  },
  duration: {
    type: Number,
    default: 0
  }
})

// Emits
const emit = defineEmits(['submit'])

// State
const currentQuestionIndex = ref(0)
const answers = ref({})
const timeRemaining = ref(0)
const timer = ref(null)
const showSubmitConfirmation = ref(false)

// Computed
const currentQuestion = computed(() => {
  if (!props.attempt?.questions) return null
  return props.attempt.questions[currentQuestionIndex.value]
})

const answeredCount = computed(() => {
  if (!props.attempt?.questions) return 0
  return props.attempt.questions.filter(q => answers.value[q.id]).length
})

const progressPercentage = computed(() => {
  if (!props.attempt?.questions?.length) return 0
  return Math.round((answeredCount.value / props.attempt.questions.length) * 100)
})

// Functions
const formatTime = (seconds) => {
  const minutes = Math.floor(seconds / 60)
  const remainingSeconds = seconds % 60
  return `${minutes}:${remainingSeconds.toString().padStart(2, '0')}`
}

const startTimer = () => {
  if (props.duration <= 0) return
  
  timeRemaining.value = props.duration * 60
  
  timer.value = setInterval(() => {
    if (timeRemaining.value > 0) {
      timeRemaining.value--
    } else {
      handleSubmit()
    }
  }, 1000)
}

const stopTimer = () => {
  if (timer.value) {
    clearInterval(timer.value)
    timer.value = null
  }
}

const previousQuestion = () => {
  if (currentQuestionIndex.value > 0) {
    currentQuestionIndex.value--
  }
}

const nextQuestion = () => {
  if (currentQuestionIndex.value < (props.attempt?.questions?.length || 0) - 1) {
    currentQuestionIndex.value++
  }
}

const getQuestionButtonClasses = (index) => {
  const isAnswered = currentQuestion.value && answers.value[props.attempt.questions[index].id]
  const isCurrent = index === currentQuestionIndex.value
  
  if (isCurrent) {
    return 'border-brand-primary bg-brand-primary text-white'
  } else if (isAnswered) {
    return 'border-emerald-300 bg-emerald-50 text-emerald-700 dark:border-emerald-600 dark:bg-emerald-900/30 dark:text-emerald-400'
  }
  return 'border-gray-300 bg-white text-gray-700 dark:border-gray-600 dark:bg-gray-800 dark:text-gray-300'
}

const getChoiceClasses = (choiceId) => {
  const questionId = currentQuestion.value?.id
  const isSelected = Array.isArray(answers.value[questionId]) 
    ? answers.value[questionId].includes(choiceId)
    : answers.value[questionId] === choiceId
  
  return isSelected 
    ? 'border-brand-primary bg-brand-primary/5'
    : 'border-gray-200 dark:border-gray-700'
}

const handleSubmit = () => {
  showSubmitConfirmation.value = false
  stopTimer()
  emit('submit', answers.value)
}

// Keyboard navigation
const handleKeyDown = (event) => {
  switch (event.key) {
    case 'ArrowLeft':
      event.preventDefault()
      previousQuestion()
      break
    case 'ArrowRight':
      event.preventDefault()
      nextQuestion()
      break
  }
}

// Lifecycle
onMounted(() => {
  startTimer()
  document.addEventListener('keydown', handleKeyDown)
})

onUnmounted(() => {
  stopTimer()
  document.removeEventListener('keydown', handleKeyDown)
})

// Watch for attempt changes to reset state
watch(() => props.attempt, () => {
  currentQuestionIndex.value = 0
  answers.value = {}
  stopTimer()
  startTimer()
}, { deep: true })
</script>

<style scoped>
.card {
  @apply bg-white dark:bg-gray-900 rounded-xl border border-gray-200 dark:border-gray-700 shadow-sm;
}
</style>
