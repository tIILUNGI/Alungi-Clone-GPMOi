<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <header class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
      <div class="space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <PencilSquareIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.insights.edit.title', 'Edit insight') }}
        </h1>
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ insight?.title || t('admin.insights.edit.loading', 'Loading...') }}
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
      </div>
    </header>

    <LoadingSpinner v-if="loading" />

    <div v-else-if="insight" class="grid gap-8 lg:grid-cols-[2fr,1fr]">
      <section class="card p-8">
        <InsightForm
          ref="formRef"
          :insight="insight"
          :submit-label="t('admin.insights.edit.submit', 'Save changes')"
          @saved="onSaved"
          @cancel="goBack"
        />
      </section>

      <aside class="space-y-6">
        <section class="card p-6 space-y-4">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
            {{ t('admin.insights.edit.metadataTitle', 'Metadata') }}
          </h3>
          <dl class="space-y-3 text-sm">
            <div>
              <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.edit.slug', 'Slug') }}</dt>
              <dd class="font-mono text-gray-900 dark:text-white">{{ insight.slug }}</dd>
            </div>
            <div>
              <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.edit.status', 'Status') }}</dt>
              <dd>
                <span :class="statusChipClass(insight.status)">{{ statusLabel(insight.status) }}</span>
              </dd>
            </div>
            <div>
              <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.edit.created', 'Created') }}</dt>
              <dd class="text-gray-900 dark:text-white">{{ formatDate(insight.createdAt) }}</dd>
            </div>
            <div v-if="insight.publishedAt">
              <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.insights.edit.published', 'Published') }}</dt>
              <dd class="text-gray-900 dark:text-white">{{ formatDate(insight.publishedAt) }}</dd>
            </div>
          </dl>
        </section>
      </aside>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter, onBeforeRouteLeave } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useUiStore } from '@/stores/ui'
import { useToast } from '@/composables/useToast'
import InsightForm from './InsightForm.vue'
import ActionButton from '@/components/ActionButton.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import api from '@/services/api'
import { toDayjs } from '@/utils/temporal'
import { PencilSquareIcon, ArrowLeftIcon } from '@heroicons/vue/24/outline'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const ui = useUiStore()
const { showToast } = useToast()

const formRef = ref(null)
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

function onSaved() {
  ui.addNotification({
    type: 'success',
    title: t('admin.insights.edit.notifications.successTitle', 'Insight updated'),
    message: t('admin.insights.edit.notifications.successMessage', 'Your changes have been saved.')
  })
  goBack()
}

function statusChipClass(status) {
  const base = 'inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold '
  switch (status) {
    case 'PUBLISHED': return base + 'bg-emerald-100 text-emerald-700 dark:bg-emerald-500/20 dark:text-emerald-200'
    case 'ARCHIVED': return base + 'bg-gray-200 text-gray-600 dark:bg-gray-700/50 dark:text-gray-300'
    case 'DRAFT': default: return base + 'bg-blue-100 text-blue-700 dark:bg-blue-500/20 dark:text-blue-200'
  }
}

function statusLabel(status) {
  return t(`admin.insights.status.${status}`, status)
}

function formatDate(value) {
  if (!value) return '—'
  const parsed = toDayjs(value)
  if (!parsed) return '—'
  return new Intl.DateTimeFormat(undefined, { dateStyle: 'medium', timeStyle: 'short' }).format(parsed.toDate())
}

onBeforeRouteLeave(async (to, from, next) => {
  const form = formRef.value
  if (form && form.isDirty) {
    const confirmed = await ui.confirm({
      title: t('admin.insights.edit.confirmLeaveTitle', 'Discard changes?'),
      message: t('admin.insights.edit.confirmLeaveMessage', 'You have unsaved progress. Are you sure you want to leave this page?'),
      confirmText: t('common.discard', 'Discard'),
      cancelText: t('common.stay', 'Stay')
    })
    if (!confirmed) return next(false)
  }
  next()
})
</script>
