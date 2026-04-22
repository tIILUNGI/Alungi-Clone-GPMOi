<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <header class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
      <div class="space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <NewspaperIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.insights.list.title', 'Insights Hub') }}
        </h1>
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ t('admin.insights.list.subtitle', 'Manage articles, case studies, whitepapers, interviews and reports for the Academia Ilungi website.') }}
        </p>
      </div>
      <div class="flex items-center gap-3">
        <ActionButton
          variant="ghost"
          size="sm"
          :text="t('common.refresh', 'Refresh')"
          :left-icon="ArrowPathIcon"
          :loading="loading || statsLoading"
          @click="refreshAll"
        />
        <ActionButton
          variant="primary"
          size="sm"
          :text="t('admin.insights.list.newInsight', 'New insight')"
          :left-icon="PlusCircleIcon"
          @click="router.push({ name: 'admin-insights-new' })"
        />
      </div>
    </header>

    <!-- Stats -->
    <section class="grid gap-6 md:grid-cols-2 xl:grid-cols-4">
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.totalInsights ?? 0"
        :label="t('admin.insights.stats.total', 'Total insights')"
        :description="t('admin.insights.stats.totalDesc', 'All insights across the hub.')"
        variant="primary"
        :icon-component="DocumentTextIcon"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.publishedInsights ?? 0"
        :label="t('admin.insights.stats.published', 'Published')"
        :description="t('admin.insights.stats.publishedDesc', 'Currently visible on the website.')"
        variant="success"
        :icon-component="GlobeAltIcon"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.draftInsights ?? 0"
        :label="t('admin.insights.stats.drafts', 'Drafts')"
        :description="t('admin.insights.stats.draftsDesc', 'Pending review or publication.')"
        variant="warning"
        :icon-component="PencilSquareIcon"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.featuredInsights ?? 0"
        :label="t('admin.insights.stats.featured', 'Featured')"
        :description="t('admin.insights.stats.featuredDesc', 'Highlighted on the homepage.')"
        variant="info"
        :icon-component="StarIcon"
      />
    </section>

    <!-- Filters -->
    <section class="card space-y-4 p-6">
      <div class="flex items-center justify-between">
        <h2 class="text-lg font-semibold text-gray-900 flex items-center gap-2 dark:text-white">
          {{ t('admin.insights.list.filtersTitle', 'Filters') }}
        </h2>
        <div class="flex items-center gap-2">
          <ActionButton :text="t('common.clear', 'Clear')" variant="ghost" size="sm" :disabled="loading" @click="resetFilters" />
          <ActionButton :text="t('common.apply', 'Apply')" variant="primary" size="sm" :loading="loading" @click="applyFilters" />
        </div>
      </div>

      <div class="grid gap-4 md:grid-cols-4">
        <FormField :label="t('common.search', 'Search')">
          <input
            v-model="filters.search"
            class="input"
            :placeholder="t('admin.insights.list.searchPlaceholder', 'Search title or excerpt')"
            @keyup.enter="applyFilters"
          />
        </FormField>
        <FormField :label="t('admin.insights.list.typeFilter', 'Type')">
          <select v-model="filters.type" class="input">
            <option value="">{{ t('common.all', 'All') }}</option>
            <option v-for="opt in typeOptions" :key="opt.value" :value="opt.value">{{ opt.label }}</option>
          </select>
        </FormField>
        <FormField :label="t('admin.insights.list.categoryFilter', 'Category')">
          <select v-model="filters.category" class="input">
            <option value="">{{ t('common.all', 'All') }}</option>
            <option v-for="opt in categoryOptions" :key="opt.value" :value="opt.value">{{ opt.label }}</option>
          </select>
        </FormField>
        <FormField :label="t('admin.insights.list.statusFilter', 'Status')">
          <select v-model="filters.status" class="input">
            <option value="">{{ t('common.all', 'All') }}</option>
            <option value="DRAFT">{{ t('admin.insights.status.DRAFT', 'Draft') }}</option>
            <option value="PUBLISHED">{{ t('admin.insights.status.PUBLISHED', 'Published') }}</option>
            <option value="ARCHIVED">{{ t('admin.insights.status.ARCHIVED', 'Archived') }}</option>
          </select>
        </FormField>
      </div>
    </section>

    <!-- Table -->
    <section class="card overflow-hidden">
      <DataTable
        :data="insights"
        :columns="tableColumns"
        :loading="loading"
        :pagination="true"
        :server-pagination="true"
        :page-size="page.size"
        :current-page="page.number + 1"
        :total-items="page.totalElements"
        :sortable="false"
        :empty-title="t('admin.insights.list.emptyTitle', 'No insights found')"
        :empty-text="t('admin.insights.list.emptyDescription', 'Adjust the filters or create a new insight to populate the hub.')"
        @update:currentPage="onPageChange"
      >
        <template #cell-title="{ row }">
          <div class="min-w-0">
            <p class="font-medium text-gray-900 dark:text-white truncate">{{ row.title }}</p>
            <p class="text-xs text-gray-500 dark:text-gray-400 truncate">{{ row.slug }}</p>
          </div>
        </template>

        <template #cell-type="{ row }">
          <span :class="typeChipClass(row.type)">
            {{ typeLabel(row.type) }}
          </span>
        </template>

        <template #cell-author="{ row }">
          <div class="text-sm text-gray-700 dark:text-gray-300">{{ row.author?.name || '—' }}</div>
        </template>

        <template #cell-status="{ row }">
          <span :class="statusChipClass(row.status)">
            {{ statusLabel(row.status) }}
          </span>
        </template>

        <template #cell-featured="{ row }">
          <button
            type="button"
            class="inline-flex items-center justify-center"
            :title="row.featured ? t('admin.insights.list.unfeatured', 'Remove from featured') : t('admin.insights.list.makeFeatured', 'Make featured')"
            :disabled="actionLoadingId === `${row.id}:featured`"
            @click.stop="toggleFeatured(row)"
          >
            <StarIconSolid v-if="row.featured" class="w-5 h-5 text-amber-500" />
            <StarIcon v-else class="w-5 h-5 text-gray-300 dark:text-gray-600 hover:text-amber-400" />
          </button>
        </template>

        <template #cell-updated="{ row }">
          <div class="text-sm text-gray-600 dark:text-gray-400">{{ formatDate(row.updatedAt || row.createdAt) }}</div>
        </template>

        <template #cell-actions="{ row }">
          <div class="flex justify-end">
            <button
              type="button"
              class="inline-flex h-9 w-9 items-center justify-center rounded-lg border border-gray-200 bg-white text-gray-600 shadow-sm hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-brand-primary/50 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-300 dark:hover:bg-gray-700"
              :aria-label="t('common.actions', 'Actions')"
              @click.stop="toggleMenu(row, $event)"
            >
              <EllipsisVerticalIcon class="w-5 h-5" />
            </button>
          </div>

          <Teleport to="body">
            <transition
              enter-active-class="transition ease-out duration-100"
              enter-from-class="transform opacity-0 scale-95"
              enter-to-class="transform opacity-100 scale-100"
              leave-active-class="transition ease-in duration-75"
              leave-from-class="transform opacity-100 scale-100"
              leave-to-class="transform opacity-0 scale-95"
            >
              <div
                v-if="openMenuId === row.id"
                :ref="setMenuRef"
                class="z-[60] w-56 rounded-xl border border-gray-200 bg-white p-2 shadow-2xl ring-1 ring-black/5 dark:border-gray-700 dark:bg-gray-800 origin-top-right"
                :style="menuInlineStyle"
                @click.stop
              >
                <div class="flex flex-col gap-1">
                  <button
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-gray-600 transition-colors hover:bg-gray-100 dark:text-gray-300 dark:hover:bg-gray-700"
                    @click="viewInsight(row)"
                  >
                    <EyeIcon class="w-4 h-4" />
                    {{ t('common.view', 'View') }}
                  </button>
                  <button
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-gray-600 transition-colors hover:bg-gray-100 dark:text-gray-300 dark:hover:bg-gray-700"
                    @click="editInsight(row)"
                  >
                    <PencilSquareIcon class="w-4 h-4" />
                    {{ t('common.edit', 'Edit') }}
                  </button>

                  <div class="my-1 h-px bg-gray-200 dark:bg-gray-700"></div>

                  <button
                    v-if="row.status === 'DRAFT'"
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-green-600 transition-colors hover:bg-green-50 dark:text-green-400 dark:hover:bg-green-900/20"
                    :disabled="actionLoadingId === row.id"
                    @click="changeStatus(row, 'PUBLISHED')"
                  >
                    <GlobeAltIcon class="w-4 h-4" />
                    {{ t('admin.insights.actions.publish', 'Publish') }}
                  </button>

                  <button
                    v-else-if="row.status === 'PUBLISHED'"
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-yellow-600 transition-colors hover:bg-yellow-50 dark:text-yellow-400 dark:hover:bg-yellow-900/20"
                    :disabled="actionLoadingId === row.id"
                    @click="changeStatus(row, 'DRAFT')"
                  >
                    <PencilSquareIcon class="w-4 h-4" />
                    {{ t('admin.insights.actions.unpublish', 'Unpublish') }}
                  </button>

                  <button
                    v-if="row.status !== 'ARCHIVED'"
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-gray-600 transition-colors hover:bg-gray-100 dark:text-gray-300 dark:hover:bg-gray-700"
                    :disabled="actionLoadingId === `${row.id}:archive`"
                    @click="changeStatus(row, 'ARCHIVED')"
                  >
                    <ArchiveBoxIcon class="w-4 h-4" />
                    {{ t('admin.insights.actions.archive', 'Archive') }}
                  </button>

                  <div class="my-1 h-px bg-gray-200 dark:bg-gray-700"></div>

                  <button
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-red-600 transition-colors hover:bg-red-50 dark:text-red-400 dark:hover:bg-red-900/20"
                    :disabled="actionLoadingId === `${row.id}:delete`"
                    @click="deleteInsight(row)"
                  >
                    <TrashIcon class="w-4 h-4" />
                    {{ t('common.delete', 'Delete') }}
                  </button>
                </div>
              </div>
            </transition>
          </Teleport>
        </template>
      </DataTable>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref, computed, nextTick, onBeforeUnmount } from 'vue'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'
import { useUiStore } from '@/stores/ui'
import ActionButton from '@/components/ActionButton.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import FormField from '@/components/FormField.vue'
import DataTable from '@/components/DataTable.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { toDayjs } from '@/utils/temporal'
import {
  NewspaperIcon,
  PlusCircleIcon,
  ArrowPathIcon,
  DocumentTextIcon,
  GlobeAltIcon,
  PencilSquareIcon,
  StarIcon,
  EllipsisVerticalIcon,
  EyeIcon,
  ArchiveBoxIcon,
  TrashIcon
} from '@heroicons/vue/24/outline'
import { StarIcon as StarIconSolid } from '@heroicons/vue/24/solid'

const { t } = useI18n()
const router = useRouter()
const uiStore = useUiStore()
const { showToast } = useToast()

const statsLoading = ref(false)
const stats = ref(null)
const loading = ref(false)
const insights = ref([])
const actionLoadingId = ref('')
const openMenuId = ref(null)
const menuRef = ref(null)

const filters = reactive({
  search: '',
  type: '',
  category: '',
  status: ''
})

const page = reactive({
  number: 0,
  size: 20,
  totalPages: 0,
  totalElements: 0
})

const typeOptions = computed(() => [
  { value: 'ARTICLE', label: t('admin.insights.type.ARTICLE', 'Article') },
  { value: 'CASE_STUDY', label: t('admin.insights.type.CASE_STUDY', 'Case Study') },
  { value: 'WHITEPAPER', label: t('admin.insights.type.WHITEPAPER', 'Whitepaper') },
  { value: 'INTERVIEW', label: t('admin.insights.type.INTERVIEW', 'Interview') },
  { value: 'REPORT', label: t('admin.insights.type.REPORT', 'Report') }
])

const categoryOptions = computed(() => [
  { value: 'GOVERNANCE', label: t('admin.insights.category.GOVERNANCE', 'Governance') },
  { value: 'BENEFITS_REALIZATION', label: t('admin.insights.category.BENEFITS_REALIZATION', 'Benefits Realization') },
  { value: 'CULTURAL_ADAPTABILITY', label: t('admin.insights.category.CULTURAL_ADAPTABILITY', 'Cultural Adaptability') },
  { value: 'ESG', label: t('admin.insights.category.ESG', 'ESG') },
  { value: 'AI_INNOVATION', label: t('admin.insights.category.AI_INNOVATION', 'AI & Innovation') },
  { value: 'PUBLIC_SECTOR', label: t('admin.insights.category.PUBLIC_SECTOR', 'Public Sector') },
  { value: 'LEADERSHIP', label: t('admin.insights.category.LEADERSHIP', 'Leadership') },
  { value: 'TRANSFORMATION', label: t('admin.insights.category.TRANSFORMATION', 'Transformation') }
])

const tableColumns = computed(() => [
  { key: 'title', label: t('admin.insights.list.table.title', 'Title') },
  { key: 'type', label: t('admin.insights.list.table.type', 'Type') },
  { key: 'author', label: t('admin.insights.list.table.author', 'Author') },
  { key: 'status', label: t('admin.insights.list.table.status', 'Status') },
  { key: 'featured', label: t('admin.insights.list.table.featured', 'Featured'), align: 'center' },
  { key: 'updated', label: t('admin.insights.list.table.updated', 'Updated') },
  { key: 'actions', label: '', align: 'right' }
])

onMounted(async () => {
  await Promise.all([loadStats(), loadInsights()])
  document.addEventListener('mousedown', handleGlobalClick)
  document.addEventListener('keydown', handleKeydown)
})

onBeforeUnmount(() => {
  document.removeEventListener('mousedown', handleGlobalClick)
  document.removeEventListener('keydown', handleKeydown)
})

async function loadStats() {
  try {
    statsLoading.value = true
    stats.value = await api.adminGetInsightStats()
  } catch (error) {
    console.error('Failed to load insight stats', error)
    showToast(t('admin.insights.toasts.statsError', 'Unable to load insight stats.'), 'error')
  } finally {
    statsLoading.value = false
  }
}

async function loadInsights(requestedPage = page.number) {
  try {
    loading.value = true
    const params = {
      page: requestedPage,
      size: page.size,
      search: filters.search || undefined,
      type: filters.type || undefined,
      category: filters.category || undefined,
      status: filters.status || undefined,
      sort: 'createdAt,desc'
    }
    const response = await api.adminListInsights(params)
    insights.value = Array.isArray(response?.content) ? response.content : []
    page.number = response?.number ?? requestedPage
    page.size = response?.size ?? page.size
    page.totalPages = response?.totalPages ?? 0
    page.totalElements = response?.totalElements ?? insights.value.length
  } catch (error) {
    console.error('Failed to load insights', error)
    showToast(t('admin.insights.toasts.loadError', 'Unable to load insights.'), 'error')
  } finally {
    loading.value = false
  }
}

function resetFilters() {
  filters.search = ''
  filters.type = ''
  filters.category = ''
  filters.status = ''
  applyFilters()
}

async function applyFilters() {
  page.number = 0
  await loadInsights(0)
}

function onPageChange(newPage) {
  loadInsights(newPage - 1)
}

async function refreshAll() {
  await Promise.all([loadStats(), loadInsights()])
}

// ---- Status / Featured actions ----

async function changeStatus(row, status) {
  closeMenu()
  actionLoadingId.value = status === 'ARCHIVED' ? `${row.id}:archive` : row.id
  try {
    await api.adminUpdateInsightStatus(row.id, status)
    showToast(t('admin.insights.toasts.statusUpdated', 'Status updated successfully.'), 'success')
    await Promise.all([loadInsights(), loadStats()])
  } catch (error) {
    console.error('Failed to update status', error)
    showToast(t('admin.insights.toasts.statusError', 'Unable to update status.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}

async function toggleFeatured(row) {
  actionLoadingId.value = `${row.id}:featured`
  try {
    await api.adminUpdateInsightFeatured(row.id, !row.featured)
    showToast(
      row.featured
        ? t('admin.insights.toasts.unfeatured', 'Insight removed from featured.')
        : t('admin.insights.toasts.featured', 'Insight marked as featured.'),
      'success'
    )
    await loadInsights()
  } catch (error) {
    console.error('Failed to toggle featured', error)
    showToast(t('admin.insights.toasts.featuredError', 'Unable to update featured status.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}

async function deleteInsight(row) {
  closeMenu()
  const confirmed = await uiStore.confirm({
    title: t('admin.insights.confirm.deleteTitle', 'Delete insight?'),
    message: t('admin.insights.confirm.deleteMessage', 'This action is irreversible. The insight will be permanently deleted.'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) return

  actionLoadingId.value = `${row.id}:delete`
  try {
    await api.adminDeleteInsight(row.id)
    showToast(t('admin.insights.toasts.deleted', 'Insight deleted.'), 'success')
    await Promise.all([loadInsights(), loadStats()])
  } catch (error) {
    console.error('Failed to delete insight', error)
    showToast(t('admin.insights.toasts.deleteError', 'Unable to delete insight.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}

function viewInsight(row) {
  closeMenu()
  router.push({ name: 'admin-insights-view', params: { id: row.id } })
}

function editInsight(row) {
  closeMenu()
  router.push({ name: 'admin-insights-edit', params: { id: row.id } })
}

// ---- Chip helpers ----

function statusLabel(status) {
  return t(`admin.insights.status.${status}`, status)
}

function statusChipClass(status) {
  const base = 'inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold '
  switch (status) {
    case 'PUBLISHED': return base + 'bg-emerald-100 text-emerald-700 dark:bg-emerald-500/20 dark:text-emerald-200'
    case 'ARCHIVED': return base + 'bg-gray-200 text-gray-600 dark:bg-gray-700/50 dark:text-gray-300'
    case 'DRAFT': default: return base + 'bg-blue-100 text-blue-700 dark:bg-blue-500/20 dark:text-blue-200'
  }
}

function typeLabel(type) {
  return t(`admin.insights.type.${type}`, type)
}

function typeChipClass(type) {
  const base = 'inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold '
  switch (type) {
    case 'ARTICLE': return base + 'bg-indigo-100 text-indigo-700 dark:bg-indigo-500/20 dark:text-indigo-200'
    case 'CASE_STUDY': return base + 'bg-teal-100 text-teal-700 dark:bg-teal-500/20 dark:text-teal-200'
    case 'WHITEPAPER': return base + 'bg-purple-100 text-purple-700 dark:bg-purple-500/20 dark:text-purple-200'
    case 'INTERVIEW': return base + 'bg-amber-100 text-amber-700 dark:bg-amber-500/20 dark:text-amber-200'
    case 'REPORT': return base + 'bg-rose-100 text-rose-700 dark:bg-rose-500/20 dark:text-rose-200'
    default: return base + 'bg-gray-100 text-gray-700 dark:bg-gray-700/50 dark:text-gray-300'
  }
}

function formatDate(value) {
  if (!value) return '—'
  const parsed = toDayjs(value)
  if (!parsed) return '—'
  return new Intl.DateTimeFormat(undefined, { dateStyle: 'medium', timeStyle: 'short' }).format(parsed.toDate())
}

// ========== Menu Dropdown ==========
const menuPosition = reactive({ top: 0, left: 0 })
const openMenuPlacement = ref('bottom')
const activeButtonEl = ref(null)
let lastButtonRect = null

const menuInlineStyle = computed(() => {
  if (!openMenuId.value) return {}
  return {
    position: 'fixed',
    top: `${menuPosition.top}px`,
    left: `${menuPosition.left}px`,
    transformOrigin: openMenuPlacement.value === 'top' ? 'bottom right' : 'top right'
  }
})

function setMenuRef(el) {
  menuRef.value = el
  if (el && lastButtonRect) adjustMenuPosition(lastButtonRect)
}

function toggleMenu(row, event) {
  if (openMenuId.value === row.id) { closeMenu(); return }
  event.stopPropagation()
  const buttonRect = event.currentTarget.getBoundingClientRect()
  activeButtonEl.value = event.currentTarget
  lastButtonRect = buttonRect

  const estimatedWidth = 224
  const margin = 16
  let left = Math.min(buttonRect.right - estimatedWidth, window.innerWidth - estimatedWidth - margin)
  if (left < margin) left = margin
  let top = buttonRect.bottom + 8

  menuPosition.top = top
  menuPosition.left = left
  openMenuPlacement.value = 'bottom'
  openMenuId.value = row.id
  nextTick(() => adjustMenuPosition(buttonRect))
}

function adjustMenuPosition(buttonRect) {
  const menuEl = menuRef.value
  if (!menuEl || !buttonRect) return
  const menuRect = menuEl.getBoundingClientRect()
  const margin = 16

  let left = buttonRect.right - menuRect.width
  if (left < margin) left = margin
  if (left + menuRect.width + margin > window.innerWidth) left = Math.max(margin, window.innerWidth - menuRect.width - margin)

  let top = buttonRect.bottom + 8
  let placement = 'bottom'
  const spaceBelow = window.innerHeight - buttonRect.bottom
  if (spaceBelow < menuRect.height + margin && buttonRect.top > menuRect.height + margin) {
    top = buttonRect.top - menuRect.height - 8
    placement = 'top'
  } else if (top + menuRect.height + margin > window.innerHeight) {
    top = Math.max(margin, window.innerHeight - menuRect.height - margin)
  }
  menuPosition.top = top
  menuPosition.left = left
  openMenuPlacement.value = placement
}

function closeMenu() {
  openMenuId.value = null
  menuRef.value = null
  activeButtonEl.value = null
  lastButtonRect = null
}

function handleGlobalClick(event) {
  if (!openMenuId.value) return
  if (menuRef.value?.contains(event.target)) return
  if (activeButtonEl.value?.contains(event.target)) return
  closeMenu()
}

function handleKeydown(event) {
  if (event.key === 'Escape' && openMenuId.value) closeMenu()
}
</script>
