<template>
  <Modal
    :show="true"
    :title="t('admin.examSessions.preview.title', 'Session Details')"
    size="xl"
    @close="$emit('close')"
  >
    <template #content>
      <div v-if="session" class="space-y-6">
        <!-- Header with Status -->
        <section class="flex items-start justify-between">
          <div class="space-y-2">
            <h1 class="text-2xl font-bold text-gray-900 dark:text-white">
              {{ session.name }}
            </h1>
            <p class="text-gray-600 dark:text-gray-400">
              {{ session.certificationTitle }}
            </p>
          </div>
          <div class="flex items-center gap-3">
            <span
              class="inline-flex items-center gap-1.5 rounded-full px-3 py-1.5 text-sm font-medium"
              :class="getStatusBadgeClass(session.status)"
            >
              <component :is="getStatusIcon(session.status)" class="h-4 w-4" />
              {{ getStatusLabel(session.status) }}
            </span>
            <span
              v-if="session.onDemand"
              class="inline-flex items-center gap-1 rounded-full bg-blue-100 dark:bg-blue-900/30 px-2 py-1 text-xs font-medium text-blue-700 dark:text-blue-300"
            >
              <BoltIcon class="h-3 w-3" />
              {{ t('admin.examSessions.onDemand', 'On-Demand') }}
            </span>
          </div>
        </section>

        <!-- Basic Information -->
        <section class="card p-6">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
            <InformationCircleIcon class="h-5 w-5 text-brand-primary" />
            {{ t('admin.examSessions.preview.basicInfo', 'Basic Information') }}
          </h3>
          
          <div class="grid grid-cols-1 gap-6 md:grid-cols-2">
            <div class="space-y-4">
              <div>
                <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                  {{ t('common.name', 'Name') }}
                </dt>
                <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                  {{ session.name }}
                </dd>
              </div>
              
              <div v-if="session.description">
                <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                  {{ t('common.description', 'Description') }}
                </dt>
                <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                  {{ session.description }}
                </dd>
              </div>
            </div>
            
            <div class="space-y-4">
              <div>
                <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                  {{ t('common.certification', 'Certification') }}
                </dt>
                <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                  {{ session.certificationCode }} — {{ session.certificationTitle }}
                </dd>
              </div>
              
              <div>
                <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                  {{ t('common.createdDate', 'Created') }}
                </dt>
                <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                  {{ formatDateTime(session.createdAt) }}
                </dd>
              </div>
            </div>
          </div>
        </section>

        <!-- Schedule & Timing -->
        <section class="card p-6">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
            <ClockIcon class="h-5 w-5 text-brand-primary" />
            {{ t('admin.examSessions.preview.schedule', 'Schedule & Timing') }}
          </h3>
          
          <div class="grid grid-cols-1 gap-6 md:grid-cols-2 lg:grid-cols-3">
            <div>
              <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.scheduledDate', 'Scheduled Date') }}
              </dt>
              <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                {{ formatDateTime(session.scheduledDate) }}
              </dd>
            </div>
            
            <div>
              <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.form.duration', 'Duration') }}
              </dt>
              <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                {{ formatDuration(session.durationInMinutes) }}
              </dd>
            </div>
            
            <div v-if="session.registrationDeadline">
              <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.form.registrationDeadline', 'Registration Deadline') }}
              </dt>
              <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                {{ formatDateTime(session.registrationDeadline) }}
              </dd>
            </div>
            
            <div v-if="session.startedAt">
              <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.startedAt', 'Started At') }}
              </dt>
              <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                {{ formatDateTime(session.startedAt) }}
              </dd>
            </div>
            
            <div v-if="session.completedAt">
              <dt class="text-sm font-medium text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.completedAt', 'Completed At') }}
              </dt>
              <dd class="mt-1 text-sm text-gray-900 dark:text-white">
                {{ formatDateTime(session.completedAt) }}
              </dd>
            </div>
          </div>
        </section>

        <!-- Registration & Capacity -->
        <section class="card p-6">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
            <UsersIcon class="h-5 w-5 text-brand-primary" />
            {{ t('admin.examSessions.preview.registrations', 'Registrations & Capacity') }}
          </h3>
          
          <div class="grid grid-cols-1 gap-6 md:grid-cols-3">
            <div class="text-center">
              <div class="text-3xl font-bold text-brand-primary">
                {{ session.currentRegistrations || 0 }}
              </div>
              <div class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.currentRegistrations', 'Current Registrations') }}
              </div>
            </div>
            
            <div class="text-center">
              <div class="text-3xl font-bold text-gray-700 dark:text-gray-300">
                {{ session.maxCapacity || '∞' }}
              </div>
              <div class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.maxCapacity', 'Max Capacity') }}
              </div>
            </div>
            
            <div v-if="session.maxCapacity" class="text-center">
              <div class="text-3xl font-bold" :class="capacityUsageColor">
                {{ Math.round(((session.currentRegistrations || 0) / session.maxCapacity) * 100) }}%
              </div>
              <div class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.examSessions.capacityUsage', 'Capacity Usage') }}
              </div>
            </div>
          </div>
          
          <!-- Capacity Progress Bar -->
          <div v-if="session.maxCapacity" class="mt-4">
            <div class="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2">
              <div
                class="h-2 rounded-full transition-all"
                :class="capacityProgressColor"
                :style="{ width: `${Math.min(100, ((session.currentRegistrations || 0) / session.maxCapacity) * 100)}%` }"
              />
            </div>
          </div>
        </section>

        <!-- Session Options -->
        <section class="card p-6">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
            <CogIcon class="h-5 w-5 text-brand-primary" />
            {{ t('admin.examSessions.preview.options', 'Session Options') }}
          </h3>
          
          <div class="grid grid-cols-1 gap-4 md:grid-cols-2">
            <div class="flex items-center justify-between p-3 bg-gray-50 dark:bg-gray-800 rounded-lg">
              <span class="text-sm font-medium text-gray-900 dark:text-white">
                {{ t('admin.examSessions.form.onDemand', 'On-Demand Session') }}
              </span>
              <span
                class="inline-flex items-center gap-1 rounded-full px-2 py-1 text-xs font-medium"
                :class="session.onDemand ? 'bg-green-100 text-green-700 dark:bg-green-900/30 dark:text-green-300' : 'bg-gray-100 text-gray-700 dark:bg-gray-700 dark:text-gray-300'"
              >
                <component :is="session.onDemand ? CheckIcon : XMarkIcon" class="h-3 w-3" />
                {{ session.onDemand ? t('common.yes', 'Yes') : t('common.no', 'No') }}
              </span>
            </div>
            
            <div class="flex items-center justify-between p-3 bg-gray-50 dark:bg-gray-800 rounded-lg">
              <span class="text-sm font-medium text-gray-900 dark:text-white">
                {{ t('admin.examSessions.form.autoStart', 'Auto-start Session') }}
              </span>
              <span
                class="inline-flex items-center gap-1 rounded-full px-2 py-1 text-xs font-medium"
                :class="session.autoStart ? 'bg-green-100 text-green-700 dark:bg-green-900/30 dark:text-green-300' : 'bg-gray-100 text-gray-700 dark:bg-gray-700 dark:text-gray-300'"
              >
                <component :is="session.autoStart ? CheckIcon : XMarkIcon" class="h-3 w-3" />
                {{ session.autoStart ? t('common.yes', 'Yes') : t('common.no', 'No') }}
              </span>
            </div>
          </div>
        </section>

        <!-- Instructions -->
        <section v-if="session.instructions" class="card p-6">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
            <DocumentTextIcon class="h-5 w-5 text-brand-primary" />
            {{ t('admin.examSessions.form.instructions', 'Session Instructions') }}
          </h3>
          
          <div class="prose prose-sm dark:prose-invert max-w-none">
            <p class="whitespace-pre-wrap">{{ session.instructions }}</p>
          </div>
        </section>

        <!-- Cancellation Info -->
        <section v-if="session.status === 'CANCELLED' && session.cancellationReason" class="card p-6 border-red-200 dark:border-red-800">
          <h3 class="text-lg font-semibold text-red-700 dark:text-red-300 mb-4 flex items-center gap-2">
            <ExclamationTriangleIcon class="h-5 w-5" />
            {{ t('admin.examSessions.cancellationInfo', 'Cancellation Information') }}
          </h3>
          
          <div class="space-y-2">
            <div>
              <dt class="text-sm font-medium text-red-600 dark:text-red-400">
                {{ t('admin.examSessions.cancellationReason', 'Cancellation Reason') }}
              </dt>
              <dd class="mt-1 text-sm text-red-700 dark:text-red-300">
                {{ session.cancellationReason }}
              </dd>
            </div>
            
            <div v-if="session.cancelledAt">
              <dt class="text-sm font-medium text-red-600 dark:text-red-400">
                {{ t('admin.examSessions.cancelledAt', 'Cancelled At') }}
              </dt>
              <dd class="mt-1 text-sm text-red-700 dark:text-red-300">
                {{ formatDateTime(session.cancelledAt) }}
              </dd>
            </div>
          </div>
        </section>
      </div>
    </template>

    <template #actions>
      <div class="flex items-center justify-between w-full">
        <div class="flex items-center gap-2">
          <ActionButton
            v-if="session?.status !== 'COMPLETED' && session?.status !== 'CANCELLED'"
            :text="t('common.edit', 'Edit')"
            variant="outline"
            :left-icon="PencilSquareIcon"
            @click="$emit('edit', session)"
          />
        </div>
        <ActionButton
          :text="t('common.close', 'Close')"
          variant="ghost"
          @click="$emit('close')"
        />
      </div>
    </template>
  </Modal>
</template>

<script setup>
import { computed } from 'vue'
import { useI18n } from 'vue-i18n'
import {
  InformationCircleIcon,
  ClockIcon,
  UsersIcon,
  CogIcon,
  DocumentTextIcon,
  ExclamationTriangleIcon,
  PencilSquareIcon,
  BoltIcon
} from '@heroicons/vue/24/outline'
import {
  CheckCircleIcon as CheckCircleIconSolid,
  ClockIcon as ClockIconSolid,
  PlayIcon as PlayIconSolid,
  XCircleIcon as XCircleIconSolid,
  CheckIcon,
  XMarkIcon
} from '@heroicons/vue/24/solid'

import Modal from '@/components/Modal.vue'
import ActionButton from '@/components/ActionButton.vue'
import { toDayjs } from '@/utils/temporal'

const props = defineProps({
  session: {
    type: Object,
    required: true
  }
})

defineEmits(['close', 'edit'])

const { t } = useI18n()

// Computed
const capacityUsageColor = computed(() => {
  if (!props.session?.maxCapacity) return 'text-gray-700 dark:text-gray-300'
  
  const usage = ((props.session.currentRegistrations || 0) / props.session.maxCapacity) * 100
  
  if (usage >= 90) return 'text-red-600 dark:text-red-400'
  if (usage >= 75) return 'text-orange-600 dark:text-orange-400'
  return 'text-green-600 dark:text-green-400'
})

const capacityProgressColor = computed(() => {
  if (!props.session?.maxCapacity) return 'bg-gray-400'
  
  const usage = ((props.session.currentRegistrations || 0) / props.session.maxCapacity) * 100
  
  if (usage >= 90) return 'bg-red-500'
  if (usage >= 75) return 'bg-orange-500'
  return 'bg-green-500'
})

// Methods
const getStatusBadgeClass = (status) => {
  const classes = {
    SCHEDULED: 'bg-orange-100 text-orange-700 dark:bg-orange-900/30 dark:text-orange-300',
    ACTIVE: 'bg-green-100 text-green-700 dark:bg-green-900/30 dark:text-green-300',
    IN_PROGRESS: 'bg-blue-100 text-blue-700 dark:bg-blue-900/30 dark:text-blue-300',
    COMPLETED: 'bg-purple-100 text-purple-700 dark:bg-purple-900/30 dark:text-purple-300',
    CANCELLED: 'bg-red-100 text-red-700 dark:bg-red-900/30 dark:text-red-300'
  }
  return classes[status] || 'bg-gray-100 text-gray-700 dark:bg-gray-800 dark:text-gray-300'
}

const getStatusIcon = (status) => {
  const icons = {
    SCHEDULED: ClockIconSolid,
    ACTIVE: PlayIconSolid,
    IN_PROGRESS: PlayIconSolid,
    COMPLETED: CheckCircleIconSolid,
    CANCELLED: XCircleIconSolid
  }
  return icons[status] || ClockIconSolid
}

const getStatusLabel = (status) => {
  const labels = {
    SCHEDULED: t('admin.examSessions.status.scheduled', 'Scheduled'),
    IN_PROGRESS: t('admin.examSessions.status.inProgress', 'In Progress'),
    COMPLETED: t('admin.examSessions.status.completed', 'Completed'),
    CANCELLED: t('admin.examSessions.status.cancelled', 'Cancelled'),
    EXPIRED: t('admin.examSessions.status.expired', 'Expired')
  }
  return labels[status] || status
}

const formatDateTime = (dateString) => {
  if (!dateString) return '—'
  const parsed = toDayjs(dateString)
  if (!parsed) {
    return '—'
  }
  return Intl.DateTimeFormat(undefined, {
    year: 'numeric',
    month: 'short',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  }).format(parsed.toDate())
}

const formatDuration = (minutes) => {
  if (!minutes) return '—'
  
  const hours = Math.floor(minutes / 60)
  const mins = minutes % 60
  
  if (hours > 0) {
    return mins > 0 
      ? t('admin.examSessions.durationFormat.hoursMinutes', '{hours}h {minutes}m', { hours, minutes: mins })
      : t('admin.examSessions.durationFormat.hours', '{hours}h', { hours })
  }
  
  return t('admin.examSessions.durationFormat.minutes', '{minutes}m', { minutes: mins })
}
</script>