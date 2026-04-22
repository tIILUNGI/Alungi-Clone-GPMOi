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
        accept="image/jpeg,image/png,image/gif,image/webp,image/bmp"
        class="hidden"
        @change="handleFileSelect"
      />

      <div class="p-8 text-center cursor-pointer" @click="fileInput?.click()">
        <div v-if="!selectedFile" class="space-y-3">
          <PhotoIcon class="h-12 w-12 mx-auto text-gray-400 dark:text-gray-500" />
          <div>
            <p class="text-sm font-medium text-gray-900 dark:text-white">
              {{ t('admin.elearning.upload.dragImage', 'Arrastar e largar imagem ou') }}
              <span class="text-brand-primary hover:underline">{{ t('common.selectFile', 'selecionar ficheiro') }}</span>
            </p>
            <p class="text-xs text-gray-500 dark:text-gray-400 mt-1">
              JPG, PNG, GIF, WebP - {{ t('admin.elearning.upload.maxImageSize', 'Máximo: 20MB') }}
            </p>
          </div>
        </div>

        <!-- Selected File Info -->
        <div v-else class="space-y-4">
          <div v-if="imagePreview">
            <img
              :src="imagePreview"
              alt="Preview"
              class="h-40 w-full object-cover rounded-lg border border-gray-300 dark:border-gray-600"
            />
          </div>

          <div class="flex items-center justify-center gap-3">
            <PhotoIcon class="h-10 w-10 text-brand-primary" />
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
            {{ t('common.selectDifferent', 'Selecionar outra imagem') }}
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
  PhotoIcon,
  ExclamationCircleIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()

const emit = defineEmits(['file-selected'])

const fileInput = ref(null)
const selectedFile = ref(null)
const isDragging = ref(false)
const validationError = ref('')
const imagePreview = ref(null)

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
  const validTypes = ['image/jpeg', 'image/png', 'image/gif', 'image/webp', 'image/bmp']
  const maxSize = 20 * 1024 * 1024

  if (!validTypes.includes(file.type)) {
    validationError.value = 'Formato de imagem inválido. Use JPG, PNG, GIF ou WebP.'
    selectedFile.value = null
    return
  }

  if (file.size > maxSize) {
    validationError.value = 'Imagem muito grande. Máximo 20MB.'
    selectedFile.value = null
    return
  }

  selectedFile.value = file

  // Gera preview
  const reader = new FileReader()
  reader.onload = (e) => {
    imagePreview.value = e.target.result
    
    // Emite o ficheiro selecionado ao componente pai
    emit('file-selected', file)
  }
  reader.readAsDataURL(file)
}
</script>
