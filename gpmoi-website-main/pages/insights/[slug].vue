<template>
  <div class="py-20">
    <!-- Loading State -->
    <BaseContainer v-if="loading" size="wide">
      <div class="max-w-3xl space-y-4">
        <div class="h-6 w-32 animate-pulse rounded bg-slate-200 dark:bg-gpmo-midnight/60" />
        <div class="h-10 w-3/4 animate-pulse rounded bg-slate-200 dark:bg-gpmo-midnight/60" />
        <div class="h-6 w-full animate-pulse rounded bg-slate-200 dark:bg-gpmo-midnight/60" />
        <div class="h-6 w-5/6 animate-pulse rounded bg-slate-200 dark:bg-gpmo-midnight/60" />
        <div class="mt-8 h-96 animate-pulse rounded-2xl bg-slate-200 dark:bg-gpmo-midnight/60" />
      </div>
    </BaseContainer>

    <!-- Article Not Found -->
    <BaseContainer v-else-if="!insight" size="wide">
      <div class="max-w-3xl">
        <h1 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Insight not found</h1>
        <p class="mt-4 text-slate-600 dark:text-slate-300">
          The insight you're looking for doesn't exist or has been removed.
        </p>
        <BaseButton to="/insights" variant="primary" class="mt-6">
          Back to Insights
        </BaseButton>
      </div>
    </BaseContainer>

    <!-- Article Content -->
    <article v-else>
      <!-- Cover Hero Header -->
      <header
        v-if="insight.featuredImage"
        class="relative -mt-20 overflow-hidden bg-gpmo-dark"
      >
        <!-- Cover image (full bleed) -->
        <NuxtImg
          :src="insight.featuredImage"
          :alt="insight.title"
          class="h-[540px] w-full object-cover md:h-[620px] lg:h-[680px]"
          width="1920"
          height="680"
        />

        <!-- Gradient overlay -->
        <div class="absolute inset-0 bg-gradient-to-t from-black/90 via-black/50 to-black/20" />

        <!-- All header content on top of cover -->
        <div class="absolute inset-x-0 bottom-0 pb-10 pt-32 md:pb-14">
          <BaseContainer size="wide">
            <div class="max-w-3xl">
              <!-- Breadcrumb -->
              <nav class="mb-4 flex items-center gap-2 text-sm text-white/50">
                <NuxtLink to="/insights" class="transition-colors hover:text-white">Insights</NuxtLink>
                <span>/</span>
                <span>{{ typeLabel }}</span>
              </nav>

              <!-- Type Badge -->
              <span
                class="inline-block rounded-full px-3 py-1 text-xs font-semibold"
                :class="typeBadgeClass"
              >
                {{ typeLabel }}
              </span>

              <!-- Title -->
              <h1 class="mt-4 text-3xl font-bold leading-tight text-white md:text-4xl lg:text-5xl">
                {{ insight.title }}
              </h1>

              <!-- Excerpt -->
              <p class="mt-4 max-w-2xl text-base leading-relaxed text-white/75 md:text-lg">
                {{ insight.excerpt }}
              </p>

              <!-- Meta row -->
              <div class="mt-6 flex flex-wrap items-center gap-5 text-sm text-white/60">
                <!-- Author -->
                <div class="flex items-center gap-2.5">
                  <NuxtImg
                    v-if="insight.author?.avatar"
                    :src="insight.author.avatar"
                    :alt="insight.author.name"
                    class="h-9 w-9 rounded-full object-cover ring-2 ring-white/20"
                    width="36"
                    height="36"
                  />
                  <div
                    v-else
                    class="flex h-9 w-9 items-center justify-center rounded-full bg-white/10 text-xs font-semibold text-white ring-2 ring-white/20"
                  >
                    {{ authorInitials }}
                  </div>
                  <div>
                    <p class="text-sm font-medium text-white">{{ insight.author?.name }}</p>
                    <p class="text-xs text-white/50">{{ insight.author?.role }}</p>
                  </div>
                </div>

                <span class="hidden text-white/30 sm:inline">|</span>

                <!-- Date -->
                <div class="flex items-center gap-1.5">
                  <svg class="h-4 w-4" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" /></svg>
                  <time :datetime="insight.publishedAt">{{ formattedDate }}</time>
                </div>

                <span class="hidden text-white/30 sm:inline">|</span>

                <!-- Read Time -->
                <div class="flex items-center gap-1.5">
                  <svg class="h-4 w-4" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>
                  <span>{{ insight.readTimeMinutes }} min</span>
                </div>

                <span class="hidden text-white/30 sm:inline">|</span>

                <!-- Category -->
                <div class="flex items-center gap-1.5">
                  <svg class="h-4 w-4" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A1.994 1.994 0 013 12V7a4 4 0 014-4z" /></svg>
                  <span>{{ categoryLabel }}</span>
                </div>
              </div>
            </div>
          </BaseContainer>
        </div>
      </header>

      <!-- Fallback Header (no cover image) -->
      <header v-else class="border-b border-slate-200 pb-10 dark:border-slate-700">
        <BaseContainer size="wide">
          <div class="max-w-3xl">
            <nav class="mb-6 flex items-center gap-2 text-sm text-slate-500 dark:text-slate-400">
              <NuxtLink to="/insights" class="hover:text-gpmo-purple dark:hover:text-gpmo-green">Insights</NuxtLink>
              <span>/</span>
              <span class="text-slate-400 dark:text-slate-500">{{ typeLabel }}</span>
            </nav>
            <span class="inline-block rounded-full px-3 py-1 text-xs font-semibold" :class="typeBadgeClass">{{ typeLabel }}</span>
            <h1 class="mt-4 text-3xl font-bold text-gpmo-dark dark:text-white md:text-4xl lg:text-5xl">{{ insight.title }}</h1>
            <p class="mt-4 text-lg text-slate-600 dark:text-slate-300">{{ insight.excerpt }}</p>
            <div class="mt-6 flex flex-wrap items-center gap-6 text-sm text-slate-500 dark:text-slate-400">
              <div class="flex items-center gap-3">
                <NuxtImg v-if="insight.author?.avatar" :src="insight.author.avatar" :alt="insight.author.name" class="h-10 w-10 rounded-full object-cover" width="40" height="40" />
                <div v-else class="flex h-10 w-10 items-center justify-center rounded-full bg-gpmo-purple/10 text-sm font-semibold text-gpmo-purple dark:bg-gpmo-green/10 dark:text-gpmo-green">{{ authorInitials }}</div>
                <div>
                  <p class="font-medium text-gpmo-dark dark:text-white">{{ insight.author?.name }}</p>
                  <p class="text-xs">{{ insight.author?.role }}</p>
                </div>
              </div>
              <div class="flex items-center gap-2">
                <svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" /></svg>
                <time :datetime="insight.publishedAt">{{ formattedDate }}</time>
              </div>
              <div class="flex items-center gap-2">
                <svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>
                <span>{{ insight.readTimeMinutes }} min read</span>
              </div>
              <div class="flex items-center gap-2">
                <svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A1.994 1.994 0 013 12V7a4 4 0 014-4z" /></svg>
                <span>{{ categoryLabel }}</span>
              </div>
            </div>
          </div>
        </BaseContainer>
      </header>

      <!-- Article Body -->
      <div class="py-12">
        <BaseContainer size="wide">
          <div class="max-w-3xl">
            <!-- Key Metrics (for case studies and reports) -->
            <div v-if="insight.metrics" class="mb-10 grid gap-4 rounded-2xl bg-gpmo-sand/50 p-6 dark:bg-gpmo-night/50 sm:grid-cols-3">
              <div
                v-for="(value, key) in insight.metrics"
                :key="key"
                class="text-center"
              >
                <p class="text-2xl font-bold text-gpmo-purple dark:text-gpmo-green">{{ value }}</p>
                <p class="mt-1 text-sm capitalize text-slate-600 dark:text-slate-400">{{ formatMetricKey(key) }}</p>
              </div>
            </div>

            <!-- Interviewee (for interviews) -->
            <div v-if="insight.interviewee" class="mb-10 flex items-center gap-4 rounded-2xl border border-gpmo-purple/20 bg-gpmo-purple/5 p-6 dark:border-gpmo-green/20 dark:bg-gpmo-green/5">
              <div class="flex h-16 w-16 items-center justify-center rounded-full bg-gpmo-purple/20 text-xl font-bold text-gpmo-purple dark:bg-gpmo-green/20 dark:text-gpmo-green">
                {{ insight.interviewee.name.split(' ').map(n => n[0]).join('') }}
              </div>
              <div>
                <p class="text-xs font-semibold uppercase tracking-wider text-gpmo-purple dark:text-gpmo-green">Interview with</p>
                <p class="mt-1 text-lg font-semibold text-gpmo-dark dark:text-white">{{ insight.interviewee.name }}</p>
                <p class="text-sm text-slate-600 dark:text-slate-400">{{ insight.interviewee.role }}</p>
              </div>
            </div>

            <!-- Content -->
            <div
              class="prose prose-lg prose-slate max-w-none dark:prose-invert prose-headings:font-semibold prose-headings:text-gpmo-dark dark:prose-headings:text-white prose-a:text-gpmo-purple dark:prose-a:text-gpmo-green prose-strong:text-gpmo-dark dark:prose-strong:text-white"
              v-html="insight.content"
            />

            <!-- Download Button -->
            <div v-if="insight.downloadUrl" class="mt-10 rounded-2xl border border-gpmo-green/30 bg-gpmo-green/5 p-6 dark:border-gpmo-green/50">
              <div class="flex items-center gap-4">
                <div class="flex h-12 w-12 items-center justify-center rounded-full bg-gpmo-green/20">
                  <svg class="h-6 w-6 text-gpmo-green" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 10v6m0 0l-3-3m3 3l3-3m2 8H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                  </svg>
                </div>
                <div class="flex-1">
                  <h3 class="font-semibold text-gpmo-dark dark:text-white">Download Full {{ typeLabel }}</h3>
                  <p class="text-sm text-slate-600 dark:text-slate-400">Get the complete PDF version with additional resources</p>
                </div>
                <BaseButton
                  :href="insight.downloadUrl"
                  variant="secondary"
                  download
                >
                  Download PDF
                </BaseButton>
              </div>
            </div>

            <!-- Tags -->
            <div class="mt-10 border-t border-slate-200 pt-6 dark:border-slate-700">
              <h3 class="mb-3 text-sm font-semibold text-slate-500 dark:text-slate-400">Topics</h3>
              <div class="flex flex-wrap gap-2">
                <NuxtLink
                  v-for="tag in insight.tags"
                  :key="tag"
                  :to="`/insights?tag=${tag}`"
                  class="rounded-full bg-gpmo-sand px-3 py-1 text-sm font-medium text-gpmo-purple transition-colors hover:bg-gpmo-purple hover:text-white dark:bg-white/10 dark:text-white dark:hover:bg-gpmo-green"
                >
                  #{{ tag }}
                </NuxtLink>
              </div>
            </div>

            <!-- Share -->
            <div class="mt-8 border-t border-slate-200 pt-6 dark:border-slate-700">
              <h3 class="mb-3 text-sm font-semibold text-slate-500 dark:text-slate-400">Share this insight</h3>
              <div class="flex gap-3">
                <a
                  :href="linkedInShareUrl"
                  target="_blank"
                  rel="noopener noreferrer"
                  class="flex h-10 w-10 items-center justify-center rounded-full bg-[#0077b5] text-white transition-transform hover:scale-110"
                  aria-label="Share on LinkedIn"
                >
                  <svg class="h-5 w-5" fill="currentColor" viewBox="0 0 24 24">
                    <path d="M19 0h-14c-2.761 0-5 2.239-5 5v14c0 2.761 2.239 5 5 5h14c2.762 0 5-2.239 5-5v-14c0-2.761-2.238-5-5-5zm-11 19h-3v-11h3v11zm-1.5-12.268c-.966 0-1.75-.79-1.75-1.764s.784-1.764 1.75-1.764 1.75.79 1.75 1.764-.783 1.764-1.75 1.764zm13.5 12.268h-3v-5.604c0-3.368-4-3.113-4 0v5.604h-3v-11h3v1.765c1.396-2.586 7-2.777 7 2.476v6.759z"/>
                  </svg>
                </a>
                <a
                  :href="twitterShareUrl"
                  target="_blank"
                  rel="noopener noreferrer"
                  class="flex h-10 w-10 items-center justify-center rounded-full bg-black text-white transition-transform hover:scale-110"
                  aria-label="Share on X (Twitter)"
                >
                  <svg class="h-5 w-5" fill="currentColor" viewBox="0 0 24 24">
                    <path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/>
                  </svg>
                </a>
                <button
                  class="flex h-10 w-10 items-center justify-center rounded-full bg-slate-200 text-slate-700 transition-transform hover:scale-110 dark:bg-slate-700 dark:text-slate-200"
                  aria-label="Copy link"
                  @click="copyLink"
                >
                  <svg class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 16H6a2 2 0 01-2-2V6a2 2 0 012-2h8a2 2 0 012 2v2m-6 12h8a2 2 0 002-2v-8a2 2 0 00-2-2h-8a2 2 0 00-2 2v8a2 2 0 002 2z" />
                  </svg>
                </button>
              </div>
            </div>
          </div>
        </BaseContainer>
      </div>

      <!-- Related Insights -->
      <section v-if="related.length > 0" class="border-t border-slate-200 bg-gpmo-sand/30 py-12 dark:border-slate-700 dark:bg-gpmo-night/30">
        <BaseContainer size="wide">
          <h2 class="mb-8 text-2xl font-semibold text-gpmo-dark dark:text-white">Related Insights</h2>
          <div class="grid gap-8 sm:grid-cols-2 lg:grid-cols-3">
            <InsightCard
              v-for="item in related"
              :key="item.id"
              :insight="item"
            />
          </div>
        </BaseContainer>
      </section>

      <!-- CTA -->
      <section class="py-12">
        <BaseContainer size="wide">
          <div class="max-w-3xl">
            <h2 class="text-2xl font-semibold text-gpmo-dark dark:text-white">
              Want to explore more insights?
            </h2>
            <p class="mt-3 text-slate-600 dark:text-slate-300">
              Discover articles, case studies, whitepapers, and research from the Academia Ilungi.
            </p>
            <div class="mt-6 flex flex-wrap gap-4">
              <BaseButton to="/insights" variant="primary">
                Browse All Insights
              </BaseButton>
              <BaseButton to="/membership" variant="ghost">
                Join Academia Ilungi
              </BaseButton>
            </div>
          </div>
        </BaseContainer>
      </section>
    </article>
  </div>
</template>

<script setup>
import { computed, watch } from 'vue'
import {
  useInsightDetail,
  getTypeLabel,
  getTypeBadgeClass,
  formatDate,
  getCategoryLabel,
  getAuthorInitials,
  formatMetricKey
} from '~/composables/useInsights'

const route = useRoute()
const runtimeConfig = useRuntimeConfig().public

const slug = route.params.slug

// --- Data fetching (SSR-friendly: runs on server for SEO) -----------------

const { insight, related, loading } = useInsightDetail(slug)

// --- Computed helpers (safe-guard against null) ----------------------------

const typeLabel = computed(() => insight.value ? getTypeLabel(insight.value.type) : '')
const categoryLabel = computed(() => insight.value ? getCategoryLabel(insight.value.category) : '')
const formattedDate = computed(() => insight.value ? formatDate(insight.value.publishedAt) : '')
const authorInitials = computed(() => getAuthorInitials(insight.value?.author?.name))
const typeBadgeClass = computed(() => insight.value ? getTypeBadgeClass(insight.value.type) : '')

// --- Share URLs -----------------------------------------------------------

const pageUrl = computed(() => `${runtimeConfig.siteUrl}/insights/${slug}`)

const linkedInShareUrl = computed(() => {
  if (!insight.value) return ''
  return `https://www.linkedin.com/sharing/share-offsite/?url=${encodeURIComponent(pageUrl.value)}`
})

const twitterShareUrl = computed(() => {
  if (!insight.value) return ''
  const text = `${insight.value.title} | Academia Ilungi Insights`
  return `https://twitter.com/intent/tweet?url=${encodeURIComponent(pageUrl.value)}&text=${encodeURIComponent(text)}`
})

const copyLink = async () => {
  try {
    await navigator.clipboard.writeText(pageUrl.value)
  } catch (err) {
    // silent
  }
}

// --- SEO (reactive — updates once data lands on SSR & client) -------------

const seoTitle = computed(() =>
  insight.value ? `${insight.value.title} · Academia Ilungi Insights` : 'Insight Not Found · Academia Ilungi'
)
const seoDescription = computed(() =>
  insight.value?.excerpt || 'The requested insight could not be found.'
)
const seoImage = computed(() =>
  insight.value?.featuredImage || runtimeConfig.defaultOgImage
)

const articleSchema = computed(() => {
  if (!insight.value) return null
  return {
    '@context': 'https://schema.org',
    '@type': 'BlogPosting',
    headline: insight.value.title,
    description: insight.value.excerpt,
    datePublished: insight.value.publishedAt,
    image: insight.value.featuredImage || undefined,
    author: {
      '@type': 'Person',
      name: insight.value.author?.name,
      jobTitle: insight.value.author?.role
    },
    publisher: {
      '@type': 'Organization',
      name: runtimeConfig.organizationName,
      url: runtimeConfig.siteUrl
    },
    mainEntityOfPage: {
      '@type': 'WebPage',
      '@id': pageUrl.value
    },
    keywords: insight.value.tags?.join(', ')
  }
})

usePageSeo({
  title: seoTitle,
  description: seoDescription,
  path: `/insights/${slug}`,
  image: seoImage,
  schemaOrg: articleSchema
})
</script>
