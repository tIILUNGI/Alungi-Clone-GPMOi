<template>
  <form class="space-y-8" @submit.prevent="handleSubmit" novalidate>
    <div
      v-if="formError"
      class="flex items-start gap-3 rounded-lg border border-red-200 bg-red-50 p-4 text-sm text-red-700"
    >
      <ExclamationTriangleIcon class="mt-0.5 h-5 w-5 flex-shrink-0" />
      <span>{{ formError }}</span>
    </div>

    <section class="space-y-6">
      <div class="space-y-2">
        <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.questions.form.identityTitle', 'Question identity') }}
        </h3>
        <p class="text-sm text-gray-500 dark:text-gray-400">
          {{ t('admin.questions.form.identitySubtitle', 'Select the certification context and define the core metadata.') }}
        </p>
      </div>
      <div class="grid gap-6 md:grid-cols-2">
        <FormField
          :label="t('admin.questions.form.certification', 'Certification')"
          :error="fieldErrors.certificationId"
        >
          <select
            v-model="form.certificationId"
            class="input"
            :disabled="certificationLoading"
            :aria-invalid="Boolean(fieldErrors.certificationId)"
          >
            <option value="" disabled>{{ t('admin.questions.form.certificationPlaceholder', 'Select a certification') }}</option>
            <option
              v-for="option in certificationOptions"
              :key="option.value"
              :value="option.value"
            >
              {{ option.label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.questions.form.domain', 'Domain')" :error="fieldErrors.domain" :hint="domainHint">
          <select v-model="form.domain" class="input" :aria-invalid="Boolean(fieldErrors.domain)" :disabled="domainSelectDisabled">
            <option
              v-for="(label, key) in domainOptions"
              :key="key"
              :value="key"
            >
              {{ label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.questions.form.difficulty', 'Difficulty')" :error="fieldErrors.difficulty">
          <select v-model="form.difficulty" class="input" :aria-invalid="Boolean(fieldErrors.difficulty)">
            <option
              v-for="(label, key) in difficultyOptions"
              :key="key"
              :value="key"
            >
              {{ label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.questions.form.type', 'Question type')" :error="fieldErrors.type">
          <select v-model="form.type" class="input" :aria-invalid="Boolean(fieldErrors.type)">
            <option
              v-for="(label, key) in typeOptions"
              :key="key"
              :value="key"
            >
              {{ label }}
            </option>
          </select>
        </FormField>
      </div>
    </section>

    <section class="space-y-6">
      <div class="space-y-2">
        <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.questions.form.contentTitle', 'Content and explanation') }}
        </h3>
        <p class="text-sm text-gray-500 dark:text-gray-400">
          {{ t('admin.questions.form.contentSubtitle', 'Craft clear statements and optional rationales for reviewers.') }}
        </p>
      </div>
      <FormField :label="t('admin.questions.form.statement', 'Question statement')" :error="fieldErrors.content">
        <textarea
          v-model="form.content"
          rows="4"
          class="input resize-y"
          :aria-invalid="Boolean(fieldErrors.content)"
        />
      </FormField>
      <FormField :label="t('admin.questions.form.explanation', 'Explanation for reviewers')">
        <textarea
          v-model="form.explanation"
          rows="3"
          class="input resize-y"
        />
      </FormField>
      <FormField :label="t('admin.questions.form.tags', 'Tags (comma separated)')">
        <input
          v-model="form.tagsText"
          class="input"
          :placeholder="t('admin.questions.form.tagsPlaceholder', 'e.g. agile, governance, scheduling')"
        />
        <template #hint>
          <p class="text-xs text-gray-500 dark:text-gray-400">
            {{ t('admin.questions.form.tagsHint', 'Tags help curators group questions and build targeted exams.') }}
          </p>
        </template>
      </FormField>
    </section>

    <section class="space-y-4">
      <div class="flex flex-col gap-2 sm:flex-row sm:items-center sm:justify-between">
        <div class="flex items-center gap-2">
          <InformationCircleIcon class="w-5 h-5 text-brand-primary" />
          <div>
            <h3 class="text-sm font-semibold text-gray-900 dark:text-white">
              {{ t('admin.questions.form.optionsTitle', 'Answer options') }}
            </h3>
            <p class="text-xs text-gray-500 dark:text-gray-400">
              {{ t('admin.questions.form.optionsSubtitle', 'Mark the correct answers according to the question type.') }}
            </p>
          </div>
        </div>
        <ActionButton
          v-if="form.type !== 'TRUE_FALSE'"
          :text="t('admin.questions.form.addOption', 'Add option')"
          variant="ghost"
          size="xs"
          :left-icon="PlusCircleIcon"
          @click="addOption"
        />
      </div>

      <div v-if="optionErrors.length" class="rounded-lg border border-red-200 bg-red-50 p-4 text-sm text-red-600">
        <ul class="space-y-1 list-disc list-inside">
          <li v-for="(error, idx) in optionErrors" :key="`option-error-${idx}`">{{ error }}</li>
        </ul>
      </div>

      <div class="space-y-3">
        <div
          v-for="(option, index) in form.options"
          :key="`option-${index}`"
          class="rounded-xl border border-slate-200 bg-slate-50 p-4 dark:border-slate-700 dark:bg-slate-800"
        >
          <div class="flex flex-col gap-4 md:flex-row md:items-start md:justify-between">
            <div class="flex items-start gap-3">
              <label class="mt-1 flex items-center gap-2">
                <input
                  v-if="requiresSingleSelection"
                  type="radio"
                  :checked="option.correct"
                  name="single-correct"
                  class="text-brand-primary focus:ring-brand-primary"
                  @change="markSingleCorrect(index)"
                />
                <input
                  v-else
                  type="checkbox"
                  class="rounded text-brand-primary focus:ring-brand-primary"
                  v-model="option.correct"
                />
                <span class="text-xs font-medium uppercase text-gray-500">{{ String.fromCharCode(65 + index) }}</span>
              </label>
              <div class="flex-1 space-y-3">
                <FormField
                  :label="t('admin.questions.form.optionLabel', 'Option text')"
                  :error="optionFieldErrors[index]?.text"
                >
                  <textarea
                    v-model="option.text"
                    rows="2"
                    class="input resize-y"
                    :aria-invalid="Boolean(optionFieldErrors[index]?.text)"
                  />
                </FormField>
                <FormField :label="t('admin.questions.form.optionExplanation', 'Rationale (optional)')">
                  <textarea
                    v-model="option.explanation"
                    rows="2"
                    class="input resize-y"
                  />
                </FormField>
              </div>
            </div>
            <div class="flex items-start justify-end">
              <ActionButton
                v-if="canRemoveOption"
                :text="t('common.remove', 'Remove')"
                variant="danger"
                size="xs"
                :left-icon="TrashIcon"
                @click="removeOption(index)"
              />
            </div>
          </div>
        </div>
      </div>
    </section>

    <div class="flex items-center justify-end gap-3 border-t border-slate-200 pt-6 dark:border-slate-700">
      <ActionButton
        :text="t('common.cancel', 'Cancel')"
        variant="ghost"
        size="sm"
        @click="emitCancel"
      />
      <ActionButton
        :text="submitLabel"
        type="submit"
        variant="primary"
        size="sm"
        :loading="saving"
      />
    </div>
  </form>
</template>

<script setup>
import { computed, reactive, ref, watch, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'
import FormField from '@/components/FormField.vue'
import { useEnumMaps } from '@/services/enumsCache'
import { useQuestionsStore } from '@/stores/questions'
import api from '@/services/api'
import { PlusCircleIcon, TrashIcon, InformationCircleIcon, ExclamationTriangleIcon } from '@heroicons/vue/24/outline'
import { useToast } from '@/composables/useToast'

const props = defineProps({
  question: { type: Object, default: null }
})

const emit = defineEmits(['saved', 'cancel'])

const { t } = useI18n()
const { showToast } = useToast()
const { domainMap, difficultyMap, typeMap } = useEnumMaps()
const questionsStore = useQuestionsStore()

const certificationOptions = ref([])
const certificationLoading = ref(false)
const saving = ref(false)
const formError = ref('')
const originalSnapshot = ref('')

const fieldErrors = reactive({
  certificationId: '',
  domain: '',
  difficulty: '',
  type: '',
  content: ''
})

const optionFieldErrors = reactive([])
const optionErrors = ref([])

const form = reactive(createBlankForm())
resetOptionErrors()

const submitLabel = computed(() => (form.id ? t('common.update', 'Update') : t('common.create', 'Create')))

const selectedCertification = computed(() => certificationOptions.value.find((option) => option.value === form.certificationId) || null)

const domainOptions = computed(() => {
  const selected = selectedCertification.value
  if (selected?.domains?.length) {
    const sortedDomains = [...selected.domains].sort((a, b) => (a.name || '').localeCompare(b.name || '', undefined, { sensitivity: 'base' }))
    const map = {}
    sortedDomains.forEach((domain) => {
      const label = formatCertificationDomainLabel(domain)
      map[domain.name] = label
    })
    if (form.id && form.domain && !map[form.domain]) {
      map[form.domain] = form.domain
    }
    return map
  }
  const fallback = { ...(domainMap.value || {}) }
  if (form.domain && fallback && !fallback[form.domain]) {
    return {
      [form.domain]: form.domain,
      ...fallback
    }
  }
  return fallback
})
const difficultyOptions = computed(() => difficultyMap.value || {})
const typeOptions = computed(() => typeMap.value || {})

const selectedDomainDetails = computed(() => {
  const domains = selectedCertification.value?.domains
  if (!domains || !domains.length || !form.domain) {
    return null
  }
  return domains.find((domain) => domain.name === form.domain) || null
})

const domainHint = computed(() => selectedDomainDetails.value?.description || '')
const domainSelectDisabled = computed(() => certificationLoading.value || !Object.keys(domainOptions.value || {}).length)

const requiresSingleSelection = computed(() => form.type === 'SINGLE_CHOICE' || form.type === 'TRUE_FALSE')
const canRemoveOption = computed(() => form.type !== 'TRUE_FALSE' && form.options.length > 2)

const isDirty = computed(() => snapshotForm() !== originalSnapshot.value)

function createBlankForm() {
  return {
    id: null,
    certificationId: '',
    content: '',
    explanation: '',
    type: 'SINGLE_CHOICE',
    domain: '',
    difficulty: 'MEDIUM',
    options: [
      createOption({ correct: true }),
      createOption()
    ],
    tagsText: ''
  }
}

function createOption(overrides = {}) {
  return {
    text: '',
    correct: false,
    explanation: '',
    ...overrides
  }
}

function resetOptionErrors() {
  optionFieldErrors.splice(0, optionFieldErrors.length)
  form.options.forEach(() => optionFieldErrors.push({ text: '' }))
  optionErrors.value = []
}

function formatCertificationDomainLabel(domain) {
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

function syncDomainWithCertification() {
  const selected = selectedCertification.value
  const availableKeys = selected?.domains?.map((domain) => domain?.name).filter(Boolean) || []

  if (!availableKeys.length) {
    if (!form.id) {
      form.domain = ''
    }
    return
  }

  if (!form.domain) {
    form.domain = availableKeys[0]
    return
  }

  if (!availableKeys.includes(form.domain) && !form.id) {
    form.domain = availableKeys[0]
  }
}

function applyQuestion(value) {
  const base = createBlankForm()
  Object.assign(form, base)
  form.options.splice(0, form.options.length, ...base.options)

  if (!value) {
    form.id = null
    form.tagsText = ''
    resetOptionErrors()
    captureSnapshot()
    return
  }

  form.id = value.id
  form.certificationId = value.certificationId || ''
  form.content = value.content || ''
  form.explanation = value.explanation || ''
  form.type = value.type || 'SINGLE_CHOICE'
  form.domain = value.domain || base.domain
  form.difficulty = value.difficulty || 'MEDIUM'
  const tags = Array.isArray(value.tags)
    ? value.tags
    : value.tags ? Array.from(value.tags) : []
  form.tagsText = tags.join(', ')

  if (Array.isArray(value.options) && value.options.length) {
    form.options.splice(0, form.options.length, ...value.options.map((opt) => ({
      text: opt.text || '',
      correct: Boolean(opt.correct),
      explanation: opt.explanation || ''
    })))
  }

  if (form.type === 'TRUE_FALSE') {
    ensureTrueFalseOptions()
  } else if (requiresSingleSelection.value) {
    normalizeSingleCorrect()
  }

  resetOptionErrors()
  syncDomainWithCertification()
  captureSnapshot()
}

function captureSnapshot() {
  originalSnapshot.value = snapshotForm()
}

function snapshotForm() {
  const payload = buildPayload()
  return JSON.stringify(payload)
}

async function loadCertificationOptions() {
  certificationLoading.value = true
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
    syncDomainWithCertification()
  } catch (error) {
    console.error('Failed to load certification options', error)
  } finally {
    certificationLoading.value = false
  }
}

function addOption() {
  form.options.push(createOption())
  resetOptionErrors()
}

function removeOption(index) {
  if (!canRemoveOption.value) {
    return
  }
  form.options.splice(index, 1)
  resetOptionErrors()
  normalizeSingleCorrect()
}

function markSingleCorrect(index) {
  form.options.forEach((option, idx) => {
    option.correct = idx === index
  })
}

function ensureTrueFalseOptions() {
  if (form.options.length !== 2) {
    form.options.splice(0, form.options.length, createOption({ text: t('common.true', 'True'), correct: true }), createOption({ text: t('common.false', 'False'), correct: false }))
  } else {
    form.options[0].text = form.options[0].text || t('common.true', 'True')
    form.options[1].text = form.options[1].text || t('common.false', 'False')
    if (!form.options.some((option) => option.correct)) {
      form.options[0].correct = true
      form.options[1].correct = false
    } else {
      normalizeSingleCorrect()
    }
  }
  resetOptionErrors()
}

function normalizeSingleCorrect() {
  if (!requiresSingleSelection.value) {
    return
  }
  let marked = false
  form.options.forEach((option) => {
    if (option.correct && !marked) {
      marked = true
    } else {
      option.correct = false
    }
  })
  if (!marked && form.options.length) {
    form.options[0].correct = true
  }
}

function validateForm() {
  formError.value = ''
  Object.keys(fieldErrors).forEach((key) => { fieldErrors[key] = '' })
  resetOptionErrors()

  let valid = true

  if (!form.certificationId) {
    fieldErrors.certificationId = t('admin.questions.validation.certification', 'Select a certification.')
    valid = false
  }
  if (!form.domain) {
    fieldErrors.domain = t('admin.questions.validation.domain', 'Choose a domain.')
    valid = false
  }
  if (!form.difficulty) {
    fieldErrors.difficulty = t('admin.questions.validation.difficulty', 'Choose a difficulty level.')
    valid = false
  }
  if (!form.type) {
    fieldErrors.type = t('admin.questions.validation.type', 'Select a question type.')
    valid = false
  }
  const statement = form.content?.trim() || ''
  if (!statement) {
    fieldErrors.content = t('admin.questions.validation.contentRequired', 'The question statement is required.')
    valid = false
  } else if (statement.length < 10) {
    fieldErrors.content = t('admin.questions.validation.contentLength', 'Write at least 10 characters.')
    valid = false
  }

  const optionValidation = validateOptions()
  valid = valid && optionValidation

  if (!valid) {
    formError.value = t('admin.questions.validation.formError', 'Please review the highlighted fields before saving.')
  }
  return valid
}

function validateOptions() {
  const errors = []
  let correctCount = 0
  form.options.forEach((option, index) => {
    const text = option.text?.trim() || ''
    if (!text) {
      optionFieldErrors[index] = optionFieldErrors[index] || {}
      optionFieldErrors[index].text = t('admin.questions.validation.optionText', 'Each option must have text.')
      errors.push(t('admin.questions.validation.optionMissing', 'All options need a description.'))
    }
    if (option.correct) {
      correctCount += 1
    }
  })

  if (requiresSingleSelection.value && correctCount !== 1) {
    errors.push(t('admin.questions.validation.singleCorrect', 'Single choice questions must have exactly one correct answer.'))
  }
  if (!requiresSingleSelection.value && correctCount === 0) {
    errors.push(t('admin.questions.validation.multipleCorrect', 'Select at least one correct answer.'))
  }
  if (!form.options.length) {
    errors.push(t('admin.questions.validation.optionMinimum', 'Add at least one option.'))
  }

  optionErrors.value = Array.from(new Set(errors))
  return optionErrors.value.length === 0
}

function buildPayload() {
  const tags = form.tagsText
    .split(',')
    .map((tag) => tag.trim())
    .filter(Boolean)

  return {
    certificationId: form.certificationId,
    content: form.content?.trim() || '',
    explanation: form.explanation?.trim() || null,
    type: form.type,
    domain: form.domain,
    difficulty: form.difficulty,
    options: form.options.map((option, index) => ({
      text: option.text?.trim() || '',
      correct: Boolean(option.correct),
      displayOrder: index,
      explanation: option.explanation?.trim() || null
    })),
    tags: tags.length ? Array.from(new Set(tags)) : null
  }
}

async function handleSubmit() {
  if (saving.value) {
    return
  }
  if (!validateForm()) {
    showToast(t('common.validationErrorToast', 'Please fix the highlighted errors before saving.'), 'error')
    return
  }

  saving.value = true
  try {
    const payload = buildPayload()
    if (form.id) {
      await questionsStore.updateQuestion(form.id, payload)
    } else {
      await questionsStore.createQuestion(payload)
    }
    captureSnapshot()
    emit('saved')
  } catch (error) {
    console.error('Failed to save question', error)
    const errorCode = error?.response?.data?.code || error?.response?.data?.message
    if (errorCode === 'question.used_in_exams') {
      formError.value = t(
        'error.question.used_in_exams',
        'Cannot edit this question as it has already been used in exams. To avoid inconsistencies in historical results, please create a new question with your desired changes.'
      )
    } else {
      formError.value = error?.response?.data?.message || t('admin.questions.validation.submitFailed', 'Unable to save the question. Please try again later.')
    }
  } finally {
    saving.value = false
  }
}

function emitCancel() {
  emit('cancel')
}

watch(
  () => props.question,
  (value) => {
    applyQuestion(value)
  },
  { immediate: true }
)

watch(
  () => form.type,
  (value) => {
    if (value === 'TRUE_FALSE') {
      ensureTrueFalseOptions()
    } else if (value === 'SINGLE_CHOICE') {
      normalizeSingleCorrect()
    }
  }
)

watch(
  () => form.certificationId,
  () => {
    syncDomainWithCertification()
  }
)

watch(
  () => JSON.stringify(Object.keys(domainOptions.value || {})),
  () => {
    if (!form.domain || !domainOptions.value?.[form.domain]) {
      syncDomainWithCertification()
    }
  }
)

onMounted(async () => {
  await loadCertificationOptions()
  if (!form.certificationId && certificationOptions.value.length) {
    form.certificationId = certificationOptions.value[0].value
  }
  syncDomainWithCertification()
})

defineExpose({ isDirty })
</script>
