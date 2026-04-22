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
        accept="video/mp4,video/webm,video/ogg,video/quicktime"
        class="hidden"
        @change="handleFileSelect"
      />

      <div class="p-8 text-center cursor-pointer" @click="fileInput?.click()">
        <div v-if="!selectedFile" class="space-y-3">
          <CloudArrowUpIcon class="h-12 w-12 mx-auto text-gray-400 dark:text-gray-500" />
          <div>
            <p class="text-sm font-medium text-gray-900 dark:text-white">
              {{ t('admin.elearning.upload.dragDrop', 'Arrastar e largar vídeo ou') }}
              <span class="text-brand-primary hover:underline">{{ t('common.selectFile', 'selecionar ficheiro') }}</span>
            </p>
            <p class="text-xs text-gray-500 dark:text-gray-400 mt-1">
              MP4, WebM, Ogg, QuickTime - {{ t('admin.elearning.upload.maxSize', 'Máximo: 500MB') }}
            </p>
          </div>
        </div>

        <!-- Selected File Info -->
        <div v-else class="space-y-4">
          <div class="flex items-center justify-center gap-3">
            <PlayIcon class="h-10 w-10 text-brand-primary" />
            <div class="text-left">
              <p class="font-medium text-gray-900 dark:text-white">{{ selectedFile.name }}</p>
              <p class="text-xs text-gray-500 dark:text-gray-400">
                {{ (selectedFile.size / 1024 / 1024).toFixed(2) }} MB
              </p>
            </div>
          </div>

          <!-- Thumbnail Preview -->
          <div v-if="thumbnailPreview" class="space-y-2">
            <img
              :src="thumbnailPreview"
              alt="Thumbnail"
              class="h-40 w-full object-cover rounded-lg border border-gray-300 dark:border-gray-600"
            />
            <p class="text-xs text-gray-500 dark:text-gray-400 text-center">
              Preview em {{ Math.round(extractedDuration * 0.25) }}s
            </p>
          </div>

          <!-- Metadata -->
          <div v-if="extractedDuration" class="grid grid-cols-2 gap-3">
            <div class="bg-white dark:bg-gray-700 p-3 rounded-lg border border-gray-200 dark:border-gray-600">
              <p class="text-xs text-gray-500 dark:text-gray-400">Duração</p>
              <p class="font-mono font-bold text-gray-900 dark:text-white">{{ formatSeconds(extractedDuration) }}</p>
            </div>
            <div class="bg-white dark:bg-gray-700 p-3 rounded-lg border border-gray-200 dark:border-gray-600">
              <p class="text-xs text-gray-500 dark:text-gray-400">Tamanho</p>
              <p class="font-mono font-bold text-gray-900 dark:text-white">{{ (selectedFile.size / 1024 / 1024).toFixed(1) }}MB</p>
            </div>
          </div>

          <!-- Change File Button -->
          <button
            type="button"
            @click.stop="fileInput?.click()"
            class="text-sm text-brand-primary hover:underline font-medium"
          >
            {{ t('common.selectDifferent', 'Selecionar outro ficheiro') }}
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
  CloudArrowUpIcon,
  PlayIcon,
  ExclamationCircleIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()

const emit = defineEmits(['file-selected'])

const fileInput = ref(null)
const selectedFile = ref(null)
const isDragging = ref(false)
const validationError = ref('')
const thumbnailPreview = ref(null)
const extractedDuration = ref(null)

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
  const validTypes = ['video/mp4', 'video/webm', 'video/ogg', 'video/quicktime']
  const maxSize = 500 * 1024 * 1024 // 500MB

  if (!validTypes.includes(file.type)) {
    validationError.value = 'Formato de vídeo inválido. Use MP4, WebM, Ogg ou QuickTime.'
    selectedFile.value = null
    return
  }

  if (file.size > maxSize) {
    validationError.value = 'Vídeo muito grande. Máximo 500MB.'
    selectedFile.value = null
    return
  }

  selectedFile.value = file

  // Extrai metadados
  extractVideoMetadata(file)
    .then((metadata) => {
      extractedDuration.value = metadata.duration
      thumbnailPreview.value = metadata.thumbnail
      
      // Emite o ficheiro selecionado ao componente pai
      emit('file-selected', file)
    })
    .catch((error) => {
      validationError.value = `Erro ao processar vídeo: ${error.message}`
    })
}

function extractVideoMetadata(file) {
  return new Promise((resolve, reject) => {
    const video = document.createElement('video')
    const canvas = document.createElement('canvas')

    video.preload = 'metadata'
    video.onloadedmetadata = () => {
      const duration = Math.round(video.duration)

      // Extract thumbnail at 25%
      const time = duration * 0.25
      video.currentTime = time

      video.onseeked = () => {
        canvas.width = video.videoWidth
        canvas.height = video.videoHeight
        const ctx = canvas.getContext('2d')
        ctx.drawImage(video, 0, 0)

        canvas.toBlob((blob) => {
          // Create data URL for preview
          const reader = new FileReader()
          reader.onload = (e) => {
            resolve({
              duration: duration,
              thumbnail: e.target.result
            })
          }
          reader.readAsDataURL(blob)
        }, 'image/jpeg', 0.8)
      }
    }

    video.onerror = () => {
      reject(new Error('Failed to load video metadata'))
    }

    video.src = URL.createObjectURL(file)
  })
}

function formatSeconds(seconds) {
  if (!seconds) return '0:00'
  const hours = Math.floor(seconds / 3600)
  const minutes = Math.floor((seconds % 3600) / 60)
  const secs = Math.round(seconds % 60)

  if (hours > 0) {
    return `${hours}:${String(minutes).padStart(2, '0')}:${String(secs).padStart(2, '0')}`
  }
  return `${minutes}:${String(secs).padStart(2, '0')}`
}
</script>
