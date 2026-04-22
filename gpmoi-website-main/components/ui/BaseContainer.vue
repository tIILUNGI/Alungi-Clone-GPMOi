<template>
  <div :class="['mx-auto w-full px-6 sm:px-10 lg:px-12', maxWidthClass]">
    <slot />
  </div>
</template>

<script setup>
const props = defineProps({
  size: {
    type: String,
    default: 'default',
    validator: (value) => ['default', 'wide', 'full'].includes(value)
  }
})

const maxWidthClass = computed(() => {
  switch (props.size) {
    case 'wide':
      return 'max-w-7xl'
    case 'full':
      return 'max-w-none'
    default:
      return 'max-w-6xl'
  }
})
</script>
