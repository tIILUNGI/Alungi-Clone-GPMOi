<template>
  <div class="relative" ref="dropdownContainer">
    <!-- Notification Bell Button -->
    <button @click.stop="toggleDropdown" 
      class="btn btn-ghost btn-sm p-2 relative"
      :aria-label="t('nav.notifications')">
      <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5"
        stroke="currentColor" class="w-6 h-6">
        <path stroke-linecap="round" stroke-linejoin="round"
          d="M14.857 17.082a23.848 23.848 0 0 0 5.454-1.31A8.967 8.967 0 0 1 18 9.75V9A6 6 0 0 0 6 9v.75a8.967 8.967 0 0 1-2.312 6.022c1.733.64 3.56 1.085 5.455 1.31m5.714 0a24.255 24.255 0 0 1-5.714 0m5.714 0a3 3 0 1 1-5.714 0" />
      </svg>
      <!-- Notification Badge -->
      <span v-if="notificationsStore.unreadCount > 0" 
        class="absolute -top-1 -right-1 bg-red-500 text-white text-xs rounded-full h-5 w-5 flex items-center justify-center">
        {{ notificationsStore.unreadCount > 99 ? '99+' : notificationsStore.unreadCount }}
      </span>
    </button>

    <!-- Notifications Dropdown -->
    <Transition name="dropdown">
      <div v-if="isOpen"
        class="absolute right-0 mt-2 w-96 bg-white dark:bg-gray-800 rounded-2xl shadow-heavy border border-gray-200 dark:border-gray-700 py-2 z-50">
        
        <!-- Header -->
        <div class="px-4 py-3 border-b border-gray-200 dark:border-gray-700 flex items-center justify-between">
          <div class="text-sm font-medium text-gray-900 dark:text-white">
            {{ t('notifications.title') }}
          </div>
          <button v-if="notificationsStore.hasUnread" @click="handleMarkAllRead"
            class="text-xs text-brand-primary hover:text-brand-primary/80 font-medium">
            {{ t('notifications.markAllRead', 'Mark all read') }}
          </button>
        </div>

        <!-- Loading Skeletons -->
        <div v-if="notificationsStore.loading" class="space-y-1">
          <div v-for="i in 3" :key="i" class="px-4 py-3 border-b border-gray-100 dark:border-gray-600">
            <div class="flex items-start gap-3">
              <!-- Icon skeleton -->
              <div class="flex-shrink-0 mt-0.5">
                <div class="w-5 h-5 rounded-full skeleton-shimmer"></div>
              </div>
              <!-- Content skeleton -->
              <div class="flex-1 space-y-2">
                <div class="h-4 rounded skeleton-shimmer"
                  :style="{ width: `${70 + Math.random() * 20}%` }"></div>
                <div class="h-3 rounded skeleton-shimmer w-full"></div>
                <div class="h-3 rounded skeleton-shimmer w-1/3"></div>
              </div>
            </div>
          </div>
        </div>

        <!-- Lista de Notificações -->
        <div v-else-if="!notificationsStore.loading && notificationsStore.recentNotifications.length > 0" class="max-h-96 overflow-y-auto">
          <NotificationItem v-for="notification in notificationsStore.recentNotifications" :key="notification.id"
            :notification="notification" :show-delete="false" @click="handleNotificationClick(notification)" />
        </div>

        <!-- Empty State -->
        <div v-else-if="!notificationsStore.loading" class="px-6 py-16 text-center">
          <!-- Icon Container with Animation -->
          <div class="relative inline-flex items-center justify-center w-20 h-20 mb-5">
            <!-- Background Circle with Pulse -->
            <div class="absolute inset-0 rounded-full bg-gradient-to-br from-brand-primary/10 to-brand-secondary/10 animate-pulse"></div>
            <!-- Icon -->
            <div class="relative">
              <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke-width="1.5"
                stroke="currentColor" class="w-10 h-10 text-brand-primary">
                <path stroke-linecap="round" stroke-linejoin="round"
                  d="M14.857 17.082a23.848 23.848 0 0 0 5.454-1.31A8.967 8.967 0 0 1 18 9.75V9A6 6 0 0 0 6 9v.75a8.967 8.967 0 0 1-2.312 6.022c1.733.64 3.56 1.085 5.455 1.31m5.714 0a24.255 24.255 0 0 1-5.714 0m5.714 0a3 3 0 1 1-5.714 0" />
              </svg>
              <!-- Checkmark Badge -->
              <div class="absolute -top-1 -right-1 w-5 h-5 bg-brand-secondary rounded-full flex items-center justify-center ring-2 ring-white dark:ring-gray-800">
                <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 20 20" fill="currentColor" class="w-3 h-3 text-white">
                  <path fill-rule="evenodd" d="M16.704 4.153a.75.75 0 01.143 1.052l-8 10.5a.75.75 0 01-1.127.075l-4.5-4.5a.75.75 0 011.06-1.06l3.894 3.893 7.48-9.817a.75.75 0 011.05-.143z" clip-rule="evenodd" />
                </svg>
              </div>
            </div>
          </div>
          
          <!-- Title -->
          <h4 class="text-base font-semibold text-gray-900 dark:text-white mb-2">
            {{ t('notifications.empty.title', 'All Clear!') }}
          </h4>
          
          <!-- Description -->
          <p class="text-sm text-gray-600 dark:text-gray-400 max-w-[240px] mx-auto leading-relaxed">
            {{ t('notifications.empty.description', 'You don\'t have any notifications right now. We\'ll notify you when something new arrives.') }}
          </p>
        </div>

        <!-- Footer -->
        <div class="px-4 py-3 border-t border-gray-200 dark:border-gray-700">
          <RouterLink to="/app/notifications" @click="closeDropdown"
            class="text-sm text-brand-primary hover:text-brand-primary/80 font-medium">
            {{ t('notifications.viewAll') }}
          </RouterLink>
        </div>
      </div>
    </Transition>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useNotificationsStore } from '@/stores/notifications'
import { useAuthStore } from '@/stores/auth'
import { useToast } from '@/composables/useToast'
import NotificationItem from './NotificationItem.vue'

const { t } = useI18n()
const router = useRouter()
const notificationsStore = useNotificationsStore()
const auth = useAuthStore()
const { showToast } = useToast()

const isOpen = ref(false)
const dropdownContainer = ref(null)
let notificationInterval = null

// Handler para click fora do dropdown
function handleClickOutside(event) {
  if (dropdownContainer.value && !dropdownContainer.value.contains(event.target)) {
    closeDropdown()
  }
}

// Carrega apenas a contagem inicial
onMounted(() => {
  if (auth.user) {
    // Carrega apenas a contagem de não lidas (mais leve)
    notificationsStore.fetchUnreadCount()
    
    // Auto-refresh da contagem a cada 2 minutos
    notificationInterval = setInterval(() => {
      if (auth.user) {
        notificationsStore.fetchUnreadCount()
      }
    }, 120000)
  }
  
  // Adiciona listener para click outside
  document.addEventListener('click', handleClickOutside)
})

onUnmounted(() => {
  if (notificationInterval) {
    clearInterval(notificationInterval)
  }
  // Remove listener
  document.removeEventListener('click', handleClickOutside)
})

/**
 * Abre/fecha o dropdown
 */
async function toggleDropdown() {
  isOpen.value = !isOpen.value
  
  if (isOpen.value && auth.user) {
    // Carrega notificações ao abrir
    try {
      await notificationsStore.fetchNotifications(0, false)
    } catch (error) {
      console.error('Erro ao carregar notificações:', error)
      notificationsStore.loading = false
    }
  }
}

/**
 * Fecha o dropdown
 */
function closeDropdown() {
  isOpen.value = false
}

/**
 * Manipula clique em notificação
 */
async function handleNotificationClick(notification) {
  closeDropdown()

  // Marca como lida
  if (!notification.read) {
    try {
      await notificationsStore.markAsRead(notification.id)
    } catch (error) {
      console.error('Erro ao marcar como lida:', error)
    }
  }

  // Navega se tiver URL
  if (notification.actionUrl) {
    router.push(notification.actionUrl)
  }
}

/**
 * Marca todas as notificações como lidas
 */
async function handleMarkAllRead() {
  try {
    await notificationsStore.markAllAsRead()
    showToast(t('notifications.success.allRead'), 'success')
  } catch (error) {
    showToast(t('notifications.error.markAllRead'), 'error')
  }
}
</script>

<style scoped>
/* Transição do dropdown */
.dropdown-enter-active,
.dropdown-leave-active {
  transition: all 0.2s ease;
}

.dropdown-enter-from {
  opacity: 0;
  transform: translateY(-10px) scale(0.95);
}

.dropdown-leave-to {
  opacity: 0;
  transform: translateY(-10px) scale(0.95);
}

/* Efeito shimmer tipo onda progressiva */
.skeleton-shimmer {
  position: relative;
  overflow: hidden;
  /* Cor de fundo base para light mode */
  background-color: #e5e7eb; /* gray-200 */
}

/* Dark mode override */
:deep(.dark) .skeleton-shimmer,
.dark .skeleton-shimmer {
  background-color: #374151; /* gray-700 */
}

.skeleton-shimmer::after {
  content: '';
  position: absolute;
  top: 0;
  right: 0;
  bottom: 0;
  left: 0;
  transform: translateX(-100%);
  background: linear-gradient(
    90deg,
    rgba(255, 255, 255, 0) 0%,
    rgba(255, 255, 255, 0.4) 50%,
    rgba(255, 255, 255, 0) 100%
  );
  animation: shimmer-wave 2s infinite;
}

@keyframes shimmer-wave {
  0% {
    transform: translateX(-100%);
  }
  100% {
    transform: translateX(100%);
  }
}
</style>
