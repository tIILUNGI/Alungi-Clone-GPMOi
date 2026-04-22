import { defineStore } from 'pinia'
import api from '@/services/api'

export const useExamTemplatesStore = defineStore('exam-templates', {
  state: () => ({
    certificationId: '',
    items: [],
    loading: false,
    error: null
  }),
  getters: {
    stats: (state) => {
      const totalTemplates = state.items.length
      const activeTemplates = state.items.filter((item) => item.active).length
      const avgQuestions = totalTemplates
        ? Math.round(
            state.items.reduce(
              (sum, current) => sum + (current.totalQuestions ?? current.questionCount ?? 0),
              0
            ) / totalTemplates
          )
        : 0
      const avgDuration = totalTemplates
        ? Math.round(
            state.items.reduce(
              (sum, current) => sum + (current.durationMinutes ?? current.duration ?? 0),
              0
            ) / totalTemplates
          )
        : 0

      return {
        totalTemplates,
        activeTemplates,
        avgQuestions,
        avgDuration
      }
    }
  },
  actions: {
    setCertification(certificationId) {
      this.certificationId = certificationId || ''
    },
    setItems(items = []) {
      if (!Array.isArray(items)) {
        this.items = []
        return
      }
      this.items = items
        .slice()
        .sort((a, b) => {
          const nameA = (a.name || '').toLowerCase()
          const nameB = (b.name || '').toLowerCase()
          if (nameA < nameB) return -1
          if (nameA > nameB) return 1
          return 0
        })
    },
    async fetchTemplates(certificationId = '') {
      this.loading = true
      this.error = null
      this.certificationId = certificationId || ''

      try {
        const response = await api.getExamTemplates({ page: 0, size: 200, sort: 'createdAt', direction: 'desc' })
        const data = Array.isArray(response)
          ? response
          : response?.content || response?.items || response || []
        const filtered = certificationId
          ? data.filter((item) => item.certificationId === certificationId)
          : data
        this.setItems(filtered)
        return filtered
      } catch (error) {
        this.error = error
        this.items = []
        throw error
      } finally {
        this.loading = false
      }
    },
    async createTemplate(payload) {
      const created = await api.createExamTemplate(payload)
      if (created?.id) {
        const matchesFilter = !this.certificationId || created.certificationId === this.certificationId
        if (matchesFilter) {
          const existing = this.items.filter((item) => item.id !== created.id)
          this.setItems([created, ...existing])
        }
      }
      return created
    },
    async updateTemplate(id, payload) {
      const updated = await api.updateExamTemplate(id, payload)
      if (updated?.id) {
        const matchesFilter = !this.certificationId || updated.certificationId === this.certificationId
        if (matchesFilter) {
          this.setItems(
            this.items.map((item) => {
              if (item.id === id) {
                return updated
              }
              return item
            })
          )
        } else {
          // Remove from current view if certification filter no longer matches
          this.setItems(this.items.filter((item) => item.id !== id))
        }
      }
      return updated
    },
    async activateTemplate(id) {
      const response = await api.activateExamTemplate(id)
      
      // Atualizar a store: desativar todos e ativar o selecionado
      this.setItems(
        this.items.map((item) => ({
          ...item,
          active: item.id === id
        }))
      )
      
      return response
    },
    async deactivateTemplate(id) {
      await api.deactivateExamTemplate(id)
      this.setItems(
        this.items.map((item) =>
          item.id === id
            ? {
                ...item,
                active: false
              }
            : item
        )
      )
    }
  }
})