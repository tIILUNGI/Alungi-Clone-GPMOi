<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="flex flex-col gap-4 md:flex-row md:items-start md:justify-between">
      <div class="flex-1 space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <ClipboardDocumentCheckIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.examTemplates.title', 'Exam templates') }}
        </h1>
        <p class="text-gray-600 dark:text-gray-400">
          {{ t('admin.examTemplates.subtitle', 'Define exam delivery rules and distributions for each certification.') }}
        </p>
      </div>
      <div class="flex w-full flex-wrap items-center justify-end gap-3 md:w-auto md:flex-nowrap">
        <ActionButton
          :text="t('common.refresh', 'Refresh')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowPathIcon"
          :loading="loading"
          @click="refresh"
        />
        <ActionButton
          :text="t('admin.examTemplates.actions.new', 'New template')"
          variant="primary"
          size="sm"
          :left-icon="PlusCircleIcon"
          :disabled="!selectedCertificationId"
          @click="openCreate"
        />
      </div>
    </section>

    <section class="grid gap-6 md:grid-cols-2 xl:grid-cols-4">
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="statsSummary.totalTemplates"
        :label="t('admin.examTemplates.stats.total', 'Templates')"
        :description="t('admin.examTemplates.stats.totalDesc', 'Registered for this certification')"
        :icon-component="ListBulletIcon"
        variant="primary"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="statsSummary.activeTemplates"
        :label="t('admin.examTemplates.stats.active', 'Active templates')"
        :description="t('admin.examTemplates.stats.activeDesc', 'Available for scheduling')"
        :icon-component="CheckCircleIcon"
        variant="success"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="formatCount(statsSummary.avgQuestions)"
        :label="t('admin.examTemplates.stats.avgQuestions', 'Avg. questions')"
        :description="t('admin.examTemplates.stats.avgQuestionsDesc', 'Questions per template')"
        :icon-component="InformationCircleIcon"
        variant="info"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="formatCount(statsSummary.avgDuration)"
        :label="t('admin.examTemplates.stats.avgDuration', 'Avg. duration')"
        :description="t('admin.examTemplates.stats.avgDurationDesc', 'Minutes per template')"
        :icon-component="ClockIcon"
        variant="warning"
      />
    </section>

    <section class="card space-y-6 p-6">
      <header class="flex flex-col gap-3 md:flex-row md:items-center md:justify-between">
        <div class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <AdjustmentsHorizontalIcon class="h-6 w-6 text-brand-primary" />
          <span>{{ t('admin.examTemplates.filters.title', 'Filters') }}</span>
        </div>
        <p class="text-sm text-gray-500 dark:text-gray-400">
          {{ t('admin.examTemplates.filters.help', 'Select a certification to review its exam templates.') }}
        </p>
      </header>
      <div class="grid gap-4 sm:grid-cols-2 md:grid-cols-3">
        <FormField :label="t('admin.examTemplates.filters.certification', 'Certification')">
          <select v-model="selectedCertificationId" class="input">
            <option value="">
              {{ t('admin.examTemplates.filters.certificationPlaceholder', 'Select a certification') }}
            </option>
            <option v-for="option in certificationOptions" :key="option.value" :value="option.value">
              {{ option.label }}
            </option>
          </select>
        </FormField>
      </div>

      <div
        v-if="currentDomains.length"
        class="rounded-2xl border border-slate-200 bg-slate-50 px-4 py-3 text-sm text-slate-600 dark:border-slate-700 dark:bg-slate-800/60 dark:text-slate-300"
      >
        <p class="font-medium text-slate-800 dark:text-slate-100">
          {{ t('admin.examTemplates.filters.domainSummary', 'Certification domains') }}
        </p>
        <ul class="mt-2 grid gap-2 sm:grid-cols-2 lg:grid-cols-3">
          <li
            v-for="domain in currentDomains"
            :key="domain.name"
            class="flex items-center justify-between rounded-xl bg-white px-3 py-2 text-xs font-medium text-slate-600 shadow-sm dark:bg-slate-900/60 dark:text-slate-200"
          >
            <span>{{ domain.name }}</span>
            <span>{{ formatWeight(domain.weightPercentage) }}</span>
          </li>
        </ul>
      </div>
    </section>

    <section class="card space-y-6 p-6">
      <header class="flex flex-col gap-2 md:flex-row md:items-center md:justify-between">
        <div class="flex-1 min-w-0 space-y-1">
          <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
            {{ t('admin.examTemplates.table.title', 'Exam template catalogue') }}
          </h2>
          <p class="text-sm text-gray-500 dark:text-gray-400">
            {{ t('admin.examTemplates.table.subtitle', 'Templates orchestrate duration, distributions and behaviour for each exam.') }}
          </p>
        </div>
      </header>

      <DataTable
        :data="tableRows"
        :columns="tableColumns"
        :loading="loading"
        row-key="id"
        :row-clickable="true"
        :pagination="false"
        :empty-title="t('admin.examTemplates.table.emptyTitle', 'No templates yet')"
        :empty-text="t('admin.examTemplates.table.emptyDescription', 'Create a template to define how this certification exam should run.')"
        @row-click="openDetails"
      >
        <template #cell-name="{ row }">
          <div class="flex flex-col gap-1">
            <span class="text-sm font-semibold text-gray-900 dark:text-white">{{ row.name }}</span>
            <span class="text-xs text-gray-500 dark:text-gray-400">{{ row.certificationTitle }}</span>
          </div>
        </template>
        <template #cell-totalQuestions="{ value }">
          <span class="text-sm font-semibold text-gray-900 dark:text-white">{{ formatCount(value) }}</span>
        </template>
        <template #cell-durationMinutes="{ row }">
          <span class="text-sm text-gray-700 dark:text-gray-200">{{ formatDuration(row.durationMinutes) }}</span>
        </template>
        <template #cell-maxAttempts="{ value }">
          <span class="text-sm text-gray-700 dark:text-gray-200">{{ formatAttempts(value) }}</span>
        </template>
        <template #cell-active="{ row }">
          <span
            class="inline-flex items-center gap-1 rounded-full px-2.5 py-1 text-xs font-medium"
            :class="row.active
              ? 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-200'
              : 'bg-amber-100 text-amber-700 dark:bg-amber-900/40 dark:text-amber-200'"
          >
            <component :is="row.active ? CheckCircleIcon : PauseCircleIcon" class="h-4 w-4" />
            {{ row.active ? t('admin.examTemplates.status.active', 'Active') : t('admin.examTemplates.status.inactive', 'Inactive') }}
          </span>
        </template>
        <template #cell-actions="{ row }">
          <div class="flex items-center gap-2">
            <button
              type="button"
              :title="t('common.view', 'View')"
              class="flex h-8 w-8 items-center justify-center rounded-full border border-slate-200 bg-white text-slate-500 transition hover:border-brand-primary hover:text-brand-primary dark:border-slate-700 dark:bg-slate-800 dark:text-slate-300"
              @click.stop="openDetails(row)"
            >
              <EyeIcon class="h-4 w-4" />
            </button>
            <button
              type="button"
              :title="t('common.edit', 'Edit')"
              class="flex h-8 w-8 items-center justify-center rounded-full border border-slate-200 bg-white text-slate-500 transition hover:border-brand-primary hover:text-brand-primary dark:border-slate-700 dark:bg-slate-800 dark:text-slate-300"
              @click.stop="openEdit(row)"
            >
              <PencilSquareIcon class="h-4 w-4" />
            </button>
            <button
              v-if="!row.active"
              type="button"
              :title="t('admin.examTemplates.actions.activate', 'Activate')"
              class="flex h-8 w-8 items-center justify-center rounded-full border border-emerald-200 bg-white text-emerald-600 transition hover:border-emerald-400 hover:text-emerald-700 dark:border-emerald-900/40 dark:bg-slate-800 dark:text-emerald-300"
              @click.stop="handleActivate(row)"
            >
              <CheckCircleIcon class="h-4 w-4" />
            </button>
            <button
              v-if="row.active"
              type="button"
              :title="t('common.deactivate', 'Deactivate')"
              class="flex h-8 w-8 items-center justify-center rounded-full border border-amber-200 bg-white text-amber-600 transition hover:border-amber-400 hover:text-amber-700 dark:border-amber-900/40 dark:bg-slate-800 dark:text-amber-300"
              @click.stop="handleDeactivate(row)"
            >
              <PowerIcon class="h-4 w-4" />
            </button>
          </div>
        </template>
      </DataTable>
    </section>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref, watch } from 'vue'
import { storeToRefs } from 'pinia'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'
import {
  AdjustmentsHorizontalIcon,
  ArrowPathIcon,
  CheckCircleIcon,
  ClipboardDocumentCheckIcon,
  ClockIcon,
  EyeIcon,
  InformationCircleIcon,
  ListBulletIcon,
  PauseCircleIcon,
  PencilSquareIcon,
  PlusCircleIcon,
  PowerIcon
} from '@heroicons/vue/24/outline'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import DataTable from '@/components/DataTable.vue'
import ActionButton from '@/components/ActionButton.vue'
import FormField from '@/components/FormField.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { useExamTemplatesStore } from '@/stores/examTemplates'
import { useUiStore } from '@/stores/ui'

const router = useRouter()
const { t } = useI18n()
const { showToast } = useToast()

const templatesStore = useExamTemplatesStore()
const uiStore = useUiStore()
const { items: templateItems, loading } = storeToRefs(templatesStore)

const certifications = ref([])
const certificationDetails = reactive({})
const selectedCertificationId = ref('')

const statsSummary = computed(() => templatesStore.stats)
const statsLoading = computed(() => loading.value && !templateItems.value.length)

const certificationOptions = computed(() =>
  certifications.value.map((cert) => ({
    value: cert.id,
    label: `${cert.code} — ${cert.title}`
  }))
)

const currentDomains = computed(
  () => certificationDetails[selectedCertificationId.value]?.domains ?? []
)

const tableColumns = computed(() => [
  { key: 'name', label: t('admin.examTemplates.table.columns.name', 'Template'), sortable: true, width: '28%' },
  { key: 'versionNumber', label: t('admin.examTemplates.table.columns.version', 'Version'), sortable: true, width: '12%' },
  { key: 'totalQuestions', label: t('admin.examTemplates.table.columns.questions', 'Questions'), sortable: true, align: 'center', width: '10%' },
  { key: 'durationMinutes', label: t('admin.examTemplates.table.columns.duration', 'Duration'), sortable: true, align: 'center', width: '12%' },
  { key: 'maxAttempts', label: t('admin.examTemplates.table.columns.attempts', 'Attempts'), sortable: true, align: 'center', width: '12%' },
  { key: 'active', label: t('admin.examTemplates.table.columns.status', 'Status'), sortable: true, width: '14%' },
  { key: 'actions', label: t('admin.examTemplates.table.columns.actions', 'Actions'), sortable: false, width: '120px' }
])

const tableRows = computed(() =>
  templateItems.value.map((item) => ({
    id: item.id,
    name: item.name,
    versionNumber: item.versionNumber,
    totalQuestions: toInteger(item.totalQuestions),
    durationMinutes: toInteger(item.durationMinutes),
    maxAttempts: item.maxAttempts,
    active: Boolean(item.active),
    certificationTitle: item.certificationTitle,
    certificationId: item.certificationId,
    raw: item
  }))
)

watch(selectedCertificationId, async (id) => {
  if (!id) {
    await fetchTemplates('')
    return
  }
  await ensureCertificationDetail(id)
  await fetchTemplates(id)
})

onMounted(async () => {
  await loadCertifications()
  if (!selectedCertificationId.value) {
    await fetchTemplates('')
  }
})

async function loadCertifications() {
  try {
    const response = await api.adminListCertifications({ page: 0, size: 200, sort: 'title,asc' })
    const content = response?.content ?? response?.items ?? response ?? []
    certifications.value = content.map((cert) => ({
      id: cert.id,
      code: cert.code ?? cert.identifier ?? 'CERT',
      title: cert.title ?? cert.name ?? cert.code ?? ''
    }))
    if (!selectedCertificationId.value && certifications.value.length) {
      selectedCertificationId.value = certifications.value[0].id
    }
  } catch (error) {
    console.error('Falha ao carregar certificações', error)
    showToast(t('admin.examTemplates.toast.certificationLoadError', 'Unable to load certifications.'), 'error')
  }
}

async function ensureCertificationDetail(id) {
  if (!id || certificationDetails[id]) {
    return
  }
  try {
    const detail = await api.adminGetCertification(id)
    const domains = Array.isArray(detail?.domains)
      ? detail.domains
          .filter((domain) => domain?.name)
          .map((domain) => ({
            name: domain.name,
            weightPercentage: Number(domain.weightPercentage ?? 0)
          }))
      : []
    certificationDetails[id] = { ...detail, domains }
  } catch (error) {
    console.error('Falha ao carregar detalhes da certificação', error)
    showToast(t('admin.examTemplates.toast.certificationLoadError', 'Unable to load certifications.'), 'error')
  }
}

async function fetchTemplates(certificationId = selectedCertificationId.value) {
  try {
    await templatesStore.fetchTemplates(certificationId || '')
  } catch (error) {
    console.error('Falha ao buscar templates de exame', error)
    showToast(t('admin.examTemplates.toast.loadError', 'Unable to load exam templates.'), 'error')
  }
}

function refresh() {
  fetchTemplates()
}

function openCreate() {
  if (!selectedCertificationId.value) {
    showToast(t('admin.examTemplates.validation.certification', 'Select a certification.'), 'warning')
    return
  }
  router.push({
    name: 'admin-templates-new',
    query: { certificationId: selectedCertificationId.value }
  })
}

function openEdit(row) {
  const id = row?.raw?.id ?? row?.id
  if (!id) {
    return
  }
  router.push({ name: 'admin-templates-edit', params: { id } })
}

function openDetails(row) {
  const id = row?.raw?.id ?? row?.id
  if (!id) {
    return
  }
  router.push({ name: 'admin-templates-view', params: { id } })
}

async function handleActivate(row) {
  const template = row.raw ?? row
  const confirmed = await uiStore.confirm({
    title: t('admin.examTemplates.confirm.activateTitle', 'Activate template?'),
    message: t('admin.examTemplates.confirm.activateMessage', 'This will activate this template and automatically deactivate any other active templates for this certification. Continue?'),
    confirmText: t('admin.examTemplates.confirm.activateConfirm', 'Activate'),
    cancelText: t('common.cancel', 'Cancel')
  })

  if (!confirmed) {
    return
  }

  try {
    await templatesStore.activateTemplate(template.id)
    showToast(t('admin.examTemplates.toast.activated', 'Exam template activated successfully.'), 'success')
    await fetchTemplates(template.certificationId)
  } catch (error) {
    console.error('Failed to activate exam template', error)
    
    // Mapear erros específicos
    let errorMessage = t('admin.examTemplates.toast.activateError', 'Could not activate exam template.')
    
    if (error.response?.data?.message) {
      const backendMessage = error.response.data.message
      // Usar a mensagem do backend diretamente, pois ela já vem traduzida
      errorMessage = backendMessage
    }
    
    showToast(errorMessage, 'error')
  }
}

async function handleDeactivate(row) {
  const template = row.raw ?? row
  const confirmed = await uiStore.confirm({
    title: t('admin.examTemplates.confirm.deactivateTitle', 'Deactivate template?'),
    message: t('admin.examTemplates.confirm.deactivateMessage', 'Deactivate this exam template?'),
    confirmText: t('admin.examTemplates.confirm.deactivateConfirm', 'Deactivate'),
    cancelText: t('common.cancel', 'Cancel')
  })

  if (!confirmed) {
    return
  }

  try {
    await templatesStore.deactivateTemplate(template.id)
    showToast(t('admin.examTemplates.toast.deactivated', 'Exam template deactivated.'), 'success')
    await fetchTemplates(template.certificationId)
  } catch (error) {
    console.error('Falha ao desativar template de exame', error)
    showToast(t('admin.examTemplates.toast.deactivateError', 'Could not deactivate exam template.'), 'error')
  }
}

function toInteger(value) {
  const parsed = Number.parseInt(value, 10)
  if (!Number.isFinite(parsed) || parsed < 0) {
    return 0
  }
  return parsed
}

function formatCount(value) {
  const numeric = toInteger(value)
  return numeric.toLocaleString()
}

function formatDuration(minutes) {
  const numeric = Number(minutes)
  if (!Number.isFinite(numeric) || numeric <= 0) {
    return '—'
  }
  return `${numeric.toLocaleString()} ${t('admin.examTemplates.labels.minutes', 'min')}`
}

function formatAttempts(value) {
  const numeric = Number(value)
  if (!Number.isFinite(numeric) || numeric <= 0) {
    return t('admin.examTemplates.labels.unlimited', 'Unlimited')
  }
  return `${numeric.toLocaleString()} ${t('admin.examTemplates.labels.attempts', 'attempts')}`
}

function formatWeight(value) {
  const numeric = Number(value)
  if (!Number.isFinite(numeric)) {
    return '0%'
  }
  return `${numeric.toLocaleString(undefined, { minimumFractionDigits: 1, maximumFractionDigits: 1 })}%`
}
</script>