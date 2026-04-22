<template>
  <div class="card">
    <div class="flex items-center justify-between mb-6">
      <h2 class="text-xl font-semibold text-gray-900 dark:text-white flex items-center gap-2">
        <svg class="w-5 h-5 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6v6m0 0v6m0-6h6m-6 0H6" />
        </svg>
        {{ t('simulator.newSession') }}
      </h2>
      <div class="text-sm text-gray-500 dark:text-gray-400">
        {{ t('simulator.practiceMode') }}
      </div>
    </div>

    <form @submit.prevent="handleSubmit" class="space-y-6">
      <div class="grid gap-6 md:grid-cols-3">
        <!-- Certification Selection -->
        <div>
          <label class="flex items-center gap-2 text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            <span>{{ t('simulator.certification') }} *</span>
            <span v-if="props.preselectedCertId && config.certId" class="inline-flex items-center px-2 py-0.5 rounded-full text-xs font-medium bg-emerald-100 text-emerald-800 dark:bg-emerald-900/30 dark:text-emerald-400">
              <svg class="w-3 h-3 mr-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
              </svg>
              {{ t('common.preselected', 'Pre-selected') }}
            </span>
          </label>
          <select 
            v-model="config.certId" 
            class="input"
            :class="{ 
              'ring-2 ring-emerald-500 dark:ring-emerald-400': props.preselectedCertId && config.certId,
              'border-red-500 dark:border-red-500': loadError
            }"
            required 
            :disabled="loadingCertifications"
          >
            <option value="">
              {{ loadingCertifications ? t('common.loading') : (loadError ? t('common.loadError', 'Error loading certifications') : t('simulator.selectCertification')) }}
            </option>
            <option v-for="cert in certifications" :key="cert.id" :value="cert.id">
              {{ cert.code }} - {{ cert.title }}
            </option>
          </select>
          
          <!-- Retry button se houver erro -->
          <button
            v-if="(!loadingCertifications && certifications.length === 0) || loadError"
            type="button"
            @click="loadCertifications"
            class="mt-2 text-xs text-blue-600 hover:text-blue-700 dark:text-blue-400 dark:hover:text-blue-300 flex items-center gap-1"
          >
            <svg class="w-3 h-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
            </svg>
            {{ t('common.retry', 'Retry') }}
          </button>
        </div>

        <!-- Number of Questions -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('simulator.numberOfQuestions') }} *
          </label>
          <select v-model.number="config.count" class="input" required>
            <option :value="5">5 {{ t('simulator.questions') }}</option>
            <option :value="10">10 {{ t('simulator.questions') }}</option>
          </select>
        </div>

        <!-- Time Limit -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('simulator.timeLimit') }} *
          </label>
          <select v-model.number="config.duration" class="input" required>
            <option :value="10">10 {{ t('simulator.minutes') }}</option>
            <option :value="15">15 {{ t('simulator.minutes') }}</option>
          </select>
        </div>
      </div>

      <!-- Info Box -->
      <div class="bg-blue-50 dark:bg-blue-900/20 border border-blue-200 dark:border-blue-800 rounded-lg p-4">
        <div class="flex items-start gap-3">
          <svg class="w-5 h-5 text-blue-600 dark:text-blue-400 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <div class="text-sm text-blue-800 dark:text-blue-200">
            <p class="font-medium mb-1">{{ t('simulator.practiceInfo') }}</p>
            <ul class="list-disc list-inside space-y-1 ml-2 text-xs">
              <li>{{ t('simulator.practiceInfoItem1') }}</li>
              <li>{{ t('simulator.practiceInfoItem2') }}</li>
              <li>{{ t('simulator.practiceInfoItem3') }}</li>
            </ul>
          </div>
        </div>
      </div>

      <!-- Start Button -->
      <div class="flex justify-end pt-6 border-t border-gray-200 dark:border-gray-700">
        <ActionButton
          :text="t('simulator.startPractice')"
          variant="primary"
          size="lg"
          :left-icon="PlayIcon"
          type="submit"
          :disabled="!config.certId || !config.count || !config.duration || submitting"
          :loading="submitting"
        />
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import { useToast } from '@/composables/useToast'
import ActionButton from '@/components/ActionButton.vue'
import { PlayIcon } from '@heroicons/vue/24/outline'
import api from '@/services/api'

const { t } = useI18n()
const { showToast } = useToast()

// Props
const props = defineProps({
  preselectedCertId: {
    type: String,
    default: null
  }
})

// Emits
const emit = defineEmits(['start'])

// State
const loadingCertifications = ref(true)
const certifications = ref([])
const submitting = ref(false)
const loadError = ref(false)

const config = ref({
  certId: '',
  count: 5,
  duration: 10
})

// Methods
const loadCertifications = async () => {
  loadError.value = false
  try {
    loadingCertifications.value = true
    
    // Adicionar timeout de 10 segundos
    const timeoutPromise = new Promise((_, reject) => 
      setTimeout(() => reject(new Error('Request timeout')), 10000)
    )
    
    const response = await Promise.race([
      api.getActiveCertifications({ size: 100 }),
      timeoutPromise
    ])
    
    certifications.value = response.content || []
  } catch (error) {
    console.error('Error loading certifications:', error)
    loadError.value = true
    showToast(
      error.message === 'Request timeout' 
        ? t('common.requestTimeout', 'Request timed out. Please try again.')
        : t('common.loadError', 'Error loading certifications'), 
      'error'
    )
  } finally {
    loadingCertifications.value = false
  }
}

const handleSubmit = async () => {
  try {
    submitting.value = true
    // Emitir evento com dados de configuração
    // O componente pai é responsável por capturar erros e mostrar mensagens
    await emit('start', { ...config.value })
  } finally {
    // Sempre resetar o estado de submitting, mesmo se houver erro
    submitting.value = false
  }
}

// Watch para aplicar o certId pré-selecionado quando as certificações forem carregadas
watch(
  [() => props.preselectedCertId, certifications],
  ([certId, certs]) => {
    // Só aplicar se:
    // 1. Existe um certId pré-selecionado
    // 2. Existem certificações carregadas
    // 3. Ainda não há certificação selecionada
    // 4. Não está mais carregando
    if (certId && certs.length > 0 && !config.value.certId && !loadingCertifications.value) {
      // Verificar se a certificação existe na lista
      const certExists = certs.some(cert => cert.id === certId)
      
      if (certExists) {
        config.value.certId = certId
        // Mostrar toast informativo
        showToast(t('simulator.certificationPreselected'), 'success')
      }
    }
  },
  { deep: true }
)

// Watcher adicional: quando loading terminar, verificar novamente se há pré-seleção
watch(loadingCertifications, (isLoading, wasLoading) => {
  // Quando terminar de carregar (wasLoading=true, isLoading=false)
  if (wasLoading && !isLoading) {
    // Tentar aplicar pré-seleção novamente
    if (props.preselectedCertId && certifications.value.length > 0 && !config.value.certId) {
      const cert = certifications.value.find(c => c.id === props.preselectedCertId)
      if (cert) {
        config.value.certId = props.preselectedCertId
        showToast(t('simulator.certificationPreselected'), 'success')
      }
    }
  }
})

// Lifecycle
onMounted(() => {
  loadCertifications()
})

// Expose reset method
defineExpose({
  reset: () => {
    config.value = {
      certId: '',
      count: 5,
      duration: 10
    }
  }
})
</script>
