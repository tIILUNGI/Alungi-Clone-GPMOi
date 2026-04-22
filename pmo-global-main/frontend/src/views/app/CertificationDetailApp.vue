<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Loading State -->
    <div v-if="loading" class="animate-pulse space-y-6">
      <!-- Header skeleton -->
      <div class="card p-8">
        <div class="flex items-start justify-between gap-6">
          <div class="flex-1">
            <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 mb-3"></div>
            <div class="h-8 bg-gray-200 dark:bg-gray-700 rounded w-2/3 mb-3"></div>
            <div class="flex gap-4">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-40"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-32"></div>
            </div>
          </div>
          <div class="h-10 bg-gray-200 dark:bg-gray-700 rounded w-48"></div>
        </div>
      </div>
      
      <!-- Grid skeleton -->
      <div class="grid lg:grid-cols-3 gap-6">
        <div class="lg:col-span-2 space-y-6">
          <div class="card p-6">
            <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 mb-4"></div>
            <div class="space-y-2">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-3/4"></div>
            </div>
          </div>
          <div class="card p-6 h-40 bg-gray-200 dark:bg-gray-700 rounded"></div>
        </div>
        <div class="space-y-6">
          <div class="card p-6 h-48 bg-gray-200 dark:bg-gray-700 rounded"></div>
          <div class="card p-6 h-32 bg-gray-200 dark:bg-gray-700 rounded"></div>
        </div>
      </div>
    </div>

    <!-- Certification Details (APENAS DADOS REAIS DO BACKEND) -->
    <div v-else-if="certification" class="space-y-6">
      <!-- Header compacto e limpo -->
      <div class="card p-8">
        <div class="flex items-start justify-between gap-6">
          <div class="flex-1">
            <div class="flex items-center gap-3 mb-2">
              <span class="text-xs font-semibold px-3 py-1 rounded-full" 
                    :class="getCertificationBadgeClass(certification.level)">
                {{ formatLevel(certification.level) }}
              </span>
              <span class="text-sm text-gray-500 dark:text-gray-400">
                {{ certification.code }}
              </span>
            </div>
            <h1 class="text-3xl font-bold text-gray-900 dark:text-white mb-3">{{ certification.title }}</h1>
            <div class="flex flex-wrap items-center gap-4 text-sm text-gray-600 dark:text-gray-400">
              <div class="flex items-center gap-1">
                <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
                </svg>
                <span>{{ t('certificationDetail.passingScore', 'Passing Score') }}: <strong>{{ certification.passingScore }}%</strong></span>
              </div>
              <div class="flex items-center gap-1">
                <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                </svg>
                <span>{{ t('certificationDetail.validity', 'Valid for') }}: <strong>{{ certification.validityYears }} {{ t('common.years', 'years') }}</strong></span>
              </div>
            </div>
          </div>
          <div class="flex gap-3">
            <ActionButton
              :text="t('certificationDetail.simulator', 'Try Simulator')"
              variant="outline"
              size="md"
              :left-icon="PlayIcon"
              @click="startSimulator"
            />
            <ActionButton
              :text="t('certificationDetail.apply', 'Apply Now')"
              variant="primary"
              size="md"
              :left-icon="PlusIcon"
              @click="applyNow"
            />
          </div>
        </div>
      </div>

      <!-- Main Content Grid -->
      <div class="grid lg:grid-cols-3 gap-6">
        <!-- Left Column - Main Info -->
        <div class="lg:col-span-2 space-y-6">
          <!-- Description -->
          <div class="card p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-3 flex items-center gap-2">
              <svg class="w-5 h-5 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              {{ t('certificationDetail.overview', 'Overview') }}
            </h2>
            <p class="text-gray-700 dark:text-gray-300 leading-relaxed whitespace-pre-line">{{ certification.description }}</p>
          </div>

          <!-- Objectives (se existir no backend) -->
          <div v-if="certification.objectives" class="card p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-3 flex items-center gap-2">
              <svg class="w-5 h-5 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2m-6 9l2 2 4-4" />
              </svg>
              {{ t('certificationDetail.objectives', 'Learning Objectives') }}
            </h2>
            <p class="text-gray-700 dark:text-gray-300 leading-relaxed whitespace-pre-line">{{ certification.objectives }}</p>
          </div>

          <!-- Prerequisites (se existir no backend) -->
          <div v-if="certification.prerequisites" class="card p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-3 flex items-center gap-2">
              <svg class="w-5 h-5 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253" />
              </svg>
              {{ t('certificationDetail.prerequisites', 'Prerequisites') }}
            </h2>
            <p class="text-gray-700 dark:text-gray-300 leading-relaxed whitespace-pre-line">{{ certification.prerequisites }}</p>
          </div>

          <!-- Domains (DADOS REAIS DO BACKEND) -->
          <div v-if="certification.domains && certification.domains.length > 0" class="card p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
              <svg class="w-5 h-5 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2" />
              </svg>
              {{ t('certificationDetail.domains', 'Exam Domains') }}
            </h2>
            <div class="space-y-3">
              <div v-for="(domain, index) in certification.domains" :key="index" 
                   class="flex items-start gap-3 p-4 bg-gray-50 dark:bg-gray-800/50 rounded-lg border border-gray-200 dark:border-gray-700">
                <div class="flex-shrink-0 w-8 h-8 rounded-full bg-brand-primary/10 text-brand-primary flex items-center justify-center font-semibold text-sm">
                  {{ index + 1 }}
                </div>
                <div class="flex-1 min-w-0">
                  <div class="flex items-center justify-between gap-2 mb-1">
                    <h4 class="font-semibold text-gray-900 dark:text-white text-sm">{{ domain.name }}</h4>
                    <span v-if="domain.weightPercentage" class="text-xs font-medium text-brand-primary bg-brand-primary/10 px-2 py-1 rounded">
                      {{ domain.weightPercentage }}%
                    </span>
                  </div>
                  <p v-if="domain.description" class="text-sm text-gray-600 dark:text-gray-400">{{ domain.description }}</p>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- Right Column - Pricing & Info -->
        <div class="space-y-6">
          <!-- Pricing Options -->
          <div v-if="certification.examOnlyPrice || certification.examWithTrainingPrice" class="card p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">
              {{ t('certificationDetail.pricing', 'Pricing Options') }}
            </h2>
            <div class="space-y-3">
              <!-- Course + Exam -->
              <div v-if="certification.examWithTrainingPrice" 
                   class="p-4 bg-brand-primary/5 dark:bg-brand-primary/10 border-2 border-brand-primary/20 rounded-lg">
                <div class="flex items-center justify-between mb-2">
                  <span class="text-sm font-medium text-gray-700 dark:text-gray-300">{{ t('certificationDetail.courseExam', 'Course + Exam') }}</span>
                  <span class="text-lg font-bold text-brand-primary">{{ formatPrice(certification.examWithTrainingPrice) }}</span>
                </div>
                <p class="text-xs text-gray-600 dark:text-gray-400">
                  {{ t('certificationDetail.courseExamDesc', 'Complete training with exam') }}
                </p>
                <div v-if="certification.memberExamWithTrainingPrice" class="mt-2 flex items-center gap-2">
                  <span class="inline-flex items-center rounded-full bg-green-100 dark:bg-green-900/30 px-2 py-0.5 text-xs font-medium text-green-700 dark:text-green-300">
                    {{ t('certificationDetail.memberPrice', 'Member') }}
                  </span>
                  <span class="text-sm font-semibold text-green-600 dark:text-green-400">{{ formatPrice(certification.memberExamWithTrainingPrice) }}</span>
                </div>
              </div>

              <!-- Exam Only -->
              <div v-if="certification.examOnlyPrice" 
                   class="p-4 bg-gray-50 dark:bg-gray-800/50 border-2 border-gray-200 dark:border-gray-700 rounded-lg">
                <div class="flex items-center justify-between mb-2">
                  <span class="text-sm font-medium text-gray-700 dark:text-gray-300">{{ t('certificationDetail.examOnly', 'Exam Only') }}</span>
                  <span class="text-lg font-bold text-gray-900 dark:text-white">{{ formatPrice(certification.examOnlyPrice) }}</span>
                </div>
                <p class="text-xs text-gray-600 dark:text-gray-400">
                  {{ t('certificationDetail.examOnlyDesc', 'For experienced professionals') }}
                </p>
                <div v-if="certification.memberExamOnlyPrice" class="mt-2 flex items-center gap-2">
                  <span class="inline-flex items-center rounded-full bg-green-100 dark:bg-green-900/30 px-2 py-0.5 text-xs font-medium text-green-700 dark:text-green-300">
                    {{ t('certificationDetail.memberPrice', 'Member') }}
                  </span>
                  <span class="text-sm font-semibold text-green-600 dark:text-green-400">{{ formatPrice(certification.memberExamOnlyPrice) }}</span>
                </div>
              </div>
            </div>
          </div>

          <!-- Certification Info -->
          <div class="card p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-4">
              {{ t('certificationDetail.certificationInfo', 'Certification Info') }}
            </h2>
            <div class="space-y-3">
              <div class="flex items-center justify-between text-sm">
                <span class="text-gray-600 dark:text-gray-400">{{ t('certificationDetail.level', 'Level') }}</span>
                <span class="font-medium text-gray-900 dark:text-white">{{ formatLevel(certification.level) }}</span>
              </div>
              <div class="flex items-center justify-between text-sm">
                <span class="text-gray-600 dark:text-gray-400">{{ t('certificationDetail.passingScore', 'Passing Score') }}</span>
                <span class="font-medium text-gray-900 dark:text-white">{{ certification.passingScore }}%</span>
              </div>
              <div class="flex items-center justify-between text-sm">
                <span class="text-gray-600 dark:text-gray-400">{{ t('certificationDetail.validity', 'Validity') }}</span>
                <span class="font-medium text-gray-900 dark:text-white">{{ certification.validityYears }} {{ t('common.years', 'years') }}</span>
              </div>
              <div v-if="certification.launchDate" class="flex items-center justify-between text-sm">
                <span class="text-gray-600 dark:text-gray-400">{{ t('certificationDetail.launchDate', 'Launch Date') }}</span>
                <span class="font-medium text-gray-900 dark:text-white">{{ formatDate(certification.launchDate) }}</span>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Error State -->
    <EmptyState
      v-else-if="!loading"
      :title="t('certificationDetail.notFound', 'Certification not found')"
      :description="t('certificationDetail.notFoundDesc', 'The certification you are looking for does not exist or has been removed.')"
      icon="exclamation-triangle"
      :primary-action="t('certificationDetail.backToList', 'Back to Certifications')"
      @primary-action="$router.push('/app/available-certifications')"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { PlusIcon, PlayIcon } from '@heroicons/vue/24/outline'
import api from '@/services/api'
import { useUiStore } from '@/stores/ui'
import ActionButton from '@/components/ActionButton.vue'
import EmptyState from '@/components/EmptyState.vue'
import { formatDateDisplay } from '@/utils/temporal'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const ui = useUiStore()

const loading = ref(true)
const certification = ref(null)

const formatDate = (value) => formatDateDisplay(value)

// Carregar dados reais do backend usando getCertificationDetail
async function loadCertification() {
  try {
    loading.value = true
    const response = await api.getCertificationDetail(route.params.id)
    certification.value = response
  } catch (error) {
    console.error('Failed to load certification:', error)
    ui.pushToast(t('certificationDetail.loadError', 'Failed to load certification details'), 'error')
  } finally {
    loading.value = false
  }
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

function formatLevel(level) {
  return t(`certificationLevels.${level.toLowerCase()}`, level.toLowerCase())
}

function formatPrice(price) {
  if (!price) return '-'
  return new Intl.NumberFormat('en-US', {
    style: 'currency',
    currency: 'USD'
  }).format(price)
}

function applyNow() {
  router.push({
    name: 'certification-apply',
    query: { certId: certification.value.id }
  })
}

function startSimulator() {
  router.push({
    name: 'simulator',
    query: { certId: certification.value.id }
  })
}

onMounted(() => {
  loadCertification()
})
</script>