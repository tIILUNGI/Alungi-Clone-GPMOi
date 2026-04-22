<template>
  <div class="flex flex-wrap gap-2">
    <div v-for="n in 3" :key="n" class="h-5 rounded bg-gray-200 dark:bg-gray-700" :class="badgeWidth(n)"></div>
    <div class="h-5 w-10 rounded bg-gray-200 dark:bg-gray-700" />
  </div>
</template>
<script setup>
function badgeWidth(n){
  switch(n){
    case 1: return 'w-16';
    case 2: return 'w-20';
    default: return 'w-14';
  }
}
</script>
