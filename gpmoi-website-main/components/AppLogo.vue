<template>
  <svg 
    :width="width" 
    :height="height" 
    viewBox="0 0 180 48" 
    fill="none" 
    xmlns="http://www.w3.org/2000/svg"
    class="transition-colors duration-300"
    :class="variant === 'light' ? 'text-white' : 'text-gpmo-dark dark:text-white'"
  >
    <!-- Text: ilun -->
    <text x="0" y="32" font-family="Inter, sans-serif" font-weight="700" font-size="32" fill="currentColor">ilun</text>
    
    <!-- Stylized g (The distinctive mark) -->
    <path 
      d="M102 32C102 38.6274 96.6274 44 90 44C83.3726 44 78 38.6274 78 32C78 25.3726 83.3726 20 90 20C96.6274 20 102 25.3726 102 32ZM102 32V20H112V32C112 38.6274 106.627 44 100 44H90" 
      fill="#7C3AED"
    />
    <rect x="102" y="20" width="10" height="10" fill="#F59E0B"/>
    
    <!-- Text: i -->
    <text x="115" y="32" font-family="Inter, sans-serif" font-weight="700" font-size="32" fill="currentColor">i</text>
    
    <!-- Subtitle -->
    <text x="0" y="46" font-family="Inter, sans-serif" font-weight="500" font-size="8" letter-spacing="0.25em" fill="currentColor" opacity="0.8">ACADEMIA CORPORATIVA</text>
  </svg>
</template>

<script setup>
defineProps({
  width: {
    type: [String, Number],
    default: 180
  },
  height: {
    type: [String, Number],
    default: 48
  },
  variant: {
    type: String, // 'light' or 'dark'
    default: 'dark'
  }
})
</script>
