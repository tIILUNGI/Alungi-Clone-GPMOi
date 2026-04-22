<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <ChartBarIcon class="w-8 h-8 text-brand-primary" />
          {{ t('admin.overview.title') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ t('admin.overview.subtitle') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <ActionButton
          :text="t('admin.overview.actions.refresh')"
          variant="primary"
          size="sm"
          @click="refreshAllData"
        >
          <template #leftIcon>
            <ArrowPathIcon :class="['w-4 h-4', { 'animate-spin': loading }]" />
          </template>
        </ActionButton>
      </div>
    </div>

    <!-- System Overview Stats - Dados reais do SystemStatsResponse -->
    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="systemLoading ? StatsCardSkeleton : StatsCard"
        :value="systemStats?.totalUsers || 0"
        :label="t('admin.overview.stats.totalUsers')"
        :description="'Registered platform users'"
        :icon-component="UsersIcon"
        variant="primary"
        :loading="systemLoading"
      />
      
      <component :is="systemLoading ? StatsCardSkeleton : StatsCard"
        :value="systemStats?.totalCertifications || 0"
        :label="t('admin.overview.stats.totalCertifications')"
        :description="'Available certifications'"
        :icon-component="AcademicCapIcon"
        variant="secondary"
        :loading="systemLoading"
      />
      
      <component :is="systemLoading ? StatsCardSkeleton : StatsCard"
        :value="formatCurrency(systemStats?.revenueTotal)"
        :label="t('admin.overview.stats.totalRevenue')"
        :description="'Total platform revenue'"
        :icon-component="BanknotesIcon"
        variant="success"
        :loading="systemLoading"
      />
      
      <component :is="systemLoading ? StatsCardSkeleton : StatsCard"
        :value="`${systemStats?.passRate?.toFixed(1) || 0}%`"
        :label="t('admin.overview.stats.passRate')"
        :description="'Overall exam success rate'"
        :icon-component="CheckBadgeIcon"
        variant="warning"
        :loading="systemLoading"
      />
    </div>

    <!-- Detailed Analytics Section -->
    <div class="grid gap-6 lg:grid-cols-2 xl:grid-cols-3">
      <!-- User Analytics -->
      <div class="card p-6 space-y-6">
        <div class="flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-3">
            <div class="p-2 rounded-lg bg-blue-50 dark:bg-blue-900/20">
              <UserGroupIcon class="w-5 h-5 text-blue-600 dark:text-blue-400" />
            </div>
            {{ t('admin.overview.stats.userStats') }}
          </h3>
        </div>
        
        <div v-if="userLoading" class="space-y-4">
          <div v-for="i in 4" :key="i" class="animate-pulse">
            <div class="flex justify-between items-center">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-2/3"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-1/4"></div>
            </div>
          </div>
        </div>
        
        <div v-else class="space-y-4">
          <div class="flex justify-between items-center p-3 rounded-lg bg-gray-50 dark:bg-gray-800/50">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.totalUsers') }}</span>
            <span class="text-lg font-bold text-gray-900 dark:text-white">{{ formatNumber(userStats?.totalUsers) }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-green-50 dark:hover:bg-green-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.activeUsers') }}</span>
            <span class="text-lg font-bold text-green-600 dark:text-green-400">{{ formatNumber(userStats?.activeUsers) }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-blue-50 dark:hover:bg-blue-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.newUsersThisMonth') }}</span>
            <span class="text-lg font-bold text-blue-600 dark:text-blue-400">{{ formatNumber(userStats?.newUsersThisMonth) }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-purple-50 dark:hover:bg-purple-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.verificationRate') }}</span>
            <span class="text-lg font-bold text-purple-600 dark:text-purple-400">{{ userStats?.verificationRate?.toFixed(1) || 0 }}%</span>
          </div>
        </div>
      </div>

      <!-- Exam Analytics -->
      <div class="card p-6 space-y-6">
        <div class="flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-3">
            <div class="p-2 rounded-lg bg-emerald-50 dark:bg-emerald-900/20">
              <DocumentCheckIcon class="w-5 h-5 text-emerald-600 dark:text-emerald-400" />
            </div>
            {{ t('admin.overview.stats.examStats') }}
          </h3>
        </div>
        
        <div v-if="examLoading" class="space-y-4">
          <div v-for="i in 4" :key="i" class="animate-pulse">
            <div class="flex justify-between items-center">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-2/3"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-1/4"></div>
            </div>
          </div>
        </div>
        
        <div v-else class="space-y-4">
          <div class="flex justify-between items-center p-3 rounded-lg bg-gray-50 dark:bg-gray-800/50">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.totalExams') }}</span>
            <span class="text-lg font-bold text-gray-900 dark:text-white">{{ formatNumber(examStats?.totalExams) }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-green-50 dark:hover:bg-green-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.passedExams') }}</span>
            <span class="text-lg font-bold text-green-600 dark:text-green-400">{{ formatNumber(examStats?.passedExams) }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-blue-50 dark:hover:bg-blue-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.averageScore') }}</span>
            <span class="text-lg font-bold text-blue-600 dark:text-blue-400">{{ examStats?.averageScore?.toFixed(1) || 0 }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-orange-50 dark:hover:bg-orange-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.pendingApplications') }}</span>
            <span class="text-lg font-bold text-orange-600 dark:text-orange-400">{{ formatNumber(examStats?.pendingApplications) }}</span>
          </div>
        </div>
      </div>

      <!-- Financial Analytics -->
      <div class="card p-6 space-y-6">
        <div class="flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-3">
            <div class="p-2 rounded-lg bg-purple-50 dark:bg-purple-900/20">
              <CurrencyDollarIcon class="w-5 h-5 text-purple-600 dark:text-purple-400" />
            </div>
            {{ t('admin.overview.stats.financial') }}
          </h3>
        </div>
        
        <div v-if="financialLoading" class="space-y-4">
          <div v-for="i in 4" :key="i" class="animate-pulse">
            <div class="flex justify-between items-center">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-2/3"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-1/4"></div>
            </div>
          </div>
        </div>
        
        <div v-else class="space-y-4">
          <div class="flex justify-between items-center p-3 rounded-lg bg-gray-50 dark:bg-gray-800/50">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.revenueTotal') }}</span>
            <span class="text-lg font-bold text-gray-900 dark:text-white">{{ formatCurrency(financialStats?.revenueTotal) }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-green-50 dark:hover:bg-green-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.revenueThisMonth') }}</span>
            <span class="text-lg font-bold text-green-600 dark:text-green-400">{{ formatCurrency(financialStats?.revenueThisMonth) }}</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-blue-50 dark:hover:bg-blue-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.growthRate') }}</span>
            <span class="text-lg font-bold text-blue-600 dark:text-blue-400">{{ financialStats?.growthRate?.toFixed(1) || 0 }}%</span>
          </div>
          <div class="flex justify-between items-center p-3 rounded-lg hover:bg-orange-50 dark:hover:bg-orange-900/10 transition-colors">
            <span class="text-sm font-medium text-gray-600 dark:text-gray-400">{{ t('admin.overview.stats.pendingPayments') }}</span>
            <span class="text-lg font-bold text-orange-600 dark:text-orange-400">{{ formatNumber(financialStats?.pendingPayments) }}</span>
          </div>
        </div>
      </div>
    </div>

    <!-- Certificate Analytics Section -->
    <div class="card p-6 space-y-6">
      <div class="flex items-center justify-between">
        <h3 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-3">
          <div class="p-2 rounded-lg bg-emerald-50 dark:bg-emerald-900/20">
            <AcademicCapIcon class="w-5 h-5 text-emerald-600 dark:text-emerald-400" />
          </div>
          {{ t('admin.overview.stats.certificateStats') }}
        </h3>
      </div>
      
      <div v-if="certificateLoading" class="grid gap-4 md:grid-cols-2 lg:grid-cols-4">
        <div v-for="i in 4" :key="i" class="text-center p-4 bg-gray-50 dark:bg-gray-800/50 rounded-lg animate-pulse">
          <div class="h-8 bg-gray-200 dark:bg-gray-700 rounded w-16 mx-auto mb-2"></div>
          <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24 mx-auto"></div>
        </div>
      </div>
      
      <div v-else class="grid gap-4 md:grid-cols-2 lg:grid-cols-4">
        <div class="text-center p-4 bg-emerald-50 dark:bg-emerald-900/20 rounded-lg border border-emerald-200 dark:border-emerald-800 hover:bg-emerald-100 dark:hover:bg-emerald-900/30 transition-colors">
          <div class="text-2xl font-bold text-emerald-600 dark:text-emerald-400">{{ formatNumber(certificateStats?.certificatesIssued) }}</div>
          <div class="text-sm font-medium text-emerald-700 dark:text-emerald-300">{{ t('admin.overview.stats.certificatesIssued') }}</div>
        </div>
        <div class="text-center p-4 bg-blue-50 dark:bg-blue-900/20 rounded-lg border border-blue-200 dark:border-blue-800 hover:bg-blue-100 dark:hover:bg-blue-900/30 transition-colors">
          <div class="text-2xl font-bold text-blue-600 dark:text-blue-400">{{ formatNumber(certificateStats?.certificatesActive) }}</div>
          <div class="text-sm font-medium text-blue-700 dark:text-blue-300">{{ t('admin.overview.stats.certificatesActive') }}</div>
        </div>
        <div class="text-center p-4 bg-yellow-50 dark:bg-yellow-900/20 rounded-lg border border-yellow-200 dark:border-yellow-800 hover:bg-yellow-100 dark:hover:bg-yellow-900/30 transition-colors">
          <div class="text-2xl font-bold text-yellow-600 dark:text-yellow-400">{{ formatNumber(certificateStats?.certificatesExpired) }}</div>
          <div class="text-sm font-medium text-yellow-700 dark:text-yellow-300">{{ t('admin.overview.stats.certificatesExpired') }}</div>
        </div>
        <div class="text-center p-4 bg-red-50 dark:bg-red-900/20 rounded-lg border border-red-200 dark:border-red-800 hover:bg-red-100 dark:hover:bg-red-900/30 transition-colors">
          <div class="text-2xl font-bold text-red-600 dark:text-red-400">{{ formatNumber(certificateStats?.certificatesRevoked) }}</div>
          <div class="text-sm font-medium text-red-700 dark:text-red-300">{{ t('admin.overview.stats.certificatesRevoked') }}</div>
        </div>
      </div>
    </div>

    <!-- Analytics Charts Section -->
    <div class="grid gap-6 lg:grid-cols-2">
      <!-- User Registrations Chart -->
      <div class="card p-6 space-y-6">
        <div class="flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-3">
            <div class="p-2 rounded-lg bg-blue-50 dark:bg-blue-900/20">
              <ChartBarIcon class="w-5 h-5 text-blue-600 dark:text-blue-400" />
            </div>
            {{ t('admin.overview.charts.userRegistrations') }}
          </h3>
        </div>
        
        <div v-if="userLoading" class="h-80 flex items-center justify-center bg-gray-50 dark:bg-gray-800/50 rounded-lg animate-pulse">
          <div class="text-center">
            <div class="w-16 h-16 bg-gray-200 dark:bg-gray-700 rounded-lg mx-auto mb-4"></div>
            <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-32 mx-auto"></div>
          </div>
        </div>
        
        <div v-else-if="registrationChartData.length === 0" class="h-80 flex items-center justify-center bg-gray-50 dark:bg-gray-800/50 rounded-lg">
          <div class="text-center">
            <ChartBarIcon class="w-12 h-12 text-gray-400 mx-auto mb-3" />
            <p class="text-sm text-gray-600 dark:text-gray-400">{{ t('admin.overview.charts.noRegistrationData') }}</p>
          </div>
        </div>
        
        <div v-else class="h-80">
          <apexchart 
            type="area" 
            height="320" 
            :options="registrationChartOptions" 
            :series="registrationChartSeries"
          />
        </div>
      </div>

      <!-- Users by Country Chart -->
      <div class="card p-6 space-y-6">
        <div class="flex items-center justify-between">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-3">
            <div class="p-2 rounded-lg bg-green-50 dark:bg-green-900/20">
              <UserGroupIcon class="w-5 h-5 text-green-600 dark:text-green-400" />
            </div>
            {{ t('admin.overview.charts.usersByCountry') }}
          </h3>
        </div>
        
        <div v-if="userLoading" class="h-80 flex items-center justify-center bg-gray-50 dark:bg-gray-800/50 rounded-lg animate-pulse">
          <div class="text-center">
            <div class="w-16 h-16 bg-gray-200 dark:bg-gray-700 rounded-lg mx-auto mb-4"></div>
            <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-32 mx-auto"></div>
          </div>
        </div>
        
        <div v-else-if="countryChartData.length === 0" class="h-80 flex items-center justify-center bg-gray-50 dark:bg-gray-800/50 rounded-lg">
          <div class="text-center">
            <UserGroupIcon class="w-12 h-12 text-gray-400 mx-auto mb-3" />
            <p class="text-sm text-gray-600 dark:text-gray-400">{{ t('admin.overview.charts.noCountryData') }}</p>
          </div>
        </div>
        
        <div v-else class="h-80">
          <apexchart 
            type="donut" 
            height="320" 
            :options="countryChartOptions" 
            :series="countryChartData"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'

// Components
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import ActionButton from '@/components/ActionButton.vue'
import VueApexCharts from 'vue3-apexcharts'

const apexchart = VueApexCharts

// Icons
import {
  ChartBarIcon,
  UserGroupIcon,
  AcademicCapIcon,
  BanknotesIcon,
  ArrowPathIcon,
  DocumentCheckIcon,
  CurrencyDollarIcon,
  CheckBadgeIcon,
  UsersIcon
} from '@heroicons/vue/24/outline'

// Stores
import { useAdminStore } from '@/stores/admin'

// Composables
import { useToast } from '@/composables/useToast'
import { toDayjs } from '@/utils/temporal'

const { t } = useI18n()
const router = useRouter()
const adminStore = useAdminStore()
const { showToast } = useToast()

// Reactive state - Estados de loading independentes
const loading = ref(false) // Para refresh geral
const systemLoading = ref(false)
const userLoading = ref(false)
const examLoading = ref(false)
const certificateLoading = ref(false)
const financialLoading = ref(false)

// Dashboard data - usando APENAS os campos reais dos DTOs
const systemStats = ref(null)
const userStats = ref(null)
const examStats = ref(null)
const certificateStats = ref(null)
const financialStats = ref(null)

// Chart data computed properties
const registrationChartData = computed(() => {
  if (!userStats.value?.registrationsByDate) return []
  
  return Object.entries(userStats.value.registrationsByDate)
    .sort(([a], [b]) => {
      const left = toDayjs(a)
      const right = toDayjs(b)
      if (!left || !right) return 0
      return left.valueOf() - right.valueOf()
    })
    .map(([date, count]) => {
      const parsed = toDayjs(date)
      return {
        x: parsed ? parsed.valueOf() : 0,
        y: count
      }
    })
})

const registrationChartSeries = computed(() => [{
  name: t('admin.overview.charts.newRegistrations'),
  data: registrationChartData.value
}])

const registrationChartOptions = computed(() => ({
  chart: {
    type: 'area',
    animations: { enabled: true },
    toolbar: { show: false },
    zoom: { enabled: false }
  },
  colors: ['#3B82F6'],
  fill: {
    type: 'gradient',
    gradient: {
      shade: 'light',
      type: 'vertical',
      opacityFrom: 0.7,
      opacityTo: 0.1,
    }
  },
  stroke: {
    curve: 'smooth',
    width: 2
  },
  xaxis: {
    type: 'datetime',
    labels: {
      format: 'dd/MM',
      style: {
        colors: '#6B7280',
        fontSize: '12px'
      }
    }
  },
  yaxis: {
    labels: {
      style: {
        colors: '#6B7280',
        fontSize: '12px'
      }
    },
    decimalsInFloat: 0
  },
  grid: {
    borderColor: '#E5E7EB',
    strokeDashArray: 3
  },
  dataLabels: { enabled: false },
  tooltip: {
    x: { format: 'dd/MM/yyyy' },
    theme: 'light'
  }
}))

const countryChartData = computed(() => {
  if (!userStats.value?.usersByCountry) return []
  
  return Object.values(userStats.value.usersByCountry)
})

const countryChartLabels = computed(() => {
  if (!userStats.value?.usersByCountry) return []
  
  return Object.keys(userStats.value.usersByCountry)
})

const countryChartOptions = computed(() => ({
  chart: {
    type: 'donut',
    animations: { enabled: true }
  },
  colors: ['#10B981', '#3B82F6', '#F59E0B', '#EF4444', '#8B5CF6', '#F97316', '#06B6D4'],
  labels: countryChartLabels.value,
  legend: {
    position: 'bottom',
    fontSize: '12px',
    fontFamily: 'Inter, sans-serif',
    labels: {
      colors: '#6B7280'
    }
  },
  plotOptions: {
    pie: {
      donut: {
        size: '60%',
        labels: {
          show: true,
          total: {
            show: true,
            label: t('admin.overview.charts.totalUsers'),
            fontSize: '14px',
            fontWeight: 600,
            color: '#374151'
          }
        }
      }
    }
  },
  dataLabels: {
    enabled: true,
    formatter: (val) => `${val.toFixed(1)}%`
  },
  tooltip: {
    y: {
      formatter: (value) => `${formatNumber(value)} ${t('admin.overview.charts.users')}`
    }
  }
}))

// Helper functions para formatação
const formatNumber = (value) => {
  if (value == null || value === undefined) return '-'
  try {
    return new Intl.NumberFormat('en-US').format(value)
  } catch {
    return String(value)
  }
}

const formatCurrency = (value, currency = 'USD') => {
  if (value == null || value === undefined) return '-'
  try {
    return new Intl.NumberFormat('en-US', { 
      style: 'currency', 
      currency: currency 
    }).format(value)
  } catch {
    return `$${value}`
  }
}

// Methods usando APENAS os endpoints reais - Carregamento independente
const fetchSystemStats = async () => {
  systemLoading.value = true
  try {
    const response = await adminStore.fetchSystemStats()
    systemStats.value = response
  } catch (error) {
    console.error('Erro ao carregar estatísticas do sistema:', error)
    showToast(t('admin.overview.messages.systemStatsError'), 'error')
  } finally {
    systemLoading.value = false
  }
}

const fetchUserStats = async () => {
  userLoading.value = true
  try {
    const response = await adminStore.fetchUserStats()
    userStats.value = response
  } catch (error) {
    console.error('Erro ao carregar estatísticas de usuários:', error)
    showToast(t('admin.overview.messages.userStatsError'), 'error')
  } finally {
    userLoading.value = false
  }
}

const fetchExamStats = async () => {
  examLoading.value = true
  try {
    const response = await adminStore.fetchExamStats()
    examStats.value = response
  } catch (error) {
    console.error('Erro ao carregar estatísticas de exames:', error)
    showToast(t('admin.overview.messages.examStatsError'), 'error')
  } finally {
    examLoading.value = false
  }
}

const fetchCertificateStats = async () => {
  certificateLoading.value = true
  try {
    const response = await adminStore.fetchCertificateStats()
    certificateStats.value = response
  } catch (error) {
    console.error('Erro ao carregar estatísticas de certificados:', error)
    showToast(t('admin.overview.messages.certificateStatsError'), 'error')
  } finally {
    certificateLoading.value = false
  }
}

const fetchFinancialStats = async () => {
  financialLoading.value = true
  try {
    const response = await adminStore.fetchFinancialStats()
    financialStats.value = response
  } catch (error) {
    console.error('Erro ao carregar estatísticas financeiras:', error)
    showToast(t('admin.overview.messages.financialStatsError'), 'error')
  } finally {
    financialLoading.value = false
  }
}

const fetchDashboardData = async () => {
  // Carrega todos os dados de forma independente e paralela
  await Promise.all([
    fetchSystemStats(),
    fetchUserStats(),
    fetchExamStats(),
    fetchCertificateStats(),
    fetchFinancialStats()
  ])
}

const refreshAllData = async () => {
  loading.value = true
  try {
    await fetchDashboardData()
  } finally {
    loading.value = false
  }
}

// Lifecycle
onMounted(() => {
  fetchDashboardData()
})
</script>
