<template>
  <table class="min-w-full text-sm">
    <thead>
      <tr>
        <th v-for="(h,i) in headers" :key="i" class="px-3 py-2 text-left">{{ h }}</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="n in rows" :key="n" class="border-b border-zinc-200 dark:border-zinc-700 animate-pulse">
        <td v-for="c in cols" :key="c" class="px-3 py-2">
          <div :class="cellClass(c)" />
        </td>
      </tr>
    </tbody>
  </table>
</template>
<script setup>
const props = defineProps({
  headers: { type: Array, default: () => [] },
  rows: { type: Number, default: 8 },
  cols: { type: Number, default: 5 },
  minWidth: { type: String, default: 'min-w-full' }
});
function cellClass(idx){
  const widths = ['w-16','w-32','w-24','w-20','w-12','w-10','w-8'];
  return 'h-3 bg-zinc-200 dark:bg-zinc-700 rounded ' + (widths[idx % widths.length] || 'w-16');
}
</script>
