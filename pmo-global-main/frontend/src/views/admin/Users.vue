<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <!-- Heroicon: Users -->
          <UsersIcon class="w-8 h-8 text-brand-primary" />
          {{ t('admin.users.title', 'User Management') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ t('admin.users.subtitle', 'Manage user accounts, roles, and permissions') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <!-- Removed Export button as requested -->
        <ActionButton
          :text="t('admin.users.actions.createAdmin', 'Create Admin')"
          variant="secondary"
          size="sm"
          :left-icon="PlusIcon"
          @click="showCreateModal = true"
        />
        <ActionButton
          :text="t('admin.users.actions.refresh', 'Refresh')"
          variant="primary"
          size="sm"
          :left-icon="ArrowPathIcon"
          @click="refreshData"
        />
      </div>
    </div>

    <!-- User Statistics Cards -->
    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.totalUsers || 0"
        :label="t('admin.users.stats.totalUsers', 'Total Users')"
        :description="t('admin.users.stats.totalUsersDesc', 'Registered users')"
        :icon-component="UsersIcon"
        variant="primary"
      />
      
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.activeUsers || 0"
        :label="t('admin.users.stats.activeUsers', 'Active Users')"
        :description="t('admin.users.stats.activeUsersDesc', 'Not locked')"
        :icon-component="CheckCircleIcon"
        variant="secondary"
      />
      
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.adminUsers || 0"
        :label="t('admin.users.stats.adminUsers', 'Admins')"
        :description="t('admin.users.stats.adminUsersDesc', 'Users with ADMIN role')"
        :icon-component="ShieldCheckIcon"
        variant="warning"
      />
      
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.lockedUsers || 0"
        :label="t('admin.users.stats.lockedUsers', 'Locked Users')"
        :description="t('admin.users.stats.lockedUsersDesc', 'Temporarily locked')"
        :icon-component="LockClosedIcon"
        variant="danger"
      />
    </div>

    <!-- Advanced Filters -->
    <div class="card p-6">
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.users.filters.title', 'Advanced Filters') }}
        </h2>
        <div class="flex items-center gap-2">
          <ActionButton
            :text="t('admin.users.filters.reset', 'Reset')"
            variant="ghost"
            size="sm"
            @click="resetFilters"
          />
          <ActionButton
            :text="t('admin.users.filters.apply', 'Apply')"
            variant="primary"
            size="sm"
            @click="applyFilters"
          />
        </div>
      </div>
      
      <div class="grid gap-4 md:grid-cols-2 lg:grid-cols-5">
        <!-- Search Input -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.users.filters.search', 'Search') }}
          </label>
          <input
            v-model="filters.search"
            type="text"
            :placeholder="t('admin.users.filters.searchPlaceholder', 'Search by name or email')"
            class="input"
            @keyup.enter="applyFilters"
          />
        </div>
        
        <!-- Role Filter -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.users.filters.role', 'Role') }}
          </label>
          <select v-model="filters.role" class="input">
            <option value="">{{ t('admin.users.filters.allRoles', 'All roles') }}</option>
            <option value="USER">{{ t('admin.users.roles.user', 'User') }}</option>
            <option value="ADMIN">{{ t('admin.users.roles.admin', 'Admin') }}</option>
          </select>
        </div>
        
        <!-- Status Filter (client-side only for now) -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.users.filters.status', 'Status') }}
          </label>
          <select v-model="filters.status" class="input">
            <option value="">{{ t('admin.users.filters.allStatuses', 'All statuses') }}</option>
            <option value="active">{{ t('admin.users.status.active', 'Active') }}</option>
            <option value="locked">{{ t('admin.users.status.locked', 'Locked') }}</option>
            <option value="inactive">{{ t('admin.users.status.inactive', 'Inactive') }}</option>
          </select>
        </div>
        
        <!-- Date Range -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.users.filters.registeredFrom', 'Registered from') }}
          </label>
          <input
            v-model="filters.dateFrom"
            type="date"
            class="input"
          />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.users.filters.registeredTo', 'Registered to') }}
          </label>
          <input
            v-model="filters.dateTo"
            type="date"
            class="input"
          />
        </div>
      </div>
    </div>

    <!-- Users Data Table -->
    <div class="card p-6">
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.users.table.title', 'Users') }}
        </h2>
        <div class="flex items-center gap-4">
          <!-- Bulk Actions -->
          <div v-if="selectedUsers.length" class="flex items-center gap-2">
            <span class="text-sm text-gray-600 dark:text-gray-400">
              {{ t('admin.users.table.selected', { count: selectedUsers.length }) }}
            </span>
            <ActionButton
              :text="t('admin.users.table.bulkLock', 'Lock selected')"
              variant="danger"
              size="xs"
              @click="bulkLockUsers"
              :disabled="bulkActionLoading"
            />
            <ActionButton
              :text="t('admin.users.table.bulkUnlock', 'Unlock selected')"
              variant="secondary"
              size="xs"
              @click="bulkUnlockUsers"
              :disabled="bulkActionLoading"
            />
          </div>
          
          <!-- Page Size -->
          <div class="flex items-center gap-2">
            <label class="text-sm text-gray-600 dark:text-gray-400">
              {{ t('admin.users.table.pageSize', 'Page size') }}:
            </label>
            <select v-model.number="pagination.size" @change="fetchUsers" class="input text-sm w-20">
              <option :value="25">25</option>
              <option :value="50">50</option>
              <option :value="100">100</option>
            </select>
          </div>
        </div>
      </div>
      
      <DataTable
        v-if="users.length || loading"
        :data="displayedUsers"
        :columns="userColumns"
        :loading="loading"
        :sortable="true"
        :selectable="true"
        :pagination="true"
        :page-size="pagination.size"
        :current-page="paginationData.currentPage"
        :total-items="paginationData.totalItems"
        :row-clickable="false"
        @sort-change="handleSort"
        @selection-change="handleUserSelection"
        @page-change="handlePageChange"
      >
        <!-- Name cell slot with avatar initials -->
        <template #cell-name="{ value }">
          <div class="flex items-center gap-3">
            <div class="w-8 h-8 bg-gradient-to-br from-brand-primary to-brand-secondary rounded-full flex items-center justify-center text-white text-xs font-bold">
              {{ getUserInitials(value) }}
            </div>
            <span class="font-medium">{{ value }}</span>
          </div>
        </template>

        <!-- Role cell badge -->
        <template #cell-role="{ value }">
          <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium" :class="getRoleBadgeClass(value)">
            {{ t(`admin.users.roles.${value.toLowerCase()}`, value) }}
          </span>
        </template>

        <!-- Status cell badge -->
        <template #cell-locked="{ value }">
          <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium" :class="getStatusBadgeClass(value)">
            {{ value ? t('admin.users.status.locked', 'Locked') : t('admin.users.status.active', 'Active') }}
          </span>
        </template>

        <!-- Actions cell with heroicons -->
        <template #cell-actions="{ row }">
          <div class="flex items-center justify-center gap-2" v-if="row.role !== 'ADMIN'">
            <button class="text-brand-primary hover:text-brand-secondary transition-colors" @click.stop="viewUser(row.id)" :title="t('common.view', 'View')">
              <EyeIcon class="w-5 h-5" />
            </button>
            <button class="text-gray-400 hover:text-gray-600 transition-colors" @click.stop="toggleUserLock(row)" :title="row.locked ? t('admin.users.actions.unlock', 'Unlock') : t('admin.users.actions.lock', 'Lock')">
              <LockOpenIcon v-if="row.locked" class="w-5 h-5" />
              <LockClosedIcon v-else class="w-5 h-5" />
            </button>
            <button 
              class="text-red-400 hover:text-red-600 transition-colors" 
              @click.stop="deleteUser(row)" 
              :title="t('admin.users.actions.delete', 'Delete')"
            >
              <TrashIcon class="w-5 h-5" />
            </button>
          </div>
        </template>
      </DataTable>
      
      <EmptyState
        v-else
        :title="t('admin.users.table.empty', 'No users')"
        :description="t('admin.users.table.emptyDesc', 'No users match your criteria')"
        icon="users"
      />
    </div>

    <!-- Create Admin Modal -->
    <Modal
      :open="showCreateModal"
      @update:open="showCreateModal = $event"
      :title="t('admin.users.create.title', 'Create Admin User')"
      size="md"
    >
      <form @submit.prevent="createAdminUser" class="space-y-6">
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.users.create.name', 'Full Name') }}
          </label>
          <input
            v-model="newAdmin.name"
            type="text"
            required
            class="input"
            :placeholder="t('admin.users.create.namePlaceholder', 'e.g., Jane Doe')"
          />
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.users.create.email', 'Email') }}
          </label>
          <input
            v-model="newAdmin.email"
            type="email"
            required
            class="input"
            :class="{ 'ring-2 ring-red-400 focus:ring-red-500 border-red-300': emailError }"
            :placeholder="t('admin.users.create.emailPlaceholder', 'name@example.com')"
            @input="emailError = ''"
          />
          <p v-if="emailError" class="mt-1 text-xs text-red-600">{{ emailError }}</p>
        </div>
        <p class="text-xs text-gray-500 dark:text-gray-400">
          {{ t('admin.users.create.infoEmailSent', 'A temporary password will be generated and sent to the admin via email along with a sign-in link.') }}
        </p>
        
        <div class="flex justify-end gap-3 pt-4 border-t border-gray-200 dark:border-gray-700">
          <ActionButton
            :text="t('common.cancel', 'Cancel')"
            variant="ghost"
            @click="showCreateModal = false"
          />
          <ActionButton
            :text="t('admin.users.create.submit', 'Create')"
            variant="primary"
            type="submit"
            :loading="createLoading"
          />
        </div>
      </form>
    </Modal>

  </div>
</template>
<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useUiStore } from '@/stores/ui'
import api from '@/services/api'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import DataTable from '@/components/DataTable.vue'
import Modal from '@/components/Modal.vue'
import ActionButton from '@/components/ActionButton.vue'
import EmptyState from '@/components/EmptyState.vue'
import { toDayjs } from '@/utils/temporal'
// Heroicons
import { UsersIcon, EyeIcon, LockClosedIcon, LockOpenIcon, PlusIcon, ArrowPathIcon, CheckCircleIcon, ShieldCheckIcon, TrashIcon } from '@heroicons/vue/24/outline'

const { t } = useI18n()
const ui = useUiStore()

// Component state
const loading = ref(true)
const statsLoading = ref(false)
const createLoading = ref(false)
const actionLoading = ref(false)
const bulkActionLoading = ref(false)

// Modal states
const showCreateModal = ref(false)
// Removed role change flow per latest requirements

// Data refs
const users = ref([])
const stats = ref(null)
const selectedUsers = ref([])

// Filters
const filters = ref({
  search: '',
  role: '',
  status: '', // client-side only currently
  dateFrom: '',
  dateTo: ''
})

// Pagination
const pagination = ref({
  page: 0,
  size: 50,
  total: 0,
  totalPages: 0
})

// Sorting
const sort = ref({
  key: 'createdAt',
  direction: 'desc'
})

// New admin form
const newAdmin = ref({ name: '', email: '' })
const emailError = ref('')

const paginationData = computed(() => ({
  currentPage: pagination.value.page + 1,
  totalPages: pagination.value.totalPages,
  totalItems: pagination.value.total,
  itemsPerPage: pagination.value.size
}))

const activeUsersTrend = computed(() => ({
  value: stats.value?.activeUsersTrendPercentage || 0,
  direction: stats.value?.activeUsersTrendDirection || 'up'
}))

const displayedUsers = computed(() => {
  if (!filters.value.status) return users.value
  if (filters.value.status === 'active') return users.value.filter(u => !u.locked)
  if (filters.value.status === 'locked') return users.value.filter(u => u.locked)
  // 'inactive' not supported; show all for now
  return users.value
})

// Columns configuration (rendered via slots where needed)
const userColumns = ref([
  { key: 'name', label: t('admin.users.table.name', 'Name'), sortable: true, width: '25%' },
  { key: 'email', label: t('admin.users.table.email', 'Email'), sortable: true, width: '30%' },
  { key: 'role', label: t('admin.users.table.role', 'Role'), sortable: true, width: '15%' },
  { key: 'locked', label: t('admin.users.table.status', 'Status'), sortable: true, width: '15%' },
  { key: 'createdAt', label: t('admin.users.table.registered', 'Registered'), sortable: true, width: '15%', formatter: (v) => formatDate(v) },
  { key: 'actions', label: '', width: '10%', align: 'center' }
])

// Helper functions
const getUserInitials = (name) => {
  if (!name) return '?'
  return name.split(' ')
    .map(word => word.charAt(0))
    .join('')
    .toUpperCase()
    .substring(0, 2)
}

const getRoleBadgeClass = (role) => {
  const classes = {
    'ADMIN': 'bg-purple-100 text-purple-800 dark:bg-purple-900 dark:text-purple-300',
    'USER': 'bg-blue-100 text-blue-800 dark:bg-blue-900 dark:text-blue-300'
  }
  return classes[role] || 'bg-gray-100 text-gray-800 dark:bg-gray-800 dark:text-gray-300'
}

const getStatusBadgeClass = (locked) => {
  return locked
    ? 'bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-300'
    : 'bg-emerald-100 text-emerald-800 dark:bg-emerald-900 dark:text-emerald-300'
}

const DATE_FRACTION_PATTERN = /(\.\d{3})\d+(Z|[+\-]\d{2}:?\d{2})$/
const registrationDateTimeFormatter = new Intl.DateTimeFormat(undefined, {
  year: 'numeric',
  month: 'short',
  day: '2-digit',
  hour: '2-digit',
  minute: '2-digit'
})

const sanitizePrecision = (value) => {
  if (typeof value === 'string') {
    return value.replace(DATE_FRACTION_PATTERN, '$1$2')
  }
  return value
}

const formatDate = (dateString) => {
  if (!dateString) return '-'
  const parsed = toDayjs(sanitizePrecision(dateString))
  if (!parsed) {
    return '-'
  }
  return registrationDateTimeFormatter.format(parsed.toDate())
}

function toIsoDateTime(dateStr, endOfDay = false) {
  if (!dateStr) return undefined
  const parsed = toDayjs(dateStr)
  if (!parsed) {
    return undefined
  }
  const boundary = endOfDay ? parsed.endOf('day') : parsed.startOf('day')
  return boundary.toDate().toISOString()
}

// API functions
const fetchUsers = async () => {
  loading.value = true
  try {
    const from = toIsoDateTime(filters.value.dateFrom, false)
    const to = toIsoDateTime(filters.value.dateTo, true)
    const params = {
      page: pagination.value.page,
      size: pagination.value.size,
      q: filters.value.search || undefined,
      role: filters.value.role || undefined,
      from: from || undefined,
      to: to || undefined,
      sort: sort.value.key ? `${sort.value.key},${sort.value.direction}` : undefined
    }
    const data = await api.adminUsersPaged(params)
    const page = data?.content ? data : (data?.items ? {
      content: data.items,
      totalElements: data.total,
      totalPages: data.totalPages,
      number: data.page,
      size: data.size
    } : data)
    users.value = page?.content || []
    pagination.value.total = page?.totalElements || 0
    pagination.value.totalPages = page?.totalPages || 0
    pagination.value.page = page?.number ?? 0
    pagination.value.size = page?.size ?? pagination.value.size
  } catch (error) {
    console.error('Error fetching users:', error)
  } finally {
    loading.value = false
  }
}

const fetchUserStats = async () => {
  statsLoading.value = true
  try {
    // Use the dedicated stats endpoint that returns UserManagementStatsResponse
    const statsData = await api.adminUserStats()
    stats.value = {
      totalUsers: statsData.totalUsers,
      activeUsers: statsData.activeUsers,
      adminUsers: statsData.adminUsers,
      lockedUsers: statsData.lockedUsers
    }
  } catch (error) {
    console.error('Error fetching user stats:', error)
    // Fallback to manual calculation if endpoint fails
    try {
      const list = await api.adminListUsers()
      const arr = Array.isArray(list) ? list : []
      const totalUsers = arr.length
      const adminUsers = arr.filter(u => u.role === 'ADMIN').length
      const lockedUsers = arr.filter(u => u.locked).length
      const activeUsers = totalUsers - lockedUsers
      stats.value = { totalUsers, adminUsers, lockedUsers, activeUsers }
    } catch (fallbackError) {
      console.error('Error in fallback stats calculation:', fallbackError)
    }
  } finally {
    statsLoading.value = false
  }
}


const router = useRouter()

// Event handlers
const refreshData = async () => {
  // Show shimmer on cards while refreshing stats
  statsLoading.value = true
  await Promise.allSettled([
    fetchUsers(),
    fetchUserStats()
  ])
}

const applyFilters = () => {
  pagination.value.page = 0
  fetchUsers()
}

const resetFilters = () => {
  filters.value = { search: '', role: '', status: '', dateFrom: '', dateTo: '' }
  pagination.value.page = 0
  fetchUsers()
}

const handleSort = ({ key, order }) => {
  sort.value.key = key
  sort.value.direction = order
  fetchUsers()
}

const handleUserSelection = (selectedIds) => {
  selectedUsers.value = selectedIds
}

const handlePageChange = (page) => {
  pagination.value.page = page - 1
  fetchUsers()
}

const createAdminUser = async () => {
  createLoading.value = true
  try {
    const payload = {
      name: (newAdmin.value.name || '').trim(),
      email: (newAdmin.value.email || '').trim()
    }
    if (!payload.name || !payload.email) {
      ui.pushToast(t('admin.users.create.missingFields', 'Please provide name and email'), 'error', 4000)
      return
    }
    await api.adminCreateAdmin(payload)
    ui.pushToast(t('admin.users.create.successEmailWillBeSent', 'Admin created successfully. Login instructions will be sent via email shortly.'), 'success', 4000)
    showCreateModal.value = false
    newAdmin.value = { name: '', email: '' }
    emailError.value = ''
    // Refresh both table and stats cards after creating an admin
    await refreshData()
  } catch (error) {
    console.error('Error creating user:', error)
    
    // Verificar se é erro de email já existente (suporte a diferentes estruturas de resposta)
    const errorData = error?.response?.data
    const code = errorData?.details?.code || errorData?.code
    const message = errorData?.message
    
    if (code === 'user.email.already_exists' || 
        code === 'user_email_already_exists' ||
        message?.includes('email') && message?.includes('existe')) {
      emailError.value = t('error.user.email.already_exists', 'An account with this email already exists.')
    } else {
      // Usar mensagem específica do backend se disponível, senão usar mensagem genérica
      const errorMessage = message || t('admin.users.create.error', 'Failed to create admin user')
      ui.pushToast(errorMessage, 'error', 4500)
    }
  } finally {
    createLoading.value = false
  }
}

const toggleUserLock = async (user) => {
  try {
    // Confirm before proceeding
    const willLock = !user.locked
    const confirmed = await ui.confirm({
      title: willLock ? t('admin.users.confirm.lockUser.title', 'Lock user?') : t('admin.users.confirm.unlockUser.title', 'Unlock user?'),
      message: willLock
        ? t('admin.users.confirm.lockUser.message', 'This user will be immediately blocked from using the system. Continue?')
        : t('admin.users.confirm.unlockUser.message', 'This user will regain access to the system. Continue?'),
      confirmText: willLock ? t('admin.users.actions.lock', 'Lock') : t('admin.users.actions.unlock', 'Unlock'),
      cancelText: t('confirm.cancel', 'Cancel')
    })
    if (!confirmed) return
    actionLoading.value = true
    await api.adminLockUser(user.id, willLock)
    user.locked = !user.locked
    // Refresh stats cards to reflect lock/unlock change
    await fetchUserStats()
    // Success toast
    ui.pushToast(
      willLock
        ? t('admin.users.toast.locked', 'User locked')
        : t('admin.users.toast.unlocked', 'User unlocked'),
      'success',
      3000
    )
  } catch (error) {
    console.error('Error toggling user lock:', error)
  } finally {
    actionLoading.value = false
  }
}

const bulkLockUsers = async () => {
  if (!selectedUsers.value.length) return
  bulkActionLoading.value = true
  try {
    const confirmed = await ui.confirm({
      title: t('admin.users.confirm.bulkLock.title', 'Lock selected users?'),
      message: t('admin.users.confirm.bulkLock.message', 'All selected users will be blocked from using the system. Continue?'),
      confirmText: t('admin.users.table.bulkLock', 'Lock selected'),
      cancelText: t('confirm.cancel', 'Cancel')
    })
    if (!confirmed) return
    const count = selectedUsers.value.length
  await Promise.all(selectedUsers.value.map(id => api.adminLockUser(id, true)))
  await fetchUsers()
  await fetchUserStats()
    // Success toast with count
    ui.pushToast(t('admin.users.toast.bulkLocked', { count }), 'success', 3000)
    selectedUsers.value = []
  } catch (error) {
    console.error('Error bulk locking users:', error)
  } finally {
    bulkActionLoading.value = false
  }
}

const bulkUnlockUsers = async () => {
  if (!selectedUsers.value.length) return
  bulkActionLoading.value = true
  try {
    const confirmed = await ui.confirm({
      title: t('admin.users.confirm.bulkUnlock.title', 'Unlock selected users?'),
      message: t('admin.users.confirm.bulkUnlock.message', 'All selected users will regain access to the system. Continue?'),
      confirmText: t('admin.users.table.bulkUnlock', 'Unlock selected'),
      cancelText: t('confirm.cancel', 'Cancel')
    })
    if (!confirmed) return
    const count = selectedUsers.value.length
  await Promise.all(selectedUsers.value.map(id => api.adminLockUser(id, false)))
  await fetchUsers()
  await fetchUserStats()
    // Success toast with count
    ui.pushToast(t('admin.users.toast.bulkUnlocked', { count }), 'success', 3000)
    selectedUsers.value = []
  } catch (error) {
    console.error('Error bulk unlocking users:', error)
  } finally {
    bulkActionLoading.value = false
  }
}

const deleteUser = async (user) => {
  try {
    // Confirm before proceeding - extra confirmation for deletion
    const confirmed = await ui.confirm({
      title: t('admin.users.confirm.deleteUser.title', 'Delete user permanently?'),
      message: t('admin.users.confirm.deleteUser.message', 'This user will be permanently removed from the system and lose access immediately. This action cannot be undone. Continue?'),
      confirmText: t('admin.users.actions.delete', 'Delete'),
      cancelText: t('confirm.cancel', 'Cancel'),
      variant: 'danger'
    })
    if (!confirmed) return
    
    actionLoading.value = true
    await api.adminDeleteUser(user.id)
    
    // Remove user from local arrays
    users.value = users.value.filter(u => u.id !== user.id)
    selectedUsers.value = selectedUsers.value.filter(id => id !== user.id)
    
    // Refresh stats to reflect the deletion
    await fetchUserStats()
    
    // Success toast
    ui.pushToast(
      t('admin.users.toast.deleted', 'User deleted successfully'),
      'success',
      3000
    )
  } catch (error) {
    console.error('Error deleting user:', error)
    ui.pushToast(
      t('admin.users.toast.deleteError', 'Failed to delete user'),
      'error',
      4000
    )
  } finally {
    actionLoading.value = false
  }
}

// Expose view function for buttons
function viewUser(userId) {
  router.push({ name: 'admin-user-detail', params: { id: userId } })
}

// Lifecycle
onMounted(async () => {
  await refreshData()
})
</script>