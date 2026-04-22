<template>
  <div class="flex flex-wrap items-center gap-2">
    <button
      v-for="filter in filters"
      :key="filter.value"
      class="rounded-full px-4 py-2 text-sm font-medium transition-all duration-200"
      :class="[
        modelValue === filter.value
          ? 'bg-gpmo-purple text-white shadow-glow dark:bg-gpmo-green'
          : 'bg-white text-slate-600 ring-1 ring-slate-200 hover:ring-gpmo-purple/50 dark:bg-gpmo-midnight dark:text-slate-300 dark:ring-slate-700 dark:hover:ring-gpmo-green/50'
      ]"
      @click="$emit('update:modelValue', filter.value)"
    >
      {{ filter.label }}
      <span
        v-if="filter.count !== undefined"
        class="ml-1 text-xs opacity-70"
      >
        ({{ filter.count }})
      </span>
    </button>
  </div>
</template>

<script setup>
defineProps({
  filters: {
    type: Array,
    required: true,
    validator: (value) => value.every(f => f.label && f.value !== undefined)
  },
  modelValue: {
    type: [String, null],
    default: null
  }
})

defineEmits(['update:modelValue'])
</script>
