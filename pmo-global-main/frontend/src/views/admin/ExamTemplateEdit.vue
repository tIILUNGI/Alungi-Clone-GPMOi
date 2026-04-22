<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card border-none bg-gradient-to-r from-amber-100/40 via-orange-50 to-transparent shadow-lg dark:from-amber-500/10 dark:via-amber-400/5">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 rounded-full bg-white/90 px-3 py-1.5 text-sm font-medium text-amber-600 shadow-sm dark:bg-slate-900/80">
            <PencilSquareIcon class="h-4 w-4" />
            {{ t('admin.examTemplates.edit.badge', 'Live configuration') }}
          </span>
          <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
            <ClipboardDocumentCheckIcon class="h-9 w-9 text-brand-primary" />
            {{ t('admin.examTemplates.edit.title', 'Edit exam template') }}
          </h1>
          <p class="max-w-2xl text-base text-gray-600 dark:text-gray-300">
            {{ t('admin.examTemplates.edit.subtitle', 'Adjust rules, pacing and distributions. Changes apply to new exam sessions created afterwards.') }}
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
            :text="t('common.preview', 'View details')"
            variant="primary"
            size="sm"
            :left-icon="EyeIcon"
            @click="goToPreview"
          />
        </div>
      </div>
    </section>

    <ExamTemplateForm
      ref="formRef"
      mode="edit"
      :certification-options="certificationOptions"
      :domains="currentDomains"
      :template="templateData"
      :loading="loading"
      :saving="saving"
      @cancel="goBack"
      @submit="handleSubmit"
      @select-certification="handleCertificationSelection"
    />
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRouter, useRoute, onBeforeRouteLeave } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { ClipboardDocumentCheckIcon, PencilSquareIcon, ArrowLeftIcon, EyeIcon } from '@heroicons/vue/24/outline'
import ActionButton from '@/components/ActionButton.vue'
import ExamTemplateForm from './ExamTemplateForm.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { useExamTemplatesStore } from '@/stores/examTemplates'
import { useUiStore } from '@/stores/ui'

const router = useRouter()
const route = useRoute()
const { t } = useI18n()
const { showToast } = useToast()
const templatesStore = useExamTemplatesStore()
const uiStore = useUiStore()

const formRef = ref(null)
const certifications = ref([])
const certificationDetails = reactive({})
const selectedCertificationId = ref('')
const templateData = ref(null)

const loading = ref(false)
const saving = ref(false)

const certificationOptions = computed(() =>
  certifications.value.map((cert) => ({
    value: cert.id,
    label: `${cert.code} — ${cert.title}`
  }))
)

const currentDomains = computed(() => certificationDetails[selectedCertificationId.value]?.domains ?? [])

onMounted(() => {
  loadCertifications()
  loadTemplate()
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
  } catch (error) {
    console.error('Falha ao carregar certificações', error)
    showToast(t('admin.examTemplates.toast.certificationLoadError', 'Unable to load certifications.'), 'error')
  }
}

async function loadTemplate() {
  const id = String(route.params.id)
  if (!id) {
    goBack()
    return
  }
  loading.value = true
  try {
    const template = await api.getExamTemplate(id)
    if (!template) {
      showToast(t('admin.examTemplates.edit.notFound', 'Exam template not found.'), 'error')
      goBack()
      return
    }
    const normalized = normalizeTemplate(template)
    templateData.value = normalized
    selectedCertificationId.value = normalized.certificationId || ''
    await ensureCertificationDetail(selectedCertificationId.value)
  } catch (error) {
    console.error('Falha ao carregar template de exame', error)
    showToast(t('admin.examTemplates.edit.genericError', 'Could not load the exam template.'), 'error')
    goBack()
  } finally {
    loading.value = false
  }
}

function normalizeTemplate(template) {
  const domainDistribution = template.domainDistribution ?? {}
  const difficultyDistribution = template.difficultyDistribution ?? {}
  return {
    ...template,
    domainDistribution: { ...domainDistribution },
    difficultyDistribution: { ...difficultyDistribution }
  }
}

async function ensureCertificationDetail(id) {
  if (!id || certificationDetails[id]) {
    return
  }
  try {
    const detail = await api.adminGetCertification(id)
    certificationDetails[id] = {
      ...detail,
      domains: Array.isArray(detail?.domains)
        ? detail.domains.map((domain) => ({
            name: domain.name,
            weightPercentage: Number(domain.weightPercentage ?? 0)
          }))
        : []
    }
  } catch (error) {
    console.error('Falha ao carregar detalhes da certificação', error)
    showToast(t('admin.examTemplates.toast.certificationLoadError', 'Unable to load certifications.'), 'error')
  }
}

function handleCertificationSelection(id) {
  selectedCertificationId.value = id
  ensureCertificationDetail(id)
}

async function handleSubmit(payload) {
  const id = String(route.params.id)
  if (!id) {
    return
  }
  saving.value = true
  try {
    const updated = await templatesStore.updateTemplate(id, payload)
    if (updated?.id) {
      showToast(t('admin.examTemplates.edit.success', 'Exam template updated successfully.'), 'success')
      formRef.value?.markPristine?.()
      router.push({ name: 'admin-templates-view', params: { id } })
      return
    }
    showToast(t('admin.examTemplates.edit.genericError', 'Could not update the exam template.'), 'error')
  } catch (error) {
    console.error('Falha ao atualizar template de exame', error)
    showToast(t('admin.examTemplates.edit.genericError', 'Could not update the exam template.'), 'error')
  } finally {
    saving.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-templates' })
}

function goToPreview() {
  const id = String(route.params.id)
  if (!id) {
    return
  }
  router.push({ name: 'admin-templates-view', params: { id } })
}

onBeforeRouteLeave(async (to, from, next) => {
  if (saving.value) {
    next(false)
    return
  }
  const formComponent = formRef.value
  if (formComponent?.isDirty) {
    const confirmed = await uiStore.confirm({
      title: t('admin.examTemplates.edit.leaveTitle', 'Discard changes?'),
      message: t('admin.examTemplates.edit.leaveMessage', 'There are unsaved updates. Leave without saving?'),
      confirmText: t('admin.examTemplates.edit.leaveConfirm', 'Discard'),
      cancelText: t('common.stay', 'Stay')
    })
    if (!confirmed) {
      next(false)
      return
    }
  }
  next()
})
</script>
