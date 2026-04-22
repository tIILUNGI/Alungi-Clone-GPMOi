<template>
  <div class="relative rounded-lg border border-gray-200 bg-white dark:border-gray-700 dark:bg-gray-900 overflow-hidden shadow-sm hover:shadow-md transition">
    
    <!-- Content Status -->
    <div class="p-4 border-b border-gray-100 dark:border-gray-800">
      <div class="flex items-center justify-between gap-2 mb-3">
        <div class="flex items-center gap-2">
          <div class="h-8 w-8 rounded-lg bg-amber-50 dark:bg-amber-900/30 flex items-center justify-center">
            <CloudArrowUpIcon class="h-5 w-5 text-amber-600 dark:text-amber-400" />
          </div>
          <div>
            <p class="text-sm font-medium text-gray-900 dark:text-white">
              {{ t('admin.elearning.lessonUpload.title', 'Upload content') }}
            </p>
            <p class="text-xs text-gray-500 dark:text-gray-400">
              {{ getLessonTypeLabel(lesson.lessonType) }}
            </p>
          </div>
        </div>
        <button
          v-if="!uploading && !uploadSuccess"
          type="button"
          @click="$emit('close')"
          class="text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
        >
          <XMarkIcon class="h-5 w-5" />
        </button>
      </div>

      <!-- Drag & Drop Area or Upload State -->
      <div
        v-if="!uploading && !uploadSuccess"
        @dragover.prevent="dragOver = true"
        @dragleave.prevent="dragOver = false"
        @drop.prevent="handleDropFiles"
        :class="[
          'border-2 border-dashed rounded-lg p-6 text-center transition',
          dragOver ? 'border-brand-primary bg-brand-primary/5' : 'border-gray-300 dark:border-gray-600'
        ]"
      >
        <component :is="getUploadIcon()" class="h-8 w-8 mx-auto mb-2 text-gray-400" />
        <p class="text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">
          {{ getUploadPlaceholder() }}
        </p>
        <p class="text-xs text-gray-500 dark:text-gray-400 mb-3">
          {{ getMaxSizeText() }}
        </p>
        <label class="inline-block">
          <input
            type="file"
            :accept="getAcceptedFileTypes()"
            hidden
            @change="handleFileSelect"
          />
          <span class="inline-block px-3 py-2 bg-brand-primary text-white text-xs font-medium rounded-lg cursor-pointer hover:bg-brand-primary/90 transition">
            {{ t('common.selectFile', 'Select file') }}
          </span>
        </label>
      </div>

      <!-- Upload Progress -->
      <div v-else-if="uploading">
        <div class="space-y-2 mb-3">
          <div class="flex items-center justify-between text-xs">
            <span class="font-medium text-gray-700 dark:text-gray-300">
              {{ t('admin.elearning.lessonUpload.uploading', 'Uploading...') }}
            </span>
            <span class="font-mono font-bold text-brand-primary">{{ uploadProgress }}%</span>
          </div>
          <div class="w-full h-2 bg-gray-200 dark:bg-gray-700 rounded-full overflow-hidden">
            <div
              class="h-full bg-gradient-to-r from-brand-primary to-brand-primary/80 transition-all duration-300 ease-out"
              :style="{ width: uploadProgress + '%' }"
            />
          </div>
          <p class="text-xs text-gray-500 dark:text-gray-400 text-right">
            {{ formatFileSize(uploadedBytes) }} / {{ formatFileSize(totalBytes) }}
          </p>
        </div>
      </div>

      <!-- Upload Success -->
      <div v-else-if="uploadSuccess" class="space-y-3">
        <div class="flex items-center gap-2 p-3 rounded-lg bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800">
          <CheckCircleIcon class="h-5 w-5 text-green-600 dark:text-green-400 flex-shrink-0" />
          <div class="min-w-0">
            <p class="text-sm font-medium text-green-900 dark:text-green-200">
              {{ t('admin.elearning.lessonUpload.uploadSuccess', 'Upload successful!') }}
            </p>
            <p class="text-xs text-green-800 dark:text-green-300">
              {{ formatFileSize(totalBytes) }}
            </p>
          </div>
        </div>

        <!-- Video Metadata -->
        <div v-if="lesson.lessonType === 'VIDEO' && uploadResult.thumbnailUrl" class="space-y-2">
          <img
            :src="uploadResult.thumbnailUrl"
            :alt="lesson.title"
            class="w-full h-32 object-cover rounded-lg"
          />
          <div v-if="uploadResult.durationSeconds" class="flex items-center gap-2 text-xs text-gray-600 dark:text-gray-400">
            <ClockIcon class="h-4 w-4" />
            <span>{{ formatDuration(uploadResult.durationSeconds) }}</span>
          </div>
        </div>

        <!-- Document/Image Icon -->
        <div v-else-if="lesson.lessonType === 'DOCUMENT'" class="flex items-center gap-2 text-xs text-gray-600 dark:text-gray-400 p-2 bg-gray-50 dark:bg-gray-800 rounded">
          <DocumentIcon class="h-4 w-4" />
          <span>{{ t('admin.elearning.lessonUpload.documentReady', 'Document ready to use') }}</span>
        </div>

        <div v-else-if="lesson.lessonType === 'IMAGE'" class="flex items-center gap-2 text-xs text-gray-600 dark:text-gray-400 p-2 bg-gray-50 dark:bg-gray-800 rounded">
          <PhotoIcon class="h-4 w-4" />
          <span>{{ t('admin.elearning.lessonUpload.imageReady', 'Image ready to use') }}</span>
        </div>
      </div>
    </div>

    <!-- Error Message -->
    <div v-if="uploadError" class="p-3 bg-red-50 dark:bg-red-900/20 border-t border-red-200 dark:border-red-800">
      <div class="flex gap-2">
        <ExclamationTriangleIcon class="h-5 w-5 text-red-600 dark:text-red-400 flex-shrink-0 mt-0.5" />
        <div class="min-w-0">
          <p class="text-sm font-medium text-red-900 dark:text-red-200">
            {{ t('admin.elearning.lessonUpload.error', 'Upload error') }}
          </p>
          <p class="text-xs text-red-800 dark:text-red-300 mt-1">
            {{ uploadError }}
          </p>
          <button
            type="button"
            @click="resetUpload"
            class="text-xs font-medium text-red-600 dark:text-red-400 hover:text-red-700 dark:hover:text-red-300 mt-2 underline"
          >
            {{ t('common.retry', 'Try again') }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import {
  CloudArrowUpIcon,
  XMarkIcon,
  CheckCircleIcon,
  ExclamationTriangleIcon,
  ClockIcon,
  DocumentIcon,
  PhotoIcon,
  PlayIcon,
  DocumentMagnifyingGlassIcon
} from '@heroicons/vue/24/outline'
import api from '@/services/api'

const { t } = useI18n()

const props = defineProps({
  lesson: {
    type: Object,
    required: true
  },
  file: {
    type: File,
    required: false,
    default: null
  }
})

const emit = defineEmits(['upload-success', 'close', 'upload-start'])

const uploading = ref(false)
const uploadSuccess = ref(false)
const uploadError = ref(null)
const dragOver = ref(false)
const uploadedBytes = ref(0)
const totalBytes = ref(0)
const uploadProgress = ref(0)
const uploadResult = ref(null)
const selectedFile = ref(null)

const lessonIdentifier = computed(() => props.lesson?.id ?? props.lesson?.lessonId ?? props.lesson?.uuid ?? null)

// Auto-start upload if file is provided
onMounted(() => {
  console.log('🔧 LessonUploadProgress mounted, lesson identifier:', lessonIdentifier.value, 'file:', props.file?.name || 'NO FILE')
  if (props.file) {
    console.log('▶️ Starting upload automatically')
    uploadFile(props.file)
  } else {
    console.log('⚠️ No file provided, waiting for user selection')
  }
})

watch(() => props.file, (newFile, oldFile) => {
  if (!newFile || newFile === oldFile) {
    return
  }

  if (uploading.value || uploadSuccess.value) {
    return
  }

  console.log('🔁 File prop updated, starting upload for:', newFile.name)
  uploadFile(newFile)
})

function getUploadIcon() {
  switch (props.lesson.lessonType) {
    case 'VIDEO':
      return PlayIcon
    case 'IMAGE':
      return PhotoIcon
    case 'DOCUMENT':
      return DocumentMagnifyingGlassIcon
    default:
      return CloudArrowUpIcon
  }
}

function getUploadPlaceholder() {
  switch (props.lesson.lessonType) {
    case 'VIDEO':
      return t('admin.elearning.lessonUpload.dragVideo', 'Drag your video here or click to select')
    case 'IMAGE':
      return t('admin.elearning.lessonUpload.dragImage', 'Drag your image here or click to select')
    case 'DOCUMENT':
      return t('admin.elearning.lessonUpload.dragDocument', 'Drag your document here or click to select')
    default:
      return t('admin.elearning.lessonUpload.dragFile', 'Drag file here or click to select')
  }
}

function getAcceptedFileTypes() {
  switch (props.lesson.lessonType) {
    case 'VIDEO':
      return 'video/mp4,video/webm,video/ogg,video/quicktime,.mp4,.webm,.ogg,.mov,.avi,.mkv'
    case 'IMAGE':
      return 'image/jpeg,image/png,image/gif,image/webp,image/bmp,.jpg,.jpeg,.png,.gif,.webp,.bmp'
    case 'DOCUMENT':
      return '.pdf,.doc,.docx,.xls,.xlsx,.ppt,.pptx,.txt,.md,.json,.xml'
    default:
      return '*'
  }
}

function getMaxSizeText() {
  switch (props.lesson.lessonType) {
    case 'VIDEO':
      return t('admin.elearning.lessonUpload.maxSizeVideo', 'Maximum 500 MB')
    case 'IMAGE':
      return t('admin.elearning.lessonUpload.maxSizeImage', 'Maximum 20 MB')
    case 'DOCUMENT':
      return t('admin.elearning.lessonUpload.maxSizeDocument', 'Maximum 50 MB')
    default:
      return t('admin.elearning.lessonUpload.maxSize', 'Maximum file size')
  }
}

function getLessonTypeLabel(type) {
  switch (type) {
    case 'VIDEO':
      return t('admin.elearning.lessonType.video', 'Video')
    case 'IMAGE':
      return t('admin.elearning.lessonType.image', 'Image')
    case 'DOCUMENT':
      return t('admin.elearning.lessonType.document', 'Document')
    default:
      return type
  }
}

function formatFileSize(bytes) {
  if (bytes === 0) return '0 B'
  const k = 1024
  const sizes = ['B', 'KB', 'MB', 'GB']
  const i = Math.floor(Math.log(bytes) / Math.log(k))
  return parseFloat((bytes / Math.pow(k, i)).toFixed(2)) + ' ' + sizes[i]
}

function formatDuration(seconds) {
  const hours = Math.floor(seconds / 3600)
  const minutes = Math.floor((seconds % 3600) / 60)
  const secs = seconds % 60

  if (hours > 0) {
    return `${hours}h ${minutes}m`
  }
  if (minutes > 0) {
    return `${minutes}m ${secs}s`
  }
  return `${secs}s`
}

function handleFileSelect(event) {
  const files = event.target.files
  if (files && files.length > 0) {
    uploadFile(files[0])
  }
}

function handleDropFiles(event) {
  dragOver.value = false
  const files = event.dataTransfer.files
  if (files && files.length > 0) {
    uploadFile(files[0])
  }
}

async function uploadFile(file) {
  try {
    console.log('📤 uploadFile called for:', file.name, 'lessonType:', props.lesson.lessonType, 'lessonId:', lessonIdentifier.value)
    if (!lessonIdentifier.value) {
      throw new Error('Lesson identifier is missing; aborting upload to avoid duplicate records.')
    }
    uploadError.value = null
    uploading.value = true
    uploadedBytes.value = 0
    uploadProgress.value = 0
    totalBytes.value = file.size
    selectedFile.value = file

    emit('upload-start')

    // Callback para atualizar o progresso
    const handleProgress = (percent, loaded, total) => {
      uploadProgress.value = percent
      uploadedBytes.value = loaded
      totalBytes.value = total
      console.log(`📊 Upload progress: ${percent}% (${formatFileSize(loaded)} / ${formatFileSize(total)})`)
    }

    if (props.lesson.lessonType === 'VIDEO') {
      console.log('🎥 Uploading VIDEO for lesson:', lessonIdentifier.value)
      // For videos, we need to extract thumbnail and duration
      // The VideoUpload component does this, so we'll use the same approach
      const videoMetadata = await extractVideoMetadata(file)
      const response = await api.adminUploadElearningLessonVideo(
        file,
        videoMetadata.thumbnail,
        videoMetadata.durationSeconds,
        lessonIdentifier.value,
        handleProgress
      )

      uploadResult.value = response
    } else if (props.lesson.lessonType === 'DOCUMENT') {
      console.log('📄 Uploading DOCUMENT for lesson:', lessonIdentifier.value)
      const response = await api.adminUploadElearningLessonDocument(file, lessonIdentifier.value, handleProgress)
      uploadResult.value = response
    } else if (props.lesson.lessonType === 'IMAGE') {
      console.log('🖼️ Uploading IMAGE for lesson:', lessonIdentifier.value)
      const response = await api.adminUploadElearningLessonImage(file, lessonIdentifier.value, handleProgress)
      uploadResult.value = response
    }

    console.log('✅ Upload successful, result:', uploadResult.value)
    uploadSuccess.value = true

    // Emit success event with upload result
    emit('upload-success', uploadResult.value)
  } catch (error) {
    console.error('❌ Upload failed - Full error:', error)
    console.error('❌ Error response:', error.response?.data)
    console.error('❌ Error message:', error.message)
    uploadError.value = error.response?.data?.message || error.message || t('admin.elearning.toasts.uploadError', 'Upload failed')
    console.error('❌ Final uploadError.value:', uploadError.value)
  } finally {
    uploading.value = false
  }
}

async function extractVideoMetadata(file) {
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
          resolve({
            thumbnail: blob,
            durationSeconds: duration
          })
        }, 'image/jpeg', 0.8)
      }
    }

    video.onerror = () => {
      reject(new Error('Failed to load video metadata'))
    }

    video.src = URL.createObjectURL(file)
  })
}

function resetUpload() {
  uploading.value = false
  uploadSuccess.value = false
  uploadError.value = null
  uploadedBytes.value = 0
  uploadProgress.value = 0
  totalBytes.value = 0
  selectedFile.value = null
  uploadResult.value = null
}
</script>
