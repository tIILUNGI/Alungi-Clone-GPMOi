<template>
  <!-- Modal Overlay -->
  <Teleport to="body">
    <Transition
      name="modal"
      @enter="onEnter"
      @after-enter="onAfterEnter"
      @leave="onLeave"
      @after-leave="onAfterLeave"
    >
      <div
        v-if="isOpen"
        class="modal-overlay"
        :class="overlayClasses"
        @click="handleOverlayClick"
        @keydown.esc="handleEscape"
        tabindex="-1"
      >
        <!-- Modal Container -->
        <div
          ref="modalRef"
          class="modal-container"
          :class="containerClasses"
          role="dialog"
          :aria-modal="true"
          :aria-labelledby="titleId"
          :aria-describedby="descriptionId"
          @click.stop
        >
          <!-- Close Button -->
          <button
            v-if="showClose"
            @click="close"
            class="modal-close"
            :aria-label="closeAriaLabel"
          >
            <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
            </svg>
          </button>

          <!-- Header -->
          <div v-if="title || $slots.header" class="modal-header" :class="headerClasses">
            <slot name="header">
              <div class="modal-header-content">
                <h3 :id="titleId" class="modal-title">{{ title }}</h3>
                <p v-if="description" :id="descriptionId" class="modal-description">{{ description }}</p>
              </div>
            </slot>
          </div>

          <!-- Body -->
          <div class="modal-body" :class="bodyClasses">
            <slot :close="close" />
          </div>

          <!-- Footer -->
          <div v-if="$slots.footer || showDefaultActions" class="modal-footer" :class="footerClasses">
            <slot name="footer" :close="close">
              <div v-if="showDefaultActions" class="modal-actions">
                <button
                  v-if="showCancel"
                  @click="handleCancel"
                  class="btn btn-outline"
                  :disabled="loading"
                >
                  {{ cancelText }}
                </button>
                <button
                  v-if="showConfirm"
                  @click="handleConfirm"
                  class="btn"
                  :class="confirmButtonClass"
                  :disabled="loading || confirmDisabled"
                >
                  <svg v-if="loading" class="animate-spin w-4 h-4 mr-2" fill="none" viewBox="0 0 24 24">
                    <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                    <path class="opacity-75" fill="currentColor" d="m4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                  </svg>
                  {{ confirmText }}
                </button>
              </div>
            </slot>
          </div>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<script setup>
import { ref, computed, watch, nextTick, onMounted, onUnmounted } from 'vue'

const props = defineProps({
  // Core
  open: { type: Boolean, default: false },
  // Also support default v-model API
  modelValue: { type: Boolean },
  title: { type: String, default: '' },
  description: { type: String, default: '' },
  
  // Size & Appearance
  size: { type: String, default: 'md', validator: v => ['xs', 'sm', 'md', 'lg', 'xl', 'full'].includes(v) },
  variant: { type: String, default: 'default', validator: v => ['default', 'danger', 'warning', 'success'].includes(v) },
  
  // Behavior
  closeOnOverlay: { type: Boolean, default: true },
  closeOnEscape: { type: Boolean, default: true },
  persistent: { type: Boolean, default: false },
  showClose: { type: Boolean, default: true },
  
  // Actions
  showDefaultActions: { type: Boolean, default: false },
  showCancel: { type: Boolean, default: true },
  showConfirm: { type: Boolean, default: true },
  cancelText: { type: String, default: 'Cancel' },
  confirmText: { type: String, default: 'Confirm' },
  confirmDisabled: { type: Boolean, default: false },
  loading: { type: Boolean, default: false },
  
  // Accessibility
  closeAriaLabel: { type: String, default: 'Close modal' },
  
  // Animation
  disableAnimation: { type: Boolean, default: false }
})

const emit = defineEmits(['update:open', 'update:modelValue', 'close', 'cancel', 'confirm', 'opened', 'closed'])

// Refs
const modalRef = ref(null)
const isOpen = ref(props.open ?? props.modelValue ?? false)
const previousFocus = ref(null)

// IDs for accessibility
const titleId = `modal-title-${Math.random().toString(36).substr(2, 9)}`
const descriptionId = `modal-desc-${Math.random().toString(36).substr(2, 9)}`

// Computed
const overlayClasses = computed(() => [
  'fixed inset-0 z-50 flex items-center justify-center p-4 bg-black/50 backdrop-blur-sm',
  {
    'animate-none': props.disableAnimation
  }
])

const containerClasses = computed(() => [
  'modal-base',
  `modal-${props.size}`,
  `modal-${props.variant}`,
  {
    'animate-none': props.disableAnimation
  }
])

const headerClasses = computed(() => [
  'border-b border-gray-200 dark:border-gray-700 px-6 py-4',
  {
    'pb-4': !props.description,
    'pb-2': props.description
  }
])

const bodyClasses = computed(() => [
  'px-6 py-4 flex-1 overflow-y-auto max-h-[60vh]'
])

const footerClasses = computed(() => [
  'border-t border-gray-200 dark:border-gray-700 px-6 py-4 flex-shrink-0'
])

const confirmButtonClass = computed(() => {
  const variants = {
    default: 'btn-primary',
    danger: 'btn-danger',
    warning: 'btn-warning',
    success: 'btn-secondary'
  }
  return variants[props.variant]
})

// Methods
function open() {
  const wasOpen = isOpen.value

  if (!wasOpen) {
    // Store currently focused element
    previousFocus.value = document.activeElement
    isOpen.value = true
  }

  emit('update:open', true)
  emit('update:modelValue', true)

  // Prevent body scroll with compensation even on initial render
  lockScroll()

  if (!wasOpen) {
    nextTick(() => {
      focusModal()
    })
  }
}

function close() {
  if (!isOpen.value || props.persistent) {
    return
  }

  isOpen.value = false
  emit('update:open', false)
  emit('update:modelValue', false)
  emit('close')

  // Restore body scroll
  unlockScroll()

  // Restore focus
  if (previousFocus.value && typeof previousFocus.value.focus === 'function') {
    previousFocus.value.focus()
  }
}

function handleOverlayClick() {
  if (props.closeOnOverlay && !props.persistent) {
    close()
  }
}

function handleEscape() {
  if (props.closeOnEscape && !props.persistent) {
    close()
  }
}

function handleCancel() {
  emit('cancel')
  if (!props.persistent) {
    close()
  }
}

function handleConfirm() {
  emit('confirm')
  // Don't auto-close on confirm - let parent handle it
}

function focusModal() {
  if (modalRef.value) {
    // Try to focus first focusable element
    const focusable = modalRef.value.querySelector(
      'button, [href], input, select, textarea, [tabindex]:not([tabindex="-1"])'
    )
    
    if (focusable) {
      focusable.focus()
    } else {
      modalRef.value.focus()
    }
  }
}

function trapFocus(event) {
  if (!modalRef.value) return
  
  const focusableElements = modalRef.value.querySelectorAll(
    'button, [href], input, select, textarea, [tabindex]:not([tabindex="-1"])'
  )
  
  const firstElement = focusableElements[0]
  const lastElement = focusableElements[focusableElements.length - 1]
  
  if (event.key === 'Tab') {
    if (event.shiftKey) {
      if (document.activeElement === firstElement) {
        lastElement.focus()
        event.preventDefault()
      }
    } else {
      if (document.activeElement === lastElement) {
        firstElement.focus()
        event.preventDefault()
      }
    }
  }
}

// Transition hooks
function onEnter() {
  document.addEventListener('keydown', trapFocus)
}

function onAfterEnter() {
  emit('opened')
}

function onLeave() {
  document.removeEventListener('keydown', trapFocus)
}

function onAfterLeave() {
  emit('closed')
}

// Watchers
watch(() => props.open, (newValue) => {
  if (newValue === undefined) return
  if (newValue) open()
  else close()
})

watch(() => props.modelValue, (newValue) => {
  if (newValue === undefined) return
  if (newValue) open()
  else close()
})

// Lifecycle
onMounted(() => {
  if (props.open || props.modelValue) {
    open()
  }
})

onUnmounted(() => {
  // Clean up
  unlockScroll()
  document.removeEventListener('keydown', trapFocus)
})

// Scroll lock helpers with compensation and coordination
let originalBodyOverflow = ''
let originalHtmlOverflow = ''
let originalBodyPaddingRight = ''
let originalHtmlPaddingRight = ''

function getScrollbarWidth() {
  if (typeof window === 'undefined' || typeof document === 'undefined') return 0
  return window.innerWidth - document.documentElement.clientWidth
}

function lockScroll() {
  if (typeof document === 'undefined') return
  const body = document.body
  const html = document.documentElement
  const current = Number(html.getAttribute('data-scroll-locked') || '0')
  if (current > 0) {
    html.setAttribute('data-scroll-locked', String(current + 1))
    return
  }
  originalBodyOverflow = body.style.overflow
  originalHtmlOverflow = html.style.overflow
  originalBodyPaddingRight = body.style.paddingRight
  originalHtmlPaddingRight = html.style.paddingRight
  const sw = getScrollbarWidth()
  if (sw > 0) {
    body.style.paddingRight = `${sw}px`
    html.style.paddingRight = `${sw}px`
  }
  body.style.overflow = 'hidden'
  html.style.overflow = 'hidden'
  html.setAttribute('data-scroll-locked', '1')
}

function unlockScroll() {
  if (typeof document === 'undefined') return
  const body = document.body
  const html = document.documentElement
  let current = Number(html.getAttribute('data-scroll-locked') || '0')
  if (current > 1) {
    html.setAttribute('data-scroll-locked', String(current - 1))
    return
  }
  html.removeAttribute('data-scroll-locked')
  body.style.overflow = originalBodyOverflow || ''
  html.style.overflow = originalHtmlOverflow || ''
  body.style.paddingRight = originalBodyPaddingRight || ''
  html.style.paddingRight = originalHtmlPaddingRight || ''
}

// Expose methods
defineExpose({
  open,
  close,
  focus: focusModal
})
</script>

<style scoped>
/* Base Modal */
.modal-base {
  @apply bg-white dark:bg-gray-800 rounded-2xl shadow-heavy max-w-full max-h-full 
         flex flex-col relative overflow-hidden;
}

/* Modal Sizes */
.modal-xs { @apply w-80; }
.modal-sm { @apply w-96; }
.modal-md { @apply w-[32rem]; }
.modal-lg { @apply w-[48rem]; }
.modal-xl { @apply w-[64rem]; }
.modal-full { @apply w-[95vw] h-[95vh]; }

/* Modal Variants */
.modal-danger .modal-header {
  @apply border-red-200 dark:border-red-800;
}

.modal-danger .modal-title {
  @apply text-red-900 dark:text-red-100;
}

.modal-warning .modal-header {
  @apply border-amber-200 dark:border-amber-800;
}

.modal-warning .modal-title {
  @apply text-amber-900 dark:text-amber-100;
}

.modal-success .modal-header {
  @apply border-emerald-200 dark:border-emerald-800;
}

.modal-success .modal-title {
  @apply text-emerald-900 dark:text-emerald-100;
}

/* Close Button */
.modal-close {
  @apply absolute top-4 right-4 z-10 p-2 text-gray-400 hover:text-gray-600 
         dark:text-gray-500 dark:hover:text-gray-300 rounded-lg hover:bg-gray-100 
         dark:hover:bg-gray-700 transition-colors duration-200;
}

/* Header */
.modal-header-content {
  @apply pr-10; /* Account for close button */
}

.modal-title {
  @apply text-lg font-semibold text-gray-900 dark:text-white;
}

.modal-description {
  @apply text-sm text-gray-600 dark:text-gray-400 mt-1;
}

/* Actions */
.modal-actions {
  @apply flex items-center justify-end gap-3;
}

/* Animations */
.modal-enter-active {
  @apply transition-all duration-300 ease-out;
}

.modal-leave-active {
  @apply transition-all duration-200 ease-in;
}

.modal-enter-from {
  @apply opacity-0;
}

.modal-enter-from .modal-container {
  @apply scale-95 translate-y-4;
}

.modal-leave-to {
  @apply opacity-0;
}

.modal-leave-to .modal-container {
  @apply scale-95 -translate-y-4;
}

/* Responsive adjustments */
@media (max-width: 640px) {
  .modal-xs,
  .modal-sm,
  .modal-md {
    @apply w-[95vw] mx-4;
  }
  
  .modal-lg,
  .modal-xl {
    @apply w-[95vw] h-[90vh] mx-4;
  }
}

/* Focus styles */
.modal-base:focus {
  @apply outline-none ring-2 ring-brand-primary/50 ring-offset-2 ring-offset-gray-900;
}

/* Loading spinner */
@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}

.animate-spin {
  animation: spin 1s linear infinite;
}
</style>