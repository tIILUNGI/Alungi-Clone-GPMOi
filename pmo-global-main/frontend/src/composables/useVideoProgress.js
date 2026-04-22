import { ref, computed, onMounted, onBeforeUnmount } from 'vue'
import http from '../services/http'

/**
 * Composable para rastreamento automático de progresso de vídeo.
 * 
 * Atualiza automaticamente o progresso (%) conforme o vídeo é assistido.
 * Usa timeupdate event para atualizar o progresso a cada ~1 segundo.
 * 
 * @param {string} lessonId - ID da lição
 * @param {number} videoDurationSeconds - Duração total do vídeo em segundos (se conhecida)
 * @param {boolean} autoReport - Se deve reportar progresso automaticamente (padrão: true)
 * @returns {object} Objeto com metodos e refs para rastreamento de vídeo
 */
export function useVideoProgress(lessonId, videoDurationSeconds = null, autoReport = true) {
  // State
  const videoElement = ref(null)
  const currentTimeSeconds = ref(0)
  const durationSeconds = ref(videoDurationSeconds)
  const progressPercent = ref(0)
  const isPlaying = ref(false)
  const hasCompleted = ref(false)
  const lastReportedTime = ref(0)
  const totalTimeWatched = ref(0)

  // Mínimo de mudança antes de reportar (evita muitas requisições)
  const REPORT_THRESHOLD_PERCENT = 5 // Reporta a cada 5% de mudança
  const REPORT_INTERVAL_MS = 5000 // Ou a cada 5 segundos

  let reportTimeoutId = null
  let updateTimeoutId = null

  // Computados
  const formattedDuration = computed(() => formatSeconds(durationSeconds.value || 0))
  const formattedCurrentTime = computed(() => formatSeconds(currentTimeSeconds.value))
  const isWatching = computed(() => isPlaying.value)

  /**
   * Inicializa o rastreamento vinculando listeners ao elemento de vídeo.
   */
  function initializeTracking(videoEl) {
    if (!videoEl) return

    videoElement.value = videoEl

    // Atualizar duração quando os metadados estão carregados
    videoElement.value.addEventListener('loadedmetadata', handleMetadataLoaded)

    // Trackear tempo e progresso
    videoElement.value.addEventListener('timeupdate', handleTimeUpdate)
    videoElement.value.addEventListener('play', handlePlay)
    videoElement.value.addEventListener('pause', handlePause)
    videoElement.value.addEventListener('ended', handleEnded)
  }

  /**
   * Remove listeners do vídeo.
   */
  function cleanup() {
    if (videoElement.value) {
      videoElement.value.removeEventListener('loadedmetadata', handleMetadataLoaded)
      videoElement.value.removeEventListener('timeupdate', handleTimeUpdate)
      videoElement.value.removeEventListener('play', handlePlay)
      videoElement.value.removeEventListener('pause', handlePause)
      videoElement.value.removeEventListener('ended', handleEnded)
    }

    if (reportTimeoutId) clearTimeout(reportTimeoutId)
    if (updateTimeoutId) clearTimeout(updateTimeoutId)
  }

  // Handlers
  function handleMetadataLoaded() {
    if (videoElement.value) {
      durationSeconds.value = Math.ceil(videoElement.value.duration)
    }
  }

  function handleTimeUpdate() {
    if (!videoElement.value) return

    currentTimeSeconds.value = Math.floor(videoElement.value.currentTime)
    totalTimeWatched.value = Math.max(totalTimeWatched.value, currentTimeSeconds.value)

    // Calcula progresso (%)
    if (durationSeconds.value && durationSeconds.value > 0) {
      progressPercent.value = Math.round((currentTimeSeconds.value / durationSeconds.value) * 100)
      progressPercent.value = Math.min(100, progressPercent.value)
    }

    // Reporta progresso periodicamente
    if (autoReport) {
      scheduleProgressReport()
    }
  }

  function handlePlay() {
    isPlaying.value = true
  }

  function handlePause() {
    isPlaying.value = false
  }

  function handleEnded() {
    isPlaying.value = false
    hasCompleted.value = true
    progressPercent.value = 100

    // Reporta como completado
    if (autoReport) {
      reportProgress(100, true)
    }
  }

  /**
   * Agenda o reporte de progresso para não fazer muitas requisições.
   */
  function scheduleProgressReport() {
    if (reportTimeoutId) return

    reportTimeoutId = setTimeout(() => {
      reportTimeoutId = null

      const currentPercent = progressPercent.value
      const timeDiff = Math.abs(currentPercent - (lastReportedTime.value || 0))

      // Reporta se houver mudança significativa ou após intervalo
      if (timeDiff >= REPORT_THRESHOLD_PERCENT) {
        reportProgress(currentPercent, false)
      }
    }, REPORT_INTERVAL_MS)
  }

  /**
   * Envia o progresso para o backend.
   */
  async function reportProgress(percent, markCompleted = false) {
    try {
      if (!lessonId) {
        console.warn('Lesson ID não foi fornecido para reportar progresso')
        return
      }

      lastReportedTime.value = percent

      const { data } = await http.post('/api/elearning/lessons/progress', {
        lessonId,
        progressPercent: Math.min(100, percent),
        timeSpentSeconds: totalTimeWatched.value,
        markCompleted: markCompleted || percent >= 100
      }, { skipAutoToast: true })

      console.debug(`Progresso reportado: ${percent}% da lição ${lessonId}`)
      return data
    } catch (error) {
      console.error('Erro ao reportar progresso de vídeo:', error)
      // Não falha a reprodução se não conseguir reportar
    }
  }

  /**
   * Força o reporte imediato do progresso atual.
   */
  async function forceReportProgress() {
    if (reportTimeoutId) {
      clearTimeout(reportTimeoutId)
      reportTimeoutId = null
    }
    return reportProgress(progressPercent.value, false)
  }

  /**
   * Marca a lição como completada.
   */
  async function markAsCompleted() {
    hasCompleted.value = true
    return reportProgress(100, true)
  }

  // Helpers
  function formatSeconds(seconds) {
    if (!seconds || isNaN(seconds)) return '0:00'
    const hours = Math.floor(seconds / 3600)
    const minutes = Math.floor((seconds % 3600) / 60)
    const secs = Math.floor(seconds % 60)

    if (hours > 0) {
      return `${hours}:${String(minutes).padStart(2, '0')}:${String(secs).padStart(2, '0')}`
    }
    return `${minutes}:${String(secs).padStart(2, '0')}`
  }

  return {
    // State
    videoElement,
    currentTimeSeconds,
    durationSeconds,
    progressPercent,
    isPlaying,
    hasCompleted,
    totalTimeWatched,

    // Computed
    formattedDuration,
    formattedCurrentTime,
    isWatching,

    // Methods
    initializeTracking,
    cleanup,
    reportProgress,
    forceReportProgress,
    markAsCompleted,
    formatSeconds
  }
}
