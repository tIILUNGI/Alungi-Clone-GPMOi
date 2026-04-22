<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section v-if="certification" class="card bg-gradient-to-r from-brand-primary/15 via-brand-primary/10 to-transparent border-none shadow-xl">
      <div class="px-8 py-10 flex flex-col xl:flex-row xl:items-center xl:justify-between gap-6">
        <div class="space-y-4">
          <div class="flex flex-wrap items-center gap-3">
            <h1 class="text-3xl lg:text-4xl font-bold text-gray-900">
              {{ certification.title }}
            </h1>
            <span class="px-3 py-1 text-xs font-semibold uppercase tracking-wide rounded-full bg-white/80 text-gray-700 border border-white/60 backdrop-blur-sm">
              {{ certification.code }}
            </span>
          </div>
          <p class="text-base text-gray-600 max-w-3xl">
            {{ certification.description || t('admin.certifications.preview.noDescription', 'No detailed description was provided for this certification.') }}
          </p>
          <div class="flex flex-wrap items-center gap-3">
            <span :class="statusBadgeClass" class="inline-flex items-center gap-2 px-3 py-1 text-sm font-medium rounded-full">
              <component :is="certification.active ? CheckCircleIcon : PauseCircleIcon" class="w-4 h-4" />
              {{ statusText }}
            </span>
            <span class="inline-flex items-center gap-2 px-3 py-1 text-xs font-medium rounded-full bg-white/70">
              <AcademicCapIcon class="w-4 h-4 text-brand-primary" />
              {{ certification.level || t('common.notSpecified', 'Not specified') }}
            </span>
              <span class="inline-flex items-center gap-2 px-3 py-1 text-xs font-medium rounded-full bg-white/70">
                <CalendarDaysIcon class="w-4 h-4 text-brand-primary" />
                {{ formattedValidity }}
              </span>
          </div>
        </div>
        <div class="flex items-center gap-3">
          <ActionButton
            :text="t('common.edit', 'Edit')"
            variant="secondary"
            size="sm"
            :left-icon="PencilSquareIcon"
            @click="goEdit"
          />
          <ActionButton
            :text="t('common.delete', 'Archive')"
            variant="danger"
            size="sm"
            :left-icon="TrashIcon"
            @click="archiveCertification"
          />
          <ActionButton
            :text="t('common.back', 'Back')"
            variant="ghost"
            size="sm"
            :left-icon="ArrowLeftIcon"
            @click="goBack"
          />
        </div>
      </div>
    </section>

    <div v-if="loading" class="space-y-8">
      <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
        <StatsCardSkeleton v-for="i in 4" :key="`skeleton-${i}`" />
      </div>
      <div class="grid gap-8 lg:grid-cols-[2fr,1fr]">
        <div class="card p-8 h-96 animate-pulse"></div>
        <div class="space-y-6">
          <div class="card p-6 h-48 animate-pulse"></div>
          <div class="card p-6 h-48 animate-pulse"></div>
        </div>
      </div>
    </div>

    <div v-else-if="certification" class="space-y-10">
      <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
        <StatsCard
          :value="levelLabel"
          :label="t('admin.certifications.preview.levelLabel', 'Level')"
          :description="t('admin.certifications.preview.levelDescription', 'Recommended experience for candidates')"
          :icon-component="AcademicCapIcon"
          variant="primary"
        />
        <StatsCard
          :value="formattedPassingScore"
          :label="t('admin.certifications.preview.passingScoreLabel', 'Passing score')"
          :description="t('admin.certifications.preview.passingScoreDescription', 'Minimum percentage to be approved')"
          :icon-component="ChartBarIcon"
          variant="secondary"
        />
        <StatsCard
          :value="formattedValidity"
          :label="t('admin.certifications.preview.validityLabel', 'Validity period')"
          :description="t('admin.certifications.preview.validityDescription', 'How long the certification remains valid')"
          :icon-component="CalendarDaysIcon"
          variant="info"
        />
        <StatsCard
          :value="primaryPrice"
          :label="t('admin.certifications.preview.pricingLabel', 'Exam only price')"
          :description="t('admin.certifications.preview.pricingDescription', 'Base pricing for certification exam')"
          :icon-component="CurrencyDollarIcon"
          variant="accent"
        />
      </div>

      <div class="grid gap-8 lg:grid-cols-[2fr,1fr]">
        <section class="card p-8 space-y-8">
          <article class="space-y-3">
            <h2 class="text-xl font-semibold text-gray-900 flex items-center gap-2">
              <DocumentTextIcon class="w-5 h-5 text-brand-primary" />
              {{ t('admin.certifications.preview.descriptionTitle', 'Description') }}
            </h2>
            <p class="text-gray-600 leading-relaxed whitespace-pre-line">
              {{ certification.description || t('admin.certifications.preview.noDescriptionDetailed', 'No additional description available for this certification.') }}
            </p>
          </article>

          <article v-if="certification.objectives" class="space-y-3">
            <h2 class="text-xl font-semibold text-gray-900 flex items-center gap-2">
              <SparklesIcon class="w-5 h-5 text-brand-primary" />
              {{ t('admin.certifications.preview.objectivesTitle', 'Learning objectives') }}
            </h2>
            <p class="text-gray-600 leading-relaxed whitespace-pre-line">
              {{ certification.objectives }}
            </p>
          </article>

          <article v-if="certification.prerequisites" class="space-y-3">
            <h2 class="text-xl font-semibold text-gray-900 flex items-center gap-2">
              <ShieldCheckIcon class="w-5 h-5 text-brand-primary" />
              {{ t('admin.certifications.preview.prerequisitesTitle', 'Prerequisites') }}
            </h2>
            <p class="text-gray-600 leading-relaxed whitespace-pre-line">
              {{ certification.prerequisites }}
            </p>
          </article>

          <article v-if="domains.length" class="space-y-4">
            <h2 class="text-xl font-semibold text-gray-900 flex items-center gap-2">
              <BookOpenIcon class="w-5 h-5 text-brand-primary" />
              {{ t('admin.certifications.preview.domainsTitle', 'Knowledge domains') }}
            </h2>
            <ul class="space-y-3">
              <li v-for="domain in domains" :key="domain.name" class="border border-slate-200 rounded-lg p-4 space-y-1">
                <div class="flex items-center justify-between text-sm text-gray-500">
                  <span class="font-semibold text-gray-900">{{ domain.name }}</span>
                  <span>{{ domain.weightPercentage }}%</span>
                </div>
                <p v-if="domain.description" class="text-sm text-gray-600">
                  {{ domain.description }}
                </p>
              </li>
            </ul>
          </article>
        </section>

        <aside class="space-y-6">
          <section class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 flex items-center gap-2">
              <InformationCircleIcon class="w-5 h-5 text-brand-primary" />
              {{ t('admin.certifications.preview.visibilityTitle', 'Publication status') }}
            </h3>
            <div class="flex items-center justify-between text-sm text-gray-600">
              <span class="flex items-center gap-2">
                <EyeIcon class="w-4 h-4" /> {{ t('admin.certifications.preview.visibleLabel', 'Visible in catalog') }}
              </span>
              <span class="font-medium" :class="certification.publiclyVisible ? 'text-green-600' : 'text-gray-500'">
                {{ certification.publiclyVisible ? t('common.yes', 'Yes') : t('common.no', 'No') }}
              </span>
            </div>
            <div class="flex items-center justify-between text-sm text-gray-600">
              <span class="flex items-center gap-2">
                <StarIcon class="w-4 h-4" /> {{ t('admin.certifications.preview.featuredLabel', 'Highlighted as featured') }}
              </span>
              <span class="font-medium" :class="certification.featured ? 'text-purple-600' : 'text-gray-500'">
                {{ certification.featured ? t('common.yes', 'Yes') : t('common.no', 'No') }}
              </span>
            </div>
            <div class="pt-4 mt-2 border-t border-slate-200 flex flex-wrap gap-2">
              <ActionButton
                :text="certification.active ? t('common.deactivate', 'Deactivate') : t('common.activate', 'Activate')"
                :variant="certification.active ? 'danger' : 'secondary'"
                size="xs"
                :left-icon="PowerIcon"
                :loading="busyToggle.active"
                @click="toggleActive"
              />
              <ActionButton
                :text="certification.featured ? t('admin.certifications.preview.removeHighlight', 'Remove highlight') : t('admin.certifications.preview.addHighlight', 'Highlight')"
                variant="ghost"
                size="xs"
                :left-icon="SparklesIcon"
                :loading="busyToggle.featured"
                @click="toggleFeatured"
              />
              <ActionButton
                :text="certification.publiclyVisible ? t('admin.certifications.preview.hide', 'Hide from catalog') : t('admin.certifications.preview.show', 'Show in catalog')"
                variant="ghost"
                size="xs"
                :left-icon="certification.publiclyVisible ? EyeSlashIcon : EyeIcon"
                :loading="busyToggle.visibility"
                @click="toggleVisibility"
              />
            </div>
          </section>

          <section class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 flex items-center gap-2">
              <CalendarDaysIcon class="w-5 h-5 text-brand-primary" />
              {{ t('admin.certifications.preview.availabilityTitle', 'Availability timeline') }}
            </h3>
            <div class="space-y-2 text-sm text-gray-600">
              <div class="flex items-center justify-between">
                <span class="flex items-center gap-2">
                  <PlayIcon class="w-4 h-4" />
                  {{ t('admin.certifications.preview.launchDate', 'Launch date') }}
                </span>
                <span class="font-medium text-gray-900">{{ formatDate(certification.launchDate) }}</span>
              </div>
              <div class="flex items-center justify-between">
                <span class="flex items-center gap-2">
                  <StopIcon class="w-4 h-4" />
                  {{ t('admin.certifications.preview.retireDate', 'Retirement date') }}
                </span>
                <span class="font-medium text-gray-900">{{ formatDate(certification.retirementDate) }}</span>
              </div>
            </div>
          </section>

          <section class="card p-6 space-y-4">
            <h3 class="text-lg font-semibold text-gray-900 flex items-center gap-2">
              <CurrencyDollarIcon class="w-5 h-5 text-brand-primary" />
              {{ t('admin.certifications.preview.pricesTitle', 'Pricing') }}
            </h3>
            <!-- Standard Pricing -->
            <div class="space-y-1">
              <p class="text-xs font-semibold text-gray-500 uppercase tracking-wider">{{ t('admin.certifications.preview.standardPricing', 'Standard') }}</p>
              <div class="space-y-2 text-sm text-gray-600">
                <div class="flex items-center justify-between">
                  <span>{{ t('admin.certifications.preview.examOnly', 'Exam only') }}</span>
                  <span class="font-medium text-gray-900">{{ formatPrice(certification.examOnlyPrice) }}</span>
                </div>
                <div class="flex items-center justify-between">
                  <span>{{ t('admin.certifications.preview.examTraining', 'Exam + training') }}</span>
                  <span class="font-medium text-gray-900">{{ formatPrice(certification.examWithTrainingPrice) }}</span>
                </div>
              </div>
            </div>
            <!-- Member Pricing -->
            <div class="space-y-1 pt-2 border-t border-gray-100 dark:border-gray-700">
              <p class="text-xs font-semibold text-green-600 dark:text-green-400 uppercase tracking-wider">{{ t('admin.certifications.preview.memberPricing', 'Member') }}</p>
              <div class="space-y-2 text-sm text-gray-600">
                <div class="flex items-center justify-between">
                  <span>{{ t('admin.certifications.preview.examOnly', 'Exam only') }}</span>
                  <span class="font-medium text-green-700 dark:text-green-400">{{ formatPrice(certification.memberExamOnlyPrice) }}</span>
                </div>
                <div class="flex items-center justify-between">
                  <span>{{ t('admin.certifications.preview.examTraining', 'Exam + training') }}</span>
                  <span class="font-medium text-green-700 dark:text-green-400">{{ formatPrice(certification.memberExamWithTrainingPrice) }}</span>
                </div>
              </div>
            </div>
          </section>
        </aside>
      </div>
    </div>

    <div v-else class="text-center py-20 space-y-4">
      <ExclamationTriangleIcon class="w-16 h-16 text-gray-300 mx-auto" />
      <h2 class="text-xl font-semibold text-gray-900">
        {{ t('admin.certifications.notFound', 'Certification not found') }}
      </h2>
      <p class="text-gray-600">
        {{ t('admin.certifications.notFoundDesc', 'The certification you are looking for may have been removed or is no longer available.') }}
      </p>
      <ActionButton
        :text="t('common.back', 'Back')"
        variant="primary"
        :left-icon="ArrowLeftIcon"
        @click="goBack"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import api from '@/services/api'
import ActionButton from '@/components/ActionButton.vue'
import Breadcrumb from '@/components/Breadcrumb.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import { useUiStore } from '@/stores/ui'
import { useCertificationsStore } from '@/stores/certifications'
import { formatDateDisplay } from '@/utils/temporal'
import {
  AcademicCapIcon,
  DocumentTextIcon,
  PencilSquareIcon,
  TrashIcon,
  ArrowLeftIcon,
  ChartBarIcon,
  CalendarDaysIcon,
  CurrencyDollarIcon,
  SparklesIcon,
  ShieldCheckIcon,
  BookOpenIcon,
  InformationCircleIcon,
  EyeIcon,
  EyeSlashIcon,
  StarIcon,
  PlayIcon,
  StopIcon,
  CheckCircleIcon,
  PauseCircleIcon,
  PowerIcon,
  ExclamationTriangleIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()
const route = useRoute()
const router = useRouter()
const ui = useUiStore()
const certStore = useCertificationsStore()

const id = route.params.id
const certification = ref(null)
const loading = ref(false)
const busyToggle = reactive({ active: false, featured: false, visibility: false })

const breadcrumbItems = computed(() => [
  { label: t('admin.title', 'Admin'), to: { name: 'admin-overview' } },
  { label: t('admin.certifications.title', 'Certifications'), to: { name: 'admin-certs' } },
  { label: t('admin.certifications.preview', 'Preview') }
])

const statusBadgeClass = computed(() => {
  if (!certification.value) {
    return 'bg-gray-100 text-gray-600'
  }
  return certification.value.active
    ? 'bg-green-100 text-green-700 border border-green-200'
    : 'bg-yellow-100 text-yellow-700 border border-yellow-200'
})

const statusText = computed(() => {
  if (!certification.value) return ''
  return certification.value.active
    ? t('admin.certifications.preview.statusActive', 'Active')
    : t('admin.certifications.preview.statusInactive', 'Inactive')
})

const formattedPassingScore = computed(() => {
  if (!certification.value || certification.value.passingScore == null) {
    return '—'
  }
  return `${Math.round(certification.value.passingScore)}%`
})

const formattedValidity = computed(() => {
  const years = certification.value?.validityYears ?? 0
  return `${years} ${t('common.years', 'years')}`
})

const primaryPrice = computed(() => formatPrice(certification.value?.examOnlyPrice))

const levelLabel = computed(() => {
  const level = certification.value?.level
  if (!level) {
    return t('common.notSpecified', 'Not specified')
  }
  return t(`level.${level}`, level.replace(/_/g, ' '))
})

const domains = computed(() => {
  if (!certification.value?.domains) {
    return []
  }
  return certification.value.domains.map(domain => ({
    name: domain.name,
    weightPercentage: domain.weightPercentage ?? 0,
    description: domain.description
  }))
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

const loadCertification = async () => {
  try {
    loading.value = true
    if (certStore.isFresh && certStore.isFresh(id)) {
      certification.value = certStore.getById(id)
    } else {
      certification.value = await api.adminGetCertification(id)
      if (certification.value && certStore.prime) {
        certStore.prime(id, certification.value)
      }
    }
  } catch (error) {
    console.error('Failed to load certification:', error)
    ui.pushToast(t('admin.certifications.loadError', 'Failed to load certification'), 'error')
  } finally {
    loading.value = false
  }
}

const archiveCertification = async () => {
  if (!certification.value) return
  const confirmed = await ui.confirm({
    title: t('admin.certifications.preview.deleteTitle', 'Delete certification?'),
    message: t('admin.certifications.preview.deleteMessage', 'This certification will be permanently deleted from the system. This action cannot be undone.'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) return
  try {
    await api.adminDeleteCertification(certification.value.id)
    ui.pushToast(t('admin.certifications.preview.deleteSuccess', 'Certification deleted successfully'), 'success')
    await loadCertification()
  } catch (error) {
    console.error('Failed to delete certification:', error)
    ui.pushToast(t('admin.certifications.preview.deleteError', 'Unable to delete certification'), 'error')
  }
}

const updateCertificationSettings = async (payload, busyKey, successKey, successFallback, errorKey, errorFallback) => {
  if (!certification.value) return
  busyToggle[busyKey] = true
  try {
    const updated = await api.adminUpdateCertificationSettings(certification.value.id, payload)
    certification.value = updated
    if (certStore?.prime) {
      certStore.prime(updated.id, updated)
    }
    ui.pushToast(t(successKey, successFallback), 'success')
  } catch (error) {
    console.error('Failed to update certification settings:', error)
    ui.pushToast(t(errorKey, errorFallback), 'error')
  } finally {
    busyToggle[busyKey] = false
  }
}

const toggleActive = () => {
  const desired = !certification.value?.active
  const payload = { active: desired }
  if (!desired) {
    payload.featured = false
    payload.publiclyVisible = false
  }
  return updateCertificationSettings(
    payload,
    'active',
    desired ? 'admin.certifications.preview.toggleActiveOn' : 'admin.certifications.preview.toggleActiveOff',
    desired ? 'Certification activated successfully' : 'Certification deactivated successfully',
    desired ? 'admin.certifications.preview.toggleActiveOnError' : 'admin.certifications.preview.toggleActiveOffError',
    desired ? 'Unable to activate certification' : 'Unable to deactivate certification'
  )
}

const toggleFeatured = () => {
  const desired = !certification.value?.featured
  const payload = { featured: desired }
  if (desired) {
    if (!certification.value.active) {
      payload.active = true
    }
    if (!certification.value.publiclyVisible) {
      payload.publiclyVisible = true
    }
  }
  return updateCertificationSettings(
    payload,
    'featured',
    desired ? 'admin.certifications.preview.toggleFeaturedOn' : 'admin.certifications.preview.toggleFeaturedOff',
    desired ? 'Certification highlighted successfully' : 'Certification removed from highlights',
    desired ? 'admin.certifications.preview.toggleFeaturedOnError' : 'admin.certifications.preview.toggleFeaturedOffError',
    desired ? 'Unable to highlight certification' : 'Unable to remove certification highlight'
  )
}

const toggleVisibility = () => {
  const desired = !certification.value?.publiclyVisible
  const payload = { publiclyVisible: desired }
  if (desired && !certification.value.active) {
    payload.active = true
  }
  return updateCertificationSettings(
    payload,
    'visibility',
    desired ? 'admin.certifications.preview.toggleVisibleOn' : 'admin.certifications.preview.toggleVisibleOff',
    desired ? 'Certification is now visible in catalog' : 'Certification hidden from catalog',
    desired ? 'admin.certifications.preview.toggleVisibleOnError' : 'admin.certifications.preview.toggleVisibleOffError',
    desired ? 'Unable to make certification visible' : 'Unable to hide certification'
  )
}

const goBack = () => {
  router.push({ name: 'admin-certs' })
}

const goEdit = () => {
  router.push({ name: 'admin-certs-edit', params: { id } })
}

onMounted(() => {
  loadCertification()
})
</script>