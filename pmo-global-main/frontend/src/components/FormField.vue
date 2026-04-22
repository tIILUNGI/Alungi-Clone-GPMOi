<template>
  <div class="mb-3">
    <label v-if="label" class="block text-sm font-medium text-slate-700 mb-1">{{ label }}</label>
    <div class="flex flex-col gap-1">
      <slot />
      <p v-if="hint" class="text-xs text-slate-500">{{ hint }}</p>
      <p v-if="error" class="text-xs text-red-600">{{ error }}</p>
    </div>
  </div>
</template>
<script setup>
const props = defineProps({
  label: String,
  hint: String,
  error: String
})
</script>
