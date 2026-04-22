<template>
  <div class="empty-state" :class="containerClasses">
    <!-- Icon/Illustration -->
    <div class="empty-state-icon" :class="iconContainerClasses">
      <!-- Custom Icon Component -->
      <component 
        v-if="iconComponent" 
        :is="iconComponent" 
        class="empty-state-icon-svg"
        :class="iconClasses"
      />
      
      <!-- SVG Icon -->
      <svg 
        v-else-if="icon === 'default' || !icon"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4" 
        />
      </svg>
      
      <!-- Search Icon -->
      <svg 
        v-else-if="icon === 'search'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" 
        />
      </svg>
      
      <!-- Users Icon -->
      <svg 
        v-else-if="icon === 'users'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197m3 4.197a4 4 0 11-4-8 4 4 0 014 8z" 
        />
      </svg>
      
      <!-- Document Icon -->
      <svg 
        v-else-if="icon === 'document'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" 
        />
      </svg>
      
      <!-- Folder Icon -->
      <svg 
        v-else-if="icon === 'folder'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M3 7v10a2 2 0 002 2h14a2 2 0 002-2V9a2 2 0 00-2-2h-6l-2-2H5a2 2 0 00-2 2z" 
        />
      </svg>
      
      <!-- Inbox Icon -->
      <svg 
        v-else-if="icon === 'inbox'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4" 
        />
      </svg>
      
      <!-- Chart Icon -->
      <svg 
        v-else-if="icon === 'chart'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z" 
        />
      </svg>
      
      <!-- Calendar Icon -->
      <svg 
        v-else-if="icon === 'calendar'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" 
        />
      </svg>
      
      <!-- Error Icon -->
      <svg 
        v-else-if="icon === 'error'"
        class="empty-state-icon-svg text-red-400 dark:text-red-500"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" 
        />
      </svg>
      
      <!-- Book Open Icon -->
      <svg 
        v-else-if="icon === 'book-open'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.746 0 3.332.477 4.5 1.253v13C19.832 18.477 18.246 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" 
        />
      </svg>
      
      <!-- Filter Icon -->
      <svg 
        v-else-if="icon === 'filter'"
        class="empty-state-icon-svg"
        :class="iconClasses"
        fill="none" 
        stroke="currentColor" 
        viewBox="0 0 24 24"
      >
        <path 
          stroke-linecap="round" 
          stroke-linejoin="round" 
          stroke-width="1" 
          d="M3 4a1 1 0 011-1h16a1 1 0 011 1v2.586a1 1 0 01-.293.707l-6.414 6.414a1 1 0 00-.293.707V17l-4 4v-6.586a1 1 0 00-.293-.707L3.293 7.293A1 1 0 013 6.586V4z" 
        />
      </svg>
      
      <!-- Custom Image -->
      <img 
        v-else-if="image" 
        :src="image" 
        :alt="title"
        class="empty-state-image"
        :class="imageClasses"
      />
      
      <!-- Emoji -->
      <div 
        v-else-if="emoji" 
        class="empty-state-emoji"
        :class="emojiClasses"
      >
        {{ emoji }}
      </div>
    </div>
    
    <!-- Content -->
    <div class="empty-state-content" :class="contentClasses">
      <!-- Title -->
      <h3 class="empty-state-title" :class="titleClasses">
        {{ title }}
      </h3>
      
      <!-- Description -->
      <p v-if="description" class="empty-state-description" :class="descriptionClasses">
        {{ description }}
      </p>
      
      <!-- Custom Content Slot -->
      <div v-if="$slots.default" class="empty-state-slot">
        <slot />
      </div>
    </div>
    
    <!-- Actions -->
    <div v-if="$slots.actions || primaryAction || secondaryAction" class="empty-state-actions">
      <slot name="actions">
        <!-- Primary Action -->
        <button 
          v-if="primaryAction"
          @click="$emit('primary-action')"
          class="btn"
          :class="primaryButtonClass"
          :disabled="primaryDisabled"
        >
          <svg v-if="primaryIcon" class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path v-if="primaryIcon === 'plus'" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4" />
            <path v-else-if="primaryIcon === 'refresh'" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
            <path v-else-if="primaryIcon === 'upload'" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 16a4 4 0 01-.88-7.903A5 5 0 1115.9 6L16 6a5 5 0 011 9.9M15 13l-3-3m0 0l-3 3m3-3v12" />
            <path v-else-if="primaryIcon === 'magnifying-glass'" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            <path v-else-if="primaryIcon === 'arrow-path'" stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16.023 9.348h4.992v-.001M2.985 19.644v-4.992m0 0h4.992m-4.993 0l3.181 3.183a8.25 8.25 0 0013.803-3.7M4.031 9.865a8.25 8.25 0 0113.803-3.7l3.181 3.182m0-4.991v4.99" />
          </svg>
          {{ primaryAction }}
        </button>
        
        <!-- Secondary Action -->
        <button 
          v-if="secondaryAction"
          @click="$emit('secondary-action')"
          class="btn btn-outline"
          :disabled="secondaryDisabled"
        >
          {{ secondaryAction }}
        </button>
      </slot>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  // Content
  title: { type: String, required: true },
  description: { type: String, default: '' },
  
  // Visual
  icon: { 
    type: String, 
    default: 'default',
    validator: v => ['default', 'search', 'users', 'document', 'folder', 'inbox', 'chart', 'calendar', 'error', 'book-open', 'filter', 'custom'].includes(v)
  },
  iconComponent: { type: [String, Object, Function], default: null },
  image: { type: String, default: '' },
  emoji: { type: String, default: '' },
  
  // Size
  size: { 
    type: String, 
    default: 'md',
    validator: v => ['sm', 'md', 'lg', 'xl'].includes(v)
  },
  
  // Actions
  primaryAction: { type: String, default: '' },
  primaryIcon: { 
    type: String, 
    default: '',
    validator: v => ['', 'plus', 'refresh', 'upload', 'magnifying-glass', 'arrow-path'].includes(v)
  },
  primaryDisabled: { type: Boolean, default: false },
  secondaryAction: { type: String, default: '' },
  secondaryDisabled: { type: Boolean, default: false },
  
  // Styling
  variant: { 
    type: String, 
    default: 'default',
    validator: v => ['default', 'bordered', 'minimal'].includes(v)
  },
  centered: { type: Boolean, default: true },
  
  // Animation
  animated: { type: Boolean, default: true }
})

const emit = defineEmits(['primary-action', 'secondary-action'])

// Computed Classes
const containerClasses = computed(() => [
  `empty-state-${props.size}`,
  `empty-state-${props.variant}`,
  {
    'empty-state-centered': props.centered,
    'empty-state-animated': props.animated
  }
])

const iconContainerClasses = computed(() => [
  `empty-state-icon-${props.size}`
])

const iconClasses = computed(() => [
  `empty-state-icon-size-${props.size}`,
  'text-gray-300 dark:text-gray-600'
])

const imageClasses = computed(() => [
  `empty-state-image-${props.size}`
])

const emojiClasses = computed(() => [
  `empty-state-emoji-${props.size}`
])

const contentClasses = computed(() => [
  `empty-state-content-${props.size}`
])

const titleClasses = computed(() => [
  `empty-state-title-${props.size}`,
  'text-gray-900 dark:text-white font-medium'
])

const descriptionClasses = computed(() => [
  `empty-state-description-${props.size}`,
  'text-gray-600 dark:text-gray-400'
])

const primaryButtonClass = computed(() => {
  return 'btn-primary'
})
</script>

<style scoped>
/* Base Container */
.empty-state {
  @apply flex flex-col items-center text-center p-8;
}

.empty-state-centered {
  @apply justify-center min-h-[20rem];
}

.empty-state-animated .empty-state-icon {
  @apply transition-transform duration-300 ease-out;
}

.empty-state-animated:hover .empty-state-icon {
  @apply transform scale-105;
}

/* Variants */
.empty-state-bordered {
  @apply border-2 border-dashed border-gray-300 dark:border-gray-600 rounded-2xl;
}

.empty-state-minimal {
  @apply p-4;
}

/* Icon Container */
.empty-state-icon {
  @apply flex items-center justify-center mb-6;
}

.empty-state-icon-sm { @apply mb-4; }
.empty-state-icon-md { @apply mb-6; }
.empty-state-icon-lg { @apply mb-8; }
.empty-state-icon-xl { @apply mb-10; }

/* Icon Sizes */
.empty-state-icon-size-sm { @apply w-12 h-12; }
.empty-state-icon-size-md { @apply w-16 h-16; }
.empty-state-icon-size-lg { @apply w-20 h-20; }
.empty-state-icon-size-xl { @apply w-24 h-24; }

/* Image Sizes */
.empty-state-image {
  @apply object-contain;
}

.empty-state-image-sm { @apply w-16 h-16; }
.empty-state-image-md { @apply w-20 h-20; }
.empty-state-image-lg { @apply w-24 h-24; }
.empty-state-image-xl { @apply w-32 h-32; }

/* Emoji Sizes */
.empty-state-emoji-sm { @apply text-4xl; }
.empty-state-emoji-md { @apply text-5xl; }
.empty-state-emoji-lg { @apply text-6xl; }
.empty-state-emoji-xl { @apply text-7xl; }

/* Content */
.empty-state-content {
  @apply space-y-2 max-w-md;
}

.empty-state-content-sm { @apply space-y-1 max-w-sm; }
.empty-state-content-md { @apply space-y-2 max-w-md; }
.empty-state-content-lg { @apply space-y-3 max-w-lg; }
.empty-state-content-xl { @apply space-y-4 max-w-xl; }

/* Title Sizes */
.empty-state-title-sm { @apply text-base; }
.empty-state-title-md { @apply text-lg; }
.empty-state-title-lg { @apply text-xl; }
.empty-state-title-xl { @apply text-2xl; }

/* Description Sizes */
.empty-state-description-sm { @apply text-xs mt-1; }
.empty-state-description-md { @apply text-sm mt-2; }
.empty-state-description-lg { @apply text-base mt-3; }
.empty-state-description-xl { @apply text-lg mt-4; }

/* Slot Content */
.empty-state-slot {
  @apply mt-4;
}

/* Actions */
.empty-state-actions {
  @apply flex items-center justify-center gap-3 mt-6;
}

.empty-state-sm .empty-state-actions { @apply mt-4; }
.empty-state-lg .empty-state-actions { @apply mt-8; }
.empty-state-xl .empty-state-actions { @apply mt-10; }

/* Size Variants */
.empty-state-sm {
  @apply p-4;
}

.empty-state-lg {
  @apply p-12;
}

.empty-state-xl {
  @apply p-16;
}

/* Responsive Adjustments */
@media (max-width: 640px) {
  .empty-state {
    @apply p-6;
  }
  
  .empty-state-lg {
    @apply p-8;
  }
  
  .empty-state-xl {
    @apply p-10;
  }
  
  .empty-state-content {
    @apply max-w-xs;
  }
  
  .empty-state-actions {
    @apply flex-col gap-2;
  }
}

/* Dark Mode Adjustments */
.empty-state-bordered.dark {
  @apply border-gray-600;
}

/* Animation States */
@media (prefers-reduced-motion: reduce) {
  .empty-state-animated .empty-state-icon,
  .empty-state-animated:hover .empty-state-icon {
    @apply transition-none transform-none;
  }
}
</style>