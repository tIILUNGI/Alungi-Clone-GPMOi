<template>
  <Modal
    :open="true"
    :title="t('admin.examSessions.preview.title', 'Session Details')"
    size="lg"
    @close="$emit('close')"
  >
    <div v-if="session" class="space-y-6">
      <!-- Session Header -->
      <header class="flex items-start justify-between">
        <div class="space-y-2">
          <h2 class="text-2xl font-bold text-gray-900 dark:text-white">
            {{ session.name }}
          </h2>
          <div class="flex items-center gap-3">
            <span
              class="inline-flex items-center gap-1.5 rounded-full px-3 py-1 text-sm font-medium"
              :class="getStatusBadgeClass(session.status)"
            >
              <component :is="getStatusIcon(session.status)" class="h-4 w-4" />
              {{ getStatusLabel(session.status) }}
            </span>
            <span v-if="session.onDemand" class="inline-flex items-center gap-1 rounded-full bg-blue-100 px-2 py-1 text-xs font-medium text-blue-700 dark:bg-blue-900/30 dark:text-blue-300">
              <BoltIcon class="h-3 w-3" />
              {{ t('admin.examSessions.onDemand', 'On-Demand') }}
            </span>
          </div>
        </div>
      </header>

      <!-- Basic Information -->
      <section class="card p-6 space-y-4">
        <h3 class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <InformationCircleIcon class="h-5 w-5 text-brand-primary" />
          {{ t('admin.examSessions.preview.basicInfo', 'Basic Information') }}
        </h3>
        <div class="grid grid-cols-1 gap-4 md:grid-cols-2">
          <div class="flex items-center gap-3">
            <div class="flex-shrink-0 w-10 h-10 bg-gradient-to-r from-brand-primary to-brand-secondary rounded-lg flex items-center justify-center text-white text-sm font-bold">
              {{ getCertificationInitials(session) }}
            </div>
            <div class="min-w-0">
              <div class="font-medium text-gray-900 dark:text-white">{{ session.certificationCode }}</div>
              <div class="text-sm text-gray-500 dark:text-gray-400 truncate">{{ session.certificationTitle }}</div>
            </div>
          </div>
          <div class="space-y-2">
            <div>
              <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.preview.duration', 'Duration') }}
              </dt>
              <dd class="mt-1 text-gray-900 dark:text-white">
                {{ formatDuration(session.durationMinutes) }}
              </dd>
            </div>
            <div v-if="session.templateName">
              <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.preview.template', 'Exam Template') }}
              </dt>
              <dd class="mt-1 text-gray-900 dark:text-white">
                {{ session.templateName }}
              </dd>
            </div>
          </div>
        </div>
        <div v-if="session.description">
          <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
            {{ t('admin.examSessions.preview.description', 'Description') }}
          </dt>
          <dd class="mt-1 text-gray-900 dark:text-white">
            {{ session.description }}
          </dd>
        </div>
      </section>

      <!-- Scheduling Information -->
      <section v-if="!session.onDemand" class="card p-6 space-y-4">
        <h3 class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <CalendarDaysIcon class="h-5 w-5 text-brand-primary" />
          {{ t('admin.examSessions.preview.scheduling', 'Scheduling') }}
        </h3>
        <div class="grid grid-cols-1 gap-4 md:grid-cols-3">
          <div>
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.scheduledDate', 'Scheduled Date') }}
            </dt>
            <dd class="mt-1 text-gray-900 dark:text-white">
              {{ formatDate(session.scheduledDate) }}
            </dd>
          </div>
          <div>
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.scheduledTime', 'Scheduled Time') }}
            </dt>
            <dd class="mt-1 text-gray-900 dark:text-white">
              {{ formatTime(session.scheduledDate) }}
            </dd>
          </div>
          <div>
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.estimatedEnd', 'Estimated End') }}
            </dt>
            <dd class="mt-1 text-gray-900 dark:text-white">
              {{ formatEndTime(session.scheduledDate, session.durationMinutes) }}
            </dd>
          </div>
        </div>
        <div v-if="session.startWindowMinutes" class="grid grid-cols-1 md:grid-cols-3">
          <div>
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.startWindow', 'Start Window') }}
            </dt>
            <dd class="mt-1 text-gray-900 dark:text-white">
              {{ session.startWindowMinutes }} {{ t('common.minutes', 'minutes') }}
            </dd>
          </div>
        </div>
      </section>

      <!-- Participation -->
      <section class="card p-6 space-y-4">
        <h3 class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
          <UsersIcon class="h-5 w-5 text-brand-primary" />
          {{ t('admin.examSessions.preview.participation', 'Participation') }}
        </h3>
        <div class="grid grid-cols-1 gap-4 md:grid-cols-3">
          <div>
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.currentRegistrations', 'Current Registrations') }}
            </dt>
            <dd class="mt-1 text-2xl font-bold text-gray-900 dark:text-white">
              {{ session.currentRegistrations || 0 }}
            </dd>
          </div>
          <div>
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.maxCapacity', 'Max Capacity') }}
            </dt>
            <dd class="mt-1 text-2xl font-bold text-gray-900 dark:text-white">
              {{ session.maxCapacity || t('admin.examSessions.preview.unlimited', 'Unlimited') }}
            </dd>
          </div>
          <div v-if="session.maxCapacity">
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.utilization', 'Utilization') }}
            </dt>
            <dd class="mt-1">
              <div class="flex items-center gap-2">
                <span class="text-2xl font-bold text-gray-900 dark:text-white">
                  {{ getCapacityPercentage(session) }}%
                </span>
                <div class="flex-1 bg-gray-200 dark:bg-gray-700 rounded-full h-2">
                  <div
                    class="h-2 rounded-full transition-all duration-300"
                    :class="getCapacityProgressColor(session)"
                    :style="{ width: `${Math.min(100, getCapacityPercentage(session))}%` }"
                  />
                </div>
              </div>
            </dd>
          </div>
          <div v-if="typeof session.completedExams === 'number'">
            <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
              {{ t('admin.examSessions.preview.completedExams', 'Completed Exams') }}
            </dt>
            <dd class="mt-1 text-2xl font-bold text-gray-900 dark:text-white">
              {{ session.completedExams }}
            </dd>
          </div>
        </div>
      </section>
    </div>

    <template #footer>
      <div class="flex items-center justify-between">
        <div class="flex items-center gap-2 text-sm text-gray-500 dark:text-gray-400">
        </div>
        <div class="flex items-center gap-3">
          <ActionButton
            :text="t('common.close', 'Close')"
            variant="ghost"
            @click="$emit('close')"
          />
        </div>
      </div>
    </template>
  </Modal>
</template>

<script setup>
import { useI18n } from 'vue-i18n'

// Components
import Modal from '@/components/Modal.vue'
import ActionButton from '@/components/ActionButton.vue'
import { toDayjs } from '@/utils/temporal'

// Icons
import {
  BoltIcon,
  CalendarDaysIcon,
  ClockIcon,
  InformationCircleIcon,
  PlayIcon,
  UsersIcon,
  CheckCircleIcon,
  XCircleIcon
} from '@heroicons/vue/24/outline'

// Props & Emits
const props = defineProps({
  session: {
    type: Object,
    required: true
  }
})

defineEmits(['close'])

// Composables
const { t } = useI18n()

const getStatusIcon = (status) => {
  const iconMap = {
    SCHEDULED: ClockIcon,
    IN_PROGRESS: PlayIcon,
    COMPLETED: CheckCircleIcon,
    CANCELLED: XCircleIcon,
    EXPIRED: XCircleIcon
  }
  return iconMap[status] || ClockIcon
}

const getStatusLabel = (status) => {
  const labelMap = {
    SCHEDULED: t('admin.examSessions.status.scheduled', 'Scheduled'),
    IN_PROGRESS: t('admin.examSessions.status.inProgress', 'In Progress'),
    COMPLETED: t('admin.examSessions.status.completed', 'Completed'),
    CANCELLED: t('admin.examSessions.status.cancelled', 'Cancelled'),
    EXPIRED: t('admin.examSessions.status.expired', 'Expired')
  }
  return labelMap[status] || status
}

const getStatusBadgeClass = (status) => {
  const classMap = {
    SCHEDULED: 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-300',
    IN_PROGRESS: 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/30 dark:text-yellow-300',
    COMPLETED: 'bg-purple-100 text-purple-800 dark:bg-purple-900/30 dark:text-purple-300',
    CANCELLED: 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-300',
    EXPIRED: 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-300'
  }
  return classMap[status] || classMap.SCHEDULED
}

const getCertificationInitials = (sessionLike) => {
  const code = typeof sessionLike === 'string' ? sessionLike : sessionLike?.certificationCode
  const title = typeof sessionLike === 'object' ? sessionLike?.certificationTitle : undefined

  if (code && code.trim()) {
    const normalized = code.trim().replace(/[^A-Za-z0-9]/g, '')
    if (normalized.length >= 2) return normalized.substring(0, 2).toUpperCase()
    if (normalized.length === 1) return normalized.toUpperCase()
  }

  if (title && title.trim()) {
    const words = title.trim().split(/\s+/).filter(Boolean)
    if (words.length === 1) {
      const single = words[0].replace(/[^A-Za-z0-9]/g, '')
      if (single.length >= 2) return single.substring(0, 2).toUpperCase()
      if (single.length === 1) return single.toUpperCase()
    }
    if (words.length > 1) {
      const initials = words
        .slice(0, 2)
        .map(word => word[0]?.toUpperCase())
        .filter(Boolean)
        .join('')
      if (initials) return initials
    }
  }

  return '??'
}

const getCapacityPercentage = (session) => {
  if (!session.maxCapacity || session.maxCapacity === 0) return 0
  return Math.round(((session.currentRegistrations || 0) / session.maxCapacity) * 100)
}

const getCapacityProgressColor = (session) => {
  const percentage = getCapacityPercentage(session)
  if (percentage >= 90) return 'bg-red-500'
  if (percentage >= 75) return 'bg-yellow-500'
  return 'bg-brand-primary'
}

const sessionDateFormatter = new Intl.DateTimeFormat('pt-PT', {
  weekday: 'long',
  year: 'numeric',
  month: 'long',
  day: 'numeric'
})

const sessionTimeFormatter = new Intl.DateTimeFormat('pt-PT', {
  hour: '2-digit',
  minute: '2-digit'
})

const formatDate = (dateString) => {
  if (!dateString) return '—'
  const parsed = toDayjs(dateString)
  if (!parsed) return '—'
  return sessionDateFormatter.format(parsed.toDate())
}

const formatTime = (dateString) => {
  if (!dateString) return '—'
  const parsed = toDayjs(dateString)
  if (!parsed) return '—'
  return sessionTimeFormatter.format(parsed.toDate())
}

const formatDuration = (minutes) => {
  if (!minutes) return '—'
  const hours = Math.floor(minutes / 60)
  const mins = minutes % 60
  
  if (hours > 0) {
    return `${hours}h ${mins}min`
  }
  return `${mins}min`
}

const formatEndTime = (startDateString, durationMinutes) => {
  if (!startDateString || !durationMinutes) return '—'
  
  const startTime = toDayjs(startDateString)
  if (!startTime) return '—'
  const endTime = startTime.add(durationMinutes, 'minute')
  return sessionTimeFormatter.format(endTime.toDate())
}
</script>