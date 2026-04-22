<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <header class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
      <div class="space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <EnvelopeIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.newsletter.list.title', 'Newsletter subscribers') }}
        </h1>
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ t('admin.newsletter.list.subtitle', 'Manage email subscriptions for the Academia Ilungi Insights newsletter.') }}
        </p>
      </div>
      <div class="flex items-center gap-3">
        <ActionButton
          variant="ghost"
          size="sm"
          :text="t('common.refresh', 'Refresh')"
          :left-icon="ArrowPathIcon"
          :loading="loading"
          @click="loadSubscribers()"
        />
        <ActionButton
          variant="outline"
          size="sm"
          :text="t('admin.newsletter.list.export', 'Export CSV')"
          :left-icon="ArrowDownTrayIcon"
          :loading="exporting"
          @click="handleExport"
        />
      </div>
    </header>

    <!-- Stats row -->
    <section class="grid gap-6 md:grid-cols-3">
      <StatsCard
        :value="page.totalElements"
        :label="t('admin.newsletter.stats.total', 'Total subscribers')"
        variant="primary"
        :icon-component="EnvelopeIcon"
      />
      <StatsCard
        :value="activeCount"
        :label="t('admin.newsletter.stats.active', 'Active')"
        variant="success"
        :icon-component="CheckCircleIcon"
      />
      <StatsCard
        :value="page.totalElements - activeCount"
        :label="t('admin.newsletter.stats.inactive', 'Inactive')"
        variant="warning"
        :icon-component="XCircleIcon"
      />
    </section>

    <!-- Table -->
    <section class="card overflow-hidden">
      <DataTable
        :data="subscribers"
        :columns="tableColumns"
        :loading="loading"
        :pagination="true"
        :server-pagination="true"
        :page-size="page.size"
        :current-page="page.number + 1"
        :total-items="page.totalElements"
        :sortable="false"
        :empty-title="t('admin.newsletter.list.emptyTitle', 'No subscribers yet')"
        :empty-text="t('admin.newsletter.list.emptyDescription', 'Subscribers will appear here once visitors start signing up on the website.')"
        @update:currentPage="onPageChange"
      >
        <template #cell-email="{ row }">
          <div class="flex items-center gap-3">
            <div class="flex h-9 w-9 items-center justify-center rounded-full bg-brand-primary/10">
              <EnvelopeIcon class="h-5 w-5 text-brand-primary" />
            </div>
            <span class="font-medium text-gray-900 dark:text-white">{{ row.email }}</span>
          </div>
        </template>

        <template #cell-active="{ row }">
          <span v-if="row.active" class="inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold bg-emerald-100 text-emerald-700 dark:bg-emerald-500/20 dark:text-emerald-200">
            {{ t('admin.newsletter.status.active', 'Active') }}
          </span>
          <span v-else class="inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold bg-gray-200 text-gray-600 dark:bg-gray-700/50 dark:text-gray-300">
            {{ t('admin.newsletter.status.inactive', 'Inactive') }}
          </span>
        </template>

        <template #cell-subscribedAt="{ row }">
          <div class="text-sm text-gray-600 dark:text-gray-400">{{ formatDate(row.subscribedAt) }}</div>
        </template>

        <template #cell-actions="{ row }">
          <div class="flex justify-end">
            <button
              type="button"
              class="inline-flex h-8 w-8 items-center justify-center rounded-lg text-red-500 hover:bg-red-50 dark:hover:bg-red-900/20"
              :title="t('admin.newsletter.list.deactivate', 'Deactivate')"
              :disabled="actionLoadingId === row.id || !row.active"
              @click.stop="removeSubscriber(row)"
            >
              <TrashIcon class="w-4 h-4" />
            </button>
          </div>
        </template>
      </DataTable>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'
import { useUiStore } from '@/stores/ui'
import ActionButton from '@/components/ActionButton.vue'
import StatsCard from '@/components/StatsCard.vue'
import DataTable from '@/components/DataTable.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { toDayjs } from '@/utils/temporal'
import {
  EnvelopeIcon,
  ArrowPathIcon,
  ArrowDownTrayIcon,
  CheckCircleIcon,
  XCircleIcon,
  TrashIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()
const uiStore = useUiStore()
const { showToast } = useToast()

const loading = ref(false)
const exporting = ref(false)
const subscribers = ref([])
const actionLoadingId = ref('')
const activeCount = ref(0)

const page = reactive({
  number: 0,
  size: 20,
  totalPages: 0,
  totalElements: 0
})

const tableColumns = computed(() => [
  { key: 'email', label: t('admin.newsletter.list.table.email', 'Email') },
  { key: 'active', label: t('admin.newsletter.list.table.status', 'Status') },
  { key: 'subscribedAt', label: t('admin.newsletter.list.table.subscribedAt', 'Subscribed at') },
  { key: 'actions', label: '', align: 'right' }
])

onMounted(() => loadSubscribers())

async function loadSubscribers(requestedPage = page.number) {
  loading.value = true
  try {
    const params = { page: requestedPage, size: page.size }
    const response = await api.adminListNewsletterSubscribers(params)
    subscribers.value = Array.isArray(response?.content) ? response.content : []
    page.number = response?.number ?? requestedPage
    page.totalPages = response?.totalPages ?? 0
    page.totalElements = response?.totalElements ?? subscribers.value.length
    activeCount.value = subscribers.value.filter((s) => s.active).length
  } catch (error) {
    console.error('Failed to load subscribers', error)
    showToast(t('admin.newsletter.toasts.loadError', 'Unable to load subscribers.'), 'error')
  } finally {
    loading.value = false
  }
}

function onPageChange(newPage) {
  loadSubscribers(newPage - 1)
}

async function removeSubscriber(row) {
  const confirmed = await uiStore.confirm({
    title: t('admin.newsletter.confirm.removeTitle', 'Deactivate subscriber?'),
    message: t('admin.newsletter.confirm.removeMessage', 'This will deactivate the email subscription. They can re-subscribe later.'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) return

  actionLoadingId.value = row.id
  try {
    await api.adminRemoveNewsletterSubscriber(row.id)
    showToast(t('admin.newsletter.toasts.removed', 'Subscriber deactivated.'), 'success')
    await loadSubscribers()
  } catch (error) {
    console.error('Failed to deactivate subscriber', error)
    showToast(t('admin.newsletter.toasts.removeError', 'Unable to deactivate subscriber.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}

async function handleExport() {
  exporting.value = true
  try {
    const blob = await api.adminExportNewsletterSubscribers()
    const url = window.URL.createObjectURL(new Blob([blob]))
    const link = document.createElement('a')
    link.href = url
    link.setAttribute('download', `newsletter-subscribers-${new Date().toISOString().slice(0, 10)}.csv`)
    document.body.appendChild(link)
    link.click()
    link.remove()
    window.URL.revokeObjectURL(url)
    showToast(t('admin.newsletter.toasts.exported', 'CSV exported.'), 'success')
  } catch (error) {
    console.error('Failed to export subscribers', error)
    showToast(t('admin.newsletter.toasts.exportError', 'Unable to export subscribers.'), 'error')
  } finally {
    exporting.value = false
  }
}

function formatDate(value) {
  if (!value) return '—'
  const parsed = toDayjs(value)
  if (!parsed) return '—'
  return new Intl.DateTimeFormat(undefined, { dateStyle: 'medium', timeStyle: 'short' }).format(parsed.toDate())
}
</script>
