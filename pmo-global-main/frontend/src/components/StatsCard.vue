<template>
  <div 
    class="stats-card group"
    :data-loading="loading ? 'true' : 'false'"
    :class="[
      sizeClasses,
      variantClasses,
      { 
        'cursor-pointer': clickable,
        'animate-slide-up': !disableAnimations
      }
    ]"
    @click="handleClick"
  >
    <!-- Icon Section -->
    <div class="stats-icon" :class="iconColorClasses">
      <div v-if="loading" class="skeleton-icon" :class="iconSizeClasses"></div>
      <template v-else>
        <!-- Slot for custom icon -->
        <div v-if="$slots.icon" class="stats-icon-svg" :class="iconSizeClasses">
          <slot name="icon"></slot>
        </div>
        <!-- Component icon -->
        <component 
          :is="iconComponent" 
          v-else-if="iconComponent"
          class="stats-icon-svg"
          :class="iconSizeClasses"
        />
        <!-- Emoji/String icon -->
        <div 
          v-else-if="icon" 
          class="stats-icon-emoji"
          :class="iconSizeClasses"
        >
          {{ icon }}
        </div>
        <!-- Default fallback icon -->
        <div 
          v-else
          class="stats-icon-default"
          :class="iconSizeClasses"
        >
          <svg fill="none" stroke="currentColor" viewBox="0 0 24 24" class="w-full h-full">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" />
          </svg>
        </div>
        
        <!-- Badge/Indicator -->
        <div 
          v-if="badge" 
          class="stats-badge"
          :class="badgeColorClasses"
        >
          {{ badge }}
        </div>
      </template>
    </div>

    <!-- Content Section -->
    <div class="stats-content">
      <!-- Value -->
      <div class="stats-value" :class="valueClasses">
        <template v-if="loading">
          <div class="skeleton-line w-24 h-7"></div>
        </template>
        <template v-else>
          <span v-if="prefix" class="stats-prefix">{{ prefix }}</span>
          <span class="stats-number">{{ formattedValue }}</span>
          <span v-if="suffix" class="stats-suffix">{{ suffix }}</span>
        </template>
      </div>

      <!-- Label -->
      <div class="stats-label" :class="labelClasses">
        {{ label }}
      </div>

      <!-- Change Indicator -->
      <div 
        v-if="change !== undefined && !loading" 
        class="stats-change"
        :class="changeClasses"
      >
        <svg 
          class="stats-change-icon" 
          :class="changeIconClasses"
          fill="none" 
          stroke="currentColor" 
          viewBox="0 0 24 24"
        >
          <path 
            stroke-linecap="round" 
            stroke-linejoin="round" 
            stroke-width="2" 
            :d="changeIconPath" 
          />
        </svg>
        <span>{{ formattedChange }}</span>
        <span v-if="changePeriod" class="stats-change-period">{{ changePeriod }}</span>
      </div>

      <!-- Description -->
      <div v-if="description" class="stats-description">
        <template v-if="loading">
          <div class="skeleton-line w-40 h-3 mt-2"></div>
        </template>
        <template v-else>
          {{ description }}
        </template>
      </div>
    </div>

    <!-- Progress Bar (optional) -->
    <div 
      v-if="progress !== undefined" 
      class="stats-progress"
    >
      <div class="stats-progress-track">
        <div 
          class="stats-progress-fill"
          :class="progressColorClasses"
          :style="{ width: `${Math.min(Math.max(progress, 0), 100)}%` }"
        ></div>
      </div>
      <div class="stats-progress-label">
        {{ Math.round(progress) }}%
      </div>
    </div>

    <!-- Action Button (optional) -->
    <button 
      v-if="actionLabel && !loading"
      class="stats-action"
      @click.stop="$emit('action')"
    >
      {{ actionLabel }}
      <svg class="w-4 h-4 ml-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
      </svg>
    </button>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  // Core Content
  value: { type: [Number, String], default: 0 },
  label: { type: String, required: true },
  description: { type: String, default: '' },
  
  // Visual Options
  variant: { type: String, default: 'default', validator: v => ['default', 'primary', 'secondary', 'success', 'warning', 'danger', 'info'].includes(v) },
  size: { type: String, default: 'md', validator: v => ['sm', 'md', 'lg', 'xl'].includes(v) },
  
  // Icon
  icon: { type: String, default: '' },
  iconComponent: { type: [String, Object, Function], default: null },
  iconColor: { type: String, default: 'auto' },
  
  // Formatting
  prefix: { type: String, default: '' },
  suffix: { type: String, default: '' },
  formatNumber: { type: Boolean, default: true },
  decimals: { type: Number, default: 0 },
  
  // Change Indicator
  change: { type: Number, default: undefined },
  changePeriod: { type: String, default: '' },
  changeFormat: { type: String, default: 'percentage', validator: v => ['percentage', 'absolute'].includes(v) },
  
  // Progress
  progress: { type: Number, default: undefined },
  progressMax: { type: Number, default: 100 },
  
  // Badge
  badge: { type: [String, Number], default: '' },
  badgeColor: { type: String, default: 'primary' },
  
  // Interaction
  clickable: { type: Boolean, default: false },
  actionLabel: { type: String, default: '' },
  
  // States
  loading: { type: Boolean, default: false },
  disableAnimations: { type: Boolean, default: false }
})

const emit = defineEmits(['click', 'action'])

// Size Classes
const sizeClasses = computed(() => {
  const sizes = {
    sm: 'stats-card-sm',
    md: 'stats-card-md', 
    lg: 'stats-card-lg',
    xl: 'stats-card-xl'
  }
  return sizes[props.size]
})

// Variant Classes
const variantClasses = computed(() => {
  const variants = {
    default: 'stats-card-default',
    primary: 'stats-card-primary',
    secondary: 'stats-card-secondary', 
    success: 'stats-card-success',
    warning: 'stats-card-warning',
    danger: 'stats-card-danger',
    info: 'stats-card-info'
  }
  return variants[props.variant]
})

// Icon Classes
const iconColorClasses = computed(() => {
  if (props.iconColor === 'auto') {
    const colors = {
      default: 'text-gray-500',
      primary: 'text-brand-primary',
      secondary: 'text-brand-secondary',
      success: 'text-emerald-500',
      warning: 'text-amber-500', 
      danger: 'text-red-500',
      info: 'text-blue-500'
    }
    return colors[props.variant]
  }
  return `text-${props.iconColor}-500`
})

const iconSizeClasses = computed(() => {
  const sizes = {
    sm: 'w-5 h-5',
    md: 'w-6 h-6',
    lg: 'w-8 h-8', 
    xl: 'w-10 h-10'
  }
  return sizes[props.size]
})

// Badge Classes
const badgeColorClasses = computed(() => {
  const colors = {
    primary: 'bg-brand-primary text-white',
    secondary: 'bg-brand-secondary text-white',
    success: 'bg-emerald-500 text-white',
    warning: 'bg-amber-500 text-white',
    danger: 'bg-red-500 text-white',
    info: 'bg-blue-500 text-white'
  }
  return colors[props.badgeColor] || colors.primary
})

// Value Classes
const valueClasses = computed(() => {
  const sizes = {
    sm: 'text-lg font-semibold',
    md: 'text-2xl font-bold',
    lg: 'text-3xl font-bold',
    xl: 'text-4xl font-bold'
  }
  return sizes[props.size]
})

// Label Classes  
const labelClasses = computed(() => {
  const sizes = {
    sm: 'text-xs',
    md: 'text-sm', 
    lg: 'text-base',
    xl: 'text-lg'
  }
  return sizes[props.size]
})

// Progress Classes
const progressColorClasses = computed(() => {
  const colors = {
    default: 'bg-gray-400',
    primary: 'bg-brand-primary',
    secondary: 'bg-brand-secondary',
    success: 'bg-emerald-500',
    warning: 'bg-amber-500',
    danger: 'bg-red-500', 
    info: 'bg-blue-500'
  }
  return colors[props.variant]
})

// Change Indicator
const changeClasses = computed(() => {
  if (props.change === undefined) return ''
  
  if (props.change > 0) {
    return 'stats-change-positive'
  } else if (props.change < 0) {
    return 'stats-change-negative'
  } else {
    return 'stats-change-neutral'
  }
})

const changeIconClasses = computed(() => {
  const base = 'w-3 h-3'
  if (props.change > 0) return `${base} text-emerald-500`
  if (props.change < 0) return `${base} text-red-500`
  return `${base} text-gray-400`
})

const changeIconPath = computed(() => {
  if (props.change > 0) return 'M7 14l5-5 5 5' // Up arrow
  if (props.change < 0) return 'M17 10l-5 5-5-5' // Down arrow  
  return 'M5 12h14' // Neutral line
})

// Formatting
const formattedValue = computed(() => {
  if (props.loading) return '---'
  
  let value = props.value
  if (typeof value === 'number' && props.formatNumber) {
    if (value >= 1e9) {
      value = (value / 1e9).toFixed(props.decimals) + 'B'
    } else if (value >= 1e6) {
      value = (value / 1e6).toFixed(props.decimals) + 'M'
    } else if (value >= 1e3) {
      value = (value / 1e3).toFixed(props.decimals) + 'K'
    } else {
      value = value.toFixed(props.decimals)
    }
  }
  
  return value
})

const formattedChange = computed(() => {
  if (props.change === undefined) return ''
  
  const absChange = Math.abs(props.change)
  if (props.changeFormat === 'percentage') {
    return `${absChange.toFixed(1)}%`
  } else {
    return absChange.toLocaleString()
  }
})

// Handlers
function handleClick() {
  if (props.clickable) {
    emit('click')
  }
}
</script>

<style scoped>
/* Base Card */
.stats-card {
  @apply relative bg-white dark:bg-gray-800 rounded-2xl border border-gray-200/70 dark:border-gray-700/50 
         shadow-soft hover:shadow-medium transition-all duration-200 overflow-hidden;
}

.stats-card-sm { @apply p-4; }
.stats-card-md { @apply p-6; }
.stats-card-lg { @apply p-6; }
.stats-card-xl { @apply p-8; }

/* Clickable States */
.stats-card.cursor-pointer:hover {
  @apply transform hover:scale-[1.02] shadow-glow;
}

/* Variants */
.stats-card-primary {
  @apply border-brand-primary/20 bg-gradient-to-br from-purple-50 to-white dark:from-purple-950/20 dark:to-gray-800;
}

.stats-card-secondary {
  @apply border-emerald-200/50 bg-gradient-to-br from-emerald-50 to-white dark:from-emerald-950/20 dark:to-gray-800;
}

.stats-card-success {
  @apply border-emerald-200/50 bg-gradient-to-br from-emerald-50 to-white dark:from-emerald-950/20 dark:to-gray-800;
}

.stats-card-warning {
  @apply border-amber-200/50 bg-gradient-to-br from-amber-50 to-white dark:from-amber-950/20 dark:to-gray-800;
}

.stats-card-danger {
  @apply border-red-200/50 bg-gradient-to-br from-red-50 to-white dark:from-red-950/20 dark:to-gray-800;
}

.stats-card-info {
  @apply border-blue-200/50 bg-gradient-to-br from-blue-50 to-white dark:from-blue-950/20 dark:to-gray-800;
}

/* Icon Section */
.stats-icon {
  @apply relative inline-flex items-center justify-center mb-4;
}

.stats-badge {
  @apply absolute -top-1 -right-1 min-w-[1.25rem] h-5 px-1.5 rounded-full text-xs font-medium 
         flex items-center justify-center text-white;
}

/* Content */
.stats-content {
  @apply space-y-2;
}

.stats-value {
  @apply text-gray-900 dark:text-white leading-none;
}

.stats-skeleton {
  @apply animate-pulse bg-gray-200 dark:bg-gray-700 rounded text-transparent;
}

.stats-prefix,
.stats-suffix {
  @apply text-gray-500 dark:text-gray-400 font-normal;
}

.stats-label {
  @apply text-gray-600 dark:text-gray-400 font-medium;
}

.stats-description {
  @apply text-xs text-gray-500 dark:text-gray-500 mt-2;
}

/* Change Indicator */
.stats-change {
  @apply flex items-center text-xs font-medium mt-2;
}

.stats-change-positive {
  @apply text-emerald-600 dark:text-emerald-400;
}

.stats-change-negative {
  @apply text-red-600 dark:text-red-400;
}

.stats-change-neutral {
  @apply text-gray-500 dark:text-gray-400;
}

.stats-change-icon {
  @apply mr-1;
}

.stats-change-period {
  @apply ml-1 text-gray-400 dark:text-gray-500 font-normal;
}

/* Progress */
.stats-progress {
  @apply mt-4 space-y-1;
}

.stats-progress-track {
  @apply w-full h-2 bg-gray-200 dark:bg-gray-700 rounded-full overflow-hidden;
}

.stats-progress-fill {
  @apply h-full rounded-full transition-all duration-500 ease-out;
}

.stats-progress-label {
  @apply text-xs text-gray-500 dark:text-gray-400 text-right;
}

/* Action Button */
.stats-action {
  @apply mt-4 inline-flex items-center text-sm font-medium text-brand-primary hover:text-purple-700 
         dark:text-purple-400 dark:hover:text-purple-300 transition-colors duration-200;
}

/* Loading Animation */
.stats-card[data-loading="true"] .stats-icon {
  @apply animate-pulse;
}

/* Skeleton shimmer for loading state */
@keyframes shimmer {
  0% { background-position: -400px 0; }
  100% { background-position: 400px 0; }
}

.skeleton-line,
.skeleton-icon {
  position: relative;
  overflow: hidden;
  background: linear-gradient(90deg, #e5e7eb 25%, #f3f4f6 37%, #e5e7eb 63%);
  background-size: 400% 100%;
  animation: shimmer 1.4s ease infinite;
}

.skeleton-line { border-radius: 0.375rem; }
.skeleton-icon { border-radius: 9999px; }

:where(.dark) .skeleton-line,
:where(.dark) .skeleton-icon {
  background: linear-gradient(90deg, #374151 25%, #4b5563 37%, #374151 63%);
}
</style>