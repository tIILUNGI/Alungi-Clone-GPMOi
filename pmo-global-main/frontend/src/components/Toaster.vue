<template>
  <!-- Toast Containers for each position -->
  <Teleport to="body">
    <div v-for="position in uniquePositions" :key="position" 
         :class="getContainerClasses(position)"
         class="fixed z-[80] pointer-events-none">
      <transition-group 
        :name="`toast-${getAnimationDirection(position)}`" 
        tag="div" 
        class="space-y-3">
        <div v-for="toast in getToastsForPosition(position)" 
             :key="toast.id"
             :data-toast-id="toast.id"
             class="toast-container pointer-events-auto transform transition-all duration-300 ease-out"
             :class="[getToastClasses(toast.type), { 'shake': toast.shake, 'priority-high': toast.priority === 'high' }]"
             role="alert"
             :aria-live="toast.type === 'error' ? 'assertive' : 'polite'">
          
          <!-- Toast Content -->
          <div class="flex items-start gap-3">
            <!-- Icon -->
            <div class="toast-icon flex-shrink-0 mt-0.5">
              <div v-html="getIconSvg(toast.type)" :class="getIconClasses(toast.type)"></div>
            </div>
            
            <!-- Message -->
            <div class="toast-content flex-1 min-w-0">
              <p class="text-sm font-medium" :class="getTextClasses(toast.type)">
                {{ getLabel(toast.type) }}
              </p>
              <p class="text-sm mt-1" :class="getMessageClasses(toast.type)">
                {{ toast.msg }}
              </p>
            </div>
            
            <!-- Close Button -->
            <button 
              @click="dismiss(toast.id)"
              class="close-button flex-shrink-0 rounded-md p-1.5 transition-colors duration-200"
              :class="getCloseButtonClasses(toast.type)"
              aria-label="Dismiss">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
              </svg>
            </button>
          </div>
          
          <!-- Progress Bar -->
          <div v-if="toast.timeout > 0" 
               class="progress-bar absolute bottom-0 left-0 h-1 rounded-b-lg transition-all duration-75 ease-linear"
               :class="getProgressClasses(toast.type)"
               :style="{ width: getProgressWidth(toast) + '%' }">
          </div>
        </div>
      </transition-group>
    </div>
  </Teleport>
</template>

<script setup>
import { computed, onMounted, onUnmounted } from 'vue'
import { useUiStore } from '../stores/ui'
import { useI18n } from 'vue-i18n'

const ui = useUiStore()
const { t } = useI18n()

// Computed properties
const toasts = computed(() => ui.toasts)
const uniquePositions = computed(() => [...new Set(toasts.value.map(t => t.position || 'top-right'))])

// Toast management
let progressIntervals = new Map()

function dismiss(id) {
  ui.toasts = ui.toasts.filter(t => t.id !== id)
  if (progressIntervals.has(id)) {
    clearInterval(progressIntervals.get(id))
    progressIntervals.delete(id)
  }
}

function getToastsForPosition(position) {
  return toasts.value.filter(t => (t.position || 'top-right') === position)
}

// Positioning
function getContainerClasses(position) {
  const baseClasses = 'max-w-sm w-full'
  
  switch (position) {
    case 'top-left':
      return `${baseClasses} top-4 left-4`
    case 'top-right':
      return `${baseClasses} top-4 right-4`
    case 'bottom-left':
      return `${baseClasses} bottom-4 left-4`
    case 'bottom-right':
      return `${baseClasses} bottom-4 right-4`
    default:
      return `${baseClasses} top-4 right-4`
  }
}

function getAnimationDirection(position) {
  if (position.includes('left')) return 'left'
  if (position.includes('right')) return 'right'
  return 'right'
}

// Styling
function getToastClasses(type) {
  const baseClasses = 'relative overflow-hidden rounded-xl shadow-lg backdrop-blur-sm border max-w-sm w-full p-4'
  
  switch (type) {
    case 'success':
      return `${baseClasses} toast-success bg-green-50/95 dark:bg-green-900/95 border-green-200 dark:border-green-700`
    case 'error':
      return `${baseClasses} toast-error bg-red-50/95 dark:bg-red-900/95 border-red-200 dark:border-red-700`
    case 'warning':
      return `${baseClasses} toast-warning bg-amber-50/95 dark:bg-amber-900/95 border-amber-200 dark:border-amber-700`
    case 'info':
    default:
      return `${baseClasses} toast-info bg-blue-50/95 dark:bg-blue-900/95 border-blue-200 dark:border-blue-700`
  }
}

function getTextClasses(type) {
  switch (type) {
    case 'success':
      return 'text-green-800 dark:text-green-200'
    case 'error':
      return 'text-red-800 dark:text-red-200'
    case 'warning':
      return 'text-amber-800 dark:text-amber-200'
    case 'info':
    default:
      return 'text-blue-800 dark:text-blue-200'
  }
}

function getMessageClasses(type) {
  switch (type) {
    case 'success':
      return 'text-green-700 dark:text-green-300'
    case 'error':
      return 'text-red-700 dark:text-red-300'
    case 'warning':
      return 'text-amber-700 dark:text-amber-300'
    case 'info':
    default:
      return 'text-blue-700 dark:text-blue-300'
  }
}

function getIconClasses(type) {
  const baseClasses = 'w-5 h-5'
  
  switch (type) {
    case 'success':
      return `${baseClasses} text-green-400 dark:text-green-300`
    case 'error':
      return `${baseClasses} text-red-400 dark:text-red-300`
    case 'warning':
      return `${baseClasses} text-amber-400 dark:text-amber-300`
    case 'info':
    default:
      return `${baseClasses} text-blue-400 dark:text-blue-300`
  }
}

function getCloseButtonClasses(type) {
  switch (type) {
    case 'success':
      return 'text-green-400 hover:text-green-600 hover:bg-green-100 dark:hover:bg-green-800'
    case 'error':
      return 'text-red-400 hover:text-red-600 hover:bg-red-100 dark:hover:bg-red-800'
    case 'warning':
      return 'text-amber-400 hover:text-amber-600 hover:bg-amber-100 dark:hover:bg-amber-800'
    case 'info':
    default:
      return 'text-blue-400 hover:text-blue-600 hover:bg-blue-100 dark:hover:bg-blue-800'
  }
}

function getProgressClasses(type) {
  switch (type) {
    case 'success':
      return 'bg-green-400 dark:bg-green-500'
    case 'error':
      return 'bg-red-400 dark:bg-red-500'
    case 'warning':
      return 'bg-amber-400 dark:bg-amber-500'
    case 'info':
    default:
      return 'bg-blue-400 dark:bg-blue-500'
  }
}

// Icons
function getIconSvg(type) {
  const baseProps = 'class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24"'
  
  switch (type) {
    case 'success':
      return `<svg ${baseProps}><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>`
    case 'error':
      return `<svg ${baseProps}><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>`
    case 'warning':
      return `<svg ${baseProps}><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.732-.833-2.5 0L4.232 15.5c-.77.833.192 2.5 1.732 2.5z" /></svg>`
    case 'info':
    default:
      return `<svg ${baseProps}><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>`
  }
}

// Labels
function getLabel(type) {
  switch (type) {
    case 'success':
      return t('toast.labels.success', 'Sucesso')
    case 'error':
      return t('toast.labels.error', 'Erro')
    case 'warning':
      return t('toast.labels.warning', 'Aviso')
    case 'info':
    default:
      return t('toast.labels.info', 'Informação')
  }
}

// Progress tracking
function getProgressWidth(toast) {
  if (!toast.startTime || !toast.timeout) return 100
  
  const elapsed = Date.now() - toast.startTime
  const remaining = Math.max(0, toast.timeout - elapsed)
  return (remaining / toast.timeout) * 100
}

// Initialize progress tracking for new toasts
function initializeToastProgress() {
  toasts.value.forEach(toast => {
    if (!toast.startTime) {
      toast.startTime = Date.now()
    }
    
    if (!progressIntervals.has(toast.id) && toast.timeout > 0) {
      const interval = setInterval(() => {
        // Trigger reactivity
        toast.progress = getProgressWidth(toast)
      }, 50)
      
      progressIntervals.set(toast.id, interval)
    }
  })
}

// Watch for new toasts
let lastToastCount = 0
function watchToasts() {
  if (toasts.value.length !== lastToastCount) {
    initializeToastProgress()
    lastToastCount = toasts.value.length
  }
  requestAnimationFrame(watchToasts)
}

onMounted(() => {
  watchToasts()
})

onUnmounted(() => {
  progressIntervals.forEach(interval => clearInterval(interval))
  progressIntervals.clear()
})
</script>

<style scoped>
/* Right slide animations with enhanced effects */
.toast-right-enter-active {
  transition: all 0.6s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.toast-right-leave-active {
  transition: all 0.4s cubic-bezier(0.55, 0.085, 0.68, 0.53);
}

.toast-right-enter-from {
  opacity: 0;
  transform: translateX(120%) scale(0.8) rotateY(20deg);
  filter: blur(4px);
}

.toast-right-leave-to {
  opacity: 0;
  transform: translateX(120%) scale(0.85) rotateY(-15deg);
  filter: blur(2px);
}

/* Left slide animations with enhanced effects */
.toast-left-enter-active {
  transition: all 0.6s cubic-bezier(0.175, 0.885, 0.32, 1.275);
}

.toast-left-leave-active {
  transition: all 0.4s cubic-bezier(0.55, 0.085, 0.68, 0.53);
}

.toast-left-enter-from {
  opacity: 0;
  transform: translateX(-120%) scale(0.8) rotateY(-20deg);
  filter: blur(4px);
}

.toast-left-leave-to {
  opacity: 0;
  transform: translateX(-120%) scale(0.85) rotateY(15deg);
  filter: blur(2px);
}

/* Smooth transitions for repositioning */
.toast-right-move,
.toast-left-move {
  transition: transform 0.5s cubic-bezier(0.25, 0.46, 0.45, 0.94);
}

/* Enhanced hover effects */
.toast-container {
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.toast-container:hover {
  transform: translateY(-2px) scale(1.02);
  box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);
}

/* Progress bar smooth animation */
.progress-bar {
  transition: width 0.1s linear;
}

/* Icon entrance animation */
.toast-icon {
  animation: iconBounce 0.6s cubic-bezier(0.68, -0.55, 0.265, 1.55);
}

@keyframes iconBounce {
  0% {
    transform: scale(0) rotate(-180deg);
    opacity: 0;
  }
  50% {
    transform: scale(1.2) rotate(-90deg);
    opacity: 0.8;
  }
  100% {
    transform: scale(1) rotate(0deg);
    opacity: 1;
  }
}

/* Text slide-in animation */
.toast-content {
  animation: textSlideIn 0.5s cubic-bezier(0.25, 0.46, 0.45, 0.94) 0.1s both;
}

@keyframes textSlideIn {
  0% {
    transform: translateY(10px);
    opacity: 0;
  }
  100% {
    transform: translateY(0);
    opacity: 1;
  }
}

/* Close button hover animation */
.close-button {
  transition: all 0.2s cubic-bezier(0.4, 0, 0.2, 1);
}

.close-button:hover {
  transform: rotate(90deg) scale(1.1);
}

/* Pulse effect for high priority toasts */
.toast-error.priority-high {
  animation: errorPulse 2s infinite;
}

@keyframes errorPulse {
  0%, 100% {
    box-shadow: 0 0 0 0 rgba(239, 68, 68, 0.4);
  }
  50% {
    box-shadow: 0 0 0 10px rgba(239, 68, 68, 0);
  }
}

/* Glow effect for success toasts */
.toast-success {
  box-shadow: 0 0 20px rgba(34, 197, 94, 0.15);
}

/* Shake animation for errors */
.toast-error.shake {
  animation: shake 0.5s cubic-bezier(0.36, 0.07, 0.19, 0.97);
}

@keyframes shake {
  10%, 90% {
    transform: translate3d(-1px, 0, 0);
  }
  20%, 80% {
    transform: translate3d(2px, 0, 0);
  }
  30%, 50%, 70% {
    transform: translate3d(-4px, 0, 0);
  }
  40%, 60% {
    transform: translate3d(4px, 0, 0);
  }
}

/* Backdrop blur effect enhancement */
.toast-container {
  backdrop-filter: blur(16px) saturate(180%);
  -webkit-backdrop-filter: blur(16px) saturate(180%);
}

/* Mobile optimizations */
@media (max-width: 640px) {
  .toast-right-enter-from,
  .toast-left-enter-from {
    transform: translateY(-100%) scale(0.9);
  }
  
  .toast-right-leave-to,
  .toast-left-leave-to {
    transform: translateY(-100%) scale(0.9);
  }
}

/* Reduced motion preferences */
@media (prefers-reduced-motion: reduce) {
  .toast-right-enter-active,
  .toast-right-leave-active,
  .toast-left-enter-active,
  .toast-left-leave-active {
    transition: opacity 0.3s ease;
  }
  
  .toast-right-enter-from,
  .toast-right-leave-to,
  .toast-left-enter-from,
  .toast-left-leave-to {
    transform: none;
    filter: none;
  }
  
  .toast-icon,
  .toast-content {
    animation: none;
  }
}
</style>
