<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <div class="border-b border-gray-200 dark:border-gray-700 pb-6">
      <h1 class="text-3xl font-bold text-gray-900 dark:text-gray-100 flex items-center gap-3">
        <AcademicCapIcon class="w-8 h-8 text-brand-primary" />
        {{ t('availableCertifications.title', 'Available Certifications') }}
      </h1>
      <p class="mt-2 text-gray-600 dark:text-gray-400">
        {{ t('availableCertifications.subtitle', 'Certifications available for you to apply.') }}
      </p>
    </div>

    <!-- Loading State -->
    <div v-if="loading" class="grid lg:grid-cols-2 xl:grid-cols-3 gap-6">
      <div v-for="n in 6" :key="n" class="card p-6 animate-pulse">
        <div class="flex items-center gap-4 mb-4">
          <div class="w-12 h-12 bg-gray-200 dark:bg-gray-700 rounded-full"></div>
          <div class="flex-1">
            <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-20 mb-2"></div>
            <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-32"></div>
          </div>
        </div>
        <div class="h-16 bg-gray-200 dark:bg-gray-700 rounded mb-4"></div>
        <div class="flex justify-between items-center">
          <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-16"></div>
          <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24"></div>
        </div>
      </div>
    </div>

    <!-- Available Certifications -->
    <div v-else-if="availableCerts.length > 0" class="grid lg:grid-cols-2 xl:grid-cols-3 gap-6">
      <div v-for="cert in availableCerts" :key="cert.id" 
           class="card p-6 hover:shadow-lg transition-all duration-200 cursor-pointer group"
           @click="viewCertificationDetails(cert)">
        
        <div class="flex items-center gap-4 mb-4">
          <div class="w-12 h-12 rounded-full flex items-center justify-center text-white font-bold"
               :class="getCertificationColor(cert.level)">
            {{ getCertificationInitials(cert.code) }}
          </div>
          <div class="flex-1">
            <h3 class="text-lg font-bold text-gray-900 dark:text-gray-100 group-hover:text-brand-primary transition-colors">
              {{ cert.code }}
            </h3>
            <p class="text-sm text-gray-600 dark:text-gray-400">{{ cert.title }}</p>
          </div>
        </div>
        
        <p class="text-sm text-gray-700 dark:text-gray-300 mb-4 line-clamp-3">{{ cert.description }}</p>
        
        <div class="flex items-center justify-between">
          <span class="text-xs px-2 py-1 rounded-full" 
                :class="getCertificationBadgeClass(cert.level)">
            {{ formatLevel(cert.level) }}
          </span>
          <span class="text-sm text-gray-500">
            {{ t('availableCertifications.passingScore', { score: cert.passingScore }) }}
          </span>
        </div>
      </div>
    </div>

    <!-- Empty State -->
    <EmptyState
      v-else-if="!loading"
      :title="t('availableCertifications.noCertifications', 'No certifications available')"
      :description="t('availableCertifications.noCertificationsDesc', 'No certifications available for application at this time.')"
      icon="academic-cap"
      size="lg"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { AcademicCapIcon } from '@heroicons/vue/24/outline'
import api from '@/services/api'
import { useUiStore } from '@/stores/ui'
import { useAuthStore } from '@/stores/auth'
import EmptyState from '@/components/EmptyState.vue'

const { t } = useI18n()
const router = useRouter()
const ui = useUiStore()
const auth = useAuthStore()

const loading = ref(false)
const availableCerts = ref([])

// Carregar certificações disponíveis (excluindo as já candidatadas)
async function loadCertifications() {
  try {
    loading.value = true
    // Usa o novo endpoint que filtra certificações disponíveis para candidatura
    const response = await api.getAvailableCertificationsForApplication(auth.user.id, { size: 50 })
    availableCerts.value = response.content || response.items || []
  } catch (e) {
    console.error('Failed to load certifications:', e)
    ui.pushToast(t('availableCertifications.loadError', 'Failed to load certifications'), 'error')
  } finally {
    loading.value = false
  }
}

function getCertificationColor(level) {
  const colors = {
    BASIC: 'bg-gray-500',
    FOUNDATIONAL: 'bg-blue-500',
    INTERMEDIATE: 'bg-emerald-500',
    ADVANCED: 'bg-purple-500',
    EXPERT: 'bg-red-500'
  }
  return colors[level] || 'bg-gray-500'
}

function getCertificationBadgeClass(level) {
  const classes = {
    BASIC: 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-400',
    FOUNDATIONAL: 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400',
    INTERMEDIATE: 'bg-emerald-100 text-emerald-800 dark:bg-emerald-900/30 dark:text-emerald-400',
    ADVANCED: 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-400',
    EXPERT: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400'
  }
  return classes[level] || 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-400'
}

function getCertificationInitials(code) {
  return code.split('-').map(part => part[0]).join('').toUpperCase()
}

function formatLevel(level) {
  return t(`certificationLevels.${level.toLowerCase()}`, level.toLowerCase())
}

function viewCertificationDetails(cert) {
  router.push({
    name: 'certification-detail-app',
    params: { id: cert.id }
  })
}

onMounted(() => {
  loadCertifications()
})
</script>
