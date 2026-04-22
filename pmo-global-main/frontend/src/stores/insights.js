import { defineStore } from 'pinia'
import api from '@/services/api'

export const useInsightsStore = defineStore('insights', {
  state: () => ({
    // Insights list
    items: [],
    loading: false,
    error: null,
    page: {
      number: 0,
      size: 20,
      totalPages: 0,
      totalElements: 0
    },
    filters: {
      search: '',
      type: '',
      category: '',
      status: ''
    },

    // Stats
    stats: null,
    statsLoading: false,

    // Current insight detail
    current: null,
    currentLoading: false,

    // Authors
    authors: [],
    authorsLoading: false,
    authorsPage: {
      number: 0,
      size: 20,
      totalPages: 0,
      totalElements: 0
    },

    // All authors (for dropdown selects)
    allAuthors: [],

    // Newsletter subscribers
    subscribers: [],
    subscribersLoading: false,
    subscribersPage: {
      number: 0,
      size: 20,
      totalPages: 0,
      totalElements: 0
    },
    activeSubscriberCount: 0,

    // Tags
    tags: []
  }),

  getters: {
    hasFilters: (state) => {
      return !!(state.filters.search || state.filters.type || state.filters.category || state.filters.status)
    }
  },

  actions: {
    // ---- Insights ----
    async fetchInsights(pageNumber = 0) {
      this.loading = true
      this.error = null
      try {
        const params = {
          page: pageNumber,
          size: this.page.size,
          sort: 'createdAt,desc'
        }
        if (this.filters.search) params.search = this.filters.search
        if (this.filters.type) params.type = this.filters.type
        if (this.filters.category) params.category = this.filters.category
        if (this.filters.status) params.status = this.filters.status

        const response = await api.adminListInsights(params)
        this.items = Array.isArray(response?.content) ? response.content : []
        this.page.number = response?.number ?? pageNumber
        this.page.size = response?.size ?? this.page.size
        this.page.totalPages = response?.totalPages ?? 0
        this.page.totalElements = response?.totalElements ?? this.items.length
      } catch (error) {
        this.error = error
        this.items = []
        throw error
      } finally {
        this.loading = false
      }
    },

    async fetchInsight(id) {
      this.currentLoading = true
      try {
        this.current = await api.adminGetInsight(id)
        return this.current
      } catch (error) {
        this.current = null
        throw error
      } finally {
        this.currentLoading = false
      }
    },

    async createInsight(payload) {
      const created = await api.adminCreateInsight(payload)
      return created
    },

    async updateInsight(id, payload) {
      const updated = await api.adminUpdateInsight(id, payload)
      return updated
    },

    async deleteInsight(id) {
      await api.adminDeleteInsight(id)
      this.items = this.items.filter((i) => i.id !== id)
    },

    async updateInsightStatus(id, status) {
      const updated = await api.adminUpdateInsightStatus(id, status)
      const idx = this.items.findIndex((i) => i.id === id)
      if (idx >= 0) this.items[idx] = { ...this.items[idx], status: updated.status || status }
      return updated
    },

    async toggleFeatured(id, featured) {
      const updated = await api.adminUpdateInsightFeatured(id, featured)
      const idx = this.items.findIndex((i) => i.id === id)
      if (idx >= 0) this.items[idx] = { ...this.items[idx], featured: updated.featured ?? featured }
      return updated
    },

    async fetchStats() {
      this.statsLoading = true
      try {
        this.stats = await api.adminGetInsightStats()
        return this.stats
      } catch (error) {
        console.error('Failed to load insight stats', error)
        throw error
      } finally {
        this.statsLoading = false
      }
    },

    resetFilters() {
      this.filters.search = ''
      this.filters.type = ''
      this.filters.category = ''
      this.filters.status = ''
    },

    // ---- Authors ----
    async fetchAuthors(pageNumber = 0) {
      this.authorsLoading = true
      try {
        const params = { page: pageNumber, size: this.authorsPage.size, sort: 'name,asc' }
        const response = await api.adminListAuthors(params)
        this.authors = Array.isArray(response?.content) ? response.content : []
        this.authorsPage.number = response?.number ?? pageNumber
        this.authorsPage.totalPages = response?.totalPages ?? 0
        this.authorsPage.totalElements = response?.totalElements ?? this.authors.length
      } catch (error) {
        this.authors = []
        throw error
      } finally {
        this.authorsLoading = false
      }
    },

    async fetchAllAuthors() {
      try {
        const response = await api.adminListAllAuthors()
        this.allAuthors = Array.isArray(response) ? response : []
        return this.allAuthors
      } catch (error) {
        this.allAuthors = []
        throw error
      }
    },

    async createAuthor(payload) {
      const created = await api.adminCreateAuthor(payload)
      return created
    },

    async updateAuthor(id, payload) {
      const updated = await api.adminUpdateAuthor(id, payload)
      return updated
    },

    async deleteAuthor(id) {
      await api.adminDeleteAuthor(id)
      this.authors = this.authors.filter((a) => a.id !== id)
    },

    // ---- Newsletter ----
    async fetchSubscribers(pageNumber = 0) {
      this.subscribersLoading = true
      try {
        const params = { page: pageNumber, size: this.subscribersPage.size }
        const response = await api.adminListNewsletterSubscribers(params)
        this.subscribers = Array.isArray(response?.content) ? response.content : []
        this.subscribersPage.number = response?.number ?? pageNumber
        this.subscribersPage.totalPages = response?.totalPages ?? 0
        this.subscribersPage.totalElements = response?.totalElements ?? this.subscribers.length
        this.activeSubscriberCount = this.subscribers.filter((s) => s.active).length
      } catch (error) {
        this.subscribers = []
        throw error
      } finally {
        this.subscribersLoading = false
      }
    },

    async removeSubscriber(id) {
      await api.adminRemoveNewsletterSubscriber(id)
      this.subscribers = this.subscribers.filter((s) => s.id !== id)
    },

    async exportSubscribers() {
      return await api.adminExportNewsletterSubscribers()
    },

    // ---- Tags ----
    async fetchTags() {
      try {
        this.tags = await api.getInsightTags()
        return this.tags
      } catch (error) {
        this.tags = []
        throw error
      }
    }
  }
})
