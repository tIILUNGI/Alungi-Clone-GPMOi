import { defineStore } from 'pinia'
import api from '../services/api'

export const useMembershipStore = defineStore('membership', {
  state: () => ({
    myMembership: null,
    plans: [],
    memberships: [],
    stats: null,
    selectedMembership: null,
    loading: false,
    plansLoading: false,
    statsLoading: false,
    error: null,
    pagination: {
      page: 0,
      size: 20,
      totalElements: 0,
      totalPages: 0
    }
  }),

  getters: {
    hasMembership: (state) => state.myMembership != null,
    isPending: (state) => state.myMembership?.status === 'PENDING',
    isActive: (state) => state.myMembership?.status === 'ACTIVE',
    isExpired: (state) => state.myMembership?.status === 'EXPIRED',
    canRequestMembership: (state) => {
      if (!state.myMembership) return true
      return !['PENDING', 'ACTIVE'].includes(state.myMembership.status)
    },
    membershipType: (state) => state.myMembership?.type || 'NONE'
  },

  actions: {
    async fetchMyMembership() {
      this.loading = true
      this.error = null
      try {
        this.myMembership = await api.getMyMembership()
      } catch (e) {
        if (e.response?.status !== 404) {
          this.error = e.response?.data?.message || e.message
        }
        this.myMembership = null
      } finally {
        this.loading = false
      }
    },

    async fetchPlans() {
      this.plansLoading = true
      try {
        this.plans = await api.getMembershipPlans()
      } catch (e) {
        this.error = e.response?.data?.message || e.message
      } finally {
        this.plansLoading = false
      }
    },

    async requestMembership(payload) {
      this.loading = true
      this.error = null
      try {
        const result = await api.requestMembership(payload)
        this.myMembership = result
        return result
      } catch (e) {
        this.error = e.response?.data?.message || e.message
        throw e
      } finally {
        this.loading = false
      }
    },

    async cancelMembershipRequest() {
      this.loading = true
      this.error = null
      try {
        await api.cancelMembershipRequest()
        this.myMembership = null
      } catch (e) {
        this.error = e.response?.data?.message || e.message
        throw e
      } finally {
        this.loading = false
      }
    },

    // Admin actions
    async fetchMemberships(params = {}) {
      this.loading = true
      this.error = null
      try {
        const result = await api.adminGetMemberships(params)
        this.memberships = result.content || []
        this.pagination = {
          page: result.page || 0,
          size: result.size || 20,
          totalElements: result.totalElements || 0,
          totalPages: result.totalPages || 0
        }
      } catch (e) {
        this.error = e.response?.data?.message || e.message
      } finally {
        this.loading = false
      }
    },

    async fetchMembershipById(id) {
      this.loading = true
      this.error = null
      try {
        this.selectedMembership = await api.adminGetMembership(id)
        return this.selectedMembership
      } catch (e) {
        this.error = e.response?.data?.message || e.message
        throw e
      } finally {
        this.loading = false
      }
    },

    async approveMembership(id) {
      this.loading = true
      this.error = null
      try {
        const result = await api.adminProcessMembershipAction(id, { action: 'APPROVE' })
        // Update in list
        const idx = this.memberships.findIndex(m => m.id === id)
        if (idx !== -1) this.memberships[idx] = result
        if (this.selectedMembership?.id === id) this.selectedMembership = result
        return result
      } catch (e) {
        this.error = e.response?.data?.message || e.message
        throw e
      } finally {
        this.loading = false
      }
    },

    async rejectMembership(id, reason) {
      this.loading = true
      this.error = null
      try {
        const result = await api.adminProcessMembershipAction(id, { action: 'REJECT', reason })
        const idx = this.memberships.findIndex(m => m.id === id)
        if (idx !== -1) this.memberships[idx] = result
        if (this.selectedMembership?.id === id) this.selectedMembership = result
        return result
      } catch (e) {
        this.error = e.response?.data?.message || e.message
        throw e
      } finally {
        this.loading = false
      }
    },

    async fetchStats() {
      this.statsLoading = true
      try {
        this.stats = await api.adminGetMembershipStats()
      } catch (e) {
        this.error = e.response?.data?.message || e.message
      } finally {
        this.statsLoading = false
      }
    }
  }
})
