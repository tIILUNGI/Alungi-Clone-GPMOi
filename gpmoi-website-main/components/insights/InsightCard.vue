<template>
  <article
    class="group flex h-full flex-col overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm transition-all duration-300 hover:shadow-card dark:border-slate-700 dark:bg-gpmo-midnight/80"
  >
    <!-- Featured Image -->
    <div class="relative aspect-[16/9] overflow-hidden bg-gpmo-sand dark:bg-gpmo-night/50">
      <NuxtImg
        v-if="insight.featuredImage"
        :src="insight.featuredImage"
        :alt="insight.title"
        class="absolute inset-0 h-full w-full object-cover transition-transform duration-300 group-hover:scale-105"
        loading="lazy"
        width="640"
        height="360"
      />
      <div
        v-else
        class="absolute inset-0 bg-gradient-to-br from-gpmo-purple/20 to-gpmo-green/20 transition-transform duration-300 group-hover:scale-105"
      />
      <!-- Type Badge -->
      <span
        class="absolute left-4 top-4 rounded-full px-3 py-1 text-xs font-semibold"
        :class="typeBadgeClass"
      >
        {{ typeLabel }}
      </span>
    </div>

    <!-- Content -->
    <div class="flex flex-1 flex-col p-6">
      <!-- Category & Date -->
      <div class="mb-3 flex items-center gap-3 text-xs text-slate-500 dark:text-slate-400">
        <span class="font-medium uppercase tracking-wider text-gpmo-purple">
          {{ categoryLabel }}
        </span>
        <span>•</span>
        <time :datetime="insight.publishedAt">{{ formattedDate }}</time>
      </div>

      <!-- Title -->
      <h3 class="mb-2 text-xl font-semibold text-gpmo-dark transition-colors group-hover:text-gpmo-purple dark:text-white dark:group-hover:text-gpmo-green">
        <NuxtLink :to="`/insights/${insight.slug}`" class="line-clamp-2">
          {{ insight.title }}
        </NuxtLink>
      </h3>

      <!-- Excerpt -->
      <p class="mb-4 flex-1 text-sm leading-relaxed text-slate-600 dark:text-slate-300 line-clamp-3">
        {{ insight.excerpt }}
      </p>

      <!-- Footer -->
      <div class="mt-auto flex items-center justify-between border-t border-slate-100 pt-4 dark:border-slate-700">
        <!-- Author -->
        <div class="flex items-center gap-2">
          <NuxtImg
            v-if="insight.author?.avatar"
            :src="insight.author.avatar"
            :alt="insight.author.name"
            class="h-8 w-8 rounded-full object-cover"
            width="32"
            height="32"
            loading="lazy"
          />
          <div
            v-else
            class="flex h-8 w-8 items-center justify-center rounded-full bg-gpmo-purple/10 text-xs font-semibold text-gpmo-purple dark:bg-gpmo-green/10 dark:text-gpmo-green"
          >
            {{ authorInitials }}
          </div>
          <span class="text-xs text-slate-600 dark:text-slate-400">{{ insight.author?.name }}</span>
        </div>

        <!-- Read Time -->
        <div class="flex items-center gap-1 text-xs text-slate-500 dark:text-slate-400">
          <svg class="h-4 w-4" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <span>{{ insight.readTimeMinutes }} min read</span>
        </div>
      </div>
    </div>
  </article>
</template>

<script setup>
import { computed } from 'vue'
import { getTypeLabel, getTypeBadgeClass, formatDate, getCategoryLabel, getAuthorInitials } from '~/composables/useInsights'

const props = defineProps({
  insight: {
    type: Object,
    required: true
  }
})

const typeLabel = computed(() => getTypeLabel(props.insight.type))
const categoryLabel = computed(() => getCategoryLabel(props.insight.category))
const formattedDate = computed(() => formatDate(props.insight.publishedAt))
const authorInitials = computed(() => getAuthorInitials(props.insight.author?.name))
const typeBadgeClass = computed(() => getTypeBadgeClass(props.insight.type))
</script>
