import { defineStore } from 'pinia'
import http from '@/services/http'

export const useExamSessionsStore = defineStore('examSessions', {
  state: () => ({
    items: [],
    currentSession: null,
    loading: false,
    currentPage: 0,
    pageSize: 20,
    totalElements: 0,
    totalPages: 0,
    sortBy: 'scheduledDate',
    sortOrder: 'desc',
    
    // Overview statistics
    overview: {
      totalSessions: 0,
      inProgressSessions: 0,
      scheduledSessions: 0,
      capacityUtilization: 0
    },
    
    // Status statistics
    statusStats: {
      scheduled: 0,
      inProgress: 0,
      completed: 0,
      cancelled: 0,
      expired: 0
    },
    
    // Certification statistics
    certificationStats: [],
    
    filters: {
      query: '',
      status: '',
      certificationId: '',
      dateRange: ''
    }
  }),

  getters: {
    sessions: (state) => state.items, // Compatibility getter
    
    sessionsByStatus: (state) => (status) => {
      return state.items.filter(session => session.status === status)
    },
    
    activeSessions: (state) => {
      return state.items.filter(session => session.status === 'IN_PROGRESS')
    },
    
    scheduledSessions: (state) => {
      return state.items.filter(session => session.status === 'SCHEDULED')
    },
    
    sessionById: (state) => (id) => {
      return state.items.find(session => session.id === id)
    },
    
    pagination: (state) => ({
      page: state.currentPage,
      size: state.pageSize,
      totalElements: state.totalElements,
      totalPages: state.totalPages,
      first: state.currentPage === 0,
      last: state.currentPage >= state.totalPages - 1
    })
  },

  actions: {
    async fetchSessions(filters = {}) {
      this.loading = true
      try {
        const page = filters.page ?? this.currentPage ?? 0
        const size = filters.size ?? this.pageSize ?? 20
        const sortBy = filters.sortBy || this.sortBy || 'scheduledDate'
        const sortOrder = filters.sortOrder || this.sortOrder || 'desc'

        const statusFilter = filters.status ?? this.filters.status ?? ''
        const certificationFilter = filters.certificationId ?? this.filters.certificationId ?? ''
        const searchTerm = filters.search ?? filters.query ?? this.filters.query ?? ''

        const queryParams = {
          page,
          size,
          sortBy,
          sortDirection: sortOrder
        }

        if (statusFilter) queryParams.status = statusFilter
        if (certificationFilter) queryParams.certificationId = certificationFilter
        if (searchTerm) queryParams.search = searchTerm

        const response = await http.get('/api/exam-sessions', { params: queryParams })
        const data = response.data || response

        this.items = data.content || data.items || []
        this.totalElements = data.totalElements ?? this.items.length
        this.totalPages = data.totalPages ?? Math.ceil(this.totalElements / size)
        this.currentPage = data.number ?? page
        this.pageSize = data.size ?? size
        this.sortBy = sortBy
        this.sortOrder = sortOrder
        this.filters = {
          ...this.filters,
          query: searchTerm,
          status: statusFilter,
          certificationId: certificationFilter,
          dateRange: filters.dateRange ?? this.filters.dateRange ?? ''
        }
      } catch (error) {
        console.error('Erro ao carregar sessões de exame:', error)
        this.items = []
        this.totalElements = 0
        this.totalPages = 0
      } finally {
        this.loading = false
      }
    },

    async fetchOverview() {
      try {
        const response = await http.get('/api/exam-sessions/overview')
        this.overview = response.data || response
      } catch (error) {
        console.error('Erro ao carregar overview das sessões:', error)
      }
    },

    async fetchStatusStats() {
      try {
        const response = await http.get('/api/exam-sessions/stats/by-status')
        const raw = response.data || response || {}
        this.statusStats = {
          scheduled: raw.SCHEDULED ?? raw.scheduled ?? 0,
          inProgress: raw.IN_PROGRESS ?? raw.inProgress ?? 0,
          completed: raw.COMPLETED ?? raw.completed ?? 0,
          cancelled: raw.CANCELLED ?? raw.cancelled ?? 0,
          expired: raw.EXPIRED ?? raw.expired ?? 0
        }
      } catch (error) {
        console.error('Erro ao carregar estatísticas por status:', error)
      }
    },

    async fetchCertificationStats() {
      try {
        const response = await http.get('/api/exam-sessions/stats/by-certification')
        
        // Converter Map para array de objetos
        const statsMap = response.data || response || {}
        this.certificationStats = Object.entries(statsMap).map(([key, value]) => ({
          key,
          label: key,
          value
        }))
      } catch (error) {
        console.error('Erro ao carregar estatísticas por certificação:', error)
      }
    },

    async fetchSessionById(id) {
      this.loading = true
      try {
        const response = await http.get(`/api/exam-sessions/${id}`)
        const session = response.data || response
        this.currentSession = session
        
        // Atualiza na lista se existir
        const index = this.items.findIndex(s => s.id === id)
        if (index !== -1) {
          this.items[index] = session
        }
        
        return session
      } catch (error) {
        console.error('Erro ao carregar sessão de exame:', error)
        throw error
      } finally {
        this.loading = false
      }
    },

    // Método para cancelamento excepcional de sessões (casos específicos)
    async cancelSession(id, reason) {
      try {
        // Backend espera reason como query parameter, não no body
        await http.post(`/api/exam-sessions/${id}/cancel?reason=${encodeURIComponent(reason || 'Cancelled by admin')}`)
        
        // Atualiza o status na store
        const session = this.items.find(s => s.id === id)
        if (session) {
          session.status = 'CANCELLED'
        }
        
        if (this.currentSession?.id === id) {
          this.currentSession.status = 'CANCELLED'
        }
      } catch (error) {
        console.error('Erro ao cancelar sessão de exame:', error)
        
        // Tratamento de erro específico
        if (error.response?.status === 400) {
          throw new Error('Não é possível cancelar esta sessão no estado atual.')
        } else if (error.response?.status === 403) {
          throw new Error('Acesso negado. Você precisa de permissões de administrador.')
        } else if (error.response?.status === 404) {
          throw new Error('Sessão não encontrada.')
        } else {
          throw new Error('Erro ao cancelar sessão. Tente novamente.')
        }
      }
    },

    setPage(page) {
      this.currentPage = page
    },

    setPageSize(size) {
      this.pageSize = size
    },

    setSorting(sortBy, sortOrder) {
      this.sortBy = sortBy
      this.sortOrder = sortOrder
    },

    setFilters(filters) {
      this.filters = { ...this.filters, ...filters }
    },

    resetFilters() {
      this.filters = {
        query: '',
        status: '',
        certificationId: '',
        dateRange: ''
      }
    },

    clearCurrentSession() {
      this.currentSession = null
    },

    reset() {
      this.$reset()
    }
  }
})
