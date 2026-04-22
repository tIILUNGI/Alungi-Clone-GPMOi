<template>
  <div class="video-player-wrapper space-y-4">
    <!-- Video Container -->
    <div class="relative bg-black rounded-lg overflow-hidden" @keydown.stop>
      <video
        ref="videoRef"
        class="w-full h-auto"
        crossorigin="anonymous"
        @error="handleVideoError"
        @keydown="handleKeyboard"
      >
        <source :src="videoUrl" :type="videoMimeType" />
        Seu navegador não suporta a tag de vídeo.
      </video>

      <!-- Video Controls Overlay (custom) -->
      <div v-if="showControls" class="absolute bottom-0 left-0 right-0 bg-gradient-to-t from-black/80 to-transparent p-4">
        <!-- Custom Progress Bar -->
        <div class="mb-2 group cursor-pointer" @click="seekVideo">
          <div class="w-full bg-gray-600 rounded-full h-1 hover:h-2 transition-all">
            <div
              class="bg-brand-primary h-full rounded-full transition-all"
              :style="{ width: progressPercent + '%' }"
            />
          </div>
        </div>

        <!-- Controls Row -->
        <div class="flex items-center justify-between text-white text-sm">
          <div class="flex items-center gap-3">
            <!-- Play/Pause -->
            <button
              @click="togglePlayPause"
              class="p-2 hover:bg-white/20 rounded transition"
              :title="`${isPlaying ? 'Pausar' : 'Reproduzir'} (Espaço)`"
            >
              <PlayIcon v-if="!isPlaying" class="h-5 w-5" />
              <PauseIcon v-else class="h-5 w-5" />
            </button>

            <!-- Speed Control -->
            <div class="relative">
              <button
                @click="showSpeedMenu = !showSpeedMenu"
                class="px-3 py-2 hover:bg-white/20 rounded transition text-xs font-medium"
                title="Velocidade (V)"
              >
                {{ playbackRate }}x
              </button>
              <div
                v-if="showSpeedMenu"
                class="absolute bottom-full mb-2 bg-gray-900 rounded shadow-lg z-10"
              >
                <button
                  v-for="speed in [0.5, 0.75, 1, 1.25, 1.5, 2]"
                  :key="speed"
                  @click="setPlaybackRate(speed)"
                  :class="[
                    'block w-full px-4 py-2 text-left text-sm hover:bg-white/20 transition',
                    playbackRate === speed ? 'bg-brand-primary' : ''
                  ]"
                >
                  {{ speed }}x {{ speed === 1 ? '(Normal)' : '' }}
                </button>
              </div>
            </div>

            <!-- Time Display -->
            <span class="font-mono text-xs">
              {{ formattedCurrentTime }} / {{ formattedDuration }}
            </span>
          </div>

          <!-- Right Controls -->
          <div class="flex items-center gap-3">
            <!-- Volume -->
            <button
              @click="toggleMute"
              class="p-2 hover:bg-white/20 rounded transition"
              title="Som (M)"
            >
              <SpeakerWaveIcon v-if="!isMuted" class="h-5 w-5" />
              <SpeakerXMarkIcon v-else class="h-5 w-5" />
            </button>

            <!-- Fullscreen -->
            <button
              @click="toggleFullscreen"
              class="p-2 hover:bg-white/20 rounded transition"
              title="Tela cheia (F)"
            >
              <ArrowsPointingOutIcon class="h-5 w-5" />
            </button>
          </div>
        </div>
      </div>
    </div>

    <!-- Stats and Progress -->
    <div class="space-y-3 p-4">
      <!-- Progress Bar Visual -->
      <div class="space-y-2 hidden">
        <div class="flex items-center justify-between">
          <span class="text-sm font-medium text-gray-900 dark:text-white">Progresso</span>
          <span class="text-sm font-bold text-brand-primary">{{ progressPercent }}%</span>
        </div>
        <div class="w-full bg-gray-200 rounded-full h-3 overflow-hidden dark:bg-gray-700">
          <div
            class="h-full rounded-full bg-gradient-to-r from-brand-primary to-brand-primary/70 transition-all duration-300"
            :style="{ width: progressPercent + '%' }"
          />
        </div>
      </div>

      <!-- Stats -->
      <div class="grid grid-cols-2 gap-3 text-sm hidden">
        <div class="bg-gray-50 dark:bg-gray-800 p-3 rounded-lg">
          <p class="text-gray-500 dark:text-gray-400 text-xs mb-1">Tempo Gasto</p>
          <p class="font-mono font-medium text-gray-900 dark:text-white">{{ formattedTimeSpent }}</p>
        </div>
        <div class="bg-gray-50 dark:bg-gray-800 p-3 rounded-lg">
          <p class="text-gray-500 dark:text-gray-400 text-xs mb-1">Tempo Restante</p>
          <p class="font-mono font-medium text-gray-900 dark:text-white">{{ formattedTimeRemaining }}</p>
        </div>
      </div>

      <!-- Completion Status -->
      <div v-if="hasCompleted" class="bg-emerald-50 dark:bg-emerald-500/10 p-4 !mt-0 rounded-lg flex items-center gap-3 border border-emerald-200 dark:border-emerald-500/30">
        <CheckCircleIcon class="h-5 w-5 text-emerald-600 dark:text-emerald-400 flex-shrink-0" />
        <div>
          <p class="font-medium text-emerald-900 dark:text-emerald-200">Vídeo assistido completamente!</p>
          <p class="text-xs text-emerald-700 dark:text-emerald-300 mt-1">Progresso registado e sincronizado</p>
        </div>
      </div>

      <!-- Keyboard Shortcuts Info -->
      <div class="hidden bg-blue-50 dark:bg-blue-500/10 p-3 rounded-lg text-xs text-blue-900 dark:text-blue-200 border border-blue-200 dark:border-blue-500/30">
        <p class="font-medium mb-2">Atalhos de teclado:</p>
        <div class="grid grid-cols-2 gap-2">
          <span><kbd class="bg-blue-200 dark:bg-blue-600 px-2 py-1 rounded text-[10px]">Espaço</kbd> Play/Pause</span>
          <span><kbd class="bg-blue-200 dark:bg-blue-600 px-2 py-1 rounded text-[10px]">V</kbd> Velocidade</span>
          <span><kbd class="bg-blue-200 dark:bg-blue-600 px-2 py-1 rounded text-[10px]">M</kbd> Som</span>
          <span><kbd class="bg-blue-200 dark:bg-blue-600 px-2 py-1 rounded text-[10px]">F</kbd> Tela cheia</span>
          <span><kbd class="bg-blue-200 dark:bg-blue-600 px-2 py-1 rounded text-[10px]">→</kbd> +10s</span>
          <span><kbd class="bg-blue-200 dark:bg-blue-600 px-2 py-1 rounded text-[10px]">←</kbd> -10s</span>
        </div>
      </div>
    </div>

    <!-- Error Messages -->
    <div v-if="videoError" class="bg-red-50 dark:bg-red-500/10 p-4 rounded-lg flex items-center gap-3 border border-red-200 dark:border-red-500/30">
      <ExclamationCircleIcon class="h-5 w-5 text-red-600 dark:text-red-400 flex-shrink-0" />
      <div>
        <p class="font-medium text-red-900 dark:text-red-200">{{ videoError }}</p>
        <p class="text-xs text-red-700 dark:text-red-300 mt-1">Tente recarregar a página ou contate o suporte</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onBeforeUnmount, watch, nextTick } from 'vue'
import { useVideoProgress } from '../../composables/useVideoProgress'
import {
  PlayIcon,
  PauseIcon,
  SpeakerWaveIcon,
  SpeakerXMarkIcon,
  ArrowsPointingOutIcon,
  CheckCircleIcon,
  ExclamationCircleIcon
} from '@heroicons/vue/24/outline'

const props = defineProps({
  videoUrl: {
    type: String,
    required: true,
    validator: (value) => value.startsWith('/') || value.startsWith('http')
  },
  lessonId: {
    type: String,
    required: true
  },
  videoDurationSeconds: {
    type: Number,
    default: null
  },
  autoReport: {
    type: Boolean,
    default: true
  },
  mimeType: {
    type: String,
    default: 'video/mp4'
  },
  autoplay: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['progress-updated', 'completed', 'error'])

// Refs
const videoRef = ref(null)
const videoError = ref(null)
const showControls = ref(true)
const showSpeedMenu = ref(false)
const isPlaying = ref(false)
const isMuted = ref(false)
const playbackRate = ref(1)
let controlsTimeout = null

// Computed
const videoMimeType = computed(() => {
  if (props.videoUrl.endsWith('.webm')) return 'video/webm'
  if (props.videoUrl.endsWith('.ogg')) return 'video/ogg'
  if (props.videoUrl.endsWith('.mov')) return 'video/quicktime'
  if (props.videoUrl.endsWith('.avi')) return 'video/x-msvideo'
  if (props.videoUrl.endsWith('.mkv')) return 'video/x-matroska'
  if (props.videoUrl.endsWith('.3gp')) return 'video/3gpp'
  return props.mimeType
})

const formattedTimeSpent = computed(() => {
  const minutes = Math.floor(totalTimeWatched.value / 60)
  const seconds = totalTimeWatched.value % 60
  return `${minutes}m ${seconds}s`
})

const formattedTimeRemaining = computed(() => {
  const remaining = Math.max(0, (props.videoDurationSeconds || 0) - totalTimeWatched.value)
  const minutes = Math.floor(remaining / 60)
  const seconds = remaining % 60
  return `${minutes}m ${seconds}s`
})

// Use composable
const {
  progressPercent,
  formattedCurrentTime,
  formattedDuration,
  hasCompleted,
  totalTimeWatched,
  initializeTracking,
  cleanup,
  forceReportProgress
} = useVideoProgress(
  props.lessonId,
  props.videoDurationSeconds,
  props.autoReport
)

// Hooks
onMounted(() => {
  if (videoRef.value) {
    initializeTracking(videoRef.value)
    videoRef.value.addEventListener('play', () => { isPlaying.value = true })
    videoRef.value.addEventListener('pause', () => { isPlaying.value = false })
    videoRef.value.addEventListener('volumechange', () => { isMuted.value = videoRef.value.muted })
    videoRef.value.addEventListener('ratechange', () => { playbackRate.value = videoRef.value.playbackRate })
    if (props.autoplay) {
      nextTick(() => attemptAutoplay('mounted'))
    }
  }
})

onBeforeUnmount(() => {
  if (progressPercent.value > 0) {
    forceReportProgress()
  }
  cleanup()
})

watch(progressPercent, (newProgress) => {
  emit('progress-updated', {
    progressPercent: newProgress,
    timeSpentSeconds: totalTimeWatched.value
  })
})

watch(hasCompleted, (completed) => {
  if (completed) {
    emit('completed', {
      progressPercent: 100,
      timeSpentSeconds: totalTimeWatched.value
    })
  }
})

watch(
  () => props.lessonId,
  (newLessonId, oldLessonId) => {
    if (!videoRef.value) return
    if (!newLessonId || newLessonId === oldLessonId) return
    resetPlaybackState('lesson-change')
  }
)

watch(
  () => props.videoUrl,
  (newUrl, oldUrl) => {
    if (!videoRef.value) return
    if (!newUrl || newUrl === oldUrl) return
    resetPlaybackState('source-change')
  }
)

// Methods
function togglePlayPause() {
  if (videoRef.value) {
    if (isPlaying.value) {
      videoRef.value.pause()
    } else {
      videoRef.value.play()
    }
  }
}

function setPlaybackRate(rate) {
  if (videoRef.value) {
    videoRef.value.playbackRate = rate
    playbackRate.value = rate
  }
  showSpeedMenu.value = false
}

function toggleMute() {
  if (videoRef.value) {
    videoRef.value.muted = !videoRef.value.muted
  }
}

function toggleFullscreen() {
  if (videoRef.value) {
    if (document.fullscreenElement) {
      document.exitFullscreen()
    } else {
      videoRef.value.parentElement.requestFullscreen?.()
    }
  }
}

function resetPlaybackState(reason = 'change') {
  if (!videoRef.value) return
  try {
    videoRef.value.pause()
  } catch {}
  try {
    videoRef.value.currentTime = 0
  } catch {}

  if (videoRef.value.readyState === 0) {
    try {
      videoRef.value.load()
    } catch {}
  }

  if (props.autoplay) {
    nextTick(() => attemptAutoplay(reason))
  }
}

function attemptAutoplay(context = 'auto') {
  if (!props.autoplay || !videoRef.value) return

  const startPlayback = () => {
    try {
      const result = videoRef.value.play()
      if (result && typeof result.catch === 'function') {
        result.catch(err => {
          console.warn(`Autoplay bloqueado (${context}):`, err)
        })
      }
    } catch (error) {
      console.warn(`Autoplay falhou (${context}):`, error)
    }
  }

  if (videoRef.value.readyState >= 2) {
    startPlayback()
    return
  }

  const handler = () => {
    videoRef.value?.removeEventListener('loadeddata', handler)
    startPlayback()
  }

  videoRef.value.addEventListener('loadeddata', handler, { once: true })

  if (videoRef.value.readyState === 0) {
    try {
      videoRef.value.load()
    } catch {}
  }
}

function seekVideo(event) {
  if (videoRef.value) {
    const rect = event.currentTarget.getBoundingClientRect()
    const percent = (event.clientX - rect.left) / rect.width
    videoRef.value.currentTime = percent * (videoRef.value.duration || 0)
  }
}

function handleKeyboard(event) {
  if (!videoRef.value) return

  switch (event.key.toLowerCase()) {
    case ' ':
      event.preventDefault()
      togglePlayPause()
      break
    case 'v':
      showSpeedMenu.value = !showSpeedMenu.value
      break
    case 'm':
      toggleMute()
      break
    case 'f':
      toggleFullscreen()
      break
    case 'arrowright':
      videoRef.value.currentTime = Math.min(videoRef.value.currentTime + 10, videoRef.value.duration)
      break
    case 'arrowleft':
      videoRef.value.currentTime = Math.max(videoRef.value.currentTime - 10, 0)
      break
  }
}

function handleVideoError(event) {
  const video = event.target
  const code = video.error?.code

  const errorMessages = {
    1: 'Carregamento do vídeo foi abortado',
    2: 'Erro de rede ao carregar o vídeo',
    3: 'Carregamento do vídeo foi abortado',
    4: 'Formato de vídeo não suportado'
  }

  videoError.value = errorMessages[code] || 'Erro ao carregar o vídeo'
  emit('error', videoError.value)
  console.error('Video player error:', videoError.value)
}
</script>

<style scoped>
.video-player-wrapper {
  width: 100%;
}

video {
  width: 100%;
  height: auto;
  background-color: black;
  border-radius: 8px;
  display: block;
}

/* Hide default video controls */
video::-webkit-media-controls {
  display: none;
}

video::-moz-media-controls {
  display: none;
}

/* Keyboard shortcut badges */
kbd {
  font-family: 'Courier New', monospace;
  font-size: 0.7rem;
  padding: 2px 4px;
  border-radius: 3px;
  display: inline-block;
}
</style>
