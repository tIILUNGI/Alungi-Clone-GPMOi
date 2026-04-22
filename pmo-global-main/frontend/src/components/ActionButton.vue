<template>
  <button
    :type="type"
    :disabled="disabled || loading"
    class="action-button"
    :class="buttonClasses"
    @click="handleClick"
    v-bind="$attrs"
  >
    <!-- Loading Icon -->
    <LoadingSpinner
      v-if="loading"
      type="ring"
      :size="spinnerSize"
      color="white"
      class="action-button-spinner"
    />
    
    <!-- Success Icon -->
    <Transition name="icon" mode="out-in">
      <svg
        v-if="showSuccess && !loading"
        key="success"
        class="action-button-icon action-button-success"
        :class="iconSizeClass"
        fill="none"
        stroke="currentColor"
        viewBox="0 0 24 24"
      >
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
      </svg>
      
      <!-- Error Icon -->
      <svg
        v-else-if="showError && !loading"
        key="error"
        class="action-button-icon action-button-error"
        :class="iconSizeClass"
        fill="none"
        stroke="currentColor"
        viewBox="0 0 24 24"
      >
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
      </svg>
      
      <!-- Left Icon -->
      <component
        v-else-if="leftIcon && !loading"
        key="left"
        :is="leftIcon"
        class="action-button-icon action-button-left"
        :class="iconSizeClass"
      />
      
      <!-- Left Icon Slot -->
      <span
        v-else-if="$slots.leftIcon && !loading"
        key="left-slot"
        class="action-button-icon action-button-left"
        :class="iconSizeClass"
      >
        <slot name="leftIcon" />
      </span>
    </Transition>
    
    <!-- Button Text -->
    <span 
      v-if="$slots.default || text"
      class="action-button-text"
      :class="textClasses"
    >
      <Transition name="text" mode="out-in">
        <span v-if="loading" key="loading">{{ loadingText }}</span>
        <span v-else-if="showSuccess" key="success">{{ successText }}</span>
        <span v-else-if="showError" key="error">{{ errorText }}</span>
        <span v-else key="default">
          <slot>{{ text }}</slot>
        </span>
      </Transition>
    </span>
    
    <!-- Right Icon -->
    <Transition name="icon" mode="out-in">
      <component
        v-if="rightIcon && !loading && !showSuccess && !showError"
        :is="rightIcon"
        class="action-button-icon action-button-right"
        :class="iconSizeClass"
      />
      
      <!-- Right Icon Slot -->
      <span
        v-else-if="$slots.rightIcon && !loading && !showSuccess && !showError"
        class="action-button-icon action-button-right"
        :class="iconSizeClass"
      >
        <slot name="rightIcon" />
      </span>
    </Transition>
  </button>
</template>

<script setup>
import { computed, ref, watch, onMounted } from 'vue'
import LoadingSpinner from './LoadingSpinner.vue'

const props = defineProps({
  // Button Content
  text: { type: String, default: '' },
  
  // Button Type & Behavior
  type: { type: String, default: 'button' },
  variant: { 
    type: String, 
    default: 'primary',
    validator: v => ['primary', 'secondary', 'accent', 'outline', 'ghost', 'danger'].includes(v)
  },
  size: { 
    type: String, 
    default: 'md',
    validator: v => ['xs', 'sm', 'md', 'lg', 'xl'].includes(v)
  },
  
  // States
  loading: { type: Boolean, default: false },
  disabled: { type: Boolean, default: false },
  
  // Loading State
  loadingText: { type: String, default: 'Loading...' },
  
  // Success State
  success: { type: Boolean, default: false },
  successText: { type: String, default: 'Success!' },
  successDuration: { type: Number, default: 2000 },
  
  // Error State
  error: { type: Boolean, default: false },
  errorText: { type: String, default: 'Error' },
  errorDuration: { type: Number, default: 3000 },
  
  // Icons
  leftIcon: { type: [String, Object, Function], default: null },
  rightIcon: { type: [String, Object, Function], default: null },
  
  // Auto-reset
  autoReset: { type: Boolean, default: true },
  
  // Click Handling
  preventDefault: { type: Boolean, default: false },
  stopPropagation: { type: Boolean, default: false }
})

const emit = defineEmits(['click'])

// Internal State
const showSuccess = ref(false)
const showError = ref(false)
const successTimer = ref(null)
const errorTimer = ref(null)

// Computed
const buttonClasses = computed(() => [
  'btn',
  `btn-${props.variant}`,
  `btn-${props.size}`,
  {
    'action-button-loading': props.loading,
    'action-button-success': showSuccess.value,
    'action-button-error': showError.value,
    'action-button-icon-only': !props.text
  }
])

const textClasses = computed(() => ({
  'sr-only': props.loading && (!props.loadingText || props.loadingText === props.text)
}))

const iconSizeClass = computed(() => {
  const sizes = {
    xs: 'w-3 h-3',
    sm: 'w-4 h-4', 
    md: 'w-4 h-4',
    lg: 'w-5 h-5',
    xl: 'w-6 h-6'
  }
  return sizes[props.size]
})

const spinnerSize = computed(() => {
  const sizeMap = {
    xs: 'xs',
    sm: 'sm',
    md: 'sm', 
    lg: 'md',
    xl: 'md'
  }
  return sizeMap[props.size]
})

// Methods
function handleClick(event) {
  if (props.preventDefault) {
    event.preventDefault()
  }
  
  if (props.stopPropagation) {
    event.stopPropagation()
  }
  
  if (!props.disabled && !props.loading) {
    emit('click', event)
  }
}

function showSuccessState() {
  clearTimeout(successTimer.value)
  clearTimeout(errorTimer.value)
  
  showError.value = false
  showSuccess.value = true
  
  if (props.autoReset && props.successDuration > 0) {
    successTimer.value = setTimeout(() => {
      showSuccess.value = false
    }, props.successDuration)
  }
}

function showErrorState() {
  clearTimeout(successTimer.value)
  clearTimeout(errorTimer.value)
  
  showSuccess.value = false
  showError.value = true
  
  if (props.autoReset && props.errorDuration > 0) {
    errorTimer.value = setTimeout(() => {
      showError.value = false
    }, props.errorDuration)
  }
}

function reset() {
  clearTimeout(successTimer.value)
  clearTimeout(errorTimer.value)
  showSuccess.value = false
  showError.value = false
}

// Watchers
watch(() => props.success, (newValue) => {
  if (newValue) {
    showSuccessState()
  }
})

watch(() => props.error, (newValue) => {
  if (newValue) {
    showErrorState()
  }
})

watch(() => props.loading, (newValue) => {
  if (newValue) {
    reset()
  }
})

// Lifecycle
onMounted(() => {
  if (props.success) {
    showSuccessState()
  } else if (props.error) {
    showErrorState()
  }
})

// Expose methods
defineExpose({
  showSuccess: showSuccessState,
  showError: showErrorState,
  reset
})
</script>

<style scoped>
/* Base Action Button */
.action-button {
  @apply relative transition-all duration-200 ease-out select-none;
}

/* Loading State */
.action-button-loading {
  @apply pointer-events-none;
}

/* Success State */
.action-button-success {
  @apply bg-emerald-500 hover:bg-emerald-500 border-emerald-500 text-white;
}

/* Error State */
.action-button-error {
  @apply bg-red-500 hover:bg-red-500 border-red-500 text-white;
}

/* Icon Positioning */
.action-button-icon {
  @apply flex-shrink-0 transition-all duration-200;
}

.action-button-left {
  @apply mr-2;
}

.action-button-right {
  @apply ml-2;
}

/* Icon Only Buttons */
.action-button-icon-only .action-button-left,
.action-button-icon-only .action-button-right {
  @apply mr-0 ml-0;
}

/* Success/Error Icons */
.action-button-success-icon {
  @apply text-white;
}

.action-button-error-icon {
  @apply text-white;
}

/* Spinner Positioning */
.action-button-spinner {
  @apply mr-2;
}

.action-button-icon-only .action-button-spinner {
  @apply mr-0;
}

/* Text Transitions */
.action-button-text {
  @apply transition-all duration-200;
}

/* Icon Transitions */
.icon-enter-active,
.icon-leave-active {
  @apply transition-all duration-200 ease-out;
}

.icon-enter-from {
  @apply opacity-0 scale-50 rotate-90;
}

.icon-leave-to {
  @apply opacity-0 scale-50 -rotate-90;
}

/* Text Transitions */
.text-enter-active,
.text-leave-active {
  @apply transition-all duration-150 ease-out;
}

.text-enter-from {
  @apply opacity-0 transform translate-y-1;
}

.text-leave-to {
  @apply opacity-0 transform -translate-y-1;
}

/* Specific State Enhancements */
.action-button-success .action-button-icon {
  @apply animate-bounce;
}

.action-button-error .action-button-icon {
  @apply animate-pulse;
}

/* Focus States */
.action-button:focus-visible {
  @apply outline-none ring-2 ring-offset-2 ring-brand-primary/50;
}

.action-button-success:focus-visible {
  @apply ring-emerald-500/50;
}

.action-button-error:focus-visible {
  @apply ring-red-500/50;
}

/* Hover Enhancements */
.action-button:not(.action-button-loading):not(:disabled):hover {
  @apply transform scale-[1.005];
}

/* Active State */
.action-button:not(.action-button-loading):not(:disabled):active {
  @apply transform scale-[0.995];
}

/* Disabled State */
.action-button:disabled {
  @apply cursor-not-allowed opacity-50 transform-none;
}

/* Size-specific adjustments */
.btn-xs .action-button-spinner {
  @apply mr-1;
}

.btn-xs.action-button-icon-only .action-button-spinner {
  @apply mr-0;
}

.btn-lg .action-button-spinner,
.btn-xl .action-button-spinner {
  @apply mr-3;
}

.btn-lg.action-button-icon-only .action-button-spinner,
.btn-xl.action-button-icon-only .action-button-spinner {
  @apply mr-0;
}

/* Reduced Motion */
@media (prefers-reduced-motion: reduce) {
  .action-button,
  .action-button-icon,
  .action-button-text,
  .icon-enter-active,
  .icon-leave-active,
  .text-enter-active,
  .text-leave-active {
    @apply transition-none;
  }
  
  .action-button-success .action-button-icon,
  .action-button-error .action-button-icon {
    @apply animate-none;
  }
  
  .action-button:hover,
  .action-button:active {
    @apply transform-none;
  }
}
</style>