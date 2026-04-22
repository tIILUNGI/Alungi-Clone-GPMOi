<template>
  <div class="max-w-7xl mx-auto px-6 py-10">
    <!-- Header -->
    <div class="mb-8">
      <h1 class="text-2xl font-bold text-gray-900 dark:text-white">{{ t('membership.title') }}</h1>
      <p class="mt-1 text-sm text-muted">{{ t('membership.subtitle') }}</p>
    </div>

    <!-- Loading -->
    <div v-if="loading" class="flex justify-center py-16">
      <LoadingSpinner />
    </div>

    <!-- Current Membership Status -->
    <template v-else>
      <!-- Active Membership Banner -->
      <div v-if="membership?.status === 'ACTIVE'" class="mb-8 rounded-2xl border border-green-200 bg-gradient-to-r from-green-50 to-emerald-50 dark:border-green-800 dark:from-green-900/20 dark:to-emerald-900/20 overflow-hidden">
        <div class="p-6">
          <div class="flex items-start gap-4">
            <div class="flex h-12 w-12 items-center justify-center rounded-xl bg-green-100 dark:bg-green-800 flex-shrink-0">
              <svg class="h-6 w-6 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
              </svg>
            </div>
            <div class="flex-1">
              <h3 class="text-lg font-semibold text-green-900 dark:text-green-100">{{ t('membership.activeTitle') }}</h3>
              <p class="mt-1 text-sm text-green-700 dark:text-green-300">
                {{ t('membership.type.' + membership.type) }} · {{ t('membership.validUntil') }}: {{ formatDate(membership.endDate) }}
              </p>
              <p v-if="membership.companyName" class="text-xs text-green-600 dark:text-green-400 mt-1">
                {{ membership.companyName }}
              </p>
            </div>
            <span class="inline-flex items-center rounded-full bg-green-100 px-3 py-1 text-xs font-medium text-green-800 dark:bg-green-800 dark:text-green-100">
              {{ t('membership.status.ACTIVE') }}
            </span>
          </div>
          <!-- Detail cards -->
          <div class="mt-4 pt-4 border-t border-green-200/50 dark:border-green-700/30 grid grid-cols-2 sm:grid-cols-4 gap-4">
            <div v-if="membership.startDate" class="text-center p-3 rounded-lg bg-green-100/50 dark:bg-green-800/20">
              <span class="block text-xs text-green-600/70 dark:text-green-400/70 mb-1">{{ t('membership.memberSince') }}</span>
              <p class="text-sm font-semibold text-green-800 dark:text-green-200">{{ formatDate(membership.startDate) }}</p>
            </div>
            <div class="text-center p-3 rounded-lg bg-green-100/50 dark:bg-green-800/20">
              <span class="block text-xs text-green-600/70 dark:text-green-400/70 mb-1">{{ t('membership.validUntil') }}</span>
              <p class="text-sm font-semibold text-green-800 dark:text-green-200">{{ formatDate(membership.endDate) }}</p>
            </div>
            <div v-if="membership.daysRemaining != null" class="text-center p-3 rounded-lg bg-green-100/50 dark:bg-green-800/20">
              <span class="block text-xs text-green-600/70 dark:text-green-400/70 mb-1">{{ t('membership.remaining') }}</span>
              <p class="text-sm font-semibold text-green-800 dark:text-green-200">{{ t('membership.daysRemaining', { count: membership.daysRemaining }) }}</p>
            </div>
            <div v-if="membership.price" class="text-center p-3 rounded-lg bg-green-100/50 dark:bg-green-800/20">
              <span class="block text-xs text-green-600/70 dark:text-green-400/70 mb-1">{{ t('membership.planPrice') }}</span>
              <p class="text-sm font-semibold text-green-800 dark:text-green-200">${{ Number(membership.price).toFixed(2) }}/{{ t('membership.perYear') }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Pending Membership Banner -->
      <div v-else-if="membership?.status === 'PENDING'" class="mb-8 rounded-2xl border border-amber-200 bg-amber-50 dark:border-amber-800 dark:bg-amber-900/20 p-6">
        <div class="flex items-start gap-4">
          <div class="flex h-12 w-12 items-center justify-center rounded-xl bg-amber-100 dark:bg-amber-800">
            <svg class="h-6 w-6 text-amber-600 dark:text-amber-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <div class="flex-1">
            <h3 class="text-lg font-semibold text-amber-900 dark:text-amber-100">{{ t('membership.pendingTitle') }}</h3>
            <p class="mt-1 text-sm text-amber-700 dark:text-amber-300">{{ t('membership.pendingDescription') }}</p>
            <p class="mt-2 text-sm text-amber-600 dark:text-amber-400">
              {{ t('membership.pendingPlan', { plan: membership.type === 'INDIVIDUAL' ? t('membership.plans.individual.name') : t('membership.plans.corporate.name') }) }}
            </p>
            <button 
              @click="handleCancel" 
              :disabled="cancelLoading"
              class="mt-4 btn btn-sm border border-amber-300 text-amber-700 hover:bg-amber-100 dark:border-amber-600 dark:text-amber-300 dark:hover:bg-amber-800/30"
            >
              <template v-if="cancelLoading">
                <svg class="animate-spin h-4 w-4 mr-1" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" /><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z" /></svg>
              </template>
              {{ t('membership.cancelRequest') }}
            </button>
          </div>
          <span class="inline-flex items-center rounded-full bg-amber-100 px-3 py-1 text-xs font-medium text-amber-800 dark:bg-amber-800 dark:text-amber-100">
            {{ t('membership.status.PENDING') }}
          </span>
        </div>
      </div>

      <!-- Rejected Banner -->
      <div v-else-if="membership?.status === 'REJECTED'" class="mb-8 rounded-2xl border border-red-200 bg-red-50 dark:border-red-800 dark:bg-red-900/20 p-6">
        <div class="flex items-start gap-4">
          <div class="flex h-12 w-12 items-center justify-center rounded-xl bg-red-100 dark:bg-red-800">
            <svg class="h-6 w-6 text-red-600 dark:text-red-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <div class="flex-1">
            <h3 class="text-lg font-semibold text-red-900 dark:text-red-100">{{ t('membership.rejectedTitle') }}</h3>
            <p class="mt-1 text-sm text-red-700 dark:text-red-300">{{ t('membership.rejectedDescription') }}</p>
            <div v-if="membership.rejectionReason" class="mt-2 text-sm text-red-600 dark:text-red-400">
              {{ t('membership.rejectedReason', { reason: membership.rejectionReason }) }}
            </div>
          </div>
          <span class="inline-flex items-center rounded-full bg-red-100 px-3 py-1 text-xs font-medium text-red-800 dark:bg-red-800 dark:text-red-100">
            {{ t('membership.status.REJECTED') }}
          </span>
        </div>
      </div>

      <!-- Expired Banner -->
      <div v-else-if="membership?.status === 'EXPIRED'" class="mb-8 rounded-2xl border border-gray-200 bg-gray-50 dark:border-gray-700 dark:bg-gray-800 p-6">
        <div class="flex items-start gap-4">
          <div class="flex h-12 w-12 items-center justify-center rounded-xl bg-gray-100 dark:bg-gray-700">
            <svg class="h-6 w-6 text-gray-500 dark:text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <div class="flex-1">
            <h3 class="text-lg font-semibold text-gray-900 dark:text-gray-100">{{ t('membership.expiredTitle') }}</h3>
            <p class="mt-1 text-sm text-gray-600 dark:text-gray-400">{{ t('membership.expiredDescription') }}</p>
          </div>
          <span class="inline-flex items-center rounded-full bg-gray-100 px-3 py-1 text-xs font-medium text-gray-700 dark:bg-gray-700 dark:text-gray-300">
            {{ t('membership.status.EXPIRED') }}
          </span>
        </div>
      </div>

      <!-- Plans Section (shown when no active/pending membership) -->
      <div v-if="canSelectPlan">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-6">{{ t('membership.choosePlan') }}</h2>
        
        <div class="grid md:grid-cols-2 gap-6">
          <!-- Individual Plan -->
          <div 
            class="relative rounded-2xl border-2 p-6 transition-all cursor-pointer hover:shadow-lg"
            :class="selectedPlan === 'INDIVIDUAL' 
              ? 'border-brand-primary bg-brand-primary/5 dark:bg-brand-primary/10 shadow-md' 
              : 'border-gray-200 dark:border-gray-700 bg-white dark:bg-gray-800 hover:border-brand-primary/50'"
            @click="selectedPlan = 'INDIVIDUAL'"
          >
            <div class="flex items-start justify-between mb-4">
              <div>
                <h3 class="text-lg font-bold text-gray-900 dark:text-white">{{ t('membership.plans.individual.name') }}</h3>
                <p class="text-sm text-muted mt-1">{{ t('membership.plans.individual.desc') }}</p>
              </div>
              <div class="flex h-6 w-6 items-center justify-center rounded-full border-2" 
                :class="selectedPlan === 'INDIVIDUAL' ? 'border-brand-primary bg-brand-primary' : 'border-gray-300 dark:border-gray-600'">
                <svg v-if="selectedPlan === 'INDIVIDUAL'" class="h-4 w-4 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7" />
                </svg>
              </div>
            </div>
            <div class="mb-4">
              <span class="text-3xl font-bold text-gray-900 dark:text-white">$120</span>
              <span class="text-sm text-muted">/{{ t('membership.perYear') }}</span>
            </div>
            <ul class="space-y-2">
              <li v-for="feature in individualFeatures" :key="feature" class="flex items-center gap-2 text-sm text-gray-600 dark:text-gray-400">
                <svg class="h-4 w-4 text-green-500 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
                </svg>
                {{ feature }}
              </li>
            </ul>
          </div>

          <!-- Corporate Plan -->
          <div 
            class="relative rounded-2xl border-2 p-6 transition-all cursor-pointer hover:shadow-lg"
            :class="selectedPlan === 'CORPORATE' 
              ? 'border-brand-primary bg-brand-primary/5 dark:bg-brand-primary/10 shadow-md' 
              : 'border-gray-200 dark:border-gray-700 bg-white dark:bg-gray-800 hover:border-brand-primary/50'"
            @click="selectedPlan = 'CORPORATE'"
          >
            <div class="absolute -top-3 left-4">
              <span class="inline-flex items-center rounded-full bg-brand-primary px-3 py-0.5 text-xs font-semibold text-white">
                {{ t('membership.popular') }}
              </span>
            </div>
            <div class="flex items-start justify-between mb-4">
              <div>
                <h3 class="text-lg font-bold text-gray-900 dark:text-white">{{ t('membership.plans.corporate.name') }}</h3>
                <p class="text-sm text-muted mt-1">{{ t('membership.plans.corporate.desc') }}</p>
              </div>
              <div class="flex h-6 w-6 items-center justify-center rounded-full border-2" 
                :class="selectedPlan === 'CORPORATE' ? 'border-brand-primary bg-brand-primary' : 'border-gray-300 dark:border-gray-600'">
                <svg v-if="selectedPlan === 'CORPORATE'" class="h-4 w-4 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7" />
                </svg>
              </div>
            </div>
            <div class="mb-4">
              <span class="text-3xl font-bold text-gray-900 dark:text-white">$950</span>
              <span class="text-sm text-muted">/{{ t('membership.perYear') }}</span>
            </div>
            <ul class="space-y-2">
              <li v-for="feature in corporateFeatures" :key="feature" class="flex items-center gap-2 text-sm text-gray-600 dark:text-gray-400">
                <svg class="h-4 w-4 text-green-500 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
                </svg>
                {{ feature }}
              </li>
            </ul>
          </div>
        </div>

        <!-- Corporate Details (shown when corporate selected) -->
        <div v-if="selectedPlan === 'CORPORATE'" class="mt-6 rounded-2xl border border-gray-200 dark:border-gray-700 bg-white dark:bg-gray-800 p-6">
          <h3 class="text-base font-semibold text-gray-900 dark:text-white mb-4">{{ t('membership.companyDetails') }}</h3>
          <div class="grid sm:grid-cols-2 gap-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('membership.companyName') }} *</label>
              <input 
                v-model="companyName" 
                type="text" 
                class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-700 text-gray-900 dark:text-white focus:ring-2 focus:ring-brand-primary/50 focus:border-brand-primary"
                :placeholder="t('membership.companyNamePlaceholder')"
              />
            </div>
          </div>
        </div>

        <!-- Submit Button -->
        <div class="mt-6 flex items-center gap-4">
          <button 
            @click="handleSubmit"
            :disabled="!selectedPlan || submitting || (selectedPlan === 'CORPORATE' && !companyName.trim())"
            class="btn btn-primary px-6 py-2.5"
          >
            <template v-if="submitting">
              <svg class="animate-spin h-4 w-4 mr-2" fill="none" viewBox="0 0 24 24"><circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4" /><path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4z" /></svg>
            </template>
            {{ t('membership.submitRequest') }}
          </button>
          <p class="text-xs text-muted">{{ t('membership.submitNote') }}</p>
        </div>
      </div>

      <!-- How it works -->
      <div class="mt-12 rounded-2xl border border-gray-200 dark:border-gray-700 bg-white dark:bg-gray-800 p-6">
        <h3 class="text-base font-semibold text-gray-900 dark:text-white mb-4">{{ t('membership.howItWorks') }}</h3>
        <div class="grid sm:grid-cols-4 gap-6">
          <div v-for="(step, i) in steps" :key="i" class="text-center">
            <div class="mx-auto mb-3 flex h-10 w-10 items-center justify-center rounded-full bg-brand-primary/10 text-brand-primary font-bold text-sm">
              {{ i + 1 }}
            </div>
            <h4 class="text-sm font-medium text-gray-900 dark:text-white">{{ step.title }}</h4>
            <p class="mt-1 text-xs text-muted">{{ step.description }}</p>
          </div>
        </div>
      </div>

      <!-- Benefits -->
      <div class="mt-8 rounded-2xl border border-gray-200 dark:border-gray-700 bg-white dark:bg-gray-800 p-6">
        <h3 class="text-base font-semibold text-gray-900 dark:text-white mb-4">{{ t('membership.benefits') }}</h3>
        <div class="grid sm:grid-cols-2 gap-4">
          <div v-for="benefit in benefits" :key="benefit" class="flex items-start gap-3">
            <svg class="h-5 w-5 text-brand-primary flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
            </svg>
            <span class="text-sm text-gray-600 dark:text-gray-400">{{ benefit }}</span>
          </div>
        </div>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useMembershipStore } from '../../stores/membership'
import { useAuthStore } from '../../stores/auth'
import { useUiStore } from '../../stores/ui'
import LoadingSpinner from '../../components/LoadingSpinner.vue'
import dayjs from 'dayjs'

const { t } = useI18n()
const membershipStore = useMembershipStore()
const auth = useAuthStore()
const ui = useUiStore()

const selectedPlan = ref(null)
const companyName = ref('')
const submitting = ref(false)
const cancelLoading = ref(false)
const loading = ref(true)
const membership = ref(null)

const canSelectPlan = computed(() => {
  if (!membership.value) return true
  return !['PENDING', 'ACTIVE'].includes(membership.value.status)
})

const individualFeatures = computed(() => [
  t('membership.plans.individual.feature1'),
  t('membership.plans.individual.feature2'),
  t('membership.plans.individual.feature3'),
  t('membership.plans.individual.feature4')
])

const corporateFeatures = computed(() => [
  t('membership.plans.corporate.feature1'),
  t('membership.plans.corporate.feature2'),
  t('membership.plans.corporate.feature3'),
  t('membership.plans.corporate.feature4'),
  t('membership.plans.corporate.feature5')
])

const steps = computed(() => [
  { title: t('membership.step1Title'), description: t('membership.step1Desc') },
  { title: t('membership.step2Title'), description: t('membership.step2Desc') },
  { title: t('membership.step3Title'), description: t('membership.step3Desc') },
  { title: t('membership.step4Title'), description: t('membership.step4Desc') }
])

const benefits = computed(() => [
  t('membership.benefit1'),
  t('membership.benefit2'),
  t('membership.benefit3'),
  t('membership.benefit4'),
  t('membership.benefit5'),
  t('membership.benefit6')
])

function formatDate(date) {
  if (!date) return '-'
  return dayjs(date).format('DD/MM/YYYY')
}

async function handleSubmit() {
  if (!selectedPlan.value) return
  if (selectedPlan.value === 'CORPORATE' && !companyName.value.trim()) return

  const confirmed = await ui.confirm({
    title: t('membership.confirmRequest.title'),
    message: t('membership.confirmRequest.message', {
      plan: selectedPlan.value === 'INDIVIDUAL' ? t('membership.plans.individual.name') : t('membership.plans.corporate.name'),
      price: selectedPlan.value === 'INDIVIDUAL' ? '$120' : '$950'
    }),
    confirmText: t('membership.confirmRequest.confirm'),
    cancelText: t('confirm.cancel'),
    intent: 'success'
  })
  if (!confirmed) return

  submitting.value = true
  try {
    const payload = {
      type: selectedPlan.value,
      companyName: selectedPlan.value === 'CORPORATE' ? companyName.value.trim() : null
    }
    const result = await membershipStore.requestMembership(payload)
    membership.value = result
    // Refresh user profile to get updated membershipType
    await auth.refreshProfile()
  } catch (e) {
    // Error handled by store
  } finally {
    submitting.value = false
  }
}

async function handleCancel() {
  const confirmed = await ui.confirm({
    title: t('membership.cancelConfirm.title'),
    message: t('membership.cancelConfirm.message'),
    confirmText: t('membership.cancelConfirm.confirm'),
    cancelText: t('confirm.cancel'),
    intent: 'danger'
  })
  if (!confirmed) return

  cancelLoading.value = true
  try {
    await membershipStore.cancelMembershipRequest()
    membership.value = null
    await auth.refreshProfile()
  } catch (e) {
    // Error handled by store
  } finally {
    cancelLoading.value = false
  }
}

onMounted(async () => {
  loading.value = true
  try {
    await membershipStore.fetchMyMembership()
    membership.value = membershipStore.myMembership?.currentMembership || null
  } finally {
    loading.value = false
  }
})
</script>
