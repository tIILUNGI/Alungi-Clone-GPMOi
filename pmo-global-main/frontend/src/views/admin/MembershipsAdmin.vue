<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <UserGroupIcon class="w-8 h-8 text-brand-primary" />
          {{ t('admin.memberships.title', 'Memberships') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ t('admin.memberships.subtitle', 'Manage membership requests and active members.') }}
        </p>
      </div>
      <div class="flex items-center gap-3">
        <ActionButton
          :text="t('common.refresh', 'Refresh')"
          variant="primary"
          size="sm"
          :left-icon="ArrowPathIcon"
          @click="refresh"
          :loading="loading"
        />
      </div>
    </div>

    <!-- Statistics Cards -->
    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.pendingMembers || 0"
        :label="t('admin.memberships.stats.pending', 'Pending')"
        :description="t('admin.memberships.stats.pendingDesc', 'Awaiting approval')"
        :icon-component="ClockIcon"
        variant="warning"
      />
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.activeMembers || 0"
        :label="t('admin.memberships.stats.active', 'Active')"
        :description="t('admin.memberships.stats.activeDesc', 'Current members')"
        :icon-component="CheckCircleIcon"
        variant="primary"
      />
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.individualMembers || 0"
        :label="t('admin.memberships.stats.individual', 'Individual')"
        :description="t('admin.memberships.stats.individualDesc', 'Active individual plans')"
        :icon-component="UserIcon"
        variant="secondary"
      />
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.corporateMembers || 0"
        :label="t('admin.memberships.stats.corporate', 'Corporate')"
        :description="t('admin.memberships.stats.corporateDesc', 'Active corporate plans')"
        :icon-component="BuildingOfficeIcon"
        variant="primary"
      />
    </div>

    <!-- Filters Card -->
    <div class="card p-6 space-y-6">
      <div class="flex items-center justify-between">
        <div class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <FunnelIcon class="w-5 h-5 text-brand-primary" />
          <span>{{ t('admin.memberships.filters', 'Filters') }}</span>
        </div>
        <div class="flex items-center gap-2">
          <ActionButton :text="t('common.clear', 'Clear')" variant="ghost" size="sm" @click="clearFilters" />
          <ActionButton :text="t('common.apply', 'Apply')" variant="primary" size="sm" @click="applyFilters" />
        </div>
      </div>
      <div class="grid gap-4 md:grid-cols-2 lg:grid-cols-3">
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.memberships.searchLabel', 'Search') }}
          </label>
          <input
            v-model="searchQuery"
            type="text"
            :placeholder="t('admin.memberships.searchPlaceholder', 'Search by name or email...')"
            class="input"
            @keyup.enter="applyFilters"
          />
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.memberships.statusLabel', 'Status') }}
          </label>
          <select v-model="statusFilter" class="input">
            <option value="">{{ t('admin.memberships.allStatuses', 'All statuses') }}</option>
            <option value="PENDING">{{ t('membership.status.PENDING', 'Pending') }}</option>
            <option value="ACTIVE">{{ t('membership.status.ACTIVE', 'Active') }}</option>
            <option value="EXPIRED">{{ t('membership.status.EXPIRED', 'Expired') }}</option>
            <option value="REJECTED">{{ t('membership.status.REJECTED', 'Rejected') }}</option>
            <option value="CANCELLED">{{ t('membership.status.CANCELLED', 'Cancelled') }}</option>
          </select>
        </div>
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.memberships.typeLabel', 'Plan type') }}
          </label>
          <select v-model="typeFilter" class="input">
            <option value="">{{ t('admin.memberships.allTypes', 'All types') }}</option>
            <option value="INDIVIDUAL">{{ t('membership.plans.individual.name', 'Individual') }}</option>
            <option value="CORPORATE">{{ t('membership.plans.corporate.name', 'Corporate') }}</option>
          </select>
        </div>
      </div>
    </div>

    <!-- Memberships Table -->
    <DataTable
      :data="memberships"
      :columns="tableColumns"
      :loading="loading"
      :pagination="true"
      :server-pagination="true"
      :current-page="currentPage + 1"
      :page-size="20"
      :total-items="totalElements"
      :empty-title="t('admin.memberships.empty.title', 'No memberships found')"
      :empty-text="t('admin.memberships.empty.description', 'No membership requests match your current filters.')"
      @page-change="handlePageChange"
      @row-click="viewDetails"
    >

      <!-- Cell: User -->
      <template #cell-user="{ row }">
        <div class="flex flex-col">
          <span class="font-medium text-gray-900 dark:text-white">{{ row.userName }}</span>
          <span class="text-xs text-muted">{{ row.userEmail }}</span>
        </div>
      </template>

      <!-- Cell: Type Badge -->
      <template #cell-type="{ row }">
        <span class="inline-flex items-center gap-1.5 rounded-full px-2.5 py-0.5 text-xs font-medium"
          :class="row.type === 'CORPORATE' 
            ? 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-300' 
            : 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-300'"
        >
          <component :is="row.type === 'CORPORATE' ? BuildingOfficeIcon : UserIcon" class="h-3 w-3" />
          {{ row.type === 'CORPORATE' ? t('membership.plans.corporate.name', 'Corporate') : t('membership.plans.individual.name', 'Individual') }}
        </span>
      </template>

      <!-- Cell: Status Badge -->
      <template #cell-status="{ row }">
        <span class="inline-flex items-center rounded-full px-2.5 py-0.5 text-xs font-medium" :class="statusClass(row.status)">
          {{ t(`membership.status.${row.status}`, row.status) }}
        </span>
      </template>

      <!-- Cell: Price -->
      <template #cell-price="{ row }">
        <span class="text-sm font-medium text-gray-900 dark:text-white">${{ row.price?.toFixed(2) || '-' }}</span>
      </template>

      <!-- Cell: Date -->
      <template #cell-createdAt="{ row }">
        <div class="flex flex-col">
          <span class="text-sm font-medium text-gray-900 dark:text-white">{{ formatDate(row.createdAt) }}</span>
          <span v-if="row.endDate" class="text-xs text-muted">{{ t('admin.memberships.table.expires', 'Expires') }}: {{ formatDate(row.endDate) }}</span>
        </div>
      </template>

      <!-- Cell: Actions -->
      <template #cell-actions="{ row }">
        <div class="flex items-center justify-end gap-2">
          <template v-if="row.status === 'PENDING'">
            <ActionButton
              variant="primary"
              size="xs"
              :text="t('admin.memberships.approve', 'Approve')"
              :left-icon="CheckIcon"
              :loading="actionLoading === row.id"
              :stop-propagation="true"
              class="!bg-green-600 !hover:bg-green-700 !border-green-600"
              @click="handleApprove(row)"
            />
            <ActionButton
              variant="danger"
              size="xs"
              :text="t('admin.memberships.reject', 'Reject')"
              :left-icon="XMarkIcon"
              :loading="actionLoading === row.id"
              :stop-propagation="true"
              @click="handleReject(row)"
            />
          </template>
          <ActionButton
            variant="ghost"
            size="xs"
            :text="t('common.view', 'View')"
            :left-icon="EyeIcon"
            :stop-propagation="true"
            @click="viewDetails(row)"
          />
        </div>
      </template>
    </DataTable>

    <!-- Detail Modal -->
    <Modal v-model="showDetailModal" :title="t('admin.memberships.detail.title', 'Membership Details')">
      <div v-if="selectedMembership" class="space-y-4">
        <div class="grid grid-cols-2 gap-4">
          <div>
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.user', 'User') }}</label>
            <div class="text-sm font-medium text-gray-900 dark:text-white">{{ selectedMembership.userName }}</div>
            <div class="text-xs text-muted">{{ selectedMembership.userEmail }}</div>
          </div>
          <div>
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.type', 'Plan Type') }}</label>
            <span class="inline-flex items-center rounded-full px-2.5 py-0.5 text-xs font-medium"
              :class="selectedMembership.type === 'CORPORATE' 
                ? 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-300' 
                : 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-300'"
            >
              {{ selectedMembership.type }}
            </span>
          </div>
          <div>
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.status', 'Status') }}</label>
            <span class="inline-flex items-center rounded-full px-2.5 py-0.5 text-xs font-medium" :class="statusClass(selectedMembership.status)">
              {{ selectedMembership.status }}
            </span>
          </div>
          <div>
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.price', 'Price') }}</label>
            <div class="text-sm text-gray-900 dark:text-white">${{ selectedMembership.price?.toFixed(2) }} {{ selectedMembership.currency }}</div>
          </div>
          <div v-if="selectedMembership.companyName">
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.company', 'Company') }}</label>
            <div class="text-sm text-gray-900 dark:text-white">{{ selectedMembership.companyName }}</div>
          </div>
          <div>
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.requestDate', 'Request Date') }}</label>
            <div class="text-sm text-gray-900 dark:text-white">{{ formatDateTime(selectedMembership.createdAt) }}</div>
          </div>
          <div v-if="selectedMembership.startDate">
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.startDate', 'Start Date') }}</label>
            <div class="text-sm text-gray-900 dark:text-white">{{ formatDate(selectedMembership.startDate) }}</div>
          </div>
          <div v-if="selectedMembership.endDate">
            <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.endDate', 'End Date') }}</label>
            <div class="text-sm text-gray-900 dark:text-white">{{ formatDate(selectedMembership.endDate) }}</div>
          </div>
        </div>
        <div v-if="selectedMembership.rejectionReason" class="pt-2 border-t border-gray-200 dark:border-gray-700">
          <label class="block text-xs font-medium text-muted mb-1">{{ t('admin.memberships.detail.rejectionReason', 'Rejection Reason') }}</label>
          <p class="text-sm text-red-600 dark:text-red-400">{{ selectedMembership.rejectionReason }}</p>
        </div>

        <!-- Actions for pending -->
        <div v-if="selectedMembership.status === 'PENDING'" class="pt-4 border-t border-gray-200 dark:border-gray-700 flex items-center gap-3">
          <button 
            @click="handleApproveFromModal"
            class="btn btn-primary flex-1 bg-green-600 hover:bg-green-700 border-green-600"
            :disabled="actionLoading === selectedMembership.id"
          >
            {{ t('admin.memberships.approve', 'Approve') }}
          </button>
          <button 
            @click="handleRejectFromModal"
            class="btn flex-1 border border-red-300 text-red-600 hover:bg-red-50 dark:border-red-700 dark:text-red-400 dark:hover:bg-red-900/20"
            :disabled="actionLoading === selectedMembership.id"
          >
            {{ t('admin.memberships.reject', 'Reject') }}
          </button>
        </div>
      </div>
    </Modal>

    <!-- Rejection Reason Modal -->
    <Modal v-model="showRejectModal" :title="t('admin.memberships.rejectModal.title', 'Reject Membership')">
      <div class="space-y-4">
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ t('admin.memberships.rejectModal.description', 'Please provide a reason for rejecting this membership request. The user will be notified.') }}
        </p>
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('admin.memberships.rejectModal.reason', 'Rejection Reason') }} *</label>
          <textarea 
            v-model="rejectionReason" 
            rows="3" 
            class="w-full px-3 py-2 border border-gray-300 dark:border-gray-600 rounded-lg bg-white dark:bg-gray-700 text-gray-900 dark:text-white focus:ring-2 focus:ring-brand-primary/50 resize-none"
            :placeholder="t('admin.memberships.rejectModal.placeholder', 'Enter the reason for rejection...')"
          ></textarea>
        </div>
        <div class="flex items-center gap-3 justify-end">
          <button @click="showRejectModal = false" class="btn btn-ghost">{{ t('confirm.cancel', 'Cancel') }}</button>
          <button 
            @click="confirmReject"
            :disabled="!rejectionReason.trim() || actionLoading"
            class="btn bg-red-600 text-white hover:bg-red-700 border-red-600"
          >
            {{ t('admin.memberships.confirmReject', 'Confirm Rejection') }}
          </button>
        </div>
      </div>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useMembershipStore } from '../../stores/membership'
import { useUiStore } from '../../stores/ui'
import StatsCard from '../../components/StatsCard.vue'
import StatsCardSkeleton from '../../components/StatsCardSkeleton.vue'
import DataTable from '../../components/DataTable.vue'
import ActionButton from '../../components/ActionButton.vue'
import Modal from '../../components/Modal.vue'
import { 
  UserGroupIcon, ArrowPathIcon, ClockIcon, CheckCircleIcon, 
  UserIcon, BuildingOfficeIcon, CheckIcon, XMarkIcon, EyeIcon, FunnelIcon 
} from '@heroicons/vue/24/outline'
import dayjs from 'dayjs'

const { t } = useI18n()
const membershipStore = useMembershipStore()
const ui = useUiStore()

const loading = ref(false)
const statsLoading = ref(false)
const actionLoading = ref(null)
const searchQuery = ref('')
const statusFilter = ref('')
const typeFilter = ref('')
const currentPage = ref(0)
const showDetailModal = ref(false)
const showRejectModal = ref(false)
const selectedMembership = ref(null)
const rejectionReason = ref('')
const rejectingMembershipId = ref(null)

const memberships = computed(() => membershipStore.memberships)
const stats = computed(() => membershipStore.stats)
const totalPages = computed(() => membershipStore.pagination.totalPages)
const totalElements = computed(() => membershipStore.pagination.totalElements)

const tableColumns = computed(() => [
  { key: 'user', label: t('admin.memberships.table.user', 'User'), sortable: false, class: 'min-w-[200px]' },
  { key: 'type', label: t('admin.memberships.table.type', 'Type'), sortable: false, class: 'min-w-[130px]' },
  { key: 'status', label: t('admin.memberships.table.status', 'Status'), sortable: false, class: 'min-w-[120px]' },
  { key: 'price', label: t('admin.memberships.table.price', 'Price'), sortable: false, class: 'min-w-[100px]' },
  { key: 'createdAt', label: t('admin.memberships.table.date', 'Date'), sortable: false, class: 'min-w-[140px]' },
  { key: 'actions', label: t('admin.memberships.table.actions', 'Actions'), sortable: false, class: 'min-w-[180px] text-right' },
])

function statusClass(status) {
  const map = {
    PENDING: 'bg-amber-100 text-amber-800 dark:bg-amber-900/30 dark:text-amber-300',
    ACTIVE: 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-300',
    EXPIRED: 'bg-gray-100 text-gray-800 dark:bg-gray-700 dark:text-gray-300',
    REJECTED: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-300',
    CANCELLED: 'bg-gray-100 text-gray-600 dark:bg-gray-700 dark:text-gray-400'
  }
  return map[status] || map.PENDING
}

function formatDate(date) {
  if (!date) return '-'
  return dayjs(date).format('DD/MM/YYYY')
}

function formatDateTime(date) {
  if (!date) return '-'
  return dayjs(date).format('DD/MM/YYYY HH:mm')
}

async function loadData() {
  loading.value = true
  try {
    await membershipStore.fetchMemberships({
      query: searchQuery.value || undefined,
      status: statusFilter.value || undefined,
      type: typeFilter.value || undefined,
      page: currentPage.value,
      size: 20
    })
  } finally {
    loading.value = false
  }
}

async function loadStats() {
  statsLoading.value = true
  try {
    await membershipStore.fetchStats()
  } finally {
    statsLoading.value = false
  }
}

function applyFilters() {
  currentPage.value = 0
  loadData()
}

function clearFilters() {
  searchQuery.value = ''
  statusFilter.value = ''
  typeFilter.value = ''
  applyFilters()
}

function handlePageChange(page) {
  currentPage.value = Math.max(0, (page || 1) - 1)
  loadData()
}

async function refresh() {
  await Promise.all([loadData(), loadStats()])
}

function viewDetails(m) {
  selectedMembership.value = m
  showDetailModal.value = true
}

async function handleApprove(m) {
  const confirmed = await ui.confirm({
    title: t('admin.memberships.approveConfirm.title', 'Approve Membership?'),
    message: t('admin.memberships.approveConfirm.message', 'This will activate the membership for {name}. The user will be notified.', { name: m.userName }),
    confirmText: t('admin.memberships.approve', 'Approve'),
    cancelText: t('confirm.cancel', 'Cancel'),
    intent: 'success'
  })
  if (!confirmed) return

  actionLoading.value = m.id
  try {
    await membershipStore.approveMembership(m.id)
    await refresh()
  } finally {
    actionLoading.value = null
  }
}

function handleReject(m) {
  rejectingMembershipId.value = m.id
  rejectionReason.value = ''
  showRejectModal.value = true
}

async function handleApproveFromModal() {
  if (!selectedMembership.value) return
  await handleApprove(selectedMembership.value)
  showDetailModal.value = false
}

function handleRejectFromModal() {
  if (!selectedMembership.value) return
  handleReject(selectedMembership.value)
  showDetailModal.value = false
}

async function confirmReject() {
  if (!rejectionReason.value.trim() || !rejectingMembershipId.value) return

  actionLoading.value = rejectingMembershipId.value
  try {
    await membershipStore.rejectMembership(rejectingMembershipId.value, rejectionReason.value.trim())
    showRejectModal.value = false
    rejectionReason.value = ''
    rejectingMembershipId.value = null
    await refresh()
  } finally {
    actionLoading.value = null
  }
}

onMounted(() => {
  refresh()
})
</script>
