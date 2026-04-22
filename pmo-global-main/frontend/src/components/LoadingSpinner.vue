<template>
  <div 
    class="loading-spinner" 
    :class="containerClasses"
    :aria-label="ariaLabel"
    role="status"
  >
    <!-- Spinner Icon -->
    <div class="spinner-container" :class="spinnerClasses">
      <!-- Ring Spinner (default) -->
      <div 
        v-if="type === 'ring'" 
        class="spinner-ring"
        :class="ringClasses"
      ></div>
      
      <!-- Dots Spinner -->
      <div v-else-if="type === 'dots'" class="spinner-dots">
        <div class="spinner-dot" :class="dotClasses"></div>
        <div class="spinner-dot" :class="dotClasses" style="animation-delay: 0.1s"></div>
        <div class="spinner-dot" :class="dotClasses" style="animation-delay: 0.2s"></div>
      </div>
      
      <!-- Pulse Spinner -->
      <div 
        v-else-if="type === 'pulse'" 
        class="spinner-pulse"
        :class="pulseClasses"
      ></div>
      
      <!-- Bars Spinner -->
      <div v-else-if="type === 'bars'" class="spinner-bars">
        <div class="spinner-bar" :class="barClasses"></div>
        <div class="spinner-bar" :class="barClasses" style="animation-delay: 0.1s"></div>
        <div class="spinner-bar" :class="barClasses" style="animation-delay: 0.2s"></div>
        <div class="spinner-bar" :class="barClasses" style="animation-delay: 0.3s"></div>
      </div>
      
      <!-- Wave Spinner -->
      <div v-else-if="type === 'wave'" class="spinner-wave">
        <div class="spinner-wave-bar" :class="waveBarClasses"></div>
        <div class="spinner-wave-bar" :class="waveBarClasses" style="animation-delay: 0.1s"></div>
        <div class="spinner-wave-bar" :class="waveBarClasses" style="animation-delay: 0.2s"></div>
        <div class="spinner-wave-bar" :class="waveBarClasses" style="animation-delay: 0.3s"></div>
        <div class="spinner-wave-bar" :class="waveBarClasses" style="animation-delay: 0.4s"></div>
      </div>
      
      <!-- Custom Spinner via Slot -->
      <slot v-else name="spinner" />
    </div>
    
    <!-- Loading Text -->
    <div v-if="text || $slots.default" class="spinner-text" :class="textClasses">
      <slot>{{ text }}</slot>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  // Spinner Type
  type: { 
    type: String, 
    default: 'ring',
    validator: v => ['ring', 'dots', 'pulse', 'bars', 'wave', 'custom'].includes(v)
  },
  
  // Size
  size: { 
    type: String, 
    default: 'md',
    validator: v => ['xs', 'sm', 'md', 'lg', 'xl', '2xl'].includes(v)
  },
  
  // Color/Variant
  color: { 
    type: String, 
    default: 'primary',
    validator: v => ['primary', 'secondary', 'white', 'gray', 'success', 'warning', 'danger', 'info'].includes(v)
  },
  
  // Layout
  centered: { type: Boolean, default: false },
  overlay: { type: Boolean, default: false },
  fullScreen: { type: Boolean, default: false },
  
  // Content
  text: { type: String, default: '' },
  
  // Animation
  speed: { 
    type: String, 
    default: 'normal',
    validator: v => ['slow', 'normal', 'fast'].includes(v)
  },
  
  // Accessibility
  ariaLabel: { type: String, default: 'Loading...' }
})

// Computed Classes
const containerClasses = computed(() => [
  {
    'loading-spinner-centered': props.centered,
    'loading-spinner-overlay': props.overlay,
    'loading-spinner-fullscreen': props.fullScreen,
    [`loading-spinner-${props.size}`]: true
  }
])

const spinnerClasses = computed(() => [
  `spinner-${props.size}`,
  `spinner-speed-${props.speed}`
])

const colorClasses = computed(() => {
  const colors = {
    primary: 'border-brand-primary',
    secondary: 'border-brand-secondary', 
    white: 'border-white',
    gray: 'border-gray-400',
    success: 'border-emerald-500',
    warning: 'border-amber-500',
    danger: 'border-red-500',
    info: 'border-blue-500'
  }
  return colors[props.color] || colors.primary
})

const bgColorClasses = computed(() => {
  const colors = {
    primary: 'bg-brand-primary',
    secondary: 'bg-brand-secondary',
    white: 'bg-white',
    gray: 'bg-gray-400', 
    success: 'bg-emerald-500',
    warning: 'bg-amber-500',
    danger: 'bg-red-500',
    info: 'bg-blue-500'
  }
  return colors[props.color] || colors.primary
})

const ringClasses = computed(() => [
  colorClasses.value,
  'border-t-transparent'
])

const dotClasses = computed(() => [
  bgColorClasses.value
])

const pulseClasses = computed(() => [
  bgColorClasses.value
])

const barClasses = computed(() => [
  bgColorClasses.value
])

const waveBarClasses = computed(() => [
  bgColorClasses.value
])

const textClasses = computed(() => [
  'text-gray-600 dark:text-gray-400',
  {
    'text-xs': props.size === 'xs',
    'text-sm': props.size === 'sm',
    'text-base': props.size === 'md',
    'text-lg': props.size === 'lg',
    'text-xl': props.size === 'xl',
    'text-2xl': props.size === '2xl'
  }
])
</script>

<style scoped>
/* Container Styles */
.loading-spinner {
  @apply flex items-center gap-3;
}

.loading-spinner-centered {
  @apply justify-center;
}

.loading-spinner-overlay {
  @apply absolute inset-0 bg-white/80 dark:bg-gray-800/80 backdrop-blur-sm z-50 
         flex flex-col items-center justify-center py-8;
}

.loading-spinner-fullscreen {
  @apply fixed inset-0 bg-white dark:bg-gray-900 z-50 
         flex flex-col items-center justify-center;
}

/* Size Variants */
.loading-spinner-xs { @apply gap-2; }
.loading-spinner-sm { @apply gap-2; }
.loading-spinner-md { @apply gap-3; }
.loading-spinner-lg { @apply gap-4; }
.loading-spinner-xl { @apply gap-4; }
.loading-spinner-2xl { @apply gap-5; }

/* Spinner Container */
.spinner-container {
  @apply relative flex items-center justify-center;
}

/* Spinner Sizes */
.spinner-xs { @apply w-4 h-4; }
.spinner-sm { @apply w-5 h-5; }
.spinner-md { @apply w-6 h-6; }
.spinner-lg { @apply w-8 h-8; }
.spinner-xl { @apply w-10 h-10; }
.spinner-2xl { @apply w-12 h-12; }

/* Speed Variants */
.spinner-speed-slow { animation-duration: 2s; }
.spinner-speed-normal { animation-duration: 1s; }
.spinner-speed-fast { animation-duration: 0.6s; }

/* Ring Spinner */
.spinner-ring {
  @apply w-full h-full rounded-full border-2 border-solid animate-spin;
}

/* Dots Spinner */
.spinner-dots {
  @apply flex items-center justify-center gap-1;
}

.spinner-dot {
  @apply w-2 h-2 rounded-full animate-pulse;
}

.spinner-xs .spinner-dot { @apply w-1 h-1; }
.spinner-sm .spinner-dot { @apply w-1.5 h-1.5; }
.spinner-lg .spinner-dot { @apply w-2.5 h-2.5; }
.spinner-xl .spinner-dot { @apply w-3 h-3; }
.spinner-2xl .spinner-dot { @apply w-4 h-4; }

/* Pulse Spinner */
.spinner-pulse {
  @apply w-full h-full rounded-full opacity-75;
  animation: pulse-scale 1.5s ease-in-out infinite;
}

/* Bars Spinner */
.spinner-bars {
  @apply flex items-end justify-center gap-1 h-full;
}

.spinner-bar {
  @apply w-1 rounded-sm;
  height: 60%;
  animation: bars-bounce 1.4s ease-in-out infinite both;
}

.spinner-xs .spinner-bar { @apply w-0.5; }
.spinner-lg .spinner-bar { @apply w-1.5; }
.spinner-xl .spinner-bar { @apply w-2; }
.spinner-2xl .spinner-bar { @apply w-2.5; }

/* Wave Spinner */
.spinner-wave {
  @apply flex items-center justify-center gap-1 h-full;
}

.spinner-wave-bar {
  @apply w-1 h-full rounded-sm;
  animation: wave-scale 1.2s ease-in-out infinite;
}

.spinner-xs .spinner-wave-bar { @apply w-0.5; }
.spinner-lg .spinner-wave-bar { @apply w-1.5; }
.spinner-xl .spinner-wave-bar { @apply w-2; }
.spinner-2xl .spinner-wave-bar { @apply w-2.5; }

/* Text Styles */
.spinner-text {
  @apply font-medium;
}

/* Animations */
@keyframes pulse-scale {
  0%, 100% {
    transform: scale(0);
    opacity: 1;
  }
  50% {
    transform: scale(1);
    opacity: 0.7;
  }
}

@keyframes bars-bounce {
  0%, 40%, 100% {
    transform: scaleY(0.4);
  }
  20% {
    transform: scaleY(1);
  }
}

@keyframes wave-scale {
  0%, 40%, 100% {
    transform: scaleY(0.4);
  }
  20% {
    transform: scaleY(1);
  }
}

/* Responsive Adjustments */
@media (max-width: 640px) {
  .loading-spinner-overlay,
  .loading-spinner-fullscreen {
    @apply px-4;
  }
}

/* Reduced Motion */
@media (prefers-reduced-motion: reduce) {
  .spinner-ring {
    animation: none;
    @apply border-l-transparent;
  }
  
  .spinner-dot,
  .spinner-pulse,
  .spinner-bar,
  .spinner-wave-bar {
    animation: none;
    @apply opacity-60;
  }
}

/* High Contrast Mode */
@media (prefers-contrast: high) {
  .loading-spinner-overlay {
    @apply bg-white dark:bg-black;
  }
  
  .spinner-text {
    @apply text-black dark:text-white;
  }
}
</style>