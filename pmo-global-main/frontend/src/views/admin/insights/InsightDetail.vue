<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <header class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
      <div class="space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <EyeIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.insights.detail.title', 'Insight detail') }}
        </h1>
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ insight?.title || t('admin.insights.detail.loading', 'Loading...') }}
        </p>
      </div>
      <div class="flex items-center gap-3">
        <ActionButton
          :text="t('common.back', 'Back to list')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowLeftIcon"
          @click="goBack"
        />
        <ActionButton
          v-if="insight"
          :text="t('common.edit', 'Edit')"
          variant="primary"
          size="sm"
          :left-icon="PencilSquareIcon"
          @click="router.push({ name: 'admin-insights-edit', params: { id: insight.id } })"
        />
      </div>
    </header>

    <LoadingSpinner v-if="loading" />

    <template v-if="insight">
      <!-- Hero image + basic info -->
      <div class="grid gap-8 lg:grid-cols-[2fr,1fr]">
        <div class="space-y-6">
          <div class="rounded-xl overflow-hidden shadow-md">
            <img v-if="insight.featuredImage" :src="insight.featuredImage" :alt="insight.title" class="w-full h-64 object-cover" />
            <div v-else class="w-full h-64 bg-gradient-to-br from-brand-primary/10 to-brand-primary/5 flex items-center justify-center">
              <DocumentTextIcon class="h-16 w-16 text-brand-primary/30" />
            </div>
          </div>

          <section class="card p-8 space-y-6">
            <div class="flex flex-wrap gap-2">
              <span :class="typeChipClass(insight.type)">{{ typeLabel(insight.type) }}</span>
              <span :class="statusChipClass(insight.status)">{{ statusLabel(insight.status) }}</span>
              <span v-if="insight.featured" class="inline-flex items-center gap-1 rounded-full bg-amber-100 px-2.5 py-1 text-xs font-semibold text-amber-700 dark:bg-amber-500/20 dark:text-amber-200">
                <StarIcon class="w-3.5 h-3.5" />
                {{ t('admin.insights.detail.featured', 'Featured') }}
              </span>
            </div>

            <h2 class="text-2xl font-bold text-gray-900 dark:text-white">{{ insight.title }}</h2>

            <p class="text-gray-600 dark:text-gray-400 leading-relaxed">{{ insight.excerpt }}</p>

            <div v-if="insight.tags?.length" class="flex flex-wrap gap-2">
              <span
                v-for="tag in insight.tags"
                :key="tag"
                class="inline-flex items-center rounded-full bg-brand-primary/10 px-3 py-1 text-xs font-medium text-brand-primary"
              >
                {{ tag }}
              </span>
            </div>

            <div class="border-t border-gray-200 dark:border-gray-700 pt-6">
              <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">
                {{ t('admin.insights.detail.content', 'Content') }}
              </h3>
              <div class="prose prose-sm dark:prose-invert max-w-none" v-html="insight.content" />
            </div>
          </section>

          <!-- Interviewee section -->
          <section v-if="insight.interviewee && insight.type === 'INTERVIEW'" class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.insights.detail.interviewee', 'Interviewee') }}
            </h3>
            <div class="flex items-center gap-4">
              <div class="flex h-12 w-12 items-center justify-center rounded-full bg-brand-primary/10">
                <UserIcon class="h-6 w-6 text-brand-primary" />
              </div>
              <div>
                <p class="font-medium text-gray-900 dark:text-white">{{ insight.interviewee.name }}</p>
                <p class="text-sm text-gray-500 dark:text-gray-400">
                  {{ insight.interviewee.role }}
                  <span v-if="insight.interviewee.company"> · {{ insight.interviewee.company }}</span>
                </p>
              </div>
            </div>
          </section>

          <!-- Metrics -->
          <section v-if="insight.metrics && Object.keys(insight.metrics).length" class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.insights.detail.metrics', 'Key metrics') }}
            </h3>
            <div class="grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
              <div
                v-for="(value, key) in insight.metrics"
                :key="key"
                class="rounded-lg border border-gray-200 dark:border-gray-700 p-4 text-center"
              >
                <p class="text-2xl font-bold text-brand-primary">{{ value }}</p>
                <p class="text-sm text-gray-500 dark:text-gray-400 mt-1">{{ key }}</p>
              </div>
            </div>
          </section>
        </div>

        <!-- Sidebar -->
        <aside class="space-y-6">
          <section class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.insights.detail.metadata', 'Metadata') }}
            </h3>
            <dl class="space-y-3 text-sm">
              <div>
                <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.detail.slug', 'Slug') }}</dt>
                <dd class="font-mono text-gray-900 dark:text-white break-all">{{ insight.slug }}</dd>
              </div>
              <div>
                <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.detail.category', 'Category') }}</dt>
                <dd class="text-gray-900 dark:text-white">{{ categoryLabel(insight.category) }}</dd>
              </div>
              <div>
                <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.detail.readTime', 'Read time') }}</dt>
                <dd class="text-gray-900 dark:text-white">{{ insight.readTimeMinutes ?? '—' }} {{ t('admin.insights.detail.readTimeSuffix', 'min') }}</dd>
              </div>
              <div v-if="insight.downloadUrl">
                <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.detail.download', 'Download') }}</dt>
                <dd>
                  <a :href="insight.downloadUrl" target="_blank" class="text-brand-primary hover:underline break-all">
                    {{ insight.downloadUrl }}
                  </a>
                </dd>
              </div>
            </dl>
          </section>

          <section class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.insights.detail.author', 'Author') }}
            </h3>
            <div class="flex items-center gap-3">
              <img
                v-if="insight.author?.avatar"
                :src="insight.author.avatar"
                :alt="insight.author?.name"
                class="h-10 w-10 rounded-full object-cover"
              />
              <div v-else class="flex h-10 w-10 items-center justify-center rounded-full bg-brand-primary/10">
                <UserIcon class="h-5 w-5 text-brand-primary" />
              </div>
              <div>
                <p class="font-medium text-gray-900 dark:text-white">{{ insight.author?.name || '—' }}</p>
                <p v-if="insight.author?.role" class="text-xs text-gray-500 dark:text-gray-400">{{ insight.author.role }}</p>
              </div>
            </div>
          </section>

          <section class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.insights.detail.timeline', 'Timeline') }}
            </h3>
            <dl class="space-y-3 text-sm">
              <div>
                <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.detail.created', 'Created') }}</dt>
                <dd class="text-gray-900 dark:text-white">{{ formatDate(insight.createdAt) }}</dd>
              </div>
              <div>
                <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.detail.updated', 'Last updated') }}</dt>
                <dd class="text-gray-900 dark:text-white">{{ formatDate(insight.updatedAt) }}</dd>
              </div>
              <div v-if="insight.publishedAt">
                <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.detail.publishedAt', 'Published') }}</dt>
                <dd class="text-gray-900 dark:text-white">{{ formatDate(insight.publishedAt) }}</dd>
              </div>
            </dl>
          </section>
        </aside>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useToast } from '@/composables/useToast'
import ActionButton from '@/components/ActionButton.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import api from '@/services/api'
import { toDayjs } from '@/utils/temporal'
import {
  EyeIcon,
  ArrowLeftIcon,
  PencilSquareIcon,
  StarIcon,
  UserIcon,
  DocumentTextIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const { showToast } = useToast()

const loading = ref(false)
const insight = ref(null)

onMounted(() => loadInsight())

async function loadInsight() {
  loading.value = true
  try {
    insight.value = await api.adminGetInsight(route.params.id)
  } catch (error) {
    console.error('Failed to load insight', error)
    showToast(t('admin.insights.toasts.loadError', 'Unable to load insight.'), 'error')
    goBack()
  } finally {
    loading.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-insights' })
}

function typeLabel(type) {
  return t(`admin.insights.type.${type}`, type)
}

function statusLabel(status) {
  return t(`admin.insights.status.${status}`, status)
}

function typeChipClass(type) {
  const base = 'inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold '
  switch (type) {
    case 'ARTICLE': return base + 'bg-indigo-100 text-indigo-700 dark:bg-indigo-500/20 dark:text-indigo-200'
    case 'CASE_STUDY': return base + 'bg-teal-100 text-teal-700 dark:bg-teal-500/20 dark:text-teal-200'
    case 'WHITEPAPER': return base + 'bg-purple-100 text-purple-700 dark:bg-purple-500/20 dark:text-purple-200'
    case 'INTERVIEW': return base + 'bg-amber-100 text-amber-700 dark:bg-amber-500/20 dark:text-amber-200'
    case 'REPORT': return base + 'bg-rose-100 text-rose-700 dark:bg-rose-500/20 dark:text-rose-200'
    default: return base + 'bg-gray-100 text-gray-700'
  }
}

function statusChipClass(status) {
  const base = 'inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold '
  switch (status) {
    case 'PUBLISHED': return base + 'bg-emerald-100 text-emerald-700 dark:bg-emerald-500/20 dark:text-emerald-200'
    case 'ARCHIVED': return base + 'bg-gray-200 text-gray-600 dark:bg-gray-700/50 dark:text-gray-300'
    case 'DRAFT': default: return base + 'bg-blue-100 text-blue-700 dark:bg-blue-500/20 dark:text-blue-200'
  }
}

function categoryLabel(category) {
  return t(`admin.insights.category.${category}`, category)
}

function formatDate(value) {
  if (!value) return '—'
  const parsed = toDayjs(value)
  if (!parsed) return '—'
  return new Intl.DateTimeFormat(undefined, { dateStyle: 'medium', timeStyle: 'short' }).format(parsed.toDate())
}
</script>
