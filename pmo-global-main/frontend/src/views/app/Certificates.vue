<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <svg class="w-8 h-8 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4M7.835 4.697a3.42 3.42 0 001.946-.806 3.42 3.42 0 014.438 0 3.42 3.42 0 001.946.806 3.42 3.42 0 013.138 3.138 3.42 3.42 0 00.806 1.946 3.42 3.42 0 010 4.438 3.42 3.42 0 00-.806 1.946 3.42 3.42 0 01-3.138 3.138 3.42 3.42 0 00-1.946.806 3.42 3.42 0 01-4.438 0 3.42 3.42 0 00-1.946-.806 3.42 3.42 0 01-3.138-3.138 3.42 3.42 0 00-.806-1.946 3.42 3.42 0 010-4.438 3.42 3.42 0 00.806-1.946 3.42 3.42 0 013.138-3.138z" />
          </svg>
          {{ t('certificates.title') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ t('certificates.subtitle') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <ActionButton
          :text="t('certificates.browseMore')"
          variant="outline"
          size="sm"
          @click="$router.push('/app/available-certifications')"
        />
        <ActionButton
          :text="t('certificates.verify')"
          variant="primary"
          size="sm"
          :left-icon="ShieldCheckIcon"
          @click="showVerificationModal = true"
        />
      </div>
    </div>

    <!-- Stats Overview -->
    <div class="grid gap-6 md:grid-cols-4">
      <component :is="loadingStats ? StatsCardSkeleton : StatsCard"
        :value="stats.total"
        :label="t('certificates.stats.total')"
        :description="t('certificates.stats.totalDesc')"
        variant="primary"
      >
        <template #icon>
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4M7.835 4.697a3.42 3.42 0 001.946-.806 3.42 3.42 0 014.438 0 3.42 3.42 0 001.946.806 3.42 3.42 0 013.138 3.138 3.42 3.42 0 00.806 1.946 3.42 3.42 0 010 4.438 3.42 3.42 0 00-.806 1.946 3.42 3.42 0 01-3.138 3.138 3.42 3.42 0 00-1.946.806 3.42 3.42 0 01-4.438 0 3.42 3.42 0 00-1.946-.806 3.42 3.42 0 01-3.138-3.138 3.42 3.42 0 00-.806-1.946 3.42 3.42 0 010-4.438 3.42 3.42 0 00.806-1.946 3.42 3.42 0 013.138-3.138z" />
          </svg>
        </template>
      </component>
      
      <component :is="loadingStats ? StatsCardSkeleton : StatsCard"
        :value="stats.active"
        :label="t('certificates.stats.active')"
        :description="t('certificates.stats.activeDesc')"
        variant="secondary"
      >
        <template #icon>
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
        </template>
      </component>
      
      <component :is="loadingStats ? StatsCardSkeleton : StatsCard"
        :value="stats.expiringSoon"
        :label="t('certificates.stats.expiring')"
        :description="t('certificates.stats.expiringDesc')"
        variant="warning"
        :action-label="stats.expiringSoon > 0 ? t('certificates.renewNow') : ''"
        @action="showExpiringCertificates"
      >
        <template #icon>
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
        </template>
      </component>
      
      <component :is="loadingStats ? StatsCardSkeleton : StatsCard"
        :value="professionalLevelLabel"
        :label="t('certificates.stats.level')"
        :description="t('certificates.stats.levelDesc')"
        variant="info"
      >
        <template #icon>
          <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z" />
          </svg>
        </template>
      </component>
    </div>

    <!-- Filters and View Options -->
    <div class="card p-6">
      <!-- Filter Header -->
      <div class="flex items-center gap-2 pb-3 mb-4 border-b border-gray-200 dark:border-gray-700">
        <FunnelIcon class="w-5 h-5 text-brand-primary" />
        <h3 class="text-lg font-semibold text-gray-900 dark:text-white">{{ t('certificates.filtersTitle') }}</h3>
      </div>
      
      <div class="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
        <div class="flex items-center gap-4">
          <div>
            <select v-model="statusFilter" class="input w-48">
              <option value="all">{{ t('certificates.allCertificates') }}</option>
              <option value="active">{{ t('certificates.activeOnly') }}</option>
              <option value="expiring">{{ t('certificates.expiringSoon') }}</option>
              <option value="expired">{{ t('certificates.expiredOnly') }}</option>
              <option value="revoked">{{ t('certificates.revokedOnly') }}</option>
              <option value="suspended">{{ t('certificates.suspendedOnly') }}</option>
            </select>
          </div>
          
          <!-- View Toggle -->
          <div class="inline-flex rounded-lg border border-gray-300 dark:border-gray-600 bg-gray-50 dark:bg-gray-800 p-1">
            <button
              @click="viewMode = 'cards'"
              :class="[
                'inline-flex items-center gap-2 px-4 py-2 rounded-md text-sm font-medium transition-all',
                viewMode === 'cards'
                  ? 'bg-white dark:bg-gray-700 text-brand-primary shadow-sm ring-1 ring-brand-primary/20'
                  : 'text-gray-600 dark:text-gray-400 hover:text-gray-900 dark:hover:text-gray-200'
              ]"
            >
              <Squares2X2Icon class="w-4 h-4" />
              <span>{{ t('certificates.cardView') }}</span>
            </button>
            <button
              @click="viewMode = 'list'"
              :class="[
                'inline-flex items-center gap-2 px-4 py-2 rounded-md text-sm font-medium transition-all',
                viewMode === 'list'
                  ? 'bg-white dark:bg-gray-700 text-brand-primary shadow-sm ring-1 ring-brand-primary/20'
                  : 'text-gray-600 dark:text-gray-400 hover:text-gray-900 dark:hover:text-gray-200'
              ]"
            >
              <ListBulletIcon class="w-4 h-4" />
              <span>{{ t('certificates.listView') }}</span>
            </button>
          </div>

          <div class="hidden lg:flex items-center text-sm text-gray-500 dark:text-gray-400">
            {{ t('certificates.showingCount', { count: certs.length, total: paginationMeta.totalElements }) }}
          </div>
        </div>
        
        <div class="flex items-center gap-2">
          <ActionButton
            :text="t('common.refresh')"
            variant="ghost"
            size="sm"
            :left-icon="ArrowPathIcon"
            @click="loadCertificates"
          />
        </div>
      </div>
    </div>

    <!-- Certificates Display -->
    <div v-if="loading" class="flex justify-center items-center py-12">
      <LoadingSpinner size="lg" :text="t('certificates.loading')" />
    </div>
    
    <EmptyState
      v-else-if="!hasAnyCertificates"
      :title="t('certificates.noCertificates')"
      :description="t('certificates.noCertificatesDesc')"
      icon="document"
      :primary-action="t('certificates.startJourney')"
      primary-icon="plus"
      @primary-action="$router.push('/app/available-certifications')"
    />

    <EmptyState
      v-else-if="!hasCertificates"
      :title="t('certificates.noFilterResults')"
      :description="t('certificates.noFilterResultsDesc')"
      icon="funnel"
      :primary-action="t('certificates.clearFilters')"
      primary-icon="arrow-path"
      @primary-action="clearFilters"
    />
    
    <!-- Cards View -->
  <div v-if="hasCertificates && viewMode === 'cards'" class="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
      <div 
        v-for="certificate in certs" 
        :key="certificate.id"
        class="group relative overflow-hidden"
      >
        <!-- Certificate Card -->
        <div 
          class="h-full p-6 rounded-xl border-2 transition-all duration-300"
          :class="getCertificateCardClasses(certificate)"
        >
          <!-- Certificate Header -->
          <div class="flex items-start justify-between mb-4">
            <div class="flex-1">
              <h3 class="text-lg font-bold text-gray-900 dark:text-white line-clamp-2">
                {{ certificate.certificationName }}
              </h3>
              <p class="text-sm text-gray-500 dark:text-gray-400 mt-1">
                {{ certificate.certificationCode || 'N/A' }}
              </p>
            </div>
            
            <!-- Status Badge -->
            <span 
              class="px-3 py-1 rounded-full text-xs font-medium"
              :class="getCertificateStatusClasses(certificate)"
            >
              {{ getCertificateStatusText(certificate) }}
            </span>
          </div>
          
          <!-- Certificate Details -->
          <div class="space-y-3 mb-6">
            <div class="flex items-center gap-2 text-sm text-gray-600 dark:text-gray-400">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 20l4-16m2 16l4-16M6 9h14M4 15h14" />
              </svg>
              <span class="font-mono text-xs">{{ certificate.serialNumber }}</span>
            </div>
            
            <div class="flex items-center gap-2 text-sm text-gray-600 dark:text-gray-400">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
              </svg>
              <span>{{ t('certificates.issued') }}: {{ formatDate(certificate.issueDate) }}</span>
            </div>
            
            <div class="flex items-center gap-2 text-sm text-gray-600 dark:text-gray-400">
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              <span>{{ t('certificates.expires') }}: {{ formatDate(certificate.expireDate) }}</span>
            </div>
          </div>
          
          <!-- Certificate Actions -->
          <div class="flex items-center justify-between pt-4 border-t border-gray-200 dark:border-gray-700">
            <ActionButton
              :text="t('certificates.view')"
              variant="ghost"
              size="sm"
              :left-icon="EyeIcon"
              @click.stop="viewCertificate(certificate)"
            />
            <ActionButton
              :text="t('certificates.download')"
              variant="ghost"
              size="sm"
              :left-icon="ArrowDownTrayIcon"
              @click.stop="downloadCertificate(certificate)"
            />
          </div>
          
          <!-- Hover Effect -->
          <div class="absolute inset-0 bg-gradient-to-r from-brand-primary/5 to-brand-secondary/5 opacity-0 group-hover:opacity-100 transition-opacity duration-300 pointer-events-none rounded-xl"></div>
        </div>
      </div>
    </div>
    
    <!-- List View -->
    <div v-else-if="hasCertificates">
      <div class="mb-4 flex lg:hidden items-center justify-between text-sm text-gray-500 dark:text-gray-400">
        <span>{{ t('certificates.showingCount', { count: certs.length, total: paginationMeta.totalElements }) }}</span>
        <span v-if="hasActiveFilters" class="inline-flex items-center gap-1 text-brand-primary">
          <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M3 4h18M5 8h14M7 12h10M9 16h6M11 20h2" />
          </svg>
          {{ t('certificates.filtersApplied') }}
        </span>
      </div>

      <DataTable
        :columns="certificatesColumns"
        :data="certs"
        :loading="loading"
        :title="t('certificates.tableTitle')"
        :description="t('certificates.tableDescription')"
        :striped="true"
        :dense="true"
      >
        <template #cell-certificationName="{ row }">
          <div class="flex items-center gap-3">
            <div class="flex h-10 w-10 items-center justify-center rounded-lg bg-brand-primary/10 text-brand-primary">
              <AcademicCapIcon class="w-5 h-5" />
            </div>
            <div class="space-y-1">
              <p class="font-medium text-gray-900 dark:text-white">{{ row.certificationName }}</p>
              <p class="text-xs text-gray-500 dark:text-gray-400">{{ row.certificationCode || 'N/A' }}</p>
            </div>
          </div>
        </template>

        <template #cell-serialNumber="{ row }">
          <div class="space-y-1">
            <div class="flex items-center gap-2 font-mono text-xs text-gray-900 dark:text-gray-100">
              <IdentificationIcon class="w-4 h-4 text-brand-primary" />
              <span>{{ row.serialNumber }}</span>
            </div>
            <div v-if="row.verificationCode" class="flex items-center gap-2 text-xs text-gray-500 dark:text-gray-400">
              <ShieldCheckIcon class="w-4 h-4" />
              <span>{{ t('certificates.verificationCodeShort') }}: {{ row.verificationCode }}</span>
            </div>
          </div>
        </template>

        <template #cell-issueDate="{ row }">
          <div class="flex items-center gap-2">
            <CalendarDaysIcon class="w-5 h-5 text-brand-primary" />
            <div class="leading-tight">
              <p class="font-medium text-gray-900 dark:text-white">{{ formatDate(row.issueDate) }}</p>
              <p class="text-xs text-gray-500 dark:text-gray-400">{{ t('certificates.issued') }}</p>
            </div>
          </div>
        </template>

        <template #cell-expireDate="{ row }">
          <div class="flex items-center gap-2">
            <CalendarDaysIcon class="w-5 h-5" />
            <div class="leading-tight">
              <p :class="['font-medium', getExpiryTextClasses(row)]">{{ formatDate(row.expireDate) }}</p>
              <p v-if="isExpired(row)" class="text-xs text-red-500 dark:text-red-400">{{ t('certificates.expired') }}</p>
              <p v-else-if="isExpiringSoon(row)" class="text-xs text-amber-500 dark:text-amber-400">{{ t('certificates.expiringSoon') }}</p>
              <p v-else class="text-xs text-gray-500 dark:text-gray-400">{{ t('certificates.expires') }}</p>
            </div>
          </div>
        </template>

        <template #cell-status="{ row }">
          <div class="flex flex-col gap-1">
            <span :class="getCertificateStatusClasses(row)">{{ getCertificateStatusText(row) }}</span>
            <span v-if="row.issuedBy" class="text-xs text-gray-500 dark:text-gray-400">
              {{ t('certificates.issuedBy', { name: row.issuedBy }) }}
            </span>
          </div>
        </template>

        <template #cell-actions="{ row }">
          <div class="flex justify-end gap-2">
            <ActionButton
              :text="t('certificates.view')"
              variant="ghost"
              size="xs"
              :left-icon="EyeIcon"
              @click="viewCertificate(row)"
            />
            <ActionButton
              :text="t('certificates.download')"
              variant="ghost"
              size="xs"
              :left-icon="DocumentArrowDownIcon"
              @click="downloadCertificate(row)"
            />
          </div>
        </template>
      </DataTable>
    </div>

    <!-- Certificate Verification Modal -->
    <Modal
      v-model="showVerificationModal"
      :title="t('certificates.verifyTitle')"
      size="md"
    >
      <div class="space-y-5">
        <div class="space-y-2">
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300">
            {{ t('certificates.verifySerial') }}
          </label>
          <input 
            v-model="verificationSerial" 
            class="input w-full"
            :placeholder="t('certificates.verifySerialPlaceholder')"
          />
          <p class="text-xs text-gray-500 dark:text-gray-400">
            {{ t('certificates.verifyHint') }}
          </p>
        </div>

        <div v-if="verificationResult" class="space-y-4 rounded-xl border border-gray-200 dark:border-gray-700 bg-gray-50 dark:bg-gray-800/40 p-4">
          <div class="flex items-start gap-3">
            <div class="flex h-10 w-10 items-center justify-center rounded-lg bg-emerald-500/10 text-emerald-500">
              <ShieldCheckIcon class="w-5 h-5" />
            </div>
            <div>
              <h4 class="text-base font-semibold text-gray-900 dark:text-white">
                {{ verificationResult.certificationName || t('certificates.verificationResultTitle') }}
              </h4>
              <p class="text-xs text-gray-500 dark:text-gray-400">
                {{ verificationResult.certificationCode || 'N/A' }}
              </p>
            </div>
          </div>

          <div class="grid gap-4 sm:grid-cols-2">
            <div>
              <p class="text-xs uppercase tracking-wide text-gray-500 dark:text-gray-400">
                {{ t('certificates.verifyStatusLabel') }}
              </p>
              <p :class="['font-semibold', getExpiryTextClasses(verificationResult)]">
                {{ getCertificateStatusText(verificationResult) }}
              </p>
            </div>
            <div v-if="verificationResult.userName">
              <p class="text-xs uppercase tracking-wide text-gray-500 dark:text-gray-400">
                {{ t('certificates.verifyIssuedTo') }}
              </p>
              <p class="font-semibold text-gray-900 dark:text-white">
                {{ verificationResult.userName }}
              </p>
            </div>
            <div>
              <p class="text-xs uppercase tracking-wide text-gray-500 dark:text-gray-400">
                {{ t('certificates.verifyIssuedAt') }}
              </p>
              <p class="font-medium text-gray-900 dark:text-white">{{ formatDate(verificationResult.issueDate) }}</p>
            </div>
            <div>
              <p class="text-xs uppercase tracking-wide text-gray-500 dark:text-gray-400">
                {{ t('certificates.verifyExpiresAt') }}
              </p>
              <p :class="['font-medium', getExpiryTextClasses(verificationResult)]">{{ formatDate(verificationResult.expireDate) }}</p>
            </div>
          </div>

          <div class="flex flex-wrap gap-3">
            <ActionButton
              :text="t('certificates.view')"
              variant="ghost"
              size="sm"
              :left-icon="EyeIcon"
              @click="viewCertificate(verificationResult)"
            />
            <ActionButton
              :text="t('certificates.download')"
              variant="outline"
              size="sm"
              :left-icon="DocumentArrowDownIcon"
              @click="downloadCertificate(verificationResult)"
            />
          </div>
        </div>

        <div class="flex justify-end gap-3">
          <ActionButton
            :text="t('common.cancel')"
            variant="ghost"
            @click="showVerificationModal = false"
          />
          <ActionButton
            :text="t('certificates.verify')"
            variant="primary"
            :left-icon="ShieldCheckIcon"
            :loading="verificationLoading"
            :loading-text="t('certificates.verifying')"
            @click="verifyCertificate"
          />
        </div>
      </div>
    </Modal>

    <ImagePreviewOverlay
      v-model="certificatePreview.open"
      :image-url="certificatePreview.imageUrl"
      :title="certificatePreview.title || t('certificates.preview.titleFallback')"
      :subtitle="certificatePreview.subtitle"
      :alt="certificatePreview.title || t('certificates.preview.titleFallback')"
      :zoom-in-label="t('certificates.preview.zoomIn')"
      :zoom-out-label="t('certificates.preview.zoomOut')"
      :reset-label="t('certificates.preview.reset')"
      :close-label="t('certificates.preview.close')"
      @close="closeCertificatePreview"
    />
  </div>
</template>
<script setup>
import { ref, reactive, computed, watch, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useUiStore } from '@/stores/ui'
import { useAuthStore } from '@/stores/auth'
import dayjs from 'dayjs'
import api from '@/services/api'
import {
  ShieldCheckIcon,
  Squares2X2Icon,
  ListBulletIcon,
  ArrowDownTrayIcon,
  ArrowPathIcon,
  EyeIcon,
  FunnelIcon,
  AcademicCapIcon,
  IdentificationIcon,
  CalendarDaysIcon,
  DocumentArrowDownIcon
} from '@heroicons/vue/24/outline'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import ActionButton from '@/components/ActionButton.vue'
import EmptyState from '@/components/EmptyState.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import DataTable from '@/components/DataTable.vue'
import Modal from '@/components/Modal.vue'
import ImagePreviewOverlay from '@/components/ImagePreviewOverlay.vue'

const { t } = useI18n()
const ui = useUiStore()
const authStore = useAuthStore()

// State
const allCertificates = ref([])
const certs = ref([])
const loading = ref(true)
const loadingStats = ref(true)
const stats = ref({
  total: 0,
  active: 0,
  expiringSoon: 0,
  expired: 0,
  revoked: 0,
  professionalLevel: 'Beginner'
})
const statusFilter = ref('all')
const viewMode = ref('cards')
const showVerificationModal = ref(false)
const verificationSerial = ref('')
const verificationLoading = ref(false)
const verificationResult = ref(null)
const paginationMeta = ref({
  totalElements: 0,
  pageSize: 100
})
const certificatePreview = reactive({
  open: false,
  imageUrl: '',
  title: '',
  subtitle: ''
})

const hasCertificates = computed(() => certs.value.length > 0)
const hasAnyCertificates = computed(() => allCertificates.value.length > 0)
const hasActiveFilters = computed(() => statusFilter.value !== 'all')
const professionalLevelLabel = computed(() => {
  const map = {
    Beginner: t('certificates.professionalLevels.beginner'),
    Intermediate: t('certificates.professionalLevels.intermediate'),
    Advanced: t('certificates.professionalLevels.advanced'),
    Expert: t('certificates.professionalLevels.expert')
  }
  return map[stats.value.professionalLevel] || stats.value.professionalLevel
})

// DataTable columns
const certificatesColumns = computed(() => [
  {
    key: 'certificationName',
    label: t('certificates.certification'),
    sortable: true
  },
  {
    key: 'serialNumber',
    label: t('certificates.serial'),
    sortable: true
  },
  {
    key: 'issueDate',
    label: t('certificates.issued'),
    sortable: true
  },
  {
    key: 'expireDate',
    label: t('certificates.expires'),
    sortable: true
  },
  {
    key: 'status',
    label: t('certificates.status'),
    sortable: true
  },
  {
    key: 'actions',
    label: '',
    align: 'right',
    width: '160px',
    sortable: false
  }
])

// Methods
const loadCertificates = async () => {
  try {
    loading.value = true
    const userId = authStore.user?.id
    if (!userId) {
      ui.pushToast(t('certificates.loadError'), 'error')
      return
    }
    const response = await api.getUserCertificates(userId, {
      page: 0,
      size: paginationMeta.value.pageSize,
      sort: 'issueDate',
      direction: 'desc'
    })
    const pageContent = Array.isArray(response)
      ? response
      : response?.content || response?.data || []

    allCertificates.value = pageContent || []
    applyFilters()
    const totalElements = typeof response?.totalElements === 'number'
      ? response.totalElements
      : pageContent?.length || 0
    const pageSize = typeof response?.size === 'number'
      ? response.size
      : paginationMeta.value.pageSize

    paginationMeta.value = {
      totalElements,
      pageSize
    }
  } catch (error) {
    console.error('Error loading certificates:', error)
    ui.pushToast(t('certificates.loadError'), 'error')
  } finally {
    loading.value = false
  }
}

const loadStats = async () => {
  try {
    loadingStats.value = true
    const userId = authStore.user?.id
    if (!userId) return
    
    const response = await api.getUserCertificateStats(userId)
    stats.value = response?.data || response
  } catch (error) {
    console.error('Error loading certificate stats:', error)
  } finally {
    loadingStats.value = false
  }
}

const normalizeStatus = (status) => (status || '').toString().toUpperCase()
const isRevoked = (cert) => normalizeStatus(cert?.status) === 'REVOKED'
const isSuspended = (cert) => normalizeStatus(cert?.status) === 'SUSPENDED'
const isActive = (cert) => normalizeStatus(cert?.status) === 'ACTIVE'

const normalizeTemporalValue = (value) => {
  if (value === null || value === undefined || value === '') {
    return null
  }

  if (typeof value === 'string') {
    const parsed = Date.parse(value)
    if (!Number.isNaN(parsed)) {
      return parsed
    }
    const coerced = dayjs(value)
    return coerced.isValid() ? coerced.valueOf() : null
  }

  if (value instanceof Date) {
    const millis = value.getTime()
    return Number.isNaN(millis) ? null : millis
  }

  if (typeof value === 'number') {
    return Number.isFinite(value) ? value : null
  }

  if (Array.isArray(value)) {
    const [year, month = 1, day = 1, hour = 0, minute = 0, second = 0, nano = 0] = value
    const millis = Date.UTC(year, month - 1, day, hour, minute, second, Math.floor(nano / 1e6))
    return Number.isNaN(millis) ? null : millis
  }

  if (typeof value === 'object') {
    if (typeof value.epochSecond === 'number' || typeof value.seconds === 'number') {
      const epoch = typeof value.epochSecond === 'number' ? value.epochSecond : value.seconds
      const nanos = value.nano ?? value.nanoOfSecond ?? value.nanos ?? 0
      const baseMillis = epoch * 1000
      const nanoMillis = Math.floor(nanos / 1e6)
      return baseMillis + nanoMillis
    }

    if (typeof value.year === 'number' && typeof value.monthValue === 'number' && typeof value.dayOfMonth === 'number') {
      const millis = Date.UTC(
        value.year,
        value.monthValue - 1,
        value.dayOfMonth,
        value.hour || 0,
        value.minute || 0,
        value.second || 0,
        value.nano ? Math.floor(value.nano / 1e6) : 0
      )
      return Number.isNaN(millis) ? null : millis
    }
  }

  return null
}

const toDayjs = (value) => {
  const normalized = normalizeTemporalValue(value)
  if (normalized === null) {
    return null
  }
  const candidate = dayjs(normalized)
  return candidate.isValid() ? candidate : null
}

const isExpired = (cert) => {
  if (!cert) return false
  if (normalizeStatus(cert.status) === 'EXPIRED') {
    return true
  }
  const expiryDate = toDayjs(cert?.expireDate)
  if (!expiryDate) {
    return false
  }
  return dayjs().isAfter(expiryDate.endOf('day'))
}

const isExpiringSoon = (cert) => {
  if (!cert || normalizeStatus(cert.status) !== 'ACTIVE') {
    return false
  }
  const expiryDate = toDayjs(cert.expireDate)
  if (!expiryDate) {
    return false
  }
  const windowStart = dayjs()
  const windowEnd = windowStart.clone().add(30, 'days').endOf('day')
  return expiryDate.isAfter(windowStart) && expiryDate.isBefore(windowEnd)
}

const formatDate = (value, format = 'MMM DD, YYYY') => {
  const parsed = toDayjs(value)
  if (!parsed) {
    return 'N/A'
  }
  return parsed.format(format)
}

const getCertificateCardClasses = (cert) => {
  if (isRevoked(cert)) {
    return 'border-red-200 dark:border-red-800 bg-red-50 dark:bg-red-900/10'
  } else if (isSuspended(cert)) {
    return 'border-blue-200 dark:border-blue-800 bg-blue-50 dark:bg-blue-900/10'
  } else if (isExpired(cert)) {
    return 'border-gray-200 dark:border-gray-700 bg-gray-50 dark:bg-gray-800/50'
  } else if (isExpiringSoon(cert)) {
    return 'border-amber-200 dark:border-amber-800 bg-amber-50 dark:bg-amber-900/10 hover:border-amber-300 hover:shadow-lg'
  } else {
    return 'border-emerald-200 dark:border-emerald-800 bg-emerald-50 dark:bg-emerald-900/10 hover:border-emerald-300 hover:shadow-lg'
  }
}

const getCertificateStatusClasses = (cert) => {
  const baseClasses = 'px-3 py-1 rounded-full text-xs font-medium'
  
  if (isRevoked(cert)) {
    return `${baseClasses} bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-400`
  } else if (isSuspended(cert)) {
    return `${baseClasses} bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-400`
  } else if (isExpired(cert)) {
    return `${baseClasses} bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-400`
  } else if (isExpiringSoon(cert)) {
    return `${baseClasses} bg-amber-100 text-amber-800 dark:bg-amber-900/30 dark:text-amber-400`
  } else {
    return `${baseClasses} bg-emerald-100 text-emerald-800 dark:bg-emerald-900/30 dark:text-emerald-400`
  }
}

const getCertificateStatusText = (cert) => {
  if (isRevoked(cert)) return t('certificates.revoked')
  if (isSuspended(cert)) return t('certificates.suspended')
  if (isExpired(cert)) return t('certificates.expired')
  if (isExpiringSoon(cert)) return t('certificates.expiringSoon')
  return t('certificates.active')
}

const getExpiryTextClasses = (cert) => {
  if (isRevoked(cert)) {
    return 'text-red-600 dark:text-red-400'
  }
  if (isSuspended(cert)) {
    return 'text-blue-600 dark:text-blue-400'
  }
  if (isExpired(cert)) {
    return 'text-red-600 dark:text-red-400'
  }
  if (isExpiringSoon(cert)) {
    return 'text-amber-600 dark:text-amber-400'
  }
  return 'text-emerald-600 dark:text-emerald-400'
}

const applyFilters = () => {
  const source = [...allCertificates.value]
  let filtered = source

  switch (statusFilter.value) {
    case 'active':
      filtered = source.filter((cert) => isActive(cert) && !isExpired(cert))
      break
    case 'expiring':
      filtered = source.filter((cert) => isExpiringSoon(cert))
      break
    case 'revoked':
      filtered = source.filter((cert) => isRevoked(cert))
      break
    case 'expired':
      filtered = source.filter((cert) => isExpired(cert))
      break
    case 'suspended':
      filtered = source.filter((cert) => isSuspended(cert))
      break
    default:
      filtered = source
  }

  certs.value = filtered
}

watch(statusFilter, applyFilters)
watch(allCertificates, applyFilters, { deep: true })
watch(showVerificationModal, (open) => {
  if (!open) {
    verificationSerial.value = ''
    verificationResult.value = null
    verificationLoading.value = false
  }
})

const resolveCertificateUrl = async (cert, preference = 'preview', options = {}) => {
  if (!cert?.id) return null

  const { allowGenerate = preference !== 'preview' } = options

  let preferredOrder
  if (preference === 'preview') {
    preferredOrder = [cert.previewUrl, cert.imageUrl]
  } else if (preference === 'pdf') {
    preferredOrder = [cert.pdfUrl]
  } else {
    preferredOrder = [cert.previewUrl, cert.imageUrl, cert.pdfUrl]
  }

  for (const candidate of preferredOrder) {
    if (typeof candidate === 'string' && candidate.trim().length > 0) {
      return candidate
    }
  }

  if (preference === 'pdf' && allowGenerate) {
    try {
      const response = await api.generateCertificatePdf(cert.id)
      const url = typeof response === 'string'
        ? response
        : response?.url || response?.pdfUrl || response?.data

      if (url) {
        cert.pdfUrl = url
        return url
      }
    } catch (error) {
      console.error('Error generating certificate asset:', error)
      throw error
    }
  }

  return null
}

const buildCertificateFilename = (cert, extension = 'pdf') => {
  const code = (cert?.certificationCode || cert?.certificationName || 'certificate')
    .toString()
    .toLowerCase()
    .replace(/[^a-z0-9]+/g, '-')
    .replace(/(^-|-$)/g, '')
  const issuedDate = toDayjs(cert?.issueDate)
  const issued = issuedDate ? issuedDate.format('YYYYMMDD') : dayjs().format('YYYYMMDD')
  const suffix = cert?.serialNumber ? `-${cert.serialNumber}` : ''
  return `${code || 'certificate'}-${issued}${suffix}.${extension}`
}

const triggerFileDownload = (url, filename) => {
  const anchor = document.createElement('a')
  anchor.href = url
  anchor.target = '_blank'
  if (filename) {
    anchor.setAttribute('download', filename)
  }
  document.body.appendChild(anchor)
  anchor.click()
  document.body.removeChild(anchor)
}

const clearFilters = () => {
  statusFilter.value = 'all'
}

const showExpiringCertificates = () => {
  statusFilter.value = 'expiring'
}

const getCertificatePreviewSubtitle = (cert) => {
  if (cert?.serialNumber) {
    return `${t('certificates.serial')}: ${cert.serialNumber}`
  }
  if (cert?.verificationCode) {
    return `${t('certificates.verificationCodeShort')}: ${cert.verificationCode}`
  }
  return ''
}

const closeCertificatePreview = () => {
  certificatePreview.open = false
}

const viewCertificate = async (cert) => {
  if (!cert?.id) return

  try {
    const url = await resolveCertificateUrl(cert, 'preview', { allowGenerate: false })
    if (!url) {
      ui.pushToast(t('certificates.preview.unavailable'), 'warning')
      return
    }
    certificatePreview.title = cert.certificationName || t('certificates.preview.titleFallback')
    certificatePreview.subtitle = getCertificatePreviewSubtitle(cert)
    certificatePreview.imageUrl = url
    certificatePreview.open = true
  } catch (error) {
    console.error('Error loading certificate preview:', error)
    ui.pushToast(t('certificates.viewError'), 'error')
  }
}

const downloadCertificate = async (cert) => {
  if (!cert?.id) return

  try {
    const url = await resolveCertificateUrl(cert, 'pdf')
    if (!url) {
      ui.pushToast(t('certificates.downloadError'), 'error')
      return
    }
    triggerFileDownload(url, buildCertificateFilename(cert))
    ui.pushToast(t('certificates.downloadReady'), 'success')
  } catch (error) {
    ui.pushToast(t('certificates.downloadError'), 'error')
  }
}

const verifyCertificate = async () => {
  if (!verificationSerial.value.trim()) {
    ui.pushToast(t('certificates.verifySerialRequired'), 'error')
    return
  }
  
  try {
    verificationLoading.value = true
    verificationResult.value = null
    const response = await api.verifyCertificate(verificationSerial.value.trim())
    verificationResult.value = response?.data || response
    ui.pushToast(t('certificates.verifySuccess'), 'success')
  } catch (error) {
    console.error('Error verifying certificate:', error)
    verificationResult.value = null
    ui.pushToast(t('certificates.verifyError'), 'error')
  } finally {
    verificationLoading.value = false
  }
}

// Lifecycle
onMounted(() => {
  loadStats()
  loadCertificates()
})
</script>