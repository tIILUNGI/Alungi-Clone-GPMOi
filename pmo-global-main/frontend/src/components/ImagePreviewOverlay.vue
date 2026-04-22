<template>
  <Teleport to="body">
    <transition name="image-preview-fade">
      <div
        v-if="modelValue && imageUrl"
        class="image-preview-overlay"
        role="dialog"
        aria-modal="true"
        @click.self="close"
      >
        <div class="image-preview-toolbar">
          <div class="image-preview-info">
            <h3 v-if="title">{{ title }}</h3>
            <p v-if="subtitle">{{ subtitle }}</p>
          </div>
          <div class="image-preview-actions">
            <button
              type="button"
              class="control"
              @click="zoomOut"
              :aria-label="zoomOutLabel"
            >
              −
            </button>
            <span class="zoom-indicator">{{ zoomPercent }}</span>
            <button
              type="button"
              class="control"
              @click="zoomIn"
              :aria-label="zoomInLabel"
            >
              +
            </button>
            <button
              type="button"
              class="control"
              @click="resetZoom"
              :aria-label="resetLabel"
            >
              1:1
            </button>
            <button
              type="button"
              class="control close"
              @click="close"
              :aria-label="closeLabel"
            >
              ×
            </button>
          </div>
        </div>
        <div
          class="image-preview-canvas"
          @wheel.prevent="handleWheelZoom"
        >
          <img
            :src="imageUrl"
            :alt="alt || title || closeLabel"
            :style="{ transform: imageTransform }"
            draggable="false"
            @mousedown="startImageDrag"
            @dragstart.prevent
          />
        </div>
      </div>
    </transition>
  </Teleport>
</template>

<script setup>
import { computed, reactive, ref, watch, onBeforeUnmount } from 'vue'

const props = defineProps({
  modelValue: { type: Boolean, default: false },
  imageUrl: { type: String, default: '' },
  title: { type: String, default: '' },
  subtitle: { type: String, default: '' },
  alt: { type: String, default: '' },
  zoomInLabel: { type: String, default: 'Zoom in' },
  zoomOutLabel: { type: String, default: 'Zoom out' },
  resetLabel: { type: String, default: 'Reset zoom' },
  closeLabel: { type: String, default: 'Close preview' }
})

const emit = defineEmits(['update:modelValue', 'close'])

const zoom = ref(1)
const offset = reactive({ x: 0, y: 0 })
const imageTransform = computed(() => `translate3d(${offset.x}px, ${offset.y}px, 0) scale(${zoom.value})`)
const zoomPercent = computed(() => `${Math.round(zoom.value * 100)}%`)
const MIN_ZOOM = 0.25
const MAX_ZOOM = 5
let dragStartState = null

function clampZoom(value) {
  return Math.min(Math.max(value, MIN_ZOOM), MAX_ZOOM)
}

function resetState() {
  zoom.value = 1
  offset.x = 0
  offset.y = 0
  dragStartState = null
}

function close() {
  emit('update:modelValue', false)
  emit('close')
}

function zoomIn() {
  zoom.value = clampZoom(zoom.value * 1.2)
}

function zoomOut() {
  zoom.value = clampZoom(zoom.value * 0.8)
}

function resetZoom() {
  resetState()
}

function handleWheelZoom(event) {
  const delta = event.deltaY > 0 ? -0.1 : 0.1
  zoom.value = clampZoom(zoom.value + delta)
}

const handleDragMove = (event) => {
  if (!dragStartState) return
  const deltaX = event.clientX - dragStartState.x
  const deltaY = event.clientY - dragStartState.y
  offset.x = dragStartState.offsetX + deltaX
  offset.y = dragStartState.offsetY + deltaY
}

const handleDragEnd = () => {
  window.removeEventListener('mousemove', handleDragMove)
  window.removeEventListener('mouseup', handleDragEnd)
  dragStartState = null
}

function startImageDrag(event) {
  if (!props.modelValue) return
  event.preventDefault()
  dragStartState = {
    x: event.clientX,
    y: event.clientY,
    offsetX: offset.x,
    offsetY: offset.y
  }
  window.addEventListener('mousemove', handleDragMove)
  window.addEventListener('mouseup', handleDragEnd)
}

function handleKeydown(event) {
  if (!props.modelValue) return
  if (event.key === 'Escape') {
    event.preventDefault()
    close()
  } else if ((event.key === '+' || event.key === '=') && (event.ctrlKey || event.metaKey)) {
    event.preventDefault()
    zoomIn()
  } else if ((event.key === '-' || event.key === '_') && (event.ctrlKey || event.metaKey)) {
    event.preventDefault()
    zoomOut()
  }
}

function lockBodyScroll() {
  document.body.style.setProperty('overflow', 'hidden')
}

function unlockBodyScroll() {
  document.body.style.removeProperty('overflow')
}

watch(
  () => props.modelValue,
  (isOpen) => {
    if (isOpen) {
      resetState()
      lockBodyScroll()
      window.addEventListener('keydown', handleKeydown)
    } else {
      unlockBodyScroll()
      window.removeEventListener('keydown', handleKeydown)
      handleDragEnd()
    }
  }
)

watch(
  () => props.imageUrl,
  () => {
    if (props.modelValue) {
      resetState()
    }
  }
)

onBeforeUnmount(() => {
  unlockBodyScroll()
  window.removeEventListener('keydown', handleKeydown)
  handleDragEnd()
})
</script>

<style scoped>
.image-preview-overlay {
  position: fixed;
  inset: 0;
  z-index: 60;
  display: flex;
  flex-direction: column;
  background: rgba(12, 17, 32, 0.92);
  backdrop-filter: blur(6px);
}

.image-preview-toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1.25rem 1.75rem;
  background: rgba(255, 255, 255, 0.04);
  border-bottom: 1px solid rgba(255, 255, 255, 0.08);
}

.image-preview-info h3 {
  font-size: 1.125rem;
  font-weight: 600;
  color: #f9fafb;
}

.image-preview-info p {
  margin-top: 0.25rem;
  font-size: 0.875rem;
  color: rgba(249, 250, 251, 0.7);
}

.image-preview-actions {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.image-preview-actions .control {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 2rem;
  height: 2rem;
  border-radius: 9999px;
  border: 1px solid rgba(255, 255, 255, 0.2);
  background: rgba(255, 255, 255, 0.08);
  color: #f9fafb;
  font-weight: 600;
  transition: background 0.15s ease, transform 0.15s ease;
}

.zoom-indicator {
  min-width: 3rem;
  text-align: center;
  font-size: 0.875rem;
  color: rgba(249, 250, 251, 0.8);
}

.image-preview-actions .control:hover {
  background: rgba(255, 255, 255, 0.16);
  transform: translateY(-1px);
}

.image-preview-actions .control.close {
  width: 2.25rem;
  height: 2.25rem;
  font-size: 1.25rem;
  font-weight: 500;
}

.image-preview-actions .control.close:hover {
  background: rgba(244, 63, 94, 0.18);
  border-color: rgba(244, 63, 94, 0.3);
}

.image-preview-canvas {
  position: relative;
  flex: 1;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 2rem;
}

.image-preview-canvas::before {
  content: "";
  position: absolute;
  inset: 0;
  background-image: linear-gradient(45deg, rgba(255, 255, 255, 0.04) 25%, transparent 25%),
    linear-gradient(-45deg, rgba(255, 255, 255, 0.04) 25%, transparent 25%),
    linear-gradient(45deg, transparent 75%, rgba(255, 255, 255, 0.04) 75%),
    linear-gradient(-45deg, transparent 75%, rgba(255, 255, 255, 0.04) 75%);
  background-size: 40px 40px;
  background-position: 0 0, 0 20px, 20px -20px, -20px 0;
  opacity: 0.35;
}

.image-preview-canvas img {
  position: relative;
  max-width: 90vw;
  max-height: 85vh;
  box-shadow: 0 20px 45px rgba(0, 0, 0, 0.45);
  border-radius: 1rem;
  user-select: none;
  cursor: grab;
  transition: transform 0.1s ease-out;
}

.image-preview-canvas img:active {
  cursor: grabbing;
}

.image-preview-fade-enter-active,
.image-preview-fade-leave-active {
  transition: opacity 0.2s ease;
}

.image-preview-fade-enter-from,
.image-preview-fade-leave-to {
  opacity: 0;
}
</style>
