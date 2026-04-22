<template>
  <div class="space-y-4">
    <!-- Drag & Drop Zone -->
    <div
      class="relative rounded-lg border-2 border-dashed transition-all"
      :class="{
        'border-brand-primary bg-brand-primary/5': isDragging,
        'border-gray-300 dark:border-gray-600 bg-gray-50 dark:bg-gray-800': !isDragging
      }"
      @dragover.prevent="isDragging = true"
      @dragleave.prevent="isDragging = false"
      @drop.prevent="handleDrop"
    >
      <input
        ref="fileInput"
        type="file"
        accept=".pdf,.doc,.docx,.xls,.xlsx,.ppt,.pptx,.txt"
        class="hidden"
        @change="handleFileSelect"
      />

      <div class="p-8 text-center cursor-pointer" @click="fileInput?.click()">
        <div v-if="!selectedFile" class="space-y-3">
          <DocumentIcon class="h-12 w-12 mx-auto text-gray-400 dark:text-gray-500" />
          <div>
            <p class="text-sm font-medium text-gray-900 dark:text-white">
              {{ t('admin.elearning.upload.dragDocument', 'Arrastar e largar documento ou') }}
              <span class="text-brand-primary hover:underline">{{ t('common.selectFile', 'selecionar ficheiro') }}</span>
            </p>
            <p class="text-xs text-gray-500 dark:text-gray-400 mt-1">
              PDF, Word, Excel, PowerPoint - {{ t('admin.elearning.upload.maxDocumentSize', 'Máximo: 50MB') }}
            </p>
          </div>
        </div>

        <!-- Selected File Info -->
        <div v-else class="space-y-4">
          <div class="flex items-center justify-center gap-3">
            <DocumentIcon class="h-10 w-10 text-brand-primary" />
            <div class="text-left">
              <p class="font-medium text-gray-900 dark:text-white">{{ selectedFile.name }}</p>
              <p class="text-xs text-gray-500 dark:text-gray-400">
                {{ (selectedFile.size / 1024 / 1024).toFixed(2) }} MB
              </p>
            </div>
          </div>

          <button
            type="button"
            @click.stop="fileInput?.click()"
            class="text-sm text-brand-primary hover:underline font-medium"
          >
            {{ t('common.selectDifferent', 'Selecionar outro documento') }}
          </button>
        </div>
      </div>
    </div>

    <!-- Validation Error -->
    <div v-if="validationError" class="bg-red-50 dark:bg-red-500/10 p-4 rounded-lg flex gap-3 border border-red-200 dark:border-red-500/30">
      <ExclamationCircleIcon class="h-5 w-5 text-red-600 dark:text-red-400 flex-shrink-0 mt-0.5" />
      <div>
        <p class="font-medium text-red-900 dark:text-red-200">{{ validationError }}</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useI18n } from 'vue-i18n'
import {
  DocumentIcon,
  ExclamationCircleIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()

const emit = defineEmits(['file-selected'])

const fileInput = ref(null)
const selectedFile = ref(null)
const isDragging = ref(false)
const validationError = ref('')

function handleFileSelect(event) {
  const file = event.target.files?.[0]
  if (file) {
    processFile(file)
  }
}

function handleDrop(event) {
  isDragging.value = false
  const file = event.dataTransfer.files?.[0]
  if (file) {
    processFile(file)
  }
}

function processFile(file) {
  validationError.value = ''

  // Validação
  const validTypes = [
    'application/pdf',
    'application/msword',
    'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
    'application/vnd.ms-excel',
    'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet',
    'application/vnd.ms-powerpoint',
    'application/vnd.openxmlformats-officedocument.presentationml.presentation',
    'text/plain'
  ]
  const maxSize = 50 * 1024 * 1024 // 50MB

  if (!validTypes.includes(file.type) && !file.name.match(/\.(pdf|doc|docx|xls|xlsx|ppt|pptx|txt)$/i)) {
    validationError.value = 'Formato de documento inválido.'
    selectedFile.value = null
    return
  }

  if (file.size > maxSize) {
    validationError.value = 'Documento muito grande. Máximo 50MB.'
    selectedFile.value = null
    return
  }

  selectedFile.value = file
  
  // Emite o ficheiro selecionado ao componente pai
  emit('file-selected', file)
}
</script>
