<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 flex items-center gap-3">
          <AcademicCapIcon class="w-8 h-8 text-brand-primary" />
          {{ t('admin.certifications.title') }}
        </h1>
        <p class="mt-2 text-gray-600">{{ t('admin.certifications.subtitle') }}</p>
      </div>
      <div class="flex items-center gap-3 flex-wrap">
        <ActionButton
          :text="t('common.refresh')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowPathIcon"
          :loading="loading"
          @click="refreshData"
        />
        <ActionButton
          :text="t('admin.certifications.actions.new')"
          variant="primary"
          size="sm"
          :left-icon="PlusCircleIcon"
          @click="newCertification"
        />
      </div>
    </div>

    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats.totalCertifications"
        :label="t('admin.certifications.stats.total')"
        :description="t('admin.certifications.stats.totalDesc')"
        :icon-component="AcademicCapIcon"
        variant="primary"
      />
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats.activeCertifications"
        :label="t('admin.certifications.stats.active')"
        :description="t('admin.certifications.stats.activeDesc')"
        :icon-component="CheckCircleIcon"
        variant="secondary"
      />
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats.inactiveCertifications"
        :label="t('admin.certifications.stats.inactive')"
        :description="t('admin.certifications.stats.inactiveDesc')"
        :icon-component="PauseCircleIcon"
        variant="warning"
      />
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="averagePassingScoreDisplay"
        :label="t('admin.certifications.stats.avgScore')"
        :description="t('admin.certifications.stats.avgScoreDesc')"
        :icon-component="ArrowTrendingUpIcon"
        variant="info"
      />
    </div>

    <div class="card p-6 space-y-4">
      <div class="flex items-center justify-between">
        <h2 class="text-lg font-semibold text-gray-900 flex items-center gap-2">
          {{ t('admin.certifications.filters.title') }}
        </h2>
        <div class="flex items-center gap-2">
          <ActionButton :text="t('common.clear')" variant="ghost" size="sm" @click="clearFilters" />
          <ActionButton :text="t('common.apply', 'Apply')" variant="primary" size="sm" @click="applyFilters" />
        </div>
      </div>
      
      <div class="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        <FormField :label="t('admin.certifications.filters.search')">
          <input
            type="text"
            v-model="filters.search"
            :placeholder="t('admin.certifications.filters.searchPlaceholder')"
            class="input"
          />
        </FormField>
        <FormField :label="t('admin.certifications.filters.status')">
          <select v-model="filters.status" class="input">
            <option value="">{{ t('admin.certifications.filters.all') }}</option>
            <option value="ACTIVE">{{ t('admin.certifications.filters.active') }}</option>
            <option value="INACTIVE">{{ t('admin.certifications.filters.inactive') }}</option>
          </select>
        </FormField>
        <FormField :label="t('admin.certifications.filters.level')">
          <select v-model="filters.level" class="input">
            <option value="">{{ t('admin.certifications.filters.all') }}</option>
            <option value="BASIC">{{ t('level.BASIC') }}</option>
            <option value="INTERMEDIATE">{{ t('level.INTERMEDIATE') }}</option>
            <option value="ADVANCED">{{ t('level.ADVANCED') }}</option>
            <option value="EXPERT">{{ t('level.EXPERT') }}</option>
          </select>
        </FormField>
      </div>
    </div>

    <div class="card p-6">
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-lg font-semibold text-gray-900">
          {{ t('admin.certifications.table.tableTitle') }}
        </h2>
      </div>
      <CertificationTable
        :rows="paginatedCertifications"
        :columns="certificationColumns"
        :loading="loading"
        :pagination="pagination"
        :bulk="false"
        @update:pagination="updatePagination"
        @row-click="viewCertificationDetails"
        @view="viewCertificationDetails"
        @edit="editCertification"
        @delete="deleteCertificationAction"
        @toggle-active="toggleActive"
        @toggle-featured="toggleFeatured"
        @toggle-visible="toggleVisibility"
        @sort-change="handleSortChange"
      />
    </div>
  </div>
</template>
<script setup>
import { ref, reactive, computed, onMounted, watch } from 'vue'
import { useRouter } from 'vue-router'
import { useUiStore } from '@/stores/ui'
import { useCertificationsStore } from '@/stores/certifications'
import { useI18n } from 'vue-i18n'
import api from '@/services/api'
import ActionButton from '@/components/ActionButton.vue'
import FormField from '@/components/FormField.vue'
import CertificationTable from '@/components/certifications/CertificationTable.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import { AcademicCapIcon, ArrowPathIcon, PlusCircleIcon, CheckCircleIcon, PauseCircleIcon, ArrowTrendingUpIcon } from '@heroicons/vue/24/outline'

const { t } = useI18n()
const router = useRouter()
const uiStore = useUiStore()
const certStore = useCertificationsStore()

// Estado principal da listagem
const loading = ref(false)
const certifications = ref([])
const totalCertifications = ref(0)
const statsLoading = ref(true)

// Filtros disponíveis para o administrador
const filters = reactive({
  search: '',
  status: '',
  level: ''
})

const sortBy = ref('createdAt')
const sortDirection = ref('desc')

const pagination = reactive({
  page: 0,
  size: 25,
  totalPages: 0,
  total: 0
})

const certificationColumns = computed(() => [
  { key: 'code', label: t('admin.certifications.table.code'), sortable: true },
  { key: 'title', label: t('admin.certifications.table.title'), sortable: true },
  { key: 'level', label: t('admin.certifications.table.level'), sortable: true },
  { key: 'status', label: t('admin.certifications.table.status'), sortable: true },
  { key: 'passingScore', label: t('admin.certifications.table.passingScore'), sortable: true },
  { key: 'actions', label: t('admin.certifications.table.actions'), sortable: false }
])

const paginatedCertifications = computed(() => certifications.value)

const stats = reactive({
  totalCertifications: 0,
  activeCertifications: 0,
  inactiveCertifications: 0,
  averagePassingScore: 0
})

const averagePassingScoreDisplay = computed(() => `${Number(stats.averagePassingScore || 0).toFixed(2)}%`)

function resolveActiveFilter() {
  if (filters.status === 'ACTIVE') return true
  if (filters.status === 'INACTIVE') return false
  return undefined
}

function mapCertificationRow(item) {
  return {
    ...item,
    status: item.active ? 'ACTIVE' : 'INACTIVE',
    passingScore: item.passingScore ?? 0,
    publiclyVisible: Boolean(item.publiclyVisible),
    featured: Boolean(item.featured)
  }
}

function computeFallbackStats() {
  const list = certifications.value
  stats.totalCertifications = list.length
  const activeCount = list.filter(cert => cert.active).length
  stats.activeCertifications = activeCount
  stats.inactiveCertifications = list.length - activeCount
  if (list.length) {
    const totalScore = list.reduce((sum, cert) => sum + Number(cert.passingScore ?? 0), 0)
    stats.averagePassingScore = totalScore / list.length
  } else {
    stats.averagePassingScore = 0
  }
}

function applyCertificationUpdate(updated) {
  if (!updated) return
  const mapped = mapCertificationRow(updated)
  const index = certifications.value.findIndex(entry => entry.id === updated.id)
  if (index >= 0) {
    certifications.value.splice(index, 1, mapped)
  } else {
    certifications.value.unshift(mapped)
  }
  if (certStore?.prime) {
    certStore.prime(updated.id, updated)
  }
}

async function updateSettings(certification, payload, successKey, successFallback, errorKey, errorFallback) {
  if (!certification) return
  try {
    const updated = await api.adminUpdateCertificationSettings(certification.id, payload)
    applyCertificationUpdate(updated)
    await loadStats()
    uiStore.pushToast(t(successKey, successFallback), 'success')
  } catch (error) {
    console.error('Failed to update certification settings:', error)
    uiStore.pushToast(t(errorKey, errorFallback), 'error')
  }
}

const loadData = async () => {
  loading.value = true
  try {
    const response = await api.adminListCertifications({
      page: pagination.page,
      size: pagination.size,
      search: filters.search?.trim() || undefined,
      active: resolveActiveFilter(),
      level: filters.level || undefined,
      sort: `${sortBy.value},${sortDirection.value}`
    })
    const content = response.content || response.items || []
    certifications.value = content.map(mapCertificationRow)
    totalCertifications.value = response.totalElements ?? response.total ?? content.length
    pagination.total = totalCertifications.value
    const totalPages = response.totalPages ?? Math.max(1, Math.ceil((pagination.total || 0) / pagination.size))
    pagination.totalPages = totalPages
    if (typeof response.number === 'number' && response.number !== pagination.page) {
      pagination.page = response.number
    }
    computeFallbackStats()
  } catch (error) {
    console.error('Error loading certifications:', error)
    uiStore.pushToast(t('admin.certifications.loadError', 'Failed to load certifications'), 'error')
    computeFallbackStats()
  } finally {
    loading.value = false
  }
}

const loadStats = async () => {
  statsLoading.value = true
  try {
    const data = await api.adminCertificationStats()
    stats.totalCertifications = data.totalCertifications ?? 0
    stats.activeCertifications = data.activeCertifications ?? 0
    stats.inactiveCertifications = data.inactiveCertifications ?? 0
    stats.averagePassingScore = Number(data.averagePassingScore ?? 0)
  } catch (error) {
    console.error('Error loading certification stats:', error)
    computeFallbackStats()
  } finally {
    statsLoading.value = false
  }
}

const refreshData = async () => {
  await Promise.allSettled([loadData(), loadStats()])
}

const clearFilters = () => {
  filters.search = ''
  filters.status = ''
  filters.level = ''
  pagination.page = 0
  refreshData()
}

const applyFilters = () => {
  pagination.page = 0
  refreshData()
}

const updatePagination = (newPagination) => {
  Object.assign(pagination, newPagination)
}

const viewCertificationDetails = (certification) => {
  router.push({ name: 'admin-certs-view', params: { id: certification.id } })
}

const newCertification = () => router.push({ name: 'admin-certs-new' })

const editCertification = async (certification) => {
  if (!certification) return
  try {
    await certStore.fetch(certification.id).catch(() => null)
  } finally {
    router.push({ name: 'admin-certs-edit', params: { id: certification.id } })
  }
}

const deleteCertificationAction = async (certification) => {
  if (!certification) return
  const confirmed = await uiStore.confirm({
    title: t('admin.certifications.confirmDeleteTitle', 'Delete certification?'),
    message: t('admin.certifications.confirmDeleteMessage', 'This certification will be permanently deleted from the system. This action cannot be undone. Proceed?'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) return
  try {
    await api.adminDeleteCertification(certification.id)
    certStore.invalidate(certification.id)
    uiStore.pushToast(t('admin.certifications.deleteSuccess', 'Certification deleted successfully'), 'success')
    await refreshData()
  } catch (error) {
    console.error('Failed to delete certification:', error)
    uiStore.pushToast(t('admin.certifications.deleteError', 'Could not delete certification'), 'error')
  }
}

const toggleActive = async (certification) => {
  const desiredState = !certification?.active
  const payload = { active: desiredState }
  if (!desiredState) {
    payload.featured = false
    payload.publiclyVisible = false
  }
  await updateSettings(
    certification,
    payload,
    desiredState ? 'admin.certifications.toasts.activated' : 'admin.certifications.toasts.deactivated',
    desiredState ? 'Certification activated successfully' : 'Certification deactivated successfully',
    desiredState ? 'admin.certifications.toasts.activateError' : 'admin.certifications.toasts.deactivateError',
    desiredState ? 'Unable to activate certification' : 'Unable to deactivate certification'
  )
}

const toggleFeatured = async (certification) => {
  const desiredState = !certification?.featured
  const payload = { featured: desiredState }
  if (desiredState) {
    if (!certification.active) {
      payload.active = true
    }
    if (!certification.publiclyVisible) {
      payload.publiclyVisible = true
    }
  }
  await updateSettings(
    certification,
    payload,
    desiredState ? 'admin.certifications.toasts.featured' : 'admin.certifications.toasts.unfeatured',
    desiredState ? 'Certification highlighted successfully' : 'Certification removed from highlights',
    desiredState ? 'admin.certifications.toasts.featureError' : 'admin.certifications.toasts.unfeatureError',
    desiredState ? 'Unable to highlight certification' : 'Unable to remove certification highlight'
  )
}

const toggleVisibility = async (certification) => {
  const desiredState = !certification?.publiclyVisible
  const payload = { publiclyVisible: desiredState }
  if (desiredState && !certification.active) {
    payload.active = true
  }
  await updateSettings(
    certification,
    payload,
    desiredState ? 'admin.certifications.toasts.visibilityOn' : 'admin.certifications.toasts.visibilityOff',
    desiredState ? 'Certification is now visible in catalog' : 'Certification hidden from catalog',
    desiredState ? 'admin.certifications.toasts.visibilityOnError' : 'admin.certifications.toasts.visibilityOffError',
    desiredState ? 'Unable to make certification visible' : 'Unable to hide certification'
  )
}

const handleSortChange = ({ key, order }) => {
  sortBy.value = key
  sortDirection.value = order
}

onMounted(async () => {
  await refreshData()
})

watch([() => pagination.page, () => pagination.size, sortBy, sortDirection], () => {
  loadData()
})
</script>