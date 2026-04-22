<template>
  <div class="flex flex-wrap gap-4 text-sm">
    <div v-for="n in 4" :key="n" class="flex items-center gap-2">
      <div class="h-4 w-4 rounded bg-gray-200 dark:bg-gray-700" />
      <div class="h-4 rounded bg-gray-200 dark:bg-gray-700" :class="lineWidth(n)" />
    </div>
  </div>
</template>
<script setup>
function lineWidth(n){
  switch(n){
    case 1: return 'w-16';
    case 2: return 'w-20';
    case 3: return 'w-14';
    default: return 'w-12';
  }
}
</script>
