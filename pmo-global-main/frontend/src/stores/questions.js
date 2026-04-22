import { defineStore } from 'pinia'
import api from '@/services/api'
import { useUiStore } from './ui'
import i18n from '@/plugins/i18n'

export const useQuestionsStore = defineStore('questions-admin', {
  state: () => ({
    items: [],
    loading: false,
    page: 0,
    size: 25,
    totalPages: 0,
    totalElements: 0,
    sortBy: 'content',
    sortDirection: 'asc',
    filters: {
      query: '',
      certificationId: '',
      difficulty: '',
      domain: '',
      type: '',
      tags: []
    },
    stats: {
      domain: null,
      difficulty: null
    },
    overview: {
      loading: false,
      totalQuestions: 0,
      activeQuestions: 0,
      inactiveQuestions: 0,
      activePercentage: 0,
      taggedQuestions: 0,
      taggedPercentage: 0,
      multipleChoiceQuestions: 0,
      multipleChoicePercentage: 0,
      typeDistribution: {}
    }
  }),
  getters: {
    hasActiveFilters: (state) =>
      Boolean(
        state.filters.query ||
        state.filters.certificationId ||
        state.filters.difficulty ||
        state.filters.domain ||
        state.filters.type ||
        (state.filters.tags && state.filters.tags.length)
      ),
    hasCertificationScope: (state) => Boolean(state.filters.certificationId)
  },
  actions: {
    async fetchQuestions({ preservePage = false } = {}) {
      const ui = useUiStore()
      if (!preservePage) {
        this.page = Math.max(0, this.page)
      }
      this.loading = true
      try {
        const payload = this.buildSearchPayload()
        let response
        if (payload) {
          response = await api.adminSearchQuestions(payload)
        } else {
          response = await api.adminListQuestions({
            page: this.page,
            size: this.size,
            sort: this.sortBy,
            direction: this.sortDirection
          })
        }
        const content = response?.content ?? []
        this.items = Array.isArray(content) ? content : []
        this.page = response?.number ?? this.page
        this.size = response?.size ?? this.size
        this.totalPages = response?.totalPages ?? 0
        this.totalElements = response?.totalElements ?? this.items.length
        if (this.filters.certificationId) {
          await this.fetchCertificationStats(this.filters.certificationId)
        } else {
          this.stats.domain = null
          this.stats.difficulty = null
        }
      } catch (error) {
        console.error('Failed to load questions', error)
        ui.pushToast?.(i18n.global.t('admin.questions.toast.loadError', 'Unable to load questions. Please try again.'), 'error')
      } finally {
        this.loading = false
      }
    },
    buildSearchPayload() {
      const payload = {
        page: this.page,
        size: this.size,
        sortBy: this.sortBy,
        sortDirection: this.sortDirection,
        query: this.filters.query || null,
        certificationId: this.filters.certificationId || null,
        difficulty: this.filters.difficulty || null,
        domain: this.filters.domain || null,
        type: this.filters.type || null,
        tags: this.filters.tags?.length ? this.filters.tags : null
      }
      const hasFilters = Boolean(
        payload.query ||
        payload.certificationId ||
        payload.difficulty ||
        payload.domain ||
        payload.type ||
        (payload.tags && payload.tags.length)
      )
      return hasFilters ? payload : null
    },
    setPage(page) {
      this.page = page
    },
    setSize(size) {
      this.size = size
    },
    setSort(sort, direction) {
      this.sortBy = sort
      this.sortDirection = direction
    },
    setFilter(key, value) {
      if (key === 'tags' && typeof value === 'string') {
        const parsed = value
          .split(',')
          .map((tag) => tag.trim())
          .filter(Boolean)
        this.filters.tags = parsed
      } else {
        this.filters[key] = value
      }
    },
    clearFilters() {
      this.filters = {
        query: '',
        certificationId: '',
        difficulty: '',
        domain: '',
        type: '',
        tags: []
      }
      this.page = 0
    },
    async createQuestion(payload) {
      const ui = useUiStore()
      try {
        const data = await api.adminCreateQuestion(payload)
        await this.fetchQuestions({ preservePage: true })
        await this.fetchOverviewStats()
        ui.pushToast?.(i18n.global.t('admin.questions.toast.createSuccess', 'Question created successfully.'), 'success')
        return data
      } catch (error) {
        console.error('Failed to create question', error)
        ui.pushToast?.(i18n.global.t('admin.questions.toast.createError', 'Unable to create the question. Please review the data and try again.'), 'error')
        throw error
      }
    },
    async updateQuestion(id, payload) {
      const ui = useUiStore()
      try {
        const data = await api.adminUpdateQuestion(id, payload)
        await this.fetchQuestions({ preservePage: true })
        await this.fetchOverviewStats()
        ui.pushToast?.(i18n.global.t('admin.questions.toast.updateSuccess', 'Question updated successfully.'), 'success')
        return data
      } catch (error) {
        console.error('Failed to update question', error)
        const errorCode = error?.response?.data?.code || error?.response?.data?.message
        if (errorCode === 'question.used_in_exams') {
          const message = i18n.global.t(
            'error.question.used_in_exams',
            'Cannot edit this question as it has already been used in exams. To avoid inconsistencies in historical results, please create a new question with your desired changes.'
          )
          ui.pushToast?.(message, 'error')
        } else {
          ui.pushToast?.(i18n.global.t('admin.questions.toast.updateError', 'Unable to update the question. Please try again.'), 'error')
        }
        throw error
      }
    },
    async deactivateQuestion(id, { refresh = true, notify = true } = {}) {
      const ui = useUiStore()
      try {
        await api.adminDeactivateQuestion(id)
        if (refresh) {
          await this.fetchQuestions({ preservePage: true })
        }
        await this.fetchOverviewStats()
        if (notify) {
          ui.pushToast?.(i18n.global.t('admin.questions.toast.deactivateSuccess', 'Question disabled from the bank.'), 'success')
        }
      } catch (error) {
        console.error('Failed to deactivate question', error)
        ui.pushToast?.(i18n.global.t('admin.questions.toast.deactivateError', 'Unable to deactivate the question. Try again later.'), 'error')
        throw error
      }
    },
    async bulkDeactivate(ids = []) {
      if (!Array.isArray(ids) || !ids.length) {
        return
      }
      const ui = useUiStore()
      try {
        await api.adminDeactivateQuestionsBulk({ ids })
        await this.fetchQuestions({ preservePage: true })
        await this.fetchOverviewStats()
        ui.pushToast?.(i18n.global.t('admin.questions.toast.bulkDeactivateSuccess', 'Selected questions removed from rotation.'), 'success')
      } catch (error) {
        console.error('Failed to deactivate questions in bulk', error)
        ui.pushToast?.(i18n.global.t('admin.questions.toast.bulkDeactivateError', 'Unable to complete the bulk operation. Some questions may still be active.'), 'error')
        throw error
      }
    },
    async fetchCertificationStats(certificationId) {
      if (!certificationId) {
        this.stats.domain = null
        this.stats.difficulty = null
        return
      }
      try {
        const [domain, difficulty] = await Promise.all([
          api.adminQuestionStatsByDomain(certificationId),
          api.adminQuestionStatsByDifficulty(certificationId)
        ])
        this.stats.domain = domain
        this.stats.difficulty = difficulty
      } catch (error) {
        console.warn('Unable to load question stats', error)
      }
    },
    buildFilterPayload() {
      return {
        query: this.filters.query || null,
        certificationId: this.filters.certificationId || null,
        difficulty: this.filters.difficulty || null,
        domain: this.filters.domain || null,
        type: this.filters.type || null,
        tags: this.filters.tags?.length ? this.filters.tags : null
      }
    },
    buildSearchPayload() {
      const base = {
        page: this.page,
        size: this.size,
        sortBy: this.sortBy,
        sortDirection: this.sortDirection
      }
      const filters = this.buildFilterPayload()
      const hasFilters = Boolean(
        filters.query ||
        filters.certificationId ||
        filters.difficulty ||
        filters.domain ||
        filters.type ||
        (filters.tags && filters.tags.length)
      )
      return hasFilters ? { ...base, ...filters } : null
    },
    async fetchOverviewStats() {
      this.overview.loading = true
      try {
        const payload = this.buildFilterPayload()
        const response = await api.adminQuestionOverviewStats(payload)
        this.overview = {
          loading: false,
          totalQuestions: response?.totalQuestions ?? 0,
          activeQuestions: response?.activeQuestions ?? 0,
          inactiveQuestions: response?.inactiveQuestions ?? 0,
          activePercentage: response?.activePercentage ?? 0,
          taggedQuestions: response?.taggedQuestions ?? 0,
          taggedPercentage: response?.taggedPercentage ?? 0,
          multipleChoiceQuestions: response?.multipleChoiceQuestions ?? 0,
          multipleChoicePercentage: response?.multipleChoicePercentage ?? 0,
          typeDistribution: response?.typeDistribution ?? {}
        }
      } catch (error) {
        console.error('Failed to load question overview stats', error)
        this.overview.loading = false
      }
    }
  }
})
