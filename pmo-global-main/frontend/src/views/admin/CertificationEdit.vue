<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card bg-gradient-to-r from-brand-primary/15 via-brand-primary/10 to-transparent border-none shadow-xl">
      <div class="px-8 py-10 flex flex-col lg:flex-row lg:items-center lg:justify-between gap-6">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 px-3 py-1.5 bg-white/90 backdrop-blur-sm rounded-full text-sm font-medium text-brand-primary">
            <PencilSquareIcon class="w-4 h-4" />
            {{ t('admin.certifications.edit.badge', 'Editing certification') }}
          </span>
          <div class="flex flex-wrap items-center gap-3">
            <h1 class="text-3xl lg:text-4xl font-bold text-gray-900 flex items-center gap-3">
              <AcademicCapIcon class="w-9 h-9 text-brand-primary" />
              {{ t('admin.certifications.edit.title', 'Update certification details') }}
            </h1>
            <span
              v-if="formItem"
              class="px-3 py-1 text-xs font-semibold uppercase tracking-wide rounded-full bg-white/80 text-gray-700 border border-white/60 backdrop-blur-sm"
            >
              {{ formItem.code }}
            </span>
          </div>
          <p class="text-base text-gray-600 max-w-2xl">
            {{ t('admin.certifications.edit.subtitle', 'Keep candidate information current, ensure pricing is aligned, and toggle visibility when the certification is ready.') }}
          </p>
          <div v-if="formItem" class="inline-flex items-center gap-2 text-sm font-medium px-3 py-1 rounded-full" :class="statusChipClass">
            <CheckCircleIcon v-if="formItem.active" class="w-4 h-4" />
            <PauseCircleIcon v-else class="w-4 h-4" />
            <span>{{ formItem.active ? t('common.active', 'Active') : t('common.inactive', 'Inactive') }}</span>
          </div>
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
            v-if="id"
            :text="t('common.preview', 'Preview')"
            variant="secondary"
            size="sm"
            :left-icon="EyeIcon"
            @click="goPreview"
          />
        </div>
      </div>
    </section>

    <div v-if="loading" class="grid gap-8 lg:grid-cols-[2fr,1fr]">
      <div class="card p-8 space-y-4 animate-pulse">
        <div class="h-6 bg-slate-200 rounded w-64"></div>
        <div class="h-4 bg-slate-200 rounded w-full"></div>
        <div class="h-4 bg-slate-200 rounded w-full"></div>
        <div class="h-4 bg-slate-200 rounded w-2/3"></div>
      </div>
      <div class="space-y-6">
        <div class="card p-6 h-48 animate-pulse"></div>
        <div class="card p-6 h-48 animate-pulse"></div>
      </div>
    </div>

    <div v-else class="grid gap-8 lg:grid-cols-[2fr,1fr]">
      <section class="card p-8 space-y-8">
        <header class="flex flex-col md:flex-row md:items-center md:justify-between gap-4">
          <div>
            <h2 class="text-xl font-semibold text-gray-900">
              {{ t('admin.certifications.edit.formTitle', 'Certification profile') }}
            </h2>
            <p class="text-sm text-gray-500">
              {{ t('admin.certifications.edit.formSubtitle', 'Adjust attributes, pricing, domains and availability in a single place.') }}
            </p>
          </div>
          <span v-if="formItem?.updatedAt" class="text-xs text-gray-500">
            {{ t('common.lastUpdated', 'Last updated') }}: {{ formatDate(formItem.updatedAt) }}
          </span>
        </header>

        <CertificationsForm
          ref="formRef"
          v-if="loaded"
          :item="formItem"
          @saved="onSaved"
          @cancel="goBack"
        />
        <div v-else class="text-sm text-slate-500">
          {{ t('admin.certifications.edit.loading', 'Loading certification data...') }}
        </div>
      </section>

      <aside v-if="formItem" class="space-y-6">
        <section class="card p-6 space-y-3">
          <h3 class="text-lg font-semibold text-gray-900 flex items-center gap-2">
            <ShieldCheckIcon class="w-5 h-5 text-brand-primary" />
            {{ t('admin.certifications.edit.statusTitle', 'Publication status') }}
          </h3>
          <div class="flex items-center justify-between text-sm text-gray-600">
            <span class="flex items-center gap-2">
              <EyeIcon class="w-4 h-4" /> {{ t('admin.certifications.edit.visibility', 'Visible to candidates') }}
            </span>
            <span class="font-medium" :class="formItem.publiclyVisible ? 'text-green-600' : 'text-gray-500'">
              {{ formItem.publiclyVisible ? t('common.yes', 'Yes') : t('common.no', 'No') }}
            </span>
          </div>
          <div class="flex items-center justify-between text-sm text-gray-600">
            <span class="flex items-center gap-2">
              <StarIcon class="w-4 h-4" /> {{ t('admin.certifications.edit.featured', 'Featured in catalog') }}
            </span>
            <span class="font-medium" :class="formItem.featured ? 'text-purple-600' : 'text-gray-500'">
              {{ formItem.featured ? t('common.yes', 'Yes') : t('common.no', 'No') }}
            </span>
          </div>
        </section>

        <section class="card p-6 space-y-3">
          <h3 class="text-lg font-semibold text-gray-900 flex items-center gap-2">
            <CalendarDaysIcon class="w-5 h-5 text-brand-primary" />
            {{ t('admin.certifications.edit.timelineTitle', 'Availability timeline') }}
          </h3>
          <div class="space-y-2 text-sm text-gray-600">
            <div class="flex items-center justify-between">
              <span class="flex items-center gap-2">
                <PlayIcon class="w-4 h-4" /> {{ t('admin.certifications.edit.launch', 'Launch date') }}
              </span>
              <span class="font-medium text-gray-900">{{ formatDate(formItem.launchDate) }}</span>
            </div>
            <div class="flex items-center justify-between">
              <span class="flex items-center gap-2">
                <StopIcon class="w-4 h-4" /> {{ t('admin.certifications.edit.retirement', 'Retirement date') }}
              </span>
              <span class="font-medium text-gray-900">{{ formatDate(formItem.retirementDate) }}</span>
            </div>
          </div>
        </section>

        <section class="card p-6 space-y-3">
          <h3 class="text-lg font-semibold text-gray-900 flex items-center gap-2">
            <CurrencyDollarIcon class="w-5 h-5 text-brand-primary" />
            {{ t('admin.certifications.edit.pricingTitle', 'Pricing overview') }}
          </h3>
          <div class="text-sm text-gray-600 space-y-2">
            <div class="flex items-center justify-between">
              <span>{{ t('admin.certifications.edit.examOnlyPrice', 'Exam only') }}</span>
              <span class="font-medium text-gray-900">{{ formatPrice(formItem.examOnlyPrice) }}</span>
            </div>
            <div class="flex items-center justify-between">
              <span>{{ t('admin.certifications.edit.examTrainingPrice', 'Exam + training') }}</span>
              <span class="font-medium text-gray-900">{{ formatPrice(formItem.examWithTrainingPrice) }}</span>
            </div>
          </div>
        </section>
      </aside>
    </div>
  </div>
</template>
<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter, onBeforeRouteLeave } from 'vue-router'
import { useI18n } from 'vue-i18n'
import CertificationsForm from './CertificationsForm.vue'
import ActionButton from '@/components/ActionButton.vue'
import Breadcrumb from '@/components/Breadcrumb.vue'
import api from '@/services/api'
import { useUiStore } from '@/stores/ui'
import { useCertificationsStore } from '@/stores/certifications'
import { formatDateDisplay } from '@/utils/temporal'
import {
  PencilSquareIcon,
  AcademicCapIcon,
  ArrowLeftIcon,
  EyeIcon,
  CheckCircleIcon,
  PauseCircleIcon,
  ShieldCheckIcon,
  StarIcon,
  CalendarDaysIcon,
  PlayIcon,
  StopIcon,
  CurrencyDollarIcon
} from '@heroicons/vue/24/outline'

const route = useRoute()
const router = useRouter()
const ui = useUiStore()
const id = route.params.id
const formItem = ref(null)
const formRef = ref(null)
const loading = ref(false)
const loaded = ref(false)
const certStore = useCertificationsStore()
const { t } = useI18n()

const statusChipClass = computed(() => {
  if (!formItem.value) {
    return 'bg-gray-100 text-gray-600'
  }
  return formItem.value.active
    ? 'bg-green-100 text-green-700 border border-green-200'
    : 'bg-yellow-100 text-yellow-700 border border-yellow-200'
})

const formatDate = (value) => {
  if (!value) {
    return t('common.notSpecified', 'Not specified')
  }
  return formatDateDisplay(value, 'MMM D, YYYY')
}

const formatPrice = (value) => {
  if (value === null || value === undefined) {
    return t('common.notSpecified', 'Not specified')
  }
  return Number(value).toLocaleString(undefined, {
    minimumFractionDigits: 2,
    maximumFractionDigits: 2
  })
}

function goBack(){ router.push({ name:'admin-certs' }) }
function goPreview(){ router.push({ name:'admin-certs-view', params:{ id } }) }

async function load(){
  try {
    loading.value = true
    if(certStore.isFresh(id)){
      formItem.value = certStore.getById(id)
      loaded.value = true
    }
    if(!loaded.value){
      try {
        formItem.value = await certStore.fetch(id)
        loaded.value = true
      } catch(fetchErr){
        // fallback direct API (store may fail silently)
        formItem.value = await api.adminGetCertification(id)
        loaded.value = true
      }
    }
  } catch(e){
    ui.addNotification({ type:'error', title:'Error', message:'Failed to load certification' })
  } finally { loading.value = false }
}

function onSaved(){
  ui.addNotification({
    type: 'success',
    title: t('common.updated', 'Updated'),
    message: t('admin.certifications.edit.success', 'Certification updated successfully')
  })
  goBack()
}

onMounted(load)

onBeforeRouteLeave(async (to, from, next) => {
  const form = formRef.value
  if(form && form.isDirty){
    const confirmed = await ui.confirm({ title:'Discard changes?', message:'You have unsaved changes. Leave anyway?', confirmText:'Discard', cancelText:'Stay' })
    if(!confirmed) return next(false)
  }
  next()
})
</script>
