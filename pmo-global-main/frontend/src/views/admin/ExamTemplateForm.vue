<template>
  <div class="space-y-8">
    <section class="card p-6 lg:p-8">
      <header class="mb-6 flex flex-col gap-3 border-b border-slate-200 pb-4 dark:border-slate-700">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
          {{ mode === 'create' ? t('admin.examTemplates.form.createTitle', 'Template configuration') : t('admin.examTemplates.form.editTitle', 'Update template') }}
        </h2>
        <p class="text-sm text-gray-500 dark:text-gray-400">
          {{ t('admin.examTemplates.form.subtitle', 'Configure how the exam behaves, its distributions and delivery rules.') }}
        </p>
      </header>

      <form class="space-y-6" @submit.prevent="handleSubmit">
        <div class="grid gap-4 md:grid-cols-2">
          <FormField
            :label="t('admin.examTemplates.form.certification', 'Certification')"
            :error="formErrors.certificationId"
          >
            <select
              v-model="form.certificationId"
              class="input"
              :disabled="!allowCertificationChange || saving || loading"
              @change="emitCertificationChange"
            >
              <option value="">
                {{ t('admin.examTemplates.form.certificationPlaceholder', 'Select a certification') }}
              </option>
              <option v-for="option in certificationOptions" :key="option.value" :value="option.value">
                {{ option.label }}
              </option>
            </select>
          </FormField>

          <FormField :label="t('admin.examTemplates.form.name', 'Template name')" :error="formErrors.name">
            <input
              v-model="form.name"
              type="text"
              class="input"
              :placeholder="t('admin.examTemplates.form.namePlaceholder', 'e.g. PMP – standard delivery')"
              :disabled="saving"
            />
          </FormField>

          <FormField :label="t('admin.examTemplates.form.version', 'Version number')" :error="formErrors.versionNumber">
            <input
              v-model="form.versionNumber"
              type="text"
              class="input"
              :placeholder="t('admin.examTemplates.form.versionPlaceholder', 'e.g. v2.1')"
              :disabled="saving"
            />
          </FormField>

          <FormField :label="t('admin.examTemplates.form.maxAttempts', 'Allowed attempts')" :error="formErrors.maxAttempts">
            <input
              v-model.number="form.maxAttempts"
              type="number"
              min="0"
              step="1"
              class="input"
              :placeholder="t('admin.examTemplates.form.maxAttemptsPlaceholder', 'Leave 0 for unlimited')"
              :disabled="saving"
            />
          </FormField>
        </div>

        <FormField :label="t('admin.examTemplates.form.description', 'Description')" :error="formErrors.description">
          <textarea
            v-model="form.description"
            class="input"
            rows="3"
            :placeholder="t('admin.examTemplates.form.descriptionPlaceholder', 'Describe how this template should be used by exam sessions.')"
            :disabled="saving"
          />
        </FormField>

        <div class="grid gap-4 md:grid-cols-2">
          <FormField :label="t('admin.examTemplates.form.totalQuestions', 'Total questions')" :error="formErrors.totalQuestions">
            <input
              v-model.number="form.totalQuestions"
              type="number"
              min="1"
              step="1"
              class="input"
              :disabled="saving"
            />
          </FormField>

          <FormField :label="t('admin.examTemplates.form.duration', 'Duration (minutes)')" :error="formErrors.durationMinutes">
            <input
              v-model.number="form.durationMinutes"
              type="number"
              min="1"
              step="1"
              class="input"
              :disabled="saving"
            />
          </FormField>
        </div>

        <section class="space-y-3 rounded-2xl border border-slate-200 bg-white p-4 dark:border-slate-700 dark:bg-slate-900/40">
          <header class="flex flex-col gap-1 sm:flex-row sm:items-center sm:justify-between">
            <h3 class="text-sm font-semibold text-slate-900 dark:text-slate-100">
              {{ t('admin.examTemplates.form.domainDistributionTitle', 'Domain distribution') }}
            </h3>
            <span
              class="text-xs font-medium"
              :class="domainTotal === form.totalQuestions ? 'text-emerald-600 dark:text-emerald-300' : 'text-red-600 dark:text-red-300'"
            >
              {{ formatTotalLabel(domainTotal) }}
            </span>
          </header>

          <p v-if="!domains.length" class="text-sm text-slate-500 dark:text-slate-400">
            {{ t('admin.examTemplates.form.domainDistributionEmpty', 'Select a certification to view its domains.') }}
          </p>

          <div v-else class="grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
            <div v-for="domain in domains" :key="domain.name" class="space-y-2">
              <label class="text-xs font-semibold uppercase tracking-wide text-slate-500 dark:text-slate-400">
                {{ domain.name }}
              </label>
              <input
                v-model.number="form.domainDistribution[domain.name]"
                type="number"
                min="0"
                step="1"
                class="input"
                :disabled="saving"
              />
            </div>
          </div>

          <p v-if="formErrors.domainDistribution" class="text-xs text-red-600 dark:text-red-300">
            {{ formErrors.domainDistribution }}
          </p>
        </section>

        <section class="space-y-3 rounded-2xl border border-slate-200 bg-white p-4 dark:border-slate-700 dark:bg-slate-900/40">
          <header class="flex flex-col gap-1 sm:flex-row sm:items-center sm:justify-between">
            <h3 class="text-sm font-semibold text-slate-900 dark:text-slate-100">
              {{ t('admin.examTemplates.form.difficultyDistributionTitle', 'Difficulty distribution') }}
            </h3>
            <span
              class="text-xs font-medium"
              :class="difficultyTotal === form.totalQuestions ? 'text-emerald-600 dark:text-emerald-300' : 'text-red-600 dark:text-red-300'"
            >
              {{ formatTotalLabel(difficultyTotal) }}
            </span>
          </header>

          <div class="grid gap-4 sm:grid-cols-3">
            <div v-for="option in difficultyOptions" :key="option.key" class="space-y-2">
              <label class="text-xs font-semibold uppercase tracking-wide text-slate-500 dark:text-slate-400">
                {{ option.label }}
              </label>
              <input
                v-model.number="form.difficultyDistribution[option.key]"
                type="number"
                min="0"
                step="1"
                class="input"
                :disabled="saving"
              />
            </div>
          </div>

          <p v-if="formErrors.difficultyDistribution" class="text-xs text-red-600 dark:text-red-300">
            {{ formErrors.difficultyDistribution }}
          </p>
        </section>

        <section class="grid gap-4 rounded-2xl border border-slate-200 bg-white p-4 dark:border-slate-700 dark:bg-slate-900/40 md:grid-cols-2">
          <label class="flex items-center gap-2 text-sm text-slate-700 dark:text-slate-300">
            <input
              v-model="form.randomizeQuestions"
              type="checkbox"
              class="h-4 w-4 rounded border-slate-300 text-brand-primary focus:ring-brand-primary"
              :disabled="saving"
            />
            <span>{{ t('admin.examTemplates.form.randomizeQuestions', 'Randomize question order') }}</span>
          </label>
          <label class="flex items-center gap-2 text-sm text-slate-700 dark:text-slate-300">
            <input
              v-model="form.randomizeOptions"
              type="checkbox"
              class="h-4 w-4 rounded border-slate-300 text-brand-primary focus:ring-brand-primary"
              :disabled="saving"
            />
            <span>{{ t('admin.examTemplates.form.randomizeOptions', 'Randomize answer options') }}</span>
          </label>
          <label class="flex items-center gap-2 text-sm text-slate-700 dark:text-slate-300">
            <input
              v-model="form.allowReview"
              type="checkbox"
              class="h-4 w-4 rounded border-slate-300 text-brand-primary focus:ring-brand-primary"
              :disabled="saving"
            />
            <span>{{ t('admin.examTemplates.form.allowReview', 'Allow review before submission') }}</span>
          </label>
          <label class="flex items-center gap-2 text-sm text-slate-700 dark:text-slate-300">
            <input
              v-model="form.allowFlagging"
              type="checkbox"
              class="h-4 w-4 rounded border-slate-300 text-brand-primary focus:ring-brand-primary"
              :disabled="saving"
            />
            <span>{{ t('admin.examTemplates.form.allowFlagging', 'Allow flagging') }}</span>
          </label>
        </section>

        <label class="flex items-center gap-2 text-sm text-slate-700 dark:text-slate-300">
          <input
            v-model="form.active"
            type="checkbox"
            class="h-4 w-4 rounded border-slate-300 text-brand-primary focus:ring-brand-primary"
            :disabled="saving"
          />
          <span>{{ t('admin.examTemplates.form.active', 'Set as active template') }}</span>
        </label>

        <div class="flex items-center justify-end gap-3 border-t border-slate-200 pt-6 dark:border-slate-700">
          <ActionButton
            :text="t('common.cancel', 'Cancel')"
            variant="ghost"
            size="sm"
            :disabled="saving"
            @click="emit('cancel')"
          />
          <ActionButton
            :text="mode === 'create' ? t('admin.examTemplates.form.submitCreate', 'Create template') : t('admin.examTemplates.form.submitSave', 'Save changes')"
            variant="primary"
            size="sm"
            :left-icon="mode === 'create' ? PlusCircleIcon : CheckCircleIcon"
            :loading="saving"
            :disabled="saving"
            type="submit"
          />
        </div>
      </form>
    </section>
  </div>
</template>

<script setup>
import { computed, reactive, watch, watchEffect } from 'vue'
import { useI18n } from 'vue-i18n'
import { PlusCircleIcon, CheckCircleIcon } from '@heroicons/vue/24/outline'
import FormField from '@/components/FormField.vue'
import ActionButton from '@/components/ActionButton.vue'
import { useToast } from '@/composables/useToast'

const DEFAULT_TOTAL = 60
const DEFAULT_DURATION = 90

const props = defineProps({
  mode: {
    type: String,
    default: 'create'
  },
  certificationOptions: {
    type: Array,
    default: () => []
  },
  domains: {
    type: Array,
    default: () => []
  },
  template: {
    type: Object,
    default: () => ({})
  },
  loading: {
    type: Boolean,
    default: false
  },
  saving: {
    type: Boolean,
    default: false
  },
  allowCertificationChange: {
    type: Boolean,
    default: true
  }
})

const emit = defineEmits(['submit', 'cancel', 'select-certification'])

const { t } = useI18n()
const { showToast } = useToast()

const difficultyOptions = [
  { key: 'EASY', label: t('admin.examTemplates.form.difficultyEasy', 'Easy') },
  { key: 'MEDIUM', label: t('admin.examTemplates.form.difficultyMedium', 'Medium') },
  { key: 'HARD', label: t('admin.examTemplates.form.difficultyHard', 'Hard') }
]

let originalSnapshot = ''
const form = reactive(createInitialForm())
const formErrors = reactive({})

const domainTotal = computed(() =>
  Object.values(form.domainDistribution).reduce((total, amount) => total + toInteger(amount), 0)
)

const difficultyTotal = computed(() =>
  Object.values(form.difficultyDistribution).reduce((total, amount) => total + toInteger(amount), 0)
)

const isDirty = computed(() => JSON.stringify(form) !== originalSnapshot)

defineExpose({ isDirty, markPristine })

watch(
  () => props.template,
  (template) => {
    if (!template || !Object.keys(template).length) {
      resetForm()
      return
    }
    populateForm(template)
  },
  { immediate: true, deep: true }
)

watch(
  () => props.domains,
  (domains) => {
    if (!domains?.length) {
      form.domainDistribution = {}
      return
    }
    if (!Object.keys(form.domainDistribution).length) {
      form.domainDistribution = buildDomainDistribution(domains, form.totalQuestions)
    } else {
      form.domainDistribution = normalizeDistribution(form.domainDistribution, domains, form.totalQuestions)
    }
  },
  { immediate: true }
)

watch(
  () => form.totalQuestions,
  (newTotal, oldTotal) => {
    if (!Number.isFinite(newTotal) || newTotal <= 0) {
      return
    }
    if (!Number.isFinite(oldTotal) || oldTotal <= 0) {
      adjustDifficultyByRatios(newTotal)
      if (props.domains?.length) {
        form.domainDistribution = buildDomainDistribution(props.domains, newTotal)
      }
      return
    }
    if (props.domains?.length) {
      form.domainDistribution = scaleDomainDistribution(form.domainDistribution, props.domains, newTotal)
    }
    adjustDifficultyByRatios(newTotal)
  }
)

watchEffect(() => {
  if (!form.certificationId && props.template?.certificationId) {
    form.certificationId = props.template.certificationId
  }
})

function createInitialForm(templateOverride = null) {
  const template = templateOverride != null ? templateOverride : props.template || {}
  const base = {
    certificationId: template.certificationId || '',
    name: template.name || '',
    versionNumber: template.versionNumber || '',
    description: template.description || '',
    totalQuestions: toInteger(template.totalQuestions) || DEFAULT_TOTAL,
    durationMinutes: toInteger(template.durationMinutes) || DEFAULT_DURATION,
    domainDistribution: { ...template.domainDistribution } || {},
    difficultyDistribution: buildDifficultyDistribution(template.difficultyDistribution, template.totalQuestions || DEFAULT_TOTAL),
    randomizeQuestions: template.randomizeQuestions !== undefined ? Boolean(template.randomizeQuestions) : true,
    randomizeOptions: template.randomizeOptions !== undefined ? Boolean(template.randomizeOptions) : true,
    allowReview: template.allowReview !== undefined ? Boolean(template.allowReview) : true,
    allowFlagging: template.allowFlagging !== undefined ? Boolean(template.allowFlagging) : true,
    maxAttempts: template.maxAttempts ?? 0,
    active: template.active !== undefined ? Boolean(template.active) : true
  }
  originalSnapshot = JSON.stringify(base)
  return base
}

function populateForm(template) {
  const next = createInitialForm(template)
  Object.assign(form, next)
  if (props.domains?.length) {
    form.domainDistribution = normalizeDistribution(next.domainDistribution, props.domains, form.totalQuestions)
  }
  originalSnapshot = JSON.stringify(form)
}

function resetForm() {
  Object.assign(form, createInitialForm())
  originalSnapshot = JSON.stringify(form)
}

function emitCertificationChange(event) {
  emit('select-certification', event.target.value)
}

function adjustDifficultyByRatios(total) {
  const existing = form.difficultyDistribution
  const sum = Object.values(existing).reduce((acc, value) => acc + toInteger(value), 0)
  if (!sum) {
    form.difficultyDistribution = buildDifficultyDistribution(existing, total)
    return
  }
  const ratios = Object.fromEntries(
    Object.entries(existing).map(([key, value]) => [key, sum ? toInteger(value) / sum : 0])
  )
  const scaled = Object.fromEntries(
    Object.entries(ratios).map(([key, ratio]) => [key, Math.round(total * ratio)])
  )
  form.difficultyDistribution = balanceDistribution(scaled, total)
}

function buildDifficultyDistribution(existing = {}, total = DEFAULT_TOTAL) {
  const base = {
    EASY: 0,
    MEDIUM: 0,
    HARD: 0
  }
  const sumExisting = Object.values(existing || {}).reduce((acc, value) => acc + Number(value || 0), 0)
  if (sumExisting > 0) {
    const sanitized = Object.fromEntries(
      Object.entries(base).map(([key]) => [key, toInteger(existing[key])])
    )
    return balanceDistribution(sanitized, total)
  }
  const ratios = { EASY: 0.3, MEDIUM: 0.5, HARD: 0.2 }
  const initial = Object.fromEntries(
    Object.entries(ratios).map(([key, ratio]) => [key, Math.round(total * ratio)])
  )
  return balanceDistribution(initial, total)
}

function buildDomainDistribution(domains, total) {
  if (!domains?.length) {
    return {}
  }
  const initial = domains.reduce((acc, domain) => {
    const weight = Number(domain.weightPercentage ?? 0) / 100
    acc[domain.name] = Math.round(total * weight)
    return acc
  }, {})
  return balanceDistribution(initial, total)
}

function normalizeDistribution(distribution = {}, domains = [], total) {
  const result = {}
  domains.forEach((domain) => {
    result[domain.name] = toInteger(distribution[domain.name])
  })
  return balanceDistribution(result, total)
}

function scaleDomainDistribution(distribution = {}, domains = [], total) {
  if (!domains.length) {
    return {}
  }
  const currentTotal = Object.values(distribution).reduce((acc, value) => acc + toInteger(value), 0)
  if (!currentTotal) {
    return buildDomainDistribution(domains, total)
  }
  const scaled = {}
  domains.forEach((domain) => {
    const value = toInteger(distribution[domain.name])
    const ratio = currentTotal ? value / currentTotal : 0
    scaled[domain.name] = Math.round(total * ratio)
  })
  return balanceDistribution(scaled, total)
}

function balanceDistribution(distribution, total) {
  const entries = Object.entries(distribution)
  if (!entries.length) {
    return distribution
  }
  let sum = entries.reduce((acc, [, value]) => acc + toInteger(value), 0)
  const diff = total - sum
  if (diff === 0) {
    return Object.fromEntries(entries.map(([key, value]) => [key, Math.max(0, toInteger(value))]))
  }
  const sorted = entries.slice().sort((a, b) => toInteger(a[1]) - toInteger(b[1]))
  const targetKey = diff > 0 ? sorted[sorted.length - 1][0] : sorted[0][0]
  const result = Object.fromEntries(
    entries.map(([key, value]) => [key, Math.max(0, toInteger(value) + (key === targetKey ? diff : 0))])
  )
  sum = Object.values(result).reduce((acc, value) => acc + toInteger(value), 0)
  if (sum !== total) {
    const lastKey = entries[entries.length - 1][0]
    result[lastKey] = Math.max(0, result[lastKey] + (total - sum))
  }
  return result
}

function toInteger(value) {
  const parsed = Number.parseInt(value, 10)
  if (!Number.isFinite(parsed)) {
    return 0
  }
  return parsed
}

function formatTotalLabel(value) {
  return t('admin.examTemplates.form.totalLabel', '{value} questions mapped', {
    value: value.toLocaleString()
  })
}

function validateForm() {
  Object.keys(formErrors).forEach((key) => delete formErrors[key])

  if (!form.certificationId) {
    formErrors.certificationId = t('admin.examTemplates.validation.certification', 'Select a certification')
  }
  if (!form.name?.trim()) {
    formErrors.name = t('admin.examTemplates.validation.name', 'Name is required')
  }
  if (!form.versionNumber?.trim()) {
    formErrors.versionNumber = t('admin.examTemplates.validation.version', 'Version is required')
  }
  if (!Number.isFinite(toInteger(form.totalQuestions)) || toInteger(form.totalQuestions) <= 0) {
    formErrors.totalQuestions = t('admin.examTemplates.validation.totalQuestions', 'Total questions must be greater than zero')
  }
  if (!Number.isFinite(toInteger(form.durationMinutes)) || toInteger(form.durationMinutes) <= 0) {
    formErrors.durationMinutes = t('admin.examTemplates.validation.durationMinutes', 'Duration must be greater than zero')
  }
  if (Number(form.maxAttempts) < 0) {
    formErrors.maxAttempts = t('admin.examTemplates.validation.maxAttempts', 'Attempts must be zero or greater')
  }
  if (props.domains?.length && domainTotal.value !== toInteger(form.totalQuestions)) {
    formErrors.domainDistribution = t('admin.examTemplates.validation.domainDistribution', 'Domain distribution must match the total of questions')
  }
  if (difficultyTotal.value !== toInteger(form.totalQuestions)) {
    formErrors.difficultyDistribution = t('admin.examTemplates.validation.difficultyDistribution', 'Difficulty distribution must match the total of questions')
  }

  return !Object.keys(formErrors).length
}

function sanitizePayload() {
  const totalQuestions = toInteger(form.totalQuestions)
  return {
    certificationId: form.certificationId,
    name: form.name?.trim(),
    versionNumber: form.versionNumber?.trim(),
    description: form.description?.trim() || '',
    totalQuestions,
    durationMinutes: toInteger(form.durationMinutes),
    domainDistribution: Object.fromEntries(
      Object.entries(form.domainDistribution).map(([key, value]) => [key, toInteger(value)])
    ),
    difficultyDistribution: Object.fromEntries(
      Object.entries(form.difficultyDistribution).map(([key, value]) => [key, toInteger(value)])
    ),
    randomizeQuestions: Boolean(form.randomizeQuestions),
    randomizeOptions: Boolean(form.randomizeOptions),
    allowReview: Boolean(form.allowReview),
    allowFlagging: Boolean(form.allowFlagging),
    maxAttempts: Math.max(0, toInteger(form.maxAttempts)),
    active: Boolean(form.active)
  }
}

function markPristine() {
  originalSnapshot = JSON.stringify(form)
}

function handleSubmit() {
  if (!validateForm()) {
    showToast(t('common.validationErrorToast', 'Please fix the highlighted errors before saving.'), 'error')
    return
  }
  emit('submit', sanitizePayload())
}
</script>
