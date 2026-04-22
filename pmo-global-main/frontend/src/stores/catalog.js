import { defineStore } from 'pinia';
import api from '../services/api';

export const useCatalogStore = defineStore('catalog', {
  state: () => ({ certifications: [], loading: false }),
  actions: {
    async fetch() { 
      this.loading = true; 
      this.certifications = await api.getCertifications(); 
      this.loading = false; 
    },
    // Alias para compatibilidade
    async fetchCertifications() {
      return this.fetch();
    }
  }
});