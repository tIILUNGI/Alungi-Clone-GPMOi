<template>
  <article
    class="group relative overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm transition-all duration-300 hover:shadow-card dark:border-slate-700 dark:bg-gpmo-midnight/80"
    :class="{ 'lg:col-span-2 lg:row-span-2': large }"
  >
    <NuxtLink :to="`/insights/${insight.slug}`" class="flex h-full flex-col">
      <!-- Featured Image Background -->
      <div
        class="relative overflow-hidden"
        :class="large ? 'aspect-[16/9] lg:aspect-[21/9]' : 'aspect-[16/9]'"
      >
        <NuxtImg
          v-if="insight.featuredImage"
          :src="insight.featuredImage"
          :alt="insight.title"
          class="absolute inset-0 h-full w-full object-cover transition-transform duration-500 group-hover:scale-105"
          loading="lazy"
          :width="large ? 1280 : 640"
          :height="large ? 548 : 360"
        />
        <div
          v-else
          class="absolute inset-0 bg-gradient-to-br from-gpmo-purple to-gpmo-night transition-transform duration-500 group-hover:scale-105"
        />
        <div class="absolute inset-0 bg-gradient-to-t from-black/60 via-black/20 to-transparent" />
        
        <!-- Type Badge -->
        <span
          class="absolute left-4 top-4 rounded-full px-3 py-1 text-xs font-semibold"
          :class="typeBadgeClass"
        >
          {{ typeLabel }}
        </span>

        <!-- Content Overlay -->
        <div class="absolute inset-x-0 bottom-0 p-6">
          <!-- Category -->
          <span class="mb-2 inline-block text-xs font-semibold uppercase tracking-widest text-gpmo-green">
            {{ categoryLabel }}
          </span>

          <!-- Title -->
          <h3
            class="font-semibold text-white transition-colors"
            :class="large ? 'text-2xl lg:text-3xl' : 'text-xl'"
          >
            {{ insight.title }}
          </h3>

          <!-- Excerpt (only on large) -->
          <p v-if="large" class="mt-2 line-clamp-2 text-sm text-white/80 lg:line-clamp-3">
            {{ insight.excerpt }}
          </p>

          <!-- Meta -->
          <div class="mt-3 flex items-center gap-4 text-xs text-white/70">
            <span>{{ insight.author.name }}</span>
            <span>•</span>
            <time :datetime="insight.publishedAt">{{ formattedDate }}</time>
            <span>•</span>
            <span>{{ insight.readTimeMinutes }} min read</span>
          </div>
        </div>
      </div>
    </NuxtLink>
  </article>
</template>

<script setup>
import { computed } from 'vue'
import { getTypeLabel, getTypeBadgeClass, formatDate, getCategoryLabel } from '~/composables/useInsights'

const props = defineProps({
  insight: {
    type: Object,
    required: true
  },
  large: {
    type: Boolean,
    default: false
  }
})

const typeLabel = computed(() => getTypeLabel(props.insight.type))
const categoryLabel = computed(() => getCategoryLabel(props.insight.category))
const formattedDate = computed(() => formatDate(props.insight.publishedAt))
const typeBadgeClass = computed(() => getTypeBadgeClass(props.insight.type, true))
</script>
