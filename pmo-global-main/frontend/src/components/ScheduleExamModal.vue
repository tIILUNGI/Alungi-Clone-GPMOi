<template>
  <Modal
    :title="t('scheduleExam.title')"
    :open="isOpen"
    @close="handleClose"
  >
    <form @submit.prevent="handleSubmit" class="space-y-6">
      <!-- Informações da certificação -->
      <div class="bg-blue-50 dark:bg-blue-900/20 border border-blue-200 dark:border-blue-800 rounded-lg p-4">
        <h3 class="text-sm font-medium text-blue-900 dark:text-blue-100 mb-2">
          {{ t('scheduleExam.certificationInfo') }}
        </h3>
        <div class="space-y-1 text-sm text-blue-800 dark:text-blue-200">
          <p><strong>{{ t('scheduleExam.certification') }}:</strong> {{ application?.certificationTitle }}</p>
          <p><strong>{{ t('scheduleExam.applicationCode') }}:</strong> {{ application?.applicationCode }}</p>
          <p v-if="examDuration">
            <strong>{{ t('scheduleExam.duration') }}:</strong> {{ examDuration }} {{ t('scheduleExam.minutes') }}
          </p>
        </div>
      </div>

      <!-- Seleção de data -->
      <FormField
        :label="t('scheduleExam.selectDate')"
        :error="errors.scheduledDate"
        required
      >
        <input
          v-model="formData.scheduledDate"
          type="datetime-local"
          class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg 
                 focus:ring-2 focus:ring-blue-500 focus:border-transparent
                 bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100"
          :class="{ 'border-red-500': errors.scheduledDate }"
          required
        />
        <p class="mt-1 text-xs text-gray-500 dark:text-gray-400">
          {{ t('scheduleExam.dateHint') }}
        </p>
      </FormField>

      <!-- Notas opcionais -->
      <FormField
        :label="t('scheduleExam.notes')"
        :error="errors.notes"
      >
        <textarea
          v-model="formData.notes"
          rows="3"
          :placeholder="t('scheduleExam.notesPlaceholder')"
          class="w-full px-4 py-2 border border-gray-300 dark:border-gray-600 rounded-lg 
                 focus:ring-2 focus:ring-blue-500 focus:border-transparent resize-none
                 bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100"
          maxlength="500"
        />
        <p class="mt-1 text-xs text-gray-500 dark:text-gray-400">
          {{ formData.notes?.length || 0 }}/500
        </p>
      </FormField>

      <!-- Informações importantes -->
      <div class="bg-yellow-50 dark:bg-yellow-900/20 border border-yellow-200 dark:border-yellow-800 rounded-lg p-4">
        <div class="flex items-start">
          <svg class="w-5 h-5 text-yellow-600 dark:text-yellow-400 mt-0.5 mr-3 flex-shrink-0" 
               fill="currentColor" viewBox="0 0 20 20">
            <path fill-rule="evenodd" d="M8.257 3.099c.765-1.36 2.722-1.36 3.486 0l5.58 9.92c.75 1.334-.213 2.98-1.742 2.98H4.42c-1.53 0-2.493-1.646-1.743-2.98l5.58-9.92zM11 13a1 1 0 11-2 0 1 1 0 012 0zm-1-8a1 1 0 00-1 1v3a1 1 0 002 0V6a1 1 0 00-1-1z" clip-rule="evenodd" />
          </svg>
          <div class="text-sm text-yellow-800 dark:text-yellow-200">
            <p class="font-medium mb-1">{{ t('scheduleExam.importantInfo') }}</p>
            <ul class="list-disc list-inside space-y-1 ml-2">
              <li>{{ t('scheduleExam.windowInfo') }}</li>
              <li>{{ t('scheduleExam.rescheduleInfo') }}</li>
              <li>{{ t('scheduleExam.confirmationInfo') }}</li>
            </ul>
          </div>
        </div>
      </div>

      <!-- Botões de ação -->
      <div class="flex justify-end space-x-3 pt-4 border-t border-gray-200 dark:border-gray-700">
        <button
          type="button"
          @click="handleClose"
          :disabled="isSubmitting"
          class="px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 
                 bg-white dark:bg-gray-700 border border-gray-300 dark:border-gray-600 
                 rounded-lg hover:bg-gray-50 dark:hover:bg-gray-600 
                 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500
                 disabled:opacity-50 disabled:cursor-not-allowed transition-colors"
        >
          {{ t('common.cancel') }}
        </button>
        <button
          type="submit"
          :disabled="isSubmitting || !isFormValid"
          class="px-4 py-2 text-sm font-medium text-white bg-blue-600 
                 rounded-lg hover:bg-blue-700 focus:outline-none focus:ring-2 
                 focus:ring-offset-2 focus:ring-blue-500 disabled:opacity-50 
                 disabled:cursor-not-allowed transition-colors flex items-center"
        >
          <LoadingSpinner v-if="isSubmitting" class="w-4 h-4 mr-2" />
          {{ isSubmitting ? t('common.scheduling') : t('scheduleExam.confirm') }}
        </button>
      </div>
    </form>
  </Modal>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import dayjs from 'dayjs'
import { toDayjs } from '@/utils/temporal'
import Modal from './Modal.vue'
import FormField from './FormField.vue'
import LoadingSpinner from './LoadingSpinner.vue'

const { t } = useI18n()

// Props
const props = defineProps({
  isOpen: {
    type: Boolean,
    required: true
  },
  application: {
    type: Object,
    default: null
  },
  examDuration: {
    type: Number,
    default: null
  }
})

// Emits
const emit = defineEmits(['close', 'confirm'])

// State
const formData = ref({
  scheduledDate: '',
  notes: ''
})

const errors = ref({
  scheduledDate: '',
  notes: ''
})

const isSubmitting = ref(false)

// Validação do formulário
const isFormValid = computed(() => {
  const selected = toDayjs(formData.value.scheduledDate)
  return !!selected && selected.isAfter(dayjs()) && !errors.value.scheduledDate
})

// Validação da data
watch(() => formData.value.scheduledDate, (newDate) => {
  if (newDate) {
    const selectedDate = toDayjs(newDate)
    if (!selectedDate || !selectedDate.isAfter(dayjs())) {
      errors.value.scheduledDate = t('scheduleExam.errors.pastDate')
    } else {
      errors.value.scheduledDate = ''
    }
  }
})

// Resetar formulário quando abrir
watch(() => props.isOpen, (isOpen) => {
  if (isOpen) {
    formData.value = {
      scheduledDate: '',
      notes: ''
    }
    errors.value = {
      scheduledDate: '',
      notes: ''
    }
    isSubmitting.value = false
  }
})

// Handlers
const handleClose = () => {
  if (!isSubmitting.value) {
    emit('close')
  }
}

const handleSubmit = async () => {
  if (!isFormValid.value || isSubmitting.value) {
    return
  }

  isSubmitting.value = true
  
  try {
    const scheduledParsed = toDayjs(formData.value.scheduledDate)
    const scheduledDate = scheduledParsed ? scheduledParsed.toISOString() : null

    await emit('confirm', {
      scheduledDate,
      notes: formData.value.notes || null
    })
    
    // O modal será fechado pelo componente pai após sucesso
  } catch (error) {
    console.error('Error scheduling exam:', error)
    errors.value.scheduledDate = error.message || t('scheduleExam.errors.generic')
  } finally {
    isSubmitting.value = false
  }
}
</script>
