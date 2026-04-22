<template>
  <div
    @click="handleClick"
    class="px-4 py-3 hover:bg-gray-50 dark:hover:bg-gray-700 cursor-pointer border-b border-gray-100 dark:border-gray-600 transition-colors duration-150"
    :class="{ 'bg-blue-50/50 dark:bg-blue-900/10': !notification.read }"
  >
    <div class="flex items-start gap-3">
      <!-- Icon baseado no tipo -->
      <div class="flex-shrink-0 mt-0.5">
        <component
          :is="getIcon(notification.notificationType)"
          class="w-5 h-5"
          :class="getIconColor(notification.notificationType)"
        />
      </div>

      <!-- Conteúdo -->
      <div class="flex-1 min-w-0">
        <div class="flex items-start justify-between gap-2">
          <h4 class="text-sm font-medium text-gray-900 dark:text-white truncate">
            {{ notification.title }}
          </h4>
          <span v-if="!notification.read" class="flex-shrink-0 w-2 h-2 bg-blue-600 rounded-full"></span>
        </div>
        
        <p class="text-xs text-gray-600 dark:text-gray-400 mt-1">
          {{ notification.content }}
        </p>

        <div class="flex items-center justify-between mt-2">
          <span class="text-xs text-gray-400 dark:text-gray-500">
            {{ formatTimeAgo(notification.createdAt) }}
          </span>

          <!-- Botão de ação se disponível -->
          <button
            v-if="notification.actionText && notification.actionUrl"
            @click.stop="navigateToAction"
            class="text-xs text-brand-primary hover:text-brand-primary/80 font-medium"
          >
            {{ notification.actionText }}
          </button>
        </div>
      </div>

      <!-- Botão de excluir -->
      <button
        v-if="showDelete"
        @click.stop="handleDelete"
        class="flex-shrink-0 p-1 text-gray-400 hover:text-red-500 transition-colors"
        :aria-label="t('notifications.delete')"
      >
        <XMarkIcon class="w-4 h-4" />
      </button>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import dayjs from 'dayjs'
import { formatDateDisplay, toDayjs } from '@/utils/temporal'
import {
  CheckCircleIcon,
  ExclamationTriangleIcon,
  InformationCircleIcon,
  XCircleIcon,
  AcademicCapIcon,
  ClockIcon,
  DocumentTextIcon,
  CreditCardIcon,
  XMarkIcon
} from '@heroicons/vue/24/outline'

const props = defineProps({
  notification: {
    type: Object,
    required: true
  },
  showDelete: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['click', 'delete', 'action'])

const router = useRouter()
const { t } = useI18n()

// Mapeia tipos de notificação para ícones
const getIcon = (type) => {
  const iconMap = {
    SUCCESS: CheckCircleIcon,
    WARNING: ExclamationTriangleIcon,
    DANGER: XCircleIcon,
    INFO: InformationCircleIcon,
    EXAM_SCHEDULED: ClockIcon,
    EXAM_REMINDER: ClockIcon,
    EXAM_RESULT: AcademicCapIcon,
    CERTIFICATE_ISSUED: AcademicCapIcon,
    CERTIFICATE_EXPIRING: ExclamationTriangleIcon,
    MATERIAL_ADDED: DocumentTextIcon,
    APPLICATION_STATUS: InformationCircleIcon,
    PAYMENT_RECEIVED: CreditCardIcon,
    PAYMENT_PENDING: CreditCardIcon
  }
  return iconMap[type] || InformationCircleIcon
}

// Mapeia tipos para cores
const getIconColor = (type) => {
  const colorMap = {
    SUCCESS: 'text-green-500',
    WARNING: 'text-yellow-500',
    DANGER: 'text-red-500',
    INFO: 'text-blue-500',
    EXAM_SCHEDULED: 'text-blue-500',
    EXAM_REMINDER: 'text-orange-500',
    EXAM_RESULT: 'text-purple-500',
    CERTIFICATE_ISSUED: 'text-green-500',
    CERTIFICATE_EXPIRING: 'text-yellow-500',
    MATERIAL_ADDED: 'text-indigo-500',
    APPLICATION_STATUS: 'text-blue-500',
    PAYMENT_RECEIVED: 'text-green-500',
    PAYMENT_PENDING: 'text-orange-500'
  }
  return colorMap[type] || 'text-gray-500'
}

// Formata tempo relativo
const formatTimeAgo = (dateString) => {
  const date = toDayjs(dateString)
  if (!date) {
    return ''
  }
  const now = dayjs()
  const diffInSeconds = Math.max(0, now.diff(date, 'second'))

  if (diffInSeconds < 60) {
    return t('notifications.timeAgo.justNow', 'Just now')
  }
  if (diffInSeconds < 3600) {
    const minutes = Math.floor(diffInSeconds / 60)
    return t('notifications.timeAgo.minutesAgo', { minutes }, `${minutes}m ago`)
  }
  if (diffInSeconds < 86400) {
    const hours = Math.floor(diffInSeconds / 3600)
    return t('notifications.timeAgo.hoursAgo', { hours }, `${hours}h ago`)
  }
  if (diffInSeconds < 604800) {
    const days = Math.floor(diffInSeconds / 86400)
    return t('notifications.timeAgo.daysAgo', { days }, `${days}d ago`)
  }
  return formatDateDisplay(date, 'MMM D, YYYY')
}

const handleClick = () => {
  emit('click', props.notification)
}

const handleDelete = () => {
  emit('delete', props.notification.id)
}

const navigateToAction = () => {
  if (props.notification.actionUrl) {
    emit('action', props.notification)
    router.push(props.notification.actionUrl)
  }
}
</script>
