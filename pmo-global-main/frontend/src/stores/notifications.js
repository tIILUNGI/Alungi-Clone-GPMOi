import { defineStore } from 'pinia'
import http from '@/services/http'

export const useNotificationsStore = defineStore('notifications', {
  state: () => ({
    items: [],
    currentPage: 0,
    pageSize: 10,
    totalElements: 0,
    totalPages: 0,
    loading: false,
    unreadCount: 0,
    onlyUnread: false
  }),

  getters: {
    unreadNotifications: (state) => state.items?.filter(n => !n.read) || [],
    hasUnread: (state) => state.unreadCount > 0,
    
    recentNotifications: (state) => {
      // Retorna as 5 notificações mais recentes para o dropdown
      return state.items?.slice(0, 5) || []
    }
  },

  actions: {
    /**
     * Busca notificações do usuário atual
     */
    async fetchNotifications(page = 0, onlyUnread = false) {
      this.loading = true
      try {
        const response = await http.get('/api/notifications', {
          params: {
            page,
            size: this.pageSize,
            onlyUnread,
            sort: 'createdAt',
            direction: 'desc'
          }
        })

        this.items = response.data.content
        this.currentPage = response.data.number
        this.totalElements = response.data.totalElements
        this.totalPages = response.data.totalPages
        this.onlyUnread = onlyUnread
      } catch (error) {
        console.error('Erro ao buscar notificações:', error)
        throw error
      } finally {
        this.loading = false
      }
    },

    /**
     * Busca contagem de notificações não lidas
     */
    async fetchUnreadCount() {
      try {
        const response = await http.get('/api/notifications/count-unread')
        this.unreadCount = response.data
      } catch (error) {
        console.error('Erro ao buscar contagem de não lidas:', error)
      }
    },

    /**
     * Marca uma notificação como lida
     */
    async markAsRead(notificationId) {
      try {
        // Verifica se a notificação era não lida antes de marcar
        const notification = this.items.find(n => n.id === notificationId)
        const wasUnread = notification && !notification.read
        
        const response = await http.patch(`/api/notifications/${notificationId}/read`)
        
        // Atualiza a notificação local
        const index = this.items.findIndex(n => n.id === notificationId)
        if (index !== -1) {
          this.items[index] = response.data
        }
        
        // Decrementa contagem se era não lida e agora está lida
        if (wasUnread && response.data.read && this.unreadCount > 0) {
          this.unreadCount--
        }

        return response.data
      } catch (error) {
        console.error('Erro ao marcar notificação como lida:', error)
        throw error
      }
    },

    /**
     * Marca todas as notificações como lidas
     */
    async markAllAsRead() {
      try {
        const response = await http.patch('/api/notifications/mark-all-read')
        
        // Atualiza todas as notificações locais
        this.items = this.items.map(n => ({ ...n, read: true, readAt: new Date().toISOString() }))
        this.unreadCount = 0

        return response.data
      } catch (error) {
        console.error('Erro ao marcar todas como lidas:', error)
        throw error
      }
    },

    /**
     * Exclui uma notificação
     */
    async deleteNotification(notificationId) {
      try {
        await http.delete(`/api/notifications/${notificationId}`)
        
        // Remove da lista local
        const notification = this.items.find(n => n.id === notificationId)
        this.items = this.items.filter(n => n.id !== notificationId)
        
        // Atualiza contagem se era não lida
        if (notification && !notification.read) {
          this.unreadCount = Math.max(0, this.unreadCount - 1)
        }
        
        this.totalElements = Math.max(0, this.totalElements - 1)
      } catch (error) {
        console.error('Erro ao excluir notificação:', error)
        throw error
      }
    },

    /**
     * Busca notificação específica por ID
     */
    async getNotificationById(notificationId) {
      try {
        const response = await http.get(`/api/notifications/${notificationId}`)
        return response.data
      } catch (error) {
        console.error('Erro ao buscar notificação:', error)
        throw error
      }
    },

    /**
     * Limpa o estado do store
     */
    clearNotifications() {
      this.items = []
      this.currentPage = 0
      this.totalElements = 0
      this.totalPages = 0
      this.unreadCount = 0
    },

    /**
     * Adiciona uma notificação ao topo (para uso com WebSockets futuramente)
     */
    addNotification(notification) {
      this.items.unshift(notification)
      if (!notification.read) {
        this.unreadCount++
      }
      this.totalElements++
    }
  }
})
