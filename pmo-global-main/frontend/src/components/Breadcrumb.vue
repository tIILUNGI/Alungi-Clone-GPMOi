<template>
  <nav class="text-sm text-slate-500 flex items-center gap-1" :aria-label="ariaLabel">
    <button
      v-if="showBack"
      type="button"
      class="mr-2 inline-flex items-center gap-1 text-slate-500 hover:text-slate-700 focus:outline-none"
      @click="router.back()"
    >
      <span class="text-xs px-1 py-0.5 rounded border border-slate-300">←</span>
      <span class="hidden sm:inline">Back</span>
    </button>
    <template v-for="(item, idx) in renderedItems" :key="idx">
      <span v-if="item.__ellipsis" class="inline-flex items-center gap-1 select-none">
        <button type="button" class="px-1 text-xs rounded hover:bg-slate-100" @click="expandAll" aria-label="Expand breadcrumb">{{ ellipsisLabel }}</button>
        <span v-if="idx < renderedItems.length -1" class="text-slate-400 select-none">
          <slot name="separator">{{ separator }}</slot>
        </span>
      </span>
      <span v-else class="flex items-center gap-1">
        <span
          v-if="isLink(item, idx, renderedItems)"
          class="hover:text-slate-700 cursor-pointer inline-flex items-center gap-1"
          @click="go(item.to)"
        >
          <slot name="item" :item="item" :active="false">
            <component v-if="item.icon && icons[item.icon]" :is="icons[item.icon]" class="w-4 h-4 text-slate-400" />
            <span>{{ item.label }}</span>
          </slot>
        </span>
        <span
          v-else
          :aria-current="idx === renderedItems.length -1 ? 'page' : null"
          :class="[
            'inline-flex items-center gap-1',
            idx === renderedItems.length -1 ? 'text-slate-700 font-medium' : ''
          ]"
        >
          <slot name="item" :item="item" :active="idx === renderedItems.length -1">
            <component v-if="item.icon && icons[item.icon]" :is="icons[item.icon]" class="w-4 h-4 text-slate-400" />
            <span>{{ item.label }}</span>
          </slot>
        </span>
        <span v-if="idx < renderedItems.length -1" class="text-slate-400 select-none">
          <slot name="separator">{{ separator }}</slot>
        </span>
      </span>
    </template>
    <slot />
  </nav>
</template>
<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { AcademicCapIcon, HomeIcon, Cog6ToothIcon } from '@heroicons/vue/24/outline'
const props = defineProps({
  items: { type: Array, default: () => [] },
  separator: { type: String, default: '/' },
  collapseThreshold: { type: Number, default: 5 },
  ariaLabel: { type: String, default: 'Breadcrumb' },
  ellipsisLabel: { type: String, default: '...' },
  showBackFallback: { type: Boolean, default: true }
})
const icons = { AcademicCapIcon, HomeIcon, Cog6ToothIcon }
const router = useRouter()
const expanded = ref(false)

const showBack = computed(() => props.showBackFallback && props.items.length >= 2)

const renderedItems = computed(() => {
  if(expanded.value) return props.items
  if(props.items.length <= props.collapseThreshold) return props.items
  // Collapse: keep first, last two, insert ellipsis marker
  const first = props.items[0]
  const tail = props.items.slice(-2)
  return [ first, { __ellipsis:true }, ...tail ]
})

function expandAll(){ expanded.value = true }
function go(to){ if(!to) return; if(typeof to === 'string') router.push(to); else router.push(to) }
function isLink(item, idx, list){ return item.to && idx < list.length -1 && !item.__ellipsis }
</script>
