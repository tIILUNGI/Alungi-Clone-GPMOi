<template>
  <Transition name="fade">
    <div v-if="visible" class="fixed inset-0 z-[70] flex items-center justify-center">
      <!-- Backdrop -->
      <div class="absolute inset-0 bg-black/40" @click="onCancel"></div>

      <!-- Dialog -->
      <div class="relative z-10 w-full max-w-md mx-4 rounded-lg shadow-xl bg-white dark:bg-slate-900 border border-gray-200 dark:border-slate-700">
        <div class="p-5">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">
            {{ title || t('confirm.title', 'Confirm action') }}
          </h3>
          <p class="text-sm text-gray-600 dark:text-gray-300 whitespace-pre-line">
            {{ message || t('confirm.message', 'Are you sure you want to proceed?') }}
          </p>
        </div>
        <div class="flex items-center justify-end gap-3 px-5 py-4 bg-gray-50 dark:bg-slate-800 rounded-b-lg">
          <button type="button" class="btn btn-ghost" @click="onCancel">
            {{ cancelText || t('confirm.cancel', 'Cancel') }}
          </button>
          <button type="button" :class="confirmBtnClass" @click="onConfirm">
            {{ confirmText || t('confirm.confirm', 'Confirm') }}
          </button>
        </div>
      </div>
    </div>
  </Transition>
</template>
<script setup>
import { computed, watch, onUnmounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useUiStore } from '@/stores/ui'
const { t } = useI18n()
const ui = useUiStore()

const visible = computed(()=> !!ui.confirmState)
const title = computed(()=> ui.confirmState?.title)
const message = computed(()=> ui.confirmState?.message)
const confirmText = computed(()=> ui.confirmState?.confirmText)
const cancelText = computed(()=> ui.confirmState?.cancelText)
const intent = computed(()=> ui.confirmState?.intent || 'danger')

const confirmBtnClass = computed(() => {
  const map = {
    danger: 'btn btn-danger',
    info: 'btn btn-primary',
    success: 'btn bg-green-600 hover:bg-green-700 text-white',
    warning: 'btn bg-amber-500 hover:bg-amber-600 text-white',
  }
  return map[intent.value] || 'btn btn-primary'
})

function onCancel(){ ui.rejectConfirm() }
function onConfirm(){ ui.resolveConfirm() }

// Scroll lock while dialog is open with coordination to avoid double-compensation
let originalBodyOverflow = ''
let originalHtmlOverflow = ''
let originalBodyPaddingRight = ''
let originalHtmlPaddingRight = ''

function getScrollbarWidth() {
  if (typeof window === 'undefined' || typeof document === 'undefined') return 0
  return window.innerWidth - document.documentElement.clientWidth
}

watch(visible, (isOpen) => {
  if (typeof document === 'undefined') return
  const body = document.body
  const html = document.documentElement
  const current = Number(html.getAttribute('data-scroll-locked') || '0')
  if (isOpen) {
    if (current === 0) {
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
    }
    html.setAttribute('data-scroll-locked', String(current + 1))
  } else {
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
}, { immediate: true })

onUnmounted(() => {
  if (typeof document === 'undefined') return
  const body = document.body
  const html = document.documentElement
  body.style.overflow = originalBodyOverflow || ''
  html.style.overflow = originalHtmlOverflow || ''
  body.style.paddingRight = originalBodyPaddingRight || ''
  html.style.paddingRight = originalHtmlPaddingRight || ''
})
</script>
<style scoped>
.fade-enter-active, .fade-leave-active { transition: opacity 0.15s ease; }
.fade-enter-from, .fade-leave-to { opacity: 0; }
.btn { display:inline-flex; align-items:center; justify-content:center; padding:0.5rem 1rem; border-radius:0.375rem; font-size:0.875rem; font-weight:500; transition:color 150ms, background-color 150ms; }
.btn-ghost { background:transparent; color:#374151; }
.btn-ghost:hover { background:#f3f4f6; }
.dark .btn-ghost { color:#d1d5db; }
.dark .btn-ghost:hover { background:#334155; }
.btn-danger { background:#dc2626; color:#ffffff; }
.btn-danger:hover { background:#b91c1c; }
</style>
