import { defineStore } from 'pinia';
import api from '../services/api';
import http from '../services/http';

export const useAdminStore = defineStore('admin', {
  state: () => ({ 
    certifications: [], 
    questions: [], 
    templates: [], 
    sessions: [],
    loading: false
  }),
  
  actions: {
    async loadAll() {
      this.certifications = await api.getCertifications();
      this.questions = await api.getQuestions();
      this.templates = await api.getTemplates();
      this.sessions = await api.getSessions();
    },

    // Endpoints reais do backend - todos usam POST com filtros
    async fetchSystemStats(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/stats/system', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar estatísticas do sistema:', error);
        throw error;
      }
    },

    async fetchUserStats(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/stats/users', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar estatísticas de usuários:', error);
        throw error;
      }
    },

    async fetchExamStats(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/stats/exams', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar estatísticas de exames:', error);
        throw error;
      }
    },

    async fetchCertificateStats(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/stats/certificates', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar estatísticas de certificados:', error);
        throw error;
      }
    },

    async fetchFinancialStats(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/stats/financial', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar estatísticas financeiras:', error);
        throw error;
      }
    },

    async fetchMaterialStats(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/stats/materials', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar estatísticas de materiais:', error);
        throw error;
      }
    },

    // Endpoints de gráficos disponíveis
    async fetchCertificatesByMonthChart(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/charts/certificates-by-month', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar gráfico de certificados por mês:', error);
        throw error;
      }
    },

    async fetchRevenueByMonthChart(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/charts/revenue-by-month', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar gráfico de receita por mês:', error);
        throw error;
      }
    },

    async fetchPassRateByDomainChart(filter = {}) {
      try {
        const response = await http.post('/api/admin/dashboard/charts/pass-rate-by-domain', filter);
        return response.data;
      } catch (error) {
        console.error('Erro ao buscar gráfico de taxa de aprovação por domínio:', error);
        throw error;
      }
    }
  }
});