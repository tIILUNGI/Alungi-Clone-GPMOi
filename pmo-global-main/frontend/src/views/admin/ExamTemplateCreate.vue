<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card border-none bg-gradient-to-r from-brand-primary/10 via-brand-primary/5 to-transparent shadow-lg">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 rounded-full bg-white/90 px-3 py-1.5 text-sm font-medium text-brand-primary shadow-sm">
            <SparklesIcon class="h-4 w-4" />
            {{ t('admin.examTemplates.create.badge', 'Blueprint ready') }}
          </span>
          <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
            <ClipboardDocumentCheckIcon class="h-9 w-9 text-brand-primary" />
            {{ t('admin.examTemplates.create.title', 'Create new exam template') }}
          </h1>
          <p class="max-w-2xl text-base text-gray-600 dark:text-gray-300">
            {{ t('admin.examTemplates.create.subtitle', 'Design how the exam will be delivered, its pacing rules and how domains are balanced.') }}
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
      </div>
    </section>

    <ExamTemplateForm
      ref="formRef"
      mode="create"
      :certification-options="certificationOptions"
      :domains="currentDomains"
      :template="initialTemplate"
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
import { ClipboardDocumentCheckIcon, SparklesIcon, ArrowLeftIcon } from '@heroicons/vue/24/outline'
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
const initialTemplate = ref({})

const loading = ref(false)
const saving = ref(false)
let initialized = false

const certificationOptions = computed(() =>
  certifications.value.map((cert) => ({
    value: cert.id,
    label: `${cert.code} — ${cert.title}`
  }))
)

const currentDomains = computed(() => certificationDetails[selectedCertificationId.value]?.domains ?? [])

onMounted(() => {
  loadCertifications()
})

async function loadCertifications() {
  loading.value = true
  try {
    const response = await api.adminListCertifications({ page: 0, size: 200, sort: 'title,asc' })
    const content = response?.content ?? response?.items ?? response ?? []
    certifications.value = content.map((cert) => ({
      id: cert.id,
      code: cert.code ?? cert.identifier ?? 'CERT',
      title: cert.title ?? cert.name ?? cert.code ?? ''
    }))

    if (!initialized) {
      initialized = true
      const requestedId = String(route.query.certificationId || '')
      const fallbackId = certifications.value[0]?.id || ''
      const targetId = requestedId && certifications.value.some((cert) => cert.id === requestedId)
        ? requestedId
        : fallbackId
      if (targetId) {
        selectedCertificationId.value = targetId
        initialTemplate.value = { certificationId: targetId }
        await ensureCertificationDetail(targetId)
      }
    }
  } catch (error) {
    console.error('Falha ao carregar certificações', error)
    showToast(t('admin.examTemplates.toast.certificationLoadError', 'Unable to load certifications.'), 'error')
  } finally {
    loading.value = false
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
  saving.value = true
  try {
    const created = await templatesStore.createTemplate(payload)
    if (created?.id) {
      showToast(t('admin.examTemplates.create.success', 'Exam template created successfully.'), 'success')
      formRef.value?.markPristine?.()
      router.push({ name: 'admin-templates-view', params: { id: created.id } })
      return
    }
    showToast(t('admin.examTemplates.create.errors.generic', 'Could not create the exam template.'), 'error')
  } catch (error) {
    console.error('Falha ao criar template de exame', error)
    
    // Mapear erros específicos do backend para mensagens localizadas
    let errorMessage = t('admin.examTemplates.create.errors.generic')
    
    if (error.response?.data?.message) {
      const backendMessage = error.response.data.message.toLowerCase()
      const status = error.response.status
      
      // Mapear mensagens baseadas no conteúdo da mensagem de erro
      if (backendMessage.includes('certificação não encontrada') || 
          backendMessage.includes('certification not found')) {
        errorMessage = t('admin.examTemplates.create.errors.certificationNotFound')
      } else if (backendMessage.includes('já existe um template ativo') || 
                 backendMessage.includes('active template') || 
                 backendMessage.includes('version already exists')) {
        errorMessage = t('admin.examTemplates.create.errors.versionExists')
      } else if (backendMessage.includes('questões insuficientes') || 
                 backendMessage.includes('insufficient questions')) {
        errorMessage = t('admin.examTemplates.create.errors.insufficientQuestions')
      } else if (status === 404) {
        errorMessage = t('admin.examTemplates.create.errors.certificationNotFound')
      } else if (status === 400) {
        // Para outros erros 400, tentar detectar o tipo baseado na mensagem
        if (backendMessage.includes('versão') || backendMessage.includes('version')) {
          errorMessage = t('admin.examTemplates.create.errors.versionExists')
        } else if (backendMessage.includes('questões') || backendMessage.includes('questions')) {
          errorMessage = t('admin.examTemplates.create.errors.insufficientQuestions')
        }
      }
    } else if (error.response?.status === 404) {
      errorMessage = t('admin.examTemplates.create.errors.certificationNotFound')
    }
    
    showToast(errorMessage, 'error')
  } finally {
    saving.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-templates' })
}

onBeforeRouteLeave(async (to, from, next) => {
  if (saving.value) {
    next(false)
    return
  }
  const formComponent = formRef.value
  if (formComponent?.isDirty) {
    const confirmed = await uiStore.confirm({
      title: t('admin.examTemplates.create.leaveTitle', 'Discard changes?'),
      message: t('admin.examTemplates.create.leaveMessage', 'There are unsaved updates. Leave without saving?'),
      confirmText: t('admin.examTemplates.create.leaveConfirm', 'Discard'),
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
