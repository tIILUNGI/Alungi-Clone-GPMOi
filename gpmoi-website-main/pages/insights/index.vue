<template>
  <div class="flex flex-col gap-16 py-20">
    <!-- Hero Section -->
    <section>
      <BaseContainer size="wide">
        <div class="space-y-6 text-center">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Insights Hub</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
            Research, insights & thought leadership
          </h1>
          <p class="mx-auto max-w-3xl text-lg text-slate-600 dark:text-slate-300">
            Stay ahead of trends in PMO governance, benefits realization, cultural adaptability, and innovation through our articles, case studies, whitepapers, and global research.
          </p>
        </div>
      </BaseContainer>
    </section>

    <!-- Featured Insights -->
    <section>
      <BaseContainer size="wide">
        <div class="mb-8">
          <h2 class="text-2xl font-semibold text-gpmo-dark dark:text-white">Featured Insights</h2>
        </div>
        <!-- Featured Loading -->
        <div v-if="featuredLoading" class="grid gap-6 lg:grid-cols-3 lg:grid-rows-2">
          <div class="h-64 animate-pulse rounded-2xl bg-slate-200 dark:bg-gpmo-midnight/60 lg:col-span-2 lg:row-span-2 lg:h-auto" />
          <div class="h-64 animate-pulse rounded-2xl bg-slate-200 dark:bg-gpmo-midnight/60" />
          <div class="h-64 animate-pulse rounded-2xl bg-slate-200 dark:bg-gpmo-midnight/60" />
        </div>
        <div v-else-if="featured.length > 0" class="grid gap-6 lg:grid-cols-3 lg:grid-rows-2">
          <InsightCardFeatured
            v-for="(insight, index) in featured"
            :key="insight.id"
            :insight="insight"
            :large="index === 0"
          />
        </div>
      </BaseContainer>
    </section>

    <!-- All Insights with Filters -->
    <section id="all-insights">
      <BaseContainer size="wide">
        <div class="mb-8 flex flex-col gap-6 lg:flex-row lg:items-center lg:justify-between">
          <h2 class="text-2xl font-semibold text-gpmo-dark dark:text-white">All Insights</h2>
          
          <!-- Search -->
          <div class="relative max-w-sm flex-1 lg:max-w-xs">
            <input
              v-model="searchQuery"
              type="search"
              placeholder="Search insights..."
              class="w-full rounded-full border border-slate-200 bg-white px-4 py-2.5 pl-10 text-sm text-slate-900 placeholder-slate-400 transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/20 dark:border-slate-700 dark:bg-gpmo-midnight dark:text-white dark:placeholder-slate-500 dark:focus:border-gpmo-green dark:focus:ring-gpmo-green/20"
            />
            <svg
              class="absolute left-3 top-1/2 h-5 w-5 -translate-y-1/2 text-slate-400"
              fill="none"
              viewBox="0 0 24 24"
              stroke="currentColor"
            >
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
          </div>
        </div>

        <!-- Type Filters -->
        <div class="mb-6">
          <InsightFilters
            v-model="selectedType"
            :filters="typeFilters"
          />
        </div>

        <!-- Category Filters -->
        <div class="mb-8">
          <InsightFilters
            v-model="selectedCategory"
            :filters="categoryFilters"
          />
        </div>

        <!-- Results Count -->
        <p class="mb-6 text-sm text-slate-500 dark:text-slate-400">
          <template v-if="loading">Loading insights…</template>
          <template v-else>
            Showing {{ insights.length }} of {{ meta.totalItems }} insight{{ meta.totalItems !== 1 ? 's' : '' }}
          </template>
        </p>

        <!-- Loading State -->
        <div v-if="loading" class="grid gap-8 sm:grid-cols-2 lg:grid-cols-3">
          <div
            v-for="n in 6"
            :key="n"
            class="h-80 animate-pulse rounded-2xl bg-slate-200 dark:bg-gpmo-midnight/60"
          />
        </div>

        <!-- Insights Grid -->
        <div v-else-if="insights.length > 0" class="grid gap-8 sm:grid-cols-2 lg:grid-cols-3">
          <InsightCard
            v-for="insight in insights"
            :key="insight.id"
            :insight="insight"
          />
        </div>

        <!-- No Results -->
        <div v-else class="rounded-2xl border border-dashed border-slate-300 bg-slate-50 p-12 text-center dark:border-slate-600 dark:bg-gpmo-midnight/50">
          <svg
            class="mx-auto h-12 w-12 text-slate-400"
            fill="none"
            viewBox="0 0 24 24"
            stroke="currentColor"
          >
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M9.172 16.172a4 4 0 015.656 0M9 10h.01M15 10h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <h3 class="mt-4 text-lg font-semibold text-slate-700 dark:text-white">No insights found</h3>
          <p class="mt-2 text-sm text-slate-500 dark:text-slate-400">
            Try adjusting your search or filters to find what you're looking for.
          </p>
          <button
            class="mt-4 text-sm font-medium text-gpmo-purple hover:underline dark:text-gpmo-green"
            @click="clearFilters"
          >
            Clear all filters
          </button>
        </div>

        <!-- Pagination -->
        <div v-if="meta.totalPages > 1" class="mt-10 flex items-center justify-center gap-2">
          <button
            :disabled="page <= 1"
            class="rounded-full px-4 py-2 text-sm font-medium transition-colors disabled:cursor-not-allowed disabled:opacity-40"
            :class="page > 1
              ? 'text-gpmo-purple hover:bg-gpmo-purple/10 dark:text-gpmo-green dark:hover:bg-gpmo-green/10'
              : 'text-slate-400'"
            @click="page--"
          >
            ← Previous
          </button>
          <span class="text-sm text-slate-500 dark:text-slate-400">
            Page {{ meta.currentPage }} of {{ meta.totalPages }}
          </span>
          <button
            :disabled="page >= meta.totalPages"
            class="rounded-full px-4 py-2 text-sm font-medium transition-colors disabled:cursor-not-allowed disabled:opacity-40"
            :class="page < meta.totalPages
              ? 'text-gpmo-purple hover:bg-gpmo-purple/10 dark:text-gpmo-green dark:hover:bg-gpmo-green/10'
              : 'text-slate-400'"
            @click="page++"
          >
            Next →
          </button>
        </div>
      </BaseContainer>
    </section>

    <!-- Newsletter CTA -->
    <section>
      <BaseContainer size="wide">
        <div class="rounded-3xl bg-gradient-to-br from-gpmo-purple to-gpmo-night p-8 text-center md:p-12">
          <h2 class="text-2xl font-semibold text-white md:text-3xl">
            Stay informed with Academia Ilungi insights
          </h2>
          <p class="mx-auto mt-3 max-w-2xl text-white/80">
            Subscribe to our newsletter and receive the latest research, case studies, and thought leadership directly in your inbox.
          </p>

          <!-- Success state -->
          <div v-if="newsletter.success.value" class="mx-auto mt-6 max-w-md rounded-full bg-white/10 px-5 py-3 text-center text-white backdrop-blur-sm">
            <p class="font-medium">🎉 You're subscribed! Thank you for joining us.</p>
          </div>

          <!-- Form -->
          <form v-else class="mx-auto mt-6 flex max-w-md flex-col gap-3 sm:flex-row" @submit.prevent="newsletter.subscribe">
            <input
              v-model="newsletter.email.value"
              type="email"
              placeholder="Enter your email"
              required
              :disabled="newsletter.loading.value"
              class="flex-1 rounded-full border-0 bg-white/10 px-5 py-3 text-white placeholder-white/60 backdrop-blur-sm focus:bg-white/20 focus:outline-none focus:ring-2 focus:ring-white/50 disabled:opacity-50"
            />
            <BaseButton
              type="submit"
              variant="secondary"
              class="whitespace-nowrap"
              :disabled="newsletter.loading.value"
            >
              {{ newsletter.loading.value ? 'Subscribing…' : 'Subscribe' }}
            </BaseButton>
          </form>

          <!-- Error -->
          <p v-if="newsletter.error.value" class="mt-3 text-sm text-red-300">
            {{ newsletter.error.value }}
          </p>

          <p class="mt-4 text-xs text-white/60">
            By subscribing, you agree to our privacy policy. Unsubscribe at any time.
          </p>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useInsightsList, useFeaturedInsights } from '~/composables/useInsights'
import { useNewsletter } from '~/composables/useNewsletter'

const runtimeConfig = useRuntimeConfig().public

// --- Data fetching --------------------------------------------------------

const {
  insights,
  meta,
  typeFilters,
  categoryFilters,
  loading,
  page,
  selectedType,
  selectedCategory,
  searchQuery,
  clearFilters
} = useInsightsList()

const { insights: featured, loading: featuredLoading } = useFeaturedInsights()

const newsletter = useNewsletter()

// --- SEO ------------------------------------------------------------------

const insightsSchema = computed(() => ({
  '@context': 'https://schema.org',
  '@type': 'Blog',
  name: 'Academia Ilungi Insights Hub',
  description: 'Research-driven insights on PMO governance, benefits realization, cultural adaptability, ESG, AI, and leadership.',
  url: `${runtimeConfig.siteUrl}/insights`,
  publisher: {
    '@type': 'Organization',
    name: runtimeConfig.organizationName,
    url: runtimeConfig.siteUrl
  }
}))

usePageSeo({
  title: 'Insights Hub · Academia Ilungi',
  description: 'Explore articles, case studies, whitepapers, and research on PMO governance, benefits realization, cultural adaptability, ESG, AI, and leadership.',
  path: '/insights',
  schemaOrg: insightsSchema
})
</script>
