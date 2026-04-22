<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="flex flex-col gap-6 md:flex-row md:items-start md:gap-8">
      <div class="flex-1 min-w-0 space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <QuestionMarkCircleIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.questions.title', 'Question bank') }}
        </h1>
        <p class="text-gray-600 dark:text-gray-400">
          {{ t('admin.questions.subtitle', 'Curate the certification question pool, monitor coverage, and keep exams fresh.') }}
        </p>
      </div>
      <div class="flex flex-wrap items-center justify-start gap-3 md:flex-nowrap md:justify-end md:flex-shrink-0">
        <ActionButton
          :text="t('common.refresh', 'Refresh')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowPathIcon"
          :loading="store.loading"
          @click="refresh"
        />
        <ActionButton
          :text="t('admin.questions.actions.new', 'New question')"
          variant="primary"
          size="sm"
          :left-icon="PlusCircleIcon"
          @click="goToCreate"
        />
      </div>
    </section>

    <section class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="store.overview.totalQuestions"
        :label="t('admin.questions.stats.total', 'Total questions')"
        :description="t('admin.questions.stats.totalDesc', 'Across every certification')"
        :icon-component="CircleStackIcon"
        variant="primary"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="store.overview.activeQuestions"
        :label="t('admin.questions.stats.active', 'Active questions')"
        :description="t('admin.questions.stats.activeDesc', 'Ready for blueprint usage')"
        :icon-component="CheckCircleIcon"
        variant="secondary"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="formatPercentage(store.overview.multipleChoicePercentage)"
        :label="t('admin.questions.stats.multipleChoice', 'Multiple-choice mix')"
        :description="t('admin.questions.stats.multipleChoiceDesc', 'Share of multiple-choice questions in the result set')"
        :icon-component="Squares2X2Icon"
        variant="info"
        :format-number="false"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="formatPercentage(store.overview.taggedPercentage)"
        :label="t('admin.questions.stats.tagged', 'Tagged coverage')"
        :description="t('admin.questions.stats.taggedDesc', 'Questions enriched with metadata tags')"
        :icon-component="TagIcon"
        variant="warning"
        :format-number="false"
      />
    </section>

    <section class="card space-y-6 p-6">
      <header class="flex flex-col gap-3 md:flex-row md:items-center md:justify-between">
        <div class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <FunnelIcon class="h-6 w-6 text-brand-primary" />
          <span>{{ t('admin.questions.filters.title', 'Filters') }}</span>
        </div>
        <div class="flex items-center gap-2">
          <ActionButton :text="t('common.clear', 'Clear')" variant="ghost" size="sm" @click="clearFilters" />
          <ActionButton :text="t('common.apply', 'Apply')" variant="primary" size="sm" @click="applyFilters" />
        </div>
      </header>
      <div class="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        <FormField :label="t('admin.questions.filters.search', 'Search statement')">
          <input
            v-model="filterState.query"
            :placeholder="t('admin.questions.filters.searchPlaceholder', 'Search by question statement')"
            class="input"
          />
        </FormField>
        <FormField :label="t('admin.questions.filters.certification', 'Certification')">
          <select v-model="filterState.certificationId" class="input">
            <option value="">{{ t('admin.questions.filters.allCertifications', 'All certifications') }}</option>
            <option v-for="option in certificationOptions" :key="option.value" :value="option.value">
              {{ option.label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.questions.filters.difficulty', 'Difficulty')">
          <select v-model="filterState.difficulty" class="input">
            <option value="">{{ t('admin.questions.filters.allDifficulties', 'All difficulties') }}</option>
            <option v-for="(label, key) in difficultyOptions" :key="key" :value="key">
              {{ label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.questions.filters.domain', 'Domain')">
          <select
            v-model="filterState.domain"
            :disabled="domainSelectDisabled"
            :class="['input', domainSelectDisabled ? 'cursor-not-allowed opacity-75' : '']"
          >
            <option value="">{{ t('admin.questions.filters.allDomains', 'All domains') }}</option>
            <option v-for="(label, key) in domainOptions" :key="key" :value="key">
              {{ label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.questions.filters.type', 'Question type')">
          <select v-model="filterState.type" class="input">
            <option value="">{{ t('admin.questions.filters.allTypes', 'All types') }}</option>
            <option v-for="(label, key) in typeOptions" :key="key" :value="key">
              {{ label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.questions.filters.tags', 'Tags (comma separated)')">
          <input
            v-model="filterState.tags"
            :placeholder="t('admin.questions.filters.tagsPlaceholder', 'e.g. agile, governance')"
            class="input"
          />
        </FormField>
      </div>
      <p class="text-xs text-slate-500 dark:text-slate-400">
        {{ store.hasActiveFilters ? t('admin.questions.filters.activeSummary', 'Filters applied. Results reflect the selected constraints.') : t('admin.questions.filters.none', 'No filters applied. Showing the complete catalogue.') }}
      </p>
    </section>

    <section v-if="domainStats.length || difficultyStats.length" class="grid gap-6 lg:grid-cols-2">
      <article class="card space-y-4 p-6">
        <header class="flex items-center justify-between">
          <div class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
            <GlobeAltIcon class="h-6 w-6 text-brand-primary" />
            <span>{{ t('admin.questions.statsByDomain.title', 'Domain coverage') }}</span>
          </div>
          <span class="text-sm text-slate-500 dark:text-slate-300">
            {{ t('admin.questions.statsByDomain.total', '{count} questions', { count: domainTotal }) }}
          </span>
        </header>
        <ul class="space-y-3">
          <li
            v-for="entry in domainStats"
            :key="entry.key"
            class="flex items-center justify-between rounded-xl bg-slate-50 px-4 py-3 text-sm text-slate-700 dark:bg-slate-800 dark:text-slate-200"
          >
            <span>{{ entry.label }}</span>
            <span class="font-semibold">{{ entry.value }}</span>
          </li>
        </ul>
      </article>
      <article class="card space-y-4 p-6">
        <header class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <ChartBarSquareIcon class="h-6 w-6 text-brand-primary" />
          <span>{{ t('admin.questions.statsByDifficulty.title', 'Difficulty mix') }}</span>
        </header>
        <ul class="space-y-3">
          <li
            v-for="entry in difficultyStats"
            :key="entry.key"
            class="flex items-center justify-between rounded-xl bg-slate-50 px-4 py-3 text-sm text-slate-700 dark:bg-slate-800 dark:text-slate-200"
          >
            <span>{{ entry.label }}</span>
            <span class="font-semibold">{{ entry.value }}</span>
          </li>
        </ul>
      </article>
    </section>

    <section class="card space-y-6 p-6">
      <header class="flex flex-col gap-4 md:flex-row md:items-start md:gap-6">
        <div class="flex-1 min-w-0 space-y-1">
          <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
            {{ t('admin.questions.table.title', 'Question catalogue') }}
          </h2>
          <p class="text-sm text-gray-500 dark:text-gray-400">
            {{ t('admin.questions.table.subtitle', 'Preview, edit or retire questions to keep exams aligned with expectations.') }}
          </p>
        </div>
        <div class="flex flex-wrap items-center justify-start gap-3 md:flex-nowrap md:justify-end md:flex-shrink-0">
          <div v-if="selectedRows.length" class="flex items-center gap-2 rounded-full bg-slate-100 px-3 py-1 text-xs font-medium text-slate-600 dark:bg-slate-800 dark:text-slate-200">
            <AdjustmentsHorizontalIcon class="h-4 w-4" />
            {{ t('admin.questions.table.selected', '{count} selected', { count: selectedRows.length }) }}
          </div>
          <ActionButton
            v-if="selectedRows.length"
            :text="t('admin.questions.table.bulkDeactivate', 'Deactivate selected')"
            variant="danger"
            size="xs"
            :left-icon="ArchiveBoxXMarkIcon"
            :loading="bulkLoading"
            @click="bulkDeactivate"
          />
          <div class="flex items-center gap-2 text-sm text-gray-600 dark:text-gray-400">
            <span>{{ t('admin.questions.table.pageSize', 'Page size') }}</span>
            <select class="input w-24" :value="store.size" @change="changePageSize">
              <option :value="25">25</option>
              <option :value="50">50</option>
              <option :value="100">100</option>
            </select>
          </div>
        </div>
      </header>

      <DataTable
        :data="rows"
        :columns="columns"
        :loading="store.loading"
        :selectable="true"
        :row-key="'id'"
        :pagination="true"
  :server-pagination="true"
        :page-size="store.size"
        :current-page="currentPage"
        :total-items="store.totalElements"
        :sortable="false"
        @selection-change="handleSelectionChange"
        @update:currentPage="handlePageChange"
        @page-change="handlePageChange"
      >
        <template #cell-content="{ row }">
          <div class="space-y-1">
            <p class="question-snippet text-sm font-semibold text-gray-900 dark:text-gray-100 whitespace-normal break-words">{{ row.snippet }}</p>
            <div class="flex flex-wrap gap-3 text-xs text-gray-500 dark:text-gray-400">
              <span>{{ row.domainLabel }}</span>
              <span>•</span>
              <span>{{ row.difficultyLabel }}</span>
              <span>•</span>
              <span>{{ row.typeLabel }}</span>
            </div>
          </div>
        </template>
        <template #cell-certificationName="{ value }">
          <span class="text-sm text-gray-700 dark:text-gray-200">{{ value || t('admin.questions.table.unknownCertification', '—') }}</span>
        </template>
        <template #cell-active="{ row }">
          <span
            class="inline-flex items-center gap-1 rounded-full px-2.5 py-1 text-xs font-semibold"
            :class="row.active ? 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-200' : 'bg-amber-100 text-amber-700 dark:bg-amber-900/40 dark:text-amber-200'"
          >
            <BoltIcon class="h-4 w-4" />
            {{ row.active ? t('admin.questions.status.active', 'Active') : t('admin.questions.status.inactive', 'Inactive') }}
          </span>
        </template>
        <template #cell-tags="{ row }">
          <div class="flex flex-wrap gap-1">
            <span
              v-for="tag in row.tags"
              :key="`tag-${row.id}-${tag}`"
              class="inline-flex items-center gap-1 rounded-full bg-slate-100 px-2 py-0.5 text-[11px] font-medium text-slate-600 dark:bg-slate-800 dark:text-slate-200"
            >
              <TagIcon class="h-3.5 w-3.5" />
              {{ tag }}
            </span>
            <span v-if="!row.tags.length" class="text-xs text-slate-400 dark:text-slate-500">
              {{ t('admin.questions.table.noTags', '—') }}
            </span>
          </div>
        </template>
        <template #cell-actions="{ row }">
          <div class="flex items-center gap-2">
            <button
              type="button"
              :title="t('common.preview', 'Preview')"
              class="flex h-8 w-8 items-center justify-center rounded-full border border-slate-200 bg-white text-slate-500 transition hover:border-brand-primary hover:text-brand-primary dark:border-slate-700 dark:bg-slate-800 dark:text-slate-300"
              @click.stop="viewQuestion(row)"
            >
              <EyeIcon class="h-4 w-4" />
            </button>
            <button
              type="button"
              :title="t('common.edit', 'Edit')"
              class="flex h-8 w-8 items-center justify-center rounded-full border border-slate-200 bg-white text-slate-500 transition hover:border-brand-primary hover:text-brand-primary dark:border-slate-700 dark:bg-slate-800 dark:text-slate-300"
              @click.stop="editQuestion(row)"
            >
              <PencilSquareIcon class="h-4 w-4" />
            </button>
            <button
              type="button"
              :title="t('admin.questions.actions.deactivate', 'Deactivate')"
              class="flex h-8 w-8 items-center justify-center rounded-full border border-amber-200 bg-white text-amber-600 transition hover:border-amber-400 hover:text-amber-700 dark:border-amber-900/40 dark:bg-slate-800 dark:text-amber-300"
              @click.stop="deactivateQuestion(row)"
            >
              <ArchiveBoxXMarkIcon class="h-4 w-4" />
            </button>
          </div>
        </template>
      </DataTable>
    </section>

  </div>
</template>

<script setup>
import { computed, reactive, ref, onMounted, watch } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'
import DataTable from '@/components/DataTable.vue'
import FormField from '@/components/FormField.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import { useQuestionsStore } from '@/stores/questions'
import { useUiStore } from '@/stores/ui'
import { useEnumMaps } from '@/services/enumsCache'
import api from '@/services/api'
import {
  QuestionMarkCircleIcon,
  ArrowPathIcon,
  PlusCircleIcon,
  CircleStackIcon,
  CheckCircleIcon,
  Squares2X2Icon,
  TagIcon,
  FunnelIcon,
  AdjustmentsHorizontalIcon,
  ArchiveBoxXMarkIcon,
  EyeIcon,
  PencilSquareIcon,
  BoltIcon,
  ChartBarSquareIcon,
  GlobeAltIcon
} from '@heroicons/vue/24/outline'

const router = useRouter()
const ui = useUiStore()
const { t } = useI18n()
const store = useQuestionsStore()
const { domainMap, difficultyMap, typeMap } = useEnumMaps()

const filterState = reactive({
  query: '',
  certificationId: '',
  difficulty: '',
  domain: '',
  type: '',
  tags: ''
})

const certificationOptions = ref([])
const selectedCertification = computed(() =>
  certificationOptions.value.find((option) => option.value === filterState.certificationId) || null
)
const selectedRows = ref([])
const bulkLoading = ref(false)

const domainOptions = computed(() => {
  const selected = selectedCertification.value
  if (!selected || !Array.isArray(selected.domains) || !selected.domains.length) {
    return {}
  }
  const entries = [...selected.domains]
    .filter((domain) => domain && domain.name)
    .sort((a, b) => (a.name || '').localeCompare(b.name || '', undefined, { sensitivity: 'base' }))
  const map = {}
  entries.forEach((domain) => {
    map[domain.name] = formatCertificationDomainLabel(domain)
  })
  return map
})
const difficultyOptions = computed(() => difficultyMap.value || {})
const typeOptions = computed(() => typeMap.value || {})
const domainSelectDisabled = computed(() => Object.keys(domainOptions.value || {}).length === 0)
const statsLoading = computed(() => store.overview.loading)

const currentPage = computed(() => store.page + 1)

const columns = computed(() => [
  { key: 'content', label: t('admin.questions.table.question', 'Question'), sortable: false, width: '38%' },
  { key: 'certificationName', label: t('admin.questions.table.certification', 'Certification'), sortable: false },
  { key: 'domainLabel', label: t('admin.questions.table.domain', 'Domain'), sortable: false },
  { key: 'difficultyLabel', label: t('admin.questions.table.difficulty', 'Difficulty'), sortable: false },
  { key: 'typeLabel', label: t('admin.questions.table.type', 'Type'), sortable: false },
  { key: 'active', label: t('admin.questions.table.status', 'Status'), sortable: false },
  { key: 'tags', label: t('admin.questions.table.tags', 'Tags'), sortable: false },
  { key: 'actions', label: t('admin.questions.table.actions', 'Actions'), sortable: false, width: '120px' }
])

const rows = computed(() => store.items.map((item) => ({
  ...item,
  snippet: item.content && item.content.length > 160 ? `${item.content.slice(0, 157)}…` : item.content,
  certificationName: item.certificationTitle || '',
  domainLabel: domainMap.value?.[item.domain] || item.domain,
  difficultyLabel: difficultyMap.value?.[item.difficulty] || item.difficulty,
  typeLabel: typeMap.value?.[item.type] || item.type,
  tags: Array.isArray(item.tags) ? item.tags : item.tags ? Array.from(item.tags) : []
})))

const domainStats = computed(() => {
  const stats = store.stats.domain?.breakdown
  if (!stats) {
    return []
  }
  return Object.entries(stats).map(([key, value]) => ({
    key,
    label: domainMap.value?.[key] || key,
    value
  }))
})

const domainTotal = computed(() => store.stats.domain?.totalActiveQuestions ?? 0)

const DIFFICULTY_ORDER = ['EASY', 'MEDIUM', 'HARD']
const difficultyStats = computed(() => {
  const stats = store.stats.difficulty?.breakdown
  if (!stats) {
    return []
  }
  const ordered = []
  DIFFICULTY_ORDER.forEach((key) => {
    if (stats[key] !== undefined) {
      ordered.push({ key, label: difficultyMap.value?.[key] || key, value: stats[key] })
    }
  })
  Object.entries(stats).forEach(([key, value]) => {
    if (!DIFFICULTY_ORDER.includes(key)) {
      ordered.push({ key, label: key, value })
    }
  })
  return ordered
})

function formatCertificationDomainLabel(domain) {
  // Formata o rótulo do domínio utilizando nome e peso quando disponível
  if (!domain || !domain.name) {
    return ''
  }
  const weight = Number(domain.weightPercentage)
  if (Number.isFinite(weight) && weight > 0) {
    const formattedWeight = new Intl.NumberFormat(undefined, { maximumFractionDigits: 1 }).format(weight)
    return `${domain.name} (${formattedWeight}%)`
  }
  return domain.name
}

function syncDomainFilterWithCertification() {
  // Garante que o filtro de domínio permaneça consistente com a certificação selecionada
  const selected = selectedCertification.value
  const available = selected?.domains?.map((domain) => domain?.name).filter(Boolean) || []

  if (!available.length) {
    filterState.domain = ''
    return
  }

  if (!filterState.domain || !available.includes(filterState.domain)) {
    filterState.domain = ''
  }
}

watch(selectedCertification, () => {
  syncDomainFilterWithCertification()
}, { immediate: true })

function changePageSize(event) {
  const size = Number(event.target.value)
  if (Number.isNaN(size)) {
    return
  }
  store.setSize(size)
  store.setPage(0)
  store.fetchQuestions()
}

function handleSelectionChange(selection) {
  selectedRows.value = Array.isArray(selection) ? selection : []
}

async function handlePageChange(page) {
  const parsed = Number(page)
  if (!Number.isFinite(parsed) || parsed <= 0) {
    return
  }
  const target = parsed - 1
  if (target === store.page && !store.loading) {
    return
  }
  store.setPage(target)
  selectedRows.value = []
  await store.fetchQuestions({ preservePage: true })
}

function formatPercentage(value) {
  const numeric = Number(value ?? 0)
  if (!Number.isFinite(numeric) || numeric <= 0) {
    return '0%'
  }
  const rounded = Math.round(numeric * 10) / 10
  const formatted = Number.isInteger(rounded) ? rounded.toFixed(0) : rounded.toFixed(1)
  return `${formatted.replace(/\.0$/, '')}%`
}

async function loadCertificationOptions() {
  try {
    const response = await api.adminListCertifications({ page: 0, size: 100, sort: 'title,asc' })
    const collection = response?.content || response?.items || []
    certificationOptions.value = collection.map((item) => ({
      value: item.id,
      label: item.title || item.code || 'Certification',
      domains: Array.isArray(item.domains)
        ? item.domains
            .filter((domain) => domain && domain.name)
            .map((domain) => ({
              name: domain.name,
              weightPercentage: domain.weightPercentage,
              description: domain.description
            }))
        : []
    }))
    syncDomainFilterWithCertification()
  } catch (error) {
    console.error('Failed to load certification options', error)
  }
}

async function applyFilters() {
  store.setFilter('query', filterState.query.trim())
  store.setFilter('certificationId', filterState.certificationId)
  store.setFilter('difficulty', filterState.difficulty)
  store.setFilter('domain', filterState.domain)
  store.setFilter('type', filterState.type)
  store.setFilter('tags', filterState.tags)
  store.setPage(0)
  selectedRows.value = []
  await Promise.all([store.fetchQuestions(), store.fetchOverviewStats()])
}

async function clearFilters() {
  store.clearFilters()
  selectedRows.value = []
  await Promise.all([store.fetchQuestions(), store.fetchOverviewStats()])
}

async function refresh() {
  await Promise.all([store.fetchQuestions({ preservePage: true }), store.fetchOverviewStats()])
}

function goToCreate() {
  router.push({ name: 'admin-questions-new' })
}

function viewQuestion(row) {
  router.push({ name: 'admin-questions-view', params: { id: row.id } })
}

function editQuestion(row) {
  router.push({ name: 'admin-questions-edit', params: { id: row.id } })
}

async function deactivateQuestion(row) {
  const confirmed = await ui.confirm({
    title: t('admin.questions.actions.deactivateTitle', 'Deactivate question?'),
    message: t('admin.questions.actions.deactivateMessage', 'This question will be removed from new exams. Continue?'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) {
    return
  }
  await store.deactivateQuestion(row.id)
  selectedRows.value = selectedRows.value.filter((id) => id !== row.id)
}

async function bulkDeactivate() {
  if (!selectedRows.value.length) {
    return
  }
  const confirmed = await ui.confirm({
    title: t('admin.questions.actions.bulkDeactivateTitle', 'Deactivate selected questions?'),
    message: t('admin.questions.actions.bulkDeactivateMessage', 'All selected questions will be removed from the active pool.'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) {
    return
  }
  bulkLoading.value = true
  try {
    await store.bulkDeactivate(selectedRows.value)
    selectedRows.value = []
  } finally {
    bulkLoading.value = false
  }
}

onMounted(async () => {
  await Promise.all([store.fetchQuestions(), store.fetchOverviewStats(), loadCertificationOptions()])
})
</script>

<style scoped>
:deep(.data-table-td-content) {
  white-space: normal;
  vertical-align: top;
  min-width: 25rem;
  max-width: 50rem;
}

:deep(.data-table-td-content .data-table-cell-content) {
  white-space: normal;
  overflow-wrap: anywhere;
}

:deep(.data-table-td-content .question-snippet) {
  display: block;
  white-space: normal;
  overflow-wrap: anywhere;
}

@media (max-width: 1024px) {
  :deep(.data-table-td-content) {
    min-width: 16rem;
    max-width: 100%;
  }
}
</style>