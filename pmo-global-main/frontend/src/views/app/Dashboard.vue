<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <HomeIcon class="w-8 h-8 text-brand-primary" />
          {{ t('dash.welcome', { name: overview?.displayName || user?.name || 'User' }) }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ t('dash.subtitle') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <ActionButton
          :text="t('dash.browseExams')"
          variant="outline"
          size="sm"
          :left-icon="AcademicCapIcon"
          @click="$router.push('/app/exams')"
        />
        <ActionButton
          :text="t('dash.viewCertificates')"
          variant="primary"
          size="sm"
          :left-icon="ShieldCheckIcon"
          @click="$router.push('/app/certificates')"
        />
      </div>
    </div>

    <!-- Stats Overview Cards -->
    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="loadingOverview ? StatsCardSkeleton : StatsCard"
        :value="overview?.activeCertifications || 0"
        :label="t('dash.activeCertifications')"
        :description="t('dash.activeCertificationsDesc')"
        :icon-component="BookOpenIcon"
        variant="primary"
        :clickable="true"
        @click="$router.push('/app/exams')"
      />
      
      <component :is="loadingOverview ? StatsCardSkeleton : StatsCard"
        :value="overview?.earnedCertificates || 0"
        :label="t('dash.certificates')"
        :description="t('dash.certificatesDesc')"
        :icon-component="TrophyIcon"
        variant="secondary"
        :clickable="true"
        @click="$router.push('/app/certificates')"
      />
      
      <component :is="loadingOverview ? StatsCardSkeleton : StatsCard"
        :value="overview?.unreadNotifications || 0"
        :label="t('dash.notifications')"
        :description="t('dash.notificationsDesc')"
        :icon-component="BellIcon"
        variant="warning"
      />
      
      <component :is="loadingOverview ? StatsCardSkeleton : StatsCard"
        :value="nextEventDays"
        :label="t('dash.nextEvent')"
        :description="nextEventDescription"
        :suffix="overview?.nextEvent ? t('dash.days') : ''"
        :icon-component="CalendarDaysIcon"
        variant="info"
        :clickable="!!overview?.nextEvent"
        @click="goToNextEvent"
      />
    </div>

    <!-- Membership Status Card -->
    <div v-if="membershipStatus && membershipStatus !== 'NONE'" 
         class="card p-5 flex flex-col sm:flex-row items-start sm:items-center gap-4"
         :class="{
           'border-l-4 border-l-green-500': membershipStatus === 'ACTIVE',
           'border-l-4 border-l-yellow-500': membershipStatus === 'PENDING',
           'border-l-4 border-l-red-500': membershipStatus === 'REJECTED',
           'border-l-4 border-l-gray-400': membershipStatus === 'EXPIRED',
         }">
      <div class="flex-1">
        <div class="flex items-center gap-2 mb-1">
          <UserGroupIcon class="w-5 h-5" :class="{
            'text-green-600 dark:text-green-400': membershipStatus === 'ACTIVE',
            'text-yellow-600 dark:text-yellow-400': membershipStatus === 'PENDING',
            'text-red-600 dark:text-red-400': membershipStatus === 'REJECTED',
            'text-gray-500': membershipStatus === 'EXPIRED',
          }" />
          <span class="text-sm font-semibold text-gray-900 dark:text-white">
            {{ t(`membership.${membershipStatus === 'ACTIVE' ? 'activeTitle' : membershipStatus === 'PENDING' ? 'pendingTitle' : membershipStatus === 'REJECTED' ? 'rejectedTitle' : 'expiredTitle'}`) }}
          </span>
          <span class="inline-flex items-center rounded-full px-2 py-0.5 text-xs font-medium"
                :class="{
                  'bg-green-100 text-green-700 dark:bg-green-900/30 dark:text-green-300': membershipStatus === 'ACTIVE',
                  'bg-yellow-100 text-yellow-700 dark:bg-yellow-900/30 dark:text-yellow-300': membershipStatus === 'PENDING',
                  'bg-red-100 text-red-700 dark:bg-red-900/30 dark:text-red-300': membershipStatus === 'REJECTED',
                  'bg-gray-100 text-gray-700 dark:bg-gray-800 dark:text-gray-300': membershipStatus === 'EXPIRED',
                }">
            {{ t(`membership.status.${membershipStatus}`) }}
          </span>
        </div>
        <p class="text-sm text-gray-600 dark:text-gray-400">
          <template v-if="membershipStatus === 'ACTIVE'">
            {{ t('membership.type.' + (membershipType || 'INDIVIDUAL')) }}
            <span v-if="membershipEndDate" class="ml-1">· {{ t('membership.validUntil') }}: {{ formatDate(membershipEndDate) }}</span>
          </template>
          <template v-else-if="membershipStatus === 'PENDING'">
            {{ t('membership.pendingDescription') }}
          </template>
          <template v-else-if="membershipStatus === 'EXPIRED'">
            {{ t('membership.expiredDescription') }}
          </template>
        </p>
      </div>
      <ActionButton
        :text="t('nav.membership')"
        variant="ghost"
        size="sm"
        @click="router.push({ name: 'membership' })"
      />
    </div>

    <!-- Detailed Statistics -->
    <div class="card p-6">
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-xl font-semibold text-gray-900 dark:text-white flex items-center gap-2">
          <ChartBarIcon class="w-6 h-6 text-brand-primary" />
          {{ t('dash.yourStatistics') }}
        </h2>
        <ActionButton
          v-if="!loadingStats"
          :text="t('dash.refresh')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowPathIcon"
          @click="refreshStats"
        />
      </div>

      <div v-if="loadingStats" class="grid gap-6 md:grid-cols-3">
        <div v-for="n in 6" :key="n" class="animate-pulse">
          <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24 mb-2"></div>
          <div class="h-8 bg-gray-200 dark:bg-gray-700 rounded w-16"></div>
        </div>
      </div>

      <div v-else-if="errorStats" class="py-8">
        <EmptyState
          :title="t('dash.errorLoadingStats')"
          :description="t('dash.errorLoadingStatsDesc')"
          icon="exclamation-triangle"
          size="sm"
          :primary-action="t('dash.retry')"
          primary-icon="arrow-path"
          @primary-action="loadStats"
        />
      </div>

      <div v-else class="space-y-6">
        <div class="grid gap-6 md:grid-cols-3">
          <div>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('dash.totalAttempts') }}</p>
            <p class="text-2xl font-bold text-gray-900 dark:text-white mt-1">{{ stats?.totalAttempts ?? 0 }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('dash.officialAttempts') }}</p>
            <p class="text-2xl font-bold text-gray-900 dark:text-white mt-1">{{ stats?.officialAttempts ?? 0 }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('dash.simulationAttempts') }}</p>
            <p class="text-2xl font-bold text-gray-900 dark:text-white mt-1">{{ stats?.simulationAttempts ?? 0 }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('dash.passRate') }}</p>
            <p class="text-2xl font-bold text-gray-900 dark:text-white mt-1">{{ formatPassRate(stats?.passRate) }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('dash.averageScore') }}</p>
            <p class="text-2xl font-bold text-gray-900 dark:text-white mt-1">{{ formatScore(stats?.averageScore) }}</p>
          </div>
          <div>
            <p class="text-sm text-gray-500 dark:text-gray-400">{{ t('dash.bestScore') }}</p>
            <div class="mt-1">
              <p class="text-2xl font-bold text-gray-900 dark:text-white">{{ formatScore(stats?.bestScore) }}</p>
              <p v-if="stats?.bestScoreCertification" class="text-xs text-gray-500 dark:text-gray-400 mt-1">
                {{ t('dash.bestScoreCertification', { name: stats.bestScoreCertification }) }}
              </p>
            </div>
          </div>
        </div>

        <div class="grid gap-6 lg:grid-cols-2">
          <div class="rounded-xl border border-gray-200/70 dark:border-gray-700/60 bg-gray-50 dark:bg-gray-800/40 p-5">
            <h3 class="text-sm font-semibold text-gray-900 dark:text-white">{{ t('dash.lastAttempt') }}</h3>
            <p class="text-xs text-gray-500 dark:text-gray-400 mt-1">{{ t('dash.lastAttemptDesc') }}</p>

            <div v-if="stats?.lastAttempt" class="mt-4 space-y-3">
              <div>
                <p class="text-sm font-medium text-gray-900 dark:text-white">{{ stats.lastAttempt.certificationName }}</p>
                <p class="text-xs text-gray-500 dark:text-gray-400">
                  {{ formatAttemptType(stats.lastAttempt.attemptType) }} • {{ formatScore(stats.lastAttempt.score) }}
                </p>
              </div>
              <div class="text-xs text-gray-500 dark:text-gray-400">
                {{ formatDateTime(stats.lastAttempt.completedAt) }}
              </div>
              <ActionButton
                v-if="stats.lastAttempt.attemptId"
                :text="t('dash.viewAttempt')"
                variant="ghost"
                size="sm"
                :right-icon="ArrowRightIcon"
                @click="goToAttempt(stats.lastAttempt)"
              />
            </div>

            <div v-else class="mt-4 text-sm text-gray-500 dark:text-gray-400">
              {{ t('dash.lastAttemptEmpty') }}
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Main Content Grid -->
    <div class="grid gap-8 lg:grid-cols-3">
      <!-- Certifications Progress -->
      <div class="lg:col-span-2">
        <div class="card p-6">
          <div class="flex items-center justify-between mb-6">
            <h2 class="text-xl font-semibold text-gray-900 dark:text-white flex items-center gap-2">
              <AcademicCapIcon class="w-6 h-6 text-brand-primary" />
              {{ t('dash.certificationsProgress') }}
            </h2>
            <ActionButton
              :text="t('dash.viewAll')"
              variant="ghost"
              size="sm"
              :right-icon="ArrowRightIcon"
              @click="$router.push('/app/exams')"
            />
          </div>
          
          <div v-if="loadingProgress" class="space-y-4">
            <div v-for="n in 3" :key="n" class="animate-pulse">
              <div class="flex items-center justify-between mb-2">
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-1/2"></div>
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-16"></div>
              </div>
              <div class="h-2 bg-gray-200 dark:bg-gray-700 rounded-full"></div>
            </div>
          </div>
          
          <div v-else-if="errorProgress" class="py-8">
            <EmptyState
              :title="t('dash.errorLoadingProgress')"
              :description="t('dash.errorLoadingProgressDesc')"
              icon="exclamation-triangle"
              size="sm"
              :primary-action="t('dash.retry')"
              @primary-action="loadProgress"
            />
          </div>
          
          <div v-else-if="!certificationsProgress || certificationsProgress.length === 0" class="py-8">
            <EmptyState
              :title="t('dash.noCertifications')"
              :description="t('dash.noCertificationsDesc')"
              icon="academic-cap"
              size="sm"
              :primary-action="t('dash.browseCertifications')"
              primary-icon="magnifying-glass"
              @primary-action="$router.push('/app/exams')"
            />
          </div>
          
          <div v-else class="space-y-6">
            <div
              v-for="cert in certificationsProgress"
              :key="cert.certificationId"
              class="rounded-xl border border-gray-200/70 dark:border-gray-700/60 p-5 bg-white dark:bg-gray-800/60"
            >
              <div class="flex items-start justify-between gap-4">
                <div>
                  <h3 class="text-base font-semibold text-gray-900 dark:text-white">
                    {{ cert.name }}
                  </h3>
                  <p class="text-xs text-gray-500 dark:text-gray-400 mt-1" v-if="cert.code">
                    {{ cert.code }}
                  </p>
                </div>
                <span
                  v-if="cert.passed"
                  class="inline-flex items-center px-3 py-1 rounded-full text-xs font-semibold bg-emerald-100 text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-300"
                >
                  {{ t('dash.statusCompleted') }}
                </span>
              </div>

              <div class="grid sm:grid-cols-2 gap-3 mt-4 text-sm text-gray-600 dark:text-gray-300">
                <div class="flex items-center gap-2">
                  <DocumentTextIcon class="w-4 h-4" />
                  <span>{{ cert.attemptsCount }} {{ t('dash.attempts') }}</span>
                </div>
                <div>
                  {{ t('dash.bestScoreShort', { score: formatScore(cert.bestScore) }) }}
                </div>
                <div>
                  {{ t('dash.lastScoreShort', { score: formatScore(cert.lastScore) }) }}
                </div>
                <div>
                  {{ t('dash.lastActivity') }}: {{ formatRelativeDate(cert.lastActivity) }}
                </div>
              </div>
            </div>

            <div v-if="latestCertificates.length" class="pt-6 border-t border-gray-200 dark:border-gray-700">
              <h3 class="text-sm font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
                <TrophyIcon class="w-4 h-4 text-brand-primary" />
                {{ t('dash.recentCertificates') }}
              </h3>
              <div class="space-y-3">
                <div
                  v-for="cert in latestCertificates"
                  :key="cert.id"
                  class="flex items-center justify-between gap-3 rounded-lg bg-gray-50 dark:bg-gray-800/40 p-3"
                >
                  <div>
                    <p class="text-sm font-medium text-gray-900 dark:text-white">{{ cert.certificationName }}</p>
                    <p class="text-xs text-gray-500 dark:text-gray-400">
                      {{ formatDate(cert.issueDate) }}
                    </p>
                  </div>
                  <div class="flex items-center gap-3">
                    <span
                      class="text-xs font-semibold inline-flex items-center gap-1"
                      :class="cert.status === 'REVOKED' ? 'text-red-500' : 'text-emerald-500'"
                    >
                      <span>
                        {{ cert.status === 'REVOKED' ? t('dash.certificateRevoked') : t('dash.certificateIssued') }}
                      </span>
                    </span>
                    <ActionButton
                      size="sm"
                      variant="outline"
                      :text="t('dash.viewCertificate')"
                      @click="goToCertificates"
                    />
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Recent Activity & Upcoming Events -->
      <div class="space-y-8">
        <!-- Recent Activity -->
        <div class="card p-6">
          <h2 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-2 mb-6">
            <ClockIcon class="w-5 h-5 text-brand-primary" />
            {{ t('dash.recentActivity') }}
          </h2>
          
          <div v-if="loadingActivity" class="space-y-3">
            <div v-for="n in 3" :key="n" class="animate-pulse flex items-center gap-3">
              <div class="w-8 h-8 bg-gray-200 dark:bg-gray-700 rounded-full"></div>
              <div class="flex-1 space-y-2">
                <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-3/4"></div>
                <div class="h-2 bg-gray-200 dark:bg-gray-700 rounded w-1/2"></div>
              </div>
            </div>
          </div>
          
          <div v-else-if="errorActivity" class="py-4">
            <EmptyState
              :title="t('dash.errorLoadingActivity')"
              :description="t('dash.errorLoadingActivityDesc')"
              icon="exclamation-triangle"
              size="sm"
              :primary-action="t('dash.retry')"
              @primary-action="loadActivities"
            />
          </div>
          
          <div v-else-if="!activities || activities.length === 0" class="py-4">
            <EmptyState
              :title="t('dash.noActivity')"
              :description="t('dash.noActivityDesc')"
              icon="inbox"
              size="sm"
            />
          </div>
          
          <div v-else class="space-y-3">
            <div 
              v-for="activity in activities" 
              :key="activity.id || activity.timestamp || activity.title"
              :class="[
                'flex items-start gap-3 p-3 hover:bg-gray-50 dark:hover:bg-gray-700/50 rounded-lg transition-colors',
                activity.actionUrl ? 'cursor-pointer' : ''
              ]"
              @click="handleActivityClick(activity)"
            >
              <div class="w-8 h-8 rounded-full flex items-center justify-center flex-shrink-0" 
                :class="getActivityIconClasses(activity.type)">
                <component :is="getActivityIcon(activity.type)" class="w-4 h-4" />
              </div>
              <div class="flex-1 min-w-0">
                <p class="text-sm font-medium text-gray-900 dark:text-white truncate">
                  {{ activity.title }}
                </p>
                <p v-if="activity.description" class="text-xs text-gray-500 dark:text-gray-400 mt-1 line-clamp-2">
                  {{ activity.description }}
                </p>
                <p class="text-xs text-gray-500 dark:text-gray-400">
                  {{ formatActivityDate(activity.timestamp) }}
                </p>
              </div>
            </div>
            
            <!-- Weekly Summary if available -->
            <div v-if="weeklySummary" class="mt-4 pt-4 border-t border-gray-200 dark:border-gray-700">
              <p class="text-xs text-gray-500 dark:text-gray-400 mb-2">{{ t('dash.thisWeek') }}</p>
              <div class="grid grid-cols-2 gap-2 text-xs text-gray-600 dark:text-gray-300">
                <div>{{ weeklySummary.activeDays }} {{ t('dash.days') }}</div>
                <div>{{ weeklySummary.attemptsCount }} {{ t('dash.attemptsThisWeek') }}</div>
                <div>{{ weeklySummary.certificatesIssued }} {{ t('dash.certificatesIssued') }}</div>
                <div>{{ weeklySummary.certificatesRevoked }} {{ t('dash.certificatesRevoked') }}</div>
              </div>
            </div>
          </div>
        </div>

        <!-- Upcoming Events -->
        <div class="card p-6">
          <h2 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-2 mb-6">
            <CalendarIcon class="w-5 h-5 text-brand-primary" />
            {{ t('dash.upcomingEvents') }}
          </h2>
          
          <div v-if="loadingUpcoming" class="space-y-3">
            <div v-for="n in 2" :key="n" class="animate-pulse">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-3/4 mb-2"></div>
              <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-1/2"></div>
            </div>
          </div>
          
          <div v-else-if="errorUpcoming" class="py-4">
            <EmptyState
              :title="t('dash.errorLoadingUpcoming')"
              :description="t('dash.errorLoadingUpcomingDesc')"
              icon="exclamation-triangle"
              size="sm"
              :primary-action="t('dash.retry')"
              @primary-action="loadUpcoming"
            />
          </div>
          
          <div v-else-if="!upcomingEvents || upcomingEvents.length === 0" class="py-4">
            <EmptyState
              :title="t('dash.noUpcoming')"
              :description="t('dash.noUpcomingDesc')"
              icon="calendar"
              size="sm"
            />
          </div>
          
          <div v-else class="space-y-4">
            <div 
              v-for="event in upcomingEvents" 
              :key="event.id || event.title"
              class="p-3 bg-gray-50 dark:bg-gray-700/50 rounded-lg"
            >
              <div class="flex items-start justify-between gap-2">
                <div class="flex-1">
                  <p class="text-sm font-medium text-gray-900 dark:text-white">
                    {{ event.title }}
                  </p>
                  <p v-if="event.certification" class="text-xs text-gray-500 dark:text-gray-400">
                    {{ event.certification }}
                  </p>
                  <p class="text-xs text-gray-500 dark:text-gray-400 mt-1">
                    {{ formatEventDate(event.dateTime, event.onDemand) }}
                  </p>
                </div>
                <div class="flex flex-col items-end gap-1 text-xs">
                  <span v-if="event.onDemand" class="inline-flex items-center px-2 py-1 rounded-md font-medium bg-blue-100 text-blue-600 dark:bg-blue-900/40 dark:text-blue-300">
                    {{ t('dash.onDemand') }}
                  </span>
                  <span v-else class="inline-flex items-center px-2 py-1 rounded-md font-medium bg-brand-primary/10 text-brand-primary">
                    {{ event.daysRemaining }} {{ t('dash.daysLeft') }}
                  </span>
                  <span v-if="event.durationMinutes" class="text-gray-500 dark:text-gray-400">
                    {{ t('dash.durationMinutes', { minutes: event.durationMinutes }) }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { useMembershipStore } from '@/stores/membership'
import api from '@/services/api'
import dayjs from 'dayjs'
import {
  formatDateDisplay,
  formatDateTimeDisplay,
  toDayjs
} from '@/utils/temporal'

// Components
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import ActionButton from '@/components/ActionButton.vue'
import EmptyState from '@/components/EmptyState.vue'

// Heroicons
import {
  HomeIcon,
  CalendarDaysIcon,
  TrophyIcon,
  BookOpenIcon,
  AcademicCapIcon,
  ShieldCheckIcon,
  BellIcon,
  ChartBarIcon,
  ArrowPathIcon,
  ArrowRightIcon,
  ClockIcon,
  CalendarIcon,
  DocumentTextIcon,
  UserGroupIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()
const router = useRouter()
const authStore = useAuthStore()
const membershipStore = useMembershipStore()

// Membership
const membershipData = computed(() => membershipStore.myMembership)
const membershipStatus = computed(() => {
  return membershipData.value?.membershipStatus || membershipData.value?.currentMembership?.status || 'NONE'
})
const membershipType = computed(() => {
  return membershipData.value?.membershipType || membershipData.value?.currentMembership?.type || null
})
const membershipEndDate = computed(() => membershipData.value?.currentMembership?.endDate || null)

// State
const loadingOverview = ref(true)
const loadingStats = ref(true)
const loadingProgress = ref(true)
const loadingActivity = ref(true)
const loadingUpcoming = ref(true)

const errorStats = ref(false)
const errorProgress = ref(false)
const errorActivity = ref(false)
const errorUpcoming = ref(false)

const overview = ref(null)
const stats = ref(null)
const certificationsProgress = ref([])
const latestCertificates = ref([])
const activities = ref([])
const upcomingEvents = ref([])
const weeklySummary = ref(null)

// Computed
const user = computed(() => authStore.user)

const nextEventDays = computed(() => {
  if (!overview.value?.nextEvent) return '—'
  return overview.value.nextEvent.daysRemaining ?? 0
})

const nextEventDescription = computed(() => {
  if (!overview.value?.nextEvent) return t('dash.noUpcomingEvents')
  return overview.value.nextEvent.title
})

// Methods
const loadOverview = async () => {
  try {
    loadingOverview.value = true
    overview.value = await api.getDashboardOverview()
  } catch (error) {
    console.error('Error loading dashboard overview:', error)
    overview.value = null
  } finally {
    loadingOverview.value = false
  }
}

const loadStats = async () => {
  try {
    loadingStats.value = true
    errorStats.value = false
    stats.value = await api.getDashboardStats()
  } catch (error) {
    console.error('Error loading dashboard stats:', error)
    errorStats.value = true
    stats.value = null
  } finally {
    loadingStats.value = false
  }
}

const loadProgress = async () => {
  try {
    loadingProgress.value = true
    errorProgress.value = false
    const response = await api.getDashboardCertificationsProgress(5)
    certificationsProgress.value = response?.certifications || []
    latestCertificates.value = response?.latestCertificates || []
  } catch (error) {
    console.error('Error loading certifications progress:', error)
    errorProgress.value = true
    certificationsProgress.value = []
    latestCertificates.value = []
  } finally {
    loadingProgress.value = false
  }
}

const loadActivities = async () => {
  try {
    loadingActivity.value = true
    errorActivity.value = false
    const response = await api.getDashboardRecentActivities(10)
    activities.value = response?.activities || []
    weeklySummary.value = response?.weeklySummary || null
  } catch (error) {
    console.error('Error loading recent activities:', error)
    errorActivity.value = true
    activities.value = []
    weeklySummary.value = null
  } finally {
    loadingActivity.value = false
  }
}

const loadUpcoming = async () => {
  loadingUpcoming.value = true
  errorUpcoming.value = false

  try {
    const response = await api.getDashboardUpcoming(5)
    const sessions = response?.examSessions || []
    upcomingEvents.value = sessions.map(session => ({
      id: session.sessionId,
      title: session.sessionName || session.certificationName,
      certification: session.certificationName,
      dateTime: session.sessionDate,
      onDemand: session.onDemand,
      sessionType: session.sessionType,
      durationMinutes: session.durationMinutes,
      daysRemaining: session.daysUntil,
      enrollmentStatus: session.enrollmentStatus
    }))
  } catch (error) {
    console.error('Error loading upcoming events:', error)
    errorUpcoming.value = true
    upcomingEvents.value = []
  } finally {
    loadingUpcoming.value = false
  }
}

const refreshStats = async () => {
  await Promise.all([
    loadStats(),
    loadProgress(),
    loadActivities(),
    loadUpcoming()
  ])
}

const goToNextEvent = () => {
  if (overview.value?.nextEvent) {
    // Navigate based on event type
    router.push('/app/exams')
  }
}

// Formatters
const formatPassRate = (rate) => {
  if (rate === null || rate === undefined) return '—'
  return `${rate.toFixed(1)}%`
}

const formatScore = (score) => {
  if (score === null || score === undefined) return '—'
  return `${score.toFixed(1)}%`
}

const formatDate = (value) => formatDateDisplay(value)

const formatDateTime = (value) => formatDateTimeDisplay(value)

const formatRelativeDate = (timestamp) => {
  const parsed = toDayjs(timestamp)
  if (!parsed) return '—'

  const today = dayjs().startOf('day')
  const target = parsed.startOf('day')
  const diffDays = today.diff(target, 'day')

  if (diffDays === 0) {
    return t('dash.today')
  }
  if (diffDays === 1) {
    return t('dash.yesterday')
  }
  if (diffDays < 7) {
    return t('dash.daysAgo', { days: diffDays })
  }

  return formatDateDisplay(parsed)
}

const formatAttemptType = (attemptType) => {
  if (attemptType === 'OFFICIAL') {
    return t('dash.attemptTypeOfficial')
  }
  if (attemptType === 'SIMULATION') {
    return t('dash.attemptTypeSimulation')
  }
  return ''
}

const getActivityIconClasses = (type) => {
  const baseClasses = 'text-white'
  switch (type) {
    case 'EXAM_ATTEMPT':
      return `${baseClasses} bg-blue-500`
    case 'CERTIFICATE_ISSUED':
      return `${baseClasses} bg-emerald-500`
    case 'CERTIFICATE_REVOKED':
      return `${baseClasses} bg-red-500`
    case 'MATERIAL_PROGRESS':
      return `${baseClasses} bg-purple-500`
    default:
      return `${baseClasses} bg-gray-500`
  }
}

const getActivityIcon = (type) => {
  switch (type) {
    case 'EXAM_ATTEMPT':
      return DocumentTextIcon
    case 'CERTIFICATE_ISSUED':
      return ShieldCheckIcon
    case 'CERTIFICATE_REVOKED':
      return BellIcon
    case 'MATERIAL_PROGRESS':
      return BookOpenIcon
    default:
      return DocumentTextIcon
  }
}

const formatActivityDate = (timestamp) => {
  const parsed = toDayjs(timestamp)
  if (!parsed) return ''

  const today = dayjs().startOf('day')
  const target = parsed.startOf('day')
  const diffDays = today.diff(target, 'day')

  if (diffDays === 0) {
    return t('dash.today')
  }
  if (diffDays === 1) {
    return t('dash.yesterday')
  }
  if (diffDays < 7) {
    return t('dash.daysAgo', { days: diffDays })
  }

  return formatDateDisplay(parsed)
}

const formatEventDate = (dateTime, onDemand = false) => {
  if (onDemand) {
    return t('dash.onDemand')
  }
  if (!dateTime) {
    return '—'
  }
  return formatDateTimeDisplay(dateTime, 'MMM D • HH:mm')
}

const goToAttempt = (attempt) => {
  if (!attempt?.attemptId) {
    router.push('/app/exams')
    return
  }

  if (attempt.attemptType === 'SIMULATION') {
    router.push({ name: 'practice-result', params: { id: attempt.attemptId } })
    return
  }

  router.push({ name: 'exam-result', params: { id: attempt.attemptId } })
}

const goToCertificates = () => {
  router.push('/app/certificates')
}

const handleActivityClick = (activity) => {
  if (!activity) return

  if (activity.actionUrl) {
    router.push(activity.actionUrl)
    return
  }

  if (activity.type === 'EXAM_ATTEMPT' && stats.value?.lastAttempt) {
    goToAttempt(stats.value.lastAttempt)
  }
}

// Lifecycle
onMounted(async () => {
  await Promise.allSettled([
    loadOverview(),
    loadStats(),
    loadProgress(),
    loadActivities(),
    loadUpcoming(),
    membershipStore.fetchMyMembership()
  ])
})
</script>