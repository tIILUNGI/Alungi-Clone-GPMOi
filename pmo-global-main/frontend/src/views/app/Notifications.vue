<template>
  <div class="max-w-7xl mx-auto px-6 py-10">
    <!-- Header -->
    <div class="flex items-center justify-between mb-8">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white">
          {{ t('notifications.title', 'Notifications') }}
        </h1>
        <p class="text-sm text-gray-600 dark:text-gray-400 mt-1">
          {{ t('notifications.subtitle', 'Stay updated with your exam results, certificates, and more') }}
        </p>
      </div>

      <!-- Actions -->
      <div class="flex items-center gap-3">
        <button
          v-if="notificationsStore.hasUnread"
          @click="markAllAsRead"
          :disabled="loading"
          class="btn btn-ghost btn-sm"
        >
          {{ t('notifications.markAllRead', 'Mark all as read') }}
        </button>
      </div>
    </div>

    <!-- Filtros -->
    <div class="flex items-center gap-4 mb-6">
      <button
        @click="setFilter(false)"
        class="px-4 py-2 rounded-lg text-sm font-medium transition-colors"
        :class="!onlyUnread 
          ? 'bg-brand-primary text-white' 
          : 'bg-gray-100 dark:bg-gray-800 text-gray-700 dark:text-gray-300 hover:bg-gray-200 dark:hover:bg-gray-700'"
      >
        {{ t('notifications.all', 'All') }}
      </button>
      <button
        @click="setFilter(true)"
        class="px-4 py-2 rounded-lg text-sm font-medium transition-colors relative"
        :class="onlyUnread 
          ? 'bg-brand-primary text-white' 
          : 'bg-gray-100 dark:bg-gray-800 text-gray-700 dark:text-gray-300 hover:bg-gray-200 dark:hover:bg-gray-700'"
      >
        {{ t('notifications.unread', 'Unread') }}
        <span v-if="notificationsStore.unreadCount > 0" 
          class="ml-2 px-2 py-0.5 text-xs rounded-full bg-red-500 text-white">
          {{ notificationsStore.unreadCount }}
        </span>
      </button>
    </div>

    <!-- Loading State -->
    <div v-if="notificationsStore.loading && !notificationsStore.items.length" class="space-y-4">
      <div v-for="i in 5" :key="i" class="animate-pulse">
        <div class="bg-white dark:bg-gray-800 rounded-xl border border-gray-200 dark:border-gray-700 p-4">
          <div class="flex items-start gap-3">
            <div class="w-5 h-5 bg-gray-200 dark:bg-gray-700 rounded-full"></div>
            <div class="flex-1 space-y-2">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-3/4"></div>
              <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-full"></div>
              <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-1/4"></div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Lista de Notificações -->
    <div v-else-if="notificationsStore.items.length > 0" 
      class="bg-white dark:bg-gray-800 rounded-xl border border-gray-200 dark:border-gray-700 overflow-hidden">
      <NotificationItem
        v-for="notification in notificationsStore.items"
        :key="notification.id"
        :notification="notification"
        :show-delete="true"
        @click="handleNotificationClick"
        @delete="handleDelete"
        @action="handleAction"
      />
    </div>

    <!-- Empty State -->
    <div v-else class="text-center py-16">
      <BellSlashIcon class="w-16 h-16 mx-auto text-gray-300 dark:text-gray-600 mb-4" />
      <h3 class="text-lg font-semibold text-gray-900 dark:text-white mb-2">
        {{ t('notifications.empty.title', 'No notifications') }}
      </h3>
      <p class="text-sm text-gray-500 dark:text-gray-400">
        {{ onlyUnread 
          ? t('notifications.empty.unreadText', 'You have no unread notifications') 
          : t('notifications.empty.text', 'You have no notifications yet') 
        }}
      </p>
    </div>

    <!-- Paginação -->
    <div v-if="notificationsStore.totalPages > 1" class="mt-6 flex justify-center">
      <div class="flex items-center gap-2">
        <button
          @click="changePage(notificationsStore.currentPage - 1)"
          :disabled="notificationsStore.currentPage === 0"
          class="btn btn-ghost btn-sm"
        >
          {{ t('common.previous', 'Previous') }}
        </button>
        
        <span class="text-sm text-gray-600 dark:text-gray-400 px-4">
          {{ t('common.pageOf', { current: notificationsStore.currentPage + 1, total: notificationsStore.totalPages }, 
            `Page ${notificationsStore.currentPage + 1} of ${notificationsStore.totalPages}`) }}
        </span>
        
        <button
          @click="changePage(notificationsStore.currentPage + 1)"
          :disabled="notificationsStore.currentPage >= notificationsStore.totalPages - 1"
          class="btn btn-ghost btn-sm"
        >
          {{ t('common.next', 'Next') }}
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useNotificationsStore } from '@/stores/notifications'
import { useToast } from '@/composables/useToast'
import NotificationItem from '@/components/NotificationItem.vue'
import { BellSlashIcon } from '@heroicons/vue/24/outline'

const { t } = useI18n()
const router = useRouter()
const notificationsStore = useNotificationsStore()
const { showToast } = useToast()

const loading = ref(false)
const onlyUnread = ref(false)

onMounted(async () => {
  await loadNotifications()
})

const loadNotifications = async (page = 0) => {
  try {
    loading.value = true
    await notificationsStore.fetchNotifications(page, onlyUnread.value)
  } catch (error) {
    showToast(
      t('notifications.error.load', 'Failed to load notifications'),
      'error'
    )
  } finally {
    loading.value = false
  }
}

const setFilter = async (unread) => {
  onlyUnread.value = unread
  await loadNotifications(0)
}

const changePage = async (page) => {
  await loadNotifications(page)
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

const handleNotificationClick = async (notification) => {
  // Marca como lida se ainda não foi lida
  if (!notification.read) {
    try {
      await notificationsStore.markAsRead(notification.id)
    } catch (error) {
      console.error('Erro ao marcar como lida:', error)
    }
  }

  // Navega para a URL de ação se disponível
  if (notification.actionUrl) {
    router.push(notification.actionUrl)
  }
}

const handleAction = async (notification) => {
  // Marca como lida
  if (!notification.read) {
    try {
      await notificationsStore.markAsRead(notification.id)
    } catch (error) {
      console.error('Erro ao marcar como lida:', error)
    }
  }
}

const handleDelete = async (notificationId) => {
  try {
    await notificationsStore.deleteNotification(notificationId)
    showToast(
      t('notifications.success.deleted', 'Notification deleted'),
      'success'
    )
  } catch (error) {
    showToast(
      t('notifications.error.delete', 'Failed to delete notification'),
      'error'
    )
  }
}

const markAllAsRead = async () => {
  try {
    loading.value = true
    await notificationsStore.markAllAsRead()
    showToast(
      t('notifications.success.allRead', 'All notifications marked as read'),
      'success'
    )
  } catch (error) {
    showToast(
      t('notifications.error.markAllRead', 'Failed to mark all as read'),
      'error'
    )
  } finally {
    loading.value = false
  }
}
</script>
