<template>
  <form @submit.prevent="handleSubmit" class="space-y-8" novalidate>
    <div
      v-if="formError"
      class="flex items-start gap-3 rounded-lg border border-red-200 bg-red-50 p-4 text-sm text-red-700"
    >
      <ExclamationTriangleIcon class="mt-0.5 h-5 w-5 flex-shrink-0" />
      <span>{{ formError }}</span>
    </div>
    <section class="space-y-6">
      <div>
        <h3 class="text-lg font-semibold text-gray-900">
          {{ t('admin.certifications.form.identityTitle', 'Identity and configuration') }}
        </h3>
        <p class="text-sm text-gray-500">
          {{ t('admin.certifications.form.identitySubtitle', 'Define the core attributes candidates will see first.') }}
        </p>
      </div>
      <div class="grid gap-6 md:grid-cols-2">
        <FormField
          :label="t('admin.certifications.form.code', 'Certification code')"
          :hint="t('admin.certifications.form.codeHint', 'Use uppercase letters, numbers and hyphen')"
          :error="fieldErrors.code"
        >
          <input
            v-model="form.code"
            class="input font-mono"
            :maxlength="20"
            :disabled="Boolean(form.id)"
            autocomplete="off"
            :aria-invalid="Boolean(fieldErrors.code)"
          />
        </FormField>
        <FormField
          :label="t('admin.certifications.form.title', 'Certification title')"
          :hint="t('admin.certifications.form.titleHint', 'Up to 100 characters')"
          :error="fieldErrors.title"
        >
          <input
            v-model="form.title"
            class="input"
            maxlength="100"
            :aria-invalid="Boolean(fieldErrors.title)"
          />
        </FormField>
        <FormField :label="t('admin.certifications.form.level', 'Level')" :error="fieldErrors.level">
          <select v-model="form.level" class="input" :aria-invalid="Boolean(fieldErrors.level)">
            <option v-for="([value, label]) in levelOptions" :key="value" :value="value">{{ label }}</option>
          </select>
        </FormField>
        <FormField
          :label="t('admin.certifications.form.passingScore', 'Passing score')"
          :hint="t('admin.certifications.form.passingScoreHint', 'Between 50 and 100')"
          :error="fieldErrors.passingScore"
        >
          <input
            v-model.number="form.passingScore"
            type="number"
            min="50"
            max="100"
            step="0.5"
            class="input"
            :aria-invalid="Boolean(fieldErrors.passingScore)"
          />
        </FormField>
        <FormField :label="t('admin.certifications.form.validityYears', 'Validity (years)')" :error="fieldErrors.validityYears">
          <input
            v-model.number="form.validityYears"
            type="number"
            min="1"
            max="10"
            class="input"
            :aria-invalid="Boolean(fieldErrors.validityYears)"
          />
        </FormField>
        <FormField :label="t('admin.certifications.form.launchDate', 'Launch date')" :error="fieldErrors.launchDate">
          <input v-model="form.launchDate" type="date" class="input" :aria-invalid="Boolean(fieldErrors.launchDate)" />
        </FormField>
        <FormField :label="t('admin.certifications.form.retirementDate', 'Retirement date')" :error="fieldErrors.retirementDate">
          <input v-model="form.retirementDate" type="date" class="input" :aria-invalid="Boolean(fieldErrors.retirementDate)" />
        </FormField>
      </div>
    </section>

    <section class="space-y-6">
      <div>
        <h3 class="text-lg font-semibold text-gray-900">
          {{ t('admin.certifications.form.contentTitle', 'Content and messaging') }}
        </h3>
        <p class="text-sm text-gray-500">
          {{ t('admin.certifications.form.contentSubtitle', 'Explain objectives and prerequisites to help candidates prepare.') }}
        </p>
      </div>
      <FormField :label="t('admin.certifications.form.description', 'Detailed description')">
        <textarea v-model="form.description" rows="4" class="input resize-y" />
      </FormField>
      <FormField :label="t('admin.certifications.form.objectives', 'Learning objectives')">
        <textarea v-model="form.objectives" rows="3" class="input resize-y" />
      </FormField>
      <FormField :label="t('admin.certifications.form.prerequisites', 'Prerequisites')">
        <textarea v-model="form.prerequisites" rows="3" class="input resize-y" />
      </FormField>
    </section>

    <section class="space-y-4">
      <div class="flex flex-col gap-2 sm:flex-row sm:items-center sm:justify-between">
        <div class="flex items-center gap-2">
          <InformationCircleIcon class="w-5 h-5 text-brand-primary" />
          <div>
            <h3 class="text-sm font-semibold text-gray-900">
              {{ t('admin.certifications.form.domainsTitle', 'Knowledge domains') }}
            </h3>
            <p class="text-xs text-gray-500">
              {{ t('admin.certifications.form.domainsSubtitle', 'Break down the exam coverage across domains.') }}
            </p>
          </div>
        </div>
        <div class="flex items-center gap-3">
          <p class="text-xs" :class="domainWeightClass">
            {{ t('admin.certifications.form.domainsWeight', 'Total coverage: {value}%', { value: domainWeightSum.toFixed(1) }) }}
          </p>
          <ActionButton
            :text="t('admin.certifications.form.addDomain', 'Add domain')"
            variant="ghost"
            size="xs"
            :left-icon="PlusCircleIcon"
            @click="addDomain"
          />
        </div>
      </div>

        <p v-if="domainSummaryError" class="text-sm font-medium text-red-600">
          {{ domainSummaryError }}
        </p>

      <div v-if="form.domains.length" class="space-y-3">
        <div
          v-for="(domain, index) in form.domains"
          :key="`domain-${index}`"
          class="border border-slate-200 rounded-xl bg-slate-50 p-4 space-y-4"
        >
          <div class="grid gap-4 md:grid-cols-3">
              <FormField :label="t('admin.certifications.form.domainName', 'Domain name')" :error="domainErrors[index]?.name">
              <input v-model="domain.name" class="input" :aria-invalid="Boolean(domainErrors[index]?.name)" />
            </FormField>
              <FormField :label="t('admin.certifications.form.domainWeightLabel', 'Weight (%)')" :error="domainErrors[index]?.weight">
              <input
                v-model.number="domain.weightPercentage"
                type="number"
                min="0"
                max="100"
                step="0.5"
                class="input"
                :aria-invalid="Boolean(domainErrors[index]?.weight)"
              />
            </FormField>
            <div class="flex items-end justify-end">
              <ActionButton
                :text="t('common.remove', 'Remove')"
                variant="danger"
                size="xs"
                :left-icon="TrashIcon"
                @click="removeDomain(index)"
              />
            </div>
          </div>
          <FormField :label="t('admin.certifications.form.domainDescription', 'Domain description')">
            <textarea v-model="domain.description" rows="2" class="input resize-y" />
          </FormField>
        </div>
      </div>
      <div v-else class="border border-dashed border-slate-300 rounded-xl p-6 text-center text-sm text-slate-500">
        {{ t('admin.certifications.form.domainsEmpty', 'No domains added yet. Use “Add domain” to start the blueprint.') }}
      </div>
    </section>

    <section class="space-y-6">
      <div>
        <h3 class="text-lg font-semibold text-gray-900">
          {{ t('admin.certifications.form.pricingTitle', 'Pricing') }}
        </h3>
        <p class="text-sm text-gray-500">
          {{ t('admin.certifications.form.pricingSubtitle', 'Configure prices for different purchase flows.') }}
        </p>
      </div>
      <div class="grid gap-6 md:grid-cols-2">
        <FormField :label="t('admin.certifications.form.examOnlyPrice', 'Exam only price')" :error="fieldErrors.examOnlyPrice">
          <input
            v-model.number="form.examOnlyPrice"
            type="number"
            min="0"
            step="0.01"
            class="input"
            :aria-invalid="Boolean(fieldErrors.examOnlyPrice)"
          />
        </FormField>
        <FormField :label="t('admin.certifications.form.examTrainingPrice', 'Exam + training price')" :error="fieldErrors.examWithTrainingPrice">
          <input
            v-model.number="form.examWithTrainingPrice"
            type="number"
            min="0"
            step="0.01"
            class="input"
            :aria-invalid="Boolean(fieldErrors.examWithTrainingPrice)"
          />
        </FormField>
      </div>
      <div class="mt-4">
        <h4 class="text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
          {{ t('admin.certifications.form.memberPricingTitle', 'Member Pricing') }}
        </h4>
        <p class="text-xs text-gray-500 mb-3">
          {{ t('admin.certifications.form.memberPricingSubtitle', 'Special pricing for Academia Ilungi members (Individual or Corporate).') }}
        </p>
        <div class="grid gap-6 md:grid-cols-2">
          <FormField :label="t('admin.certifications.form.memberExamOnlyPrice', 'Member exam only price')" :error="fieldErrors.memberExamOnlyPrice">
            <input
              v-model.number="form.memberExamOnlyPrice"
              type="number"
              min="0"
              step="0.01"
              class="input"
              :aria-invalid="Boolean(fieldErrors.memberExamOnlyPrice)"
            />
          </FormField>
          <FormField :label="t('admin.certifications.form.memberExamTrainingPrice', 'Member exam + training price')" :error="fieldErrors.memberExamWithTrainingPrice">
            <input
              v-model.number="form.memberExamWithTrainingPrice"
              type="number"
              min="0"
              step="0.01"
              class="input"
              :aria-invalid="Boolean(fieldErrors.memberExamWithTrainingPrice)"
            />
          </FormField>
        </div>
      </div>
    </section>

    <section class="space-y-4">
      <h3 class="text-lg font-semibold text-gray-900">
        {{ t('admin.certifications.form.visibilityTitle', 'Availability and visibility') }}
      </h3>
      <div class="grid gap-4 md:grid-cols-3">
        <label class="flex items-start gap-3 rounded-xl border border-slate-200 p-4 bg-white">
          <input type="checkbox" v-model="form.active" class="mt-1 rounded border-slate-300 text-brand-primary focus:ring-brand-primary" />
          <div>
            <p class="text-sm font-semibold text-gray-900">{{ t('admin.certifications.form.active', 'Active') }}</p>
            <p class="text-xs text-gray-500">{{ t('admin.certifications.form.activeHint', 'Inactive certifications stay hidden from the entire catalog.') }}</p>
          </div>
        </label>
        <label class="flex items-start gap-3 rounded-xl border border-slate-200 p-4 bg-white">
          <input type="checkbox" v-model="form.publiclyVisible" class="mt-1 rounded border-slate-300 text-brand-primary focus:ring-brand-primary" />
          <div>
            <p class="text-sm font-semibold text-gray-900">{{ t('admin.certifications.form.publicVisibility', 'Visible to candidates') }}</p>
            <p class="text-xs text-gray-500">{{ t('admin.certifications.form.publicVisibilityHint', 'Controls visibility on the public catalog and landing pages.') }}</p>
          </div>
        </label>
        <label class="flex items-start gap-3 rounded-xl border border-slate-200 p-4 bg-white">
          <input type="checkbox" v-model="form.featured" class="mt-1 rounded border-slate-300 text-brand-primary focus:ring-brand-primary" />
          <div>
            <p class="text-sm font-semibold text-gray-900">{{ t('admin.certifications.form.featured', 'Featured highlight') }}</p>
            <p class="text-xs text-gray-500">{{ t('admin.certifications.form.featuredHint', 'Require the certification to be active and visible.') }}</p>
          </div>
        </label>
      </div>
    </section>

    <div class="flex items-center justify-end gap-3 pt-6 border-t border-slate-200">
      <ActionButton
        :text="t('common.cancel', 'Cancel')"
        variant="ghost"
        size="sm"
        @click="emitCancel"
      />
      <ActionButton
        :text="submitLabel"
        variant="primary"
        type="submit"
        size="sm"
        :loading="saving"
      />
    </div>
  </form>
</template>

<script setup>
import { reactive, ref, computed, watch, nextTick } from 'vue'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'
import FormField from '@/components/FormField.vue'
import { useEnumMaps } from '@/services/enumsCache'
import { useUiStore } from '@/stores/ui'
import i18n from '@/plugins/i18n'
import api from '@/services/api'
import { PlusCircleIcon, TrashIcon, InformationCircleIcon, ExclamationTriangleIcon } from '@heroicons/vue/24/outline'
import { toDayjs } from '@/utils/temporal'

const blank = () => ({
  id: null,
  code: '',
  title: '',
  description: '',
  objectives: '',
  prerequisites: '',
  level: 'BASIC',
  validityYears: 3,
  passingScore: 70,
  domains: [],
  active: true,
  featured: false,
  publiclyVisible: true,
  examOnlyPrice: null,
  examWithTrainingPrice: null,
  memberExamOnlyPrice: null,
  memberExamWithTrainingPrice: null,
  launchDate: null,
  retirementDate: null
})

const props = defineProps({
  item: { type: Object, default: null }
})

const emit = defineEmits(['saved', 'cancel'])

const form = reactive(blank())
const original = ref('')
const saving = ref(false)
const formError = ref('')
const fieldErrors = reactive({
  code: '',
  title: '',
  level: '',
  passingScore: '',
  validityYears: '',
  launchDate: '',
  retirementDate: '',
  examOnlyPrice: '',
  examWithTrainingPrice: '',
  memberExamOnlyPrice: '',
  memberExamWithTrainingPrice: ''
})
const domainErrors = ref([])
const domainSummaryError = ref('')

const { t } = useI18n()
const { levelMap } = useEnumMaps()
const ui = useUiStore()

const LEVEL_ORDER = ['BASIC', 'INTERMEDIATE', 'ADVANCED', 'EXPERT']

const levelOptions = computed(() => LEVEL_ORDER.map(key => [key, levelMap.value?.[key] || key]))

const domainWeightSum = computed(() => form.domains.reduce((sum, domain) => sum + (Number(domain.weightPercentage) || 0), 0))

const domainWeightClass = computed(() => {
  if (domainSummaryError.value) {
    return 'text-red-600'
  }
  const sum = domainWeightSum.value
  if (!sum) {
    return 'text-slate-500'
  }
  return Math.abs(sum - 100) <= 0.5 ? 'text-green-600' : 'text-amber-600'
})

const submitLabel = computed(() => (form.id ? t('common.update', 'Update') : t('common.create', 'Create')))

watch(
  () => props.item,
  (value) => {
    const normalized = normalizeItem(value)
    const base = blank()
    Object.assign(form, base, normalized)
    form.domains = (normalized.domains ?? base.domains).map(domain => ({ ...domain }))
    resetOriginal()
    clearAllErrors()
  },
  { immediate: true }
)

watch(
  () => form.active,
  (value) => {
    if (!value) {
      form.featured = false
      form.publiclyVisible = false
    }
  }
)

watch(
  () => form.featured,
  (value) => {
    if (value) {
      if (!form.active) form.active = true
      if (!form.publiclyVisible) form.publiclyVisible = true
    }
  }
)

watch(
  () => form.publiclyVisible,
  (value) => {
    if (value && !form.active) {
      form.active = true
    }
  }
)

const isDirty = computed(() => snapshot() !== original.value)

defineExpose({ isDirty })

function addDomain() {
  form.domains.push({ name: '', weightPercentage: null, description: '' })
  nextTick(() => {
    validateDomains()
  })
}

function removeDomain(index) {
  form.domains.splice(index, 1)
  nextTick(() => {
    if (domainErrors.value.length || domainSummaryError.value) {
      validateDomains()
    }
  })
}

function emitCancel() {
  emit('cancel')
}

function snapshot() {
  return JSON.stringify({
    ...form,
    domains: form.domains.map(domain => ({
      name: domain.name,
      weightPercentage: domain.weightPercentage,
      description: domain.description
    }))
  })
}

function resetOriginal() {
  original.value = snapshot()
}

function normalizeItem(item) {
  if (!item) {
    return {}
  }
  const base = blank()
  const normalized = {}
  Object.keys(base).forEach((key) => {
    if (key === 'domains') {
      normalized.domains = Array.isArray(item.domains)
        ? item.domains.map(domain => ({
            name: domain?.name ?? '',
            weightPercentage: domain?.weightPercentage != null ? Number(domain.weightPercentage) : null,
            description: domain?.description ?? ''
          }))
        : []
    } else if (key in item) {
      const value = item[key]
      if (key === 'passingScore' || key === 'validityYears') {
        normalized[key] = value != null ? Number(value) : base[key]
      } else if (key === 'examOnlyPrice' || key === 'examWithTrainingPrice' || key === 'memberExamOnlyPrice' || key === 'memberExamWithTrainingPrice') {
        normalized[key] = value != null ? Number(value) : null
      } else if (key === 'active' || key === 'featured' || key === 'publiclyVisible') {
        normalized[key] = value != null ? Boolean(value) : base[key]
      } else {
        normalized[key] = value ?? base[key]
      }
    }
  })
  normalized.id = item.id ?? null
  return normalized
}

function buildPayload() {
  const cleanText = (value) => (value && value.trim() ? value.trim() : null)
  const cleanNumber = (value) => (value !== null && value !== '' && !isNaN(Number(value)) ? Number(value) : null)
  return {
    code: cleanText(form.code) ?? '',
    title: cleanText(form.title) ?? '',
    description: cleanText(form.description),
    objectives: cleanText(form.objectives),
    prerequisites: cleanText(form.prerequisites),
    level: form.level,
    validityYears: Number(form.validityYears),
    passingScore: Number(form.passingScore),
    domains: form.domains
      .filter(domain => domain.name && domain.name.trim())
      .map(domain => ({
        name: domain.name.trim(),
        weightPercentage: cleanNumber(domain.weightPercentage),
        description: cleanText(domain.description)
      })),
    active: Boolean(form.active),
    featured: Boolean(form.featured),
    publiclyVisible: Boolean(form.publiclyVisible),
    examOnlyPrice: cleanNumber(form.examOnlyPrice),
    examWithTrainingPrice: cleanNumber(form.examWithTrainingPrice),
    memberExamOnlyPrice: cleanNumber(form.memberExamOnlyPrice),
    memberExamWithTrainingPrice: cleanNumber(form.memberExamWithTrainingPrice),
    launchDate: form.launchDate || null,
    retirementDate: form.retirementDate || null
  }
}

function extractDetailMessage(value) {
  if (Array.isArray(value)) {
    return value.map((item) => (item != null ? String(item) : '')).join(' ').trim()
  }
  if (value === null || value === undefined) {
    return ''
  }
  return String(value).trim()
}

function ensureDomainErrorSlot(index) {
  while (domainErrors.value.length <= index) {
    domainErrors.value.push({ name: '', weight: '' })
  }
}

function applyServerErrors(details) {
  if (!details || typeof details !== 'object') {
    return false
  }
  let applied = false
  Object.entries(details).forEach(([rawKey, rawValue]) => {
    const message = extractDetailMessage(rawValue)
    if (!message) {
      return
    }
    if (Object.prototype.hasOwnProperty.call(fieldErrors, rawKey)) {
      fieldErrors[rawKey] = message
      applied = true
      return
    }
    const domainMatch = rawKey.match(/^domains\[(\d+)]\.(.+)$/)
    if (domainMatch) {
      const index = Number(domainMatch[1])
      const domainField = domainMatch[2]
      ensureDomainErrorSlot(index)
      if (domainField === 'name') {
        domainErrors.value[index].name = message
      } else if (domainField === 'weightPercentage' || domainField === 'weight') {
        domainErrors.value[index].weight = message
      } else {
        domainErrors.value[index][domainField] = message
      }
      applied = true
      return
    }
    if (rawKey === 'domains') {
      domainSummaryError.value = message
      applied = true
    }
  })
  return applied
}

function resolveErrorMessage(error) {
  const response = error?.response
  if (!response) {
    return t('admin.certifications.validation.networkError', 'We could not reach the server. Check your connection and try again.')
  }
  const data = response.data || {}
  const code = data.code
  if (code) {
    const directKey = `error.${code}`
    const normalizedKey = `error.${String(code).replace(/\./g, '_')}`
    if (i18n.global.te(directKey)) {
      return t(directKey)
    }
    if (i18n.global.te(normalizedKey)) {
      return t(normalizedKey)
    }
  }
  if (typeof data.message === 'string' && data.message.trim()) {
    if (data.message.trim() === 'Request validation failed') {
      return t('admin.certifications.validation.formError', 'Please review the highlighted fields before continuing.')
    }
    return data.message.trim()
  }
  if (response.status >= 500) {
    return t('admin.certifications.validation.serverError', 'An unexpected error occurred. Please try again soon.')
  }
  return t('admin.certifications.validation.submitFailed', 'We could not save the certification. Please review the fields or try again shortly.')
}

async function handleSubmit() {
  if (saving.value) {
    return
  }
  const isValid = validateForm()
  if (!isValid) {
    ui.pushToast(t('common.validationErrorToast', 'Please fix the highlighted errors before saving.'), 'error', 5000, null, { priority: 'high' })
    return
  }
  saving.value = true
  try {
    const payload = buildPayload()
    if (form.id) {
      await api.updateCertification(form.id, payload)
    } else {
      await api.createCertification(payload)
    }
    resetOriginal()
    clearAllErrors()
    emit('saved')
  } catch (error) {
    console.error('Falha ao salvar certificação', error)
    const applied = applyServerErrors(error?.response?.data?.details)
    const message = resolveErrorMessage(error)
    formError.value = applied
      ? t('admin.certifications.validation.formError', 'Please review the highlighted fields before continuing.')
      : message
    ui.pushToast(message, 'error', 5000, null, { priority: 'high' })
  } finally {
    saving.value = false
  }
}

function validateForm() {
  Object.keys(fieldErrors).forEach((key) => {
    fieldErrors[key] = ''
  })
  domainErrors.value = form.domains.map(() => ({ name: '', weight: '' }))
  domainSummaryError.value = ''
  formError.value = ''

  const fieldsToValidate = [
    'code',
    'title',
    'level',
    'passingScore',
    'validityYears',
    'launchDate',
    'retirementDate',
    'examOnlyPrice',
    'examWithTrainingPrice',
    'memberExamOnlyPrice',
    'memberExamWithTrainingPrice'
  ]

  let valid = true
  fieldsToValidate.forEach((field) => {
    if (!validateField(field)) {
      valid = false
    }
  })

  if (!validateDomains()) {
    valid = false
  }

  if (!valid) {
    formError.value = t('admin.certifications.validation.formError', 'Please review the highlighted fields before continuing.')
  }

  return valid
}

function validateField(field) {
  switch (field) {
    case 'code':
      fieldErrors.code = ''
      if (typeof form.code !== 'string') {
        fieldErrors.code = t('admin.certifications.validation.code.required', 'Certification code is required.')
        return false
      }
      let codeValue = form.code.trim().toUpperCase()
      codeValue = codeValue.replace(/[^A-Z0-9-]/g, '')
      if (codeValue !== form.code) {
        form.code = codeValue
      }
      if (!codeValue) {
        fieldErrors.code = t('admin.certifications.validation.code.required', 'Certification code is required.')
        return false
      }
      if (codeValue.length > 20 || !/^[A-Z0-9-]+$/.test(codeValue)) {
        fieldErrors.code = t('admin.certifications.validation.code.format', 'Use up to 20 uppercase characters (letters, numbers or hyphen).')
        return false
      }
      return true
    case 'title':
      fieldErrors.title = ''
      if (typeof form.title !== 'string' || !form.title.trim()) {
        fieldErrors.title = t('admin.certifications.validation.title.required', 'Certification title is required.')
        return false
      }
      const trimmedTitle = form.title.trim()
      if (trimmedTitle.length > 100) {
        fieldErrors.title = t('admin.certifications.validation.title.length', 'Title must have at most 100 characters.')
        return false
      }
      if (trimmedTitle !== form.title) {
        form.title = trimmedTitle
      }
      return true
    case 'level':
      fieldErrors.level = ''
      if (!form.level) {
        fieldErrors.level = t('admin.certifications.validation.level.required', 'Please select a level.')
        return false
      }
      return true
    case 'passingScore':
      fieldErrors.passingScore = ''
      if (form.passingScore === null || form.passingScore === undefined || form.passingScore === '') {
        fieldErrors.passingScore = t('admin.certifications.validation.passingScore.range', 'Passing score must be between 50 and 100%.')
        return false
      }
      if (Number(form.passingScore) < 50 || Number(form.passingScore) > 100) {
        fieldErrors.passingScore = t('admin.certifications.validation.passingScore.range', 'Passing score must be between 50 and 100%.')
        return false
      }
      return true
    case 'validityYears':
      fieldErrors.validityYears = ''
      if (form.validityYears === null || form.validityYears === undefined || form.validityYears === '') {
        fieldErrors.validityYears = t('admin.certifications.validation.validity.range', 'Validity must be between 1 and 10 years.')
        return false
      }
      if (Number(form.validityYears) < 1 || Number(form.validityYears) > 10) {
        fieldErrors.validityYears = t('admin.certifications.validation.validity.range', 'Validity must be between 1 and 10 years.')
        return false
      }
      return true
    case 'launchDate':
    case 'retirementDate':
      return validateDates()
    case 'examOnlyPrice':
      fieldErrors.examOnlyPrice = ''
      if (form.examOnlyPrice !== null && form.examOnlyPrice !== '' && !isNaN(Number(form.examOnlyPrice)) && Number(form.examOnlyPrice) < 0) {
        fieldErrors.examOnlyPrice = t('admin.certifications.validation.prices.negative', 'Values cannot be negative.')
        return false
      }
      return true
    case 'examWithTrainingPrice':
      fieldErrors.examWithTrainingPrice = ''
      if (form.examWithTrainingPrice !== null && form.examWithTrainingPrice !== '' && !isNaN(Number(form.examWithTrainingPrice)) && Number(form.examWithTrainingPrice) < 0) {
        fieldErrors.examWithTrainingPrice = t('admin.certifications.validation.prices.negative', 'Values cannot be negative.')
        return false
      }
      return true
    case 'memberExamOnlyPrice':
      fieldErrors.memberExamOnlyPrice = ''
      if (form.memberExamOnlyPrice !== null && form.memberExamOnlyPrice !== '' && !isNaN(Number(form.memberExamOnlyPrice)) && Number(form.memberExamOnlyPrice) < 0) {
        fieldErrors.memberExamOnlyPrice = t('admin.certifications.validation.prices.negative', 'Values cannot be negative.')
        return false
      }
      return true
    case 'memberExamWithTrainingPrice':
      fieldErrors.memberExamWithTrainingPrice = ''
      if (form.memberExamWithTrainingPrice !== null && form.memberExamWithTrainingPrice !== '' && !isNaN(Number(form.memberExamWithTrainingPrice)) && Number(form.memberExamWithTrainingPrice) < 0) {
        fieldErrors.memberExamWithTrainingPrice = t('admin.certifications.validation.prices.negative', 'Values cannot be negative.')
        return false
      }
      return true
    default:
      return true
  }
}

function validateDates() {
  fieldErrors.launchDate = ''
  fieldErrors.retirementDate = ''
  if (form.launchDate && form.retirementDate) {
    const launch = toDayjs(form.launchDate)
    const retirement = toDayjs(form.retirementDate)
    if (!launch || !retirement) {
      return true
    }
    if (launch.isAfter(retirement)) {
      const message = t('admin.certifications.validation.dates.order', 'Retirement date must be after the launch date.')
      fieldErrors.launchDate = message
      fieldErrors.retirementDate = message
      return false
    }
  }
  return true
}

function validateDomains() {
  if (!form.domains.length) {
    domainErrors.value = []
    domainSummaryError.value = t('admin.certifications.validation.domains.required', 'Add at least one domain with coverage distribution.')
    return false
  }

  const errors = form.domains.map(() => ({ name: '', weight: '' }))
  let valid = true
  let total = 0

  form.domains.forEach((domain, index) => {
    const name = typeof domain.name === 'string' ? domain.name.trim() : ''
    if (!name) {
      errors[index].name = t('admin.certifications.validation.domains.nameRequired', 'Domain name is required.')
      valid = false
    } else {
      if (name !== domain.name) {
        domain.name = name
      }
    }

    const weightValue = domain.weightPercentage
    if (weightValue === null || weightValue === undefined || weightValue === '') {
      errors[index].weight = t('admin.certifications.validation.domains.weightRequired', 'Provide a weight between 0 and 100%.')
      valid = false
    } else if (isNaN(Number(weightValue))) {
      errors[index].weight = t('admin.certifications.validation.domains.weightRequired', 'Provide a weight between 0 and 100%.')
      valid = false
    } else {
      const numericWeight = Number(weightValue)
      if (numericWeight < 0 || numericWeight > 100) {
        errors[index].weight = t('admin.certifications.validation.domains.weightRange', 'Weight must be between 0 and 100%.')
        valid = false
      } else {
        total += numericWeight
      }
    }
  })

  domainErrors.value = errors

  if (!valid) {
    domainSummaryError.value = ''
    return false
  }

  const sumRounded = Math.round(total * 10) / 10
  if (sumRounded < 99.5 || sumRounded > 100.5) {
    domainSummaryError.value = t('admin.certifications.validation.domains.weightSum', 'Domain weights should add up to 100% (currently {value}%).', { value: sumRounded.toFixed(1) })
    return false
  }

  domainSummaryError.value = ''
  return true
}

function clearAllErrors() {
  formError.value = ''
  Object.keys(fieldErrors).forEach((key) => {
    fieldErrors[key] = ''
  })
  domainErrors.value = form.domains.map(() => ({ name: '', weight: '' }))
  domainSummaryError.value = ''
}

watch(() => form.code, () => {
  if (fieldErrors.code) {
    validateField('code')
  }
})

watch(() => form.title, () => {
  if (fieldErrors.title) {
    validateField('title')
  }
})

watch(() => form.level, () => {
  if (fieldErrors.level) {
    validateField('level')
  }
})

watch(() => form.passingScore, () => {
  if (fieldErrors.passingScore) {
    validateField('passingScore')
  }
})

watch(() => form.validityYears, () => {
  if (fieldErrors.validityYears) {
    validateField('validityYears')
  }
})

watch(() => [form.launchDate, form.retirementDate], () => {
  if (fieldErrors.launchDate || fieldErrors.retirementDate) {
    validateDates()
  }
})

watch(() => form.examOnlyPrice, () => {
  if (fieldErrors.examOnlyPrice) {
    validateField('examOnlyPrice')
  }
})

watch(() => form.examWithTrainingPrice, () => {
  if (fieldErrors.examWithTrainingPrice) {
    validateField('examWithTrainingPrice')
  }
})

watch(() => form.domains, () => {
  if (domainErrors.value.length || domainSummaryError.value) {
    validateDomains()
  }
}, { deep: true })
</script>