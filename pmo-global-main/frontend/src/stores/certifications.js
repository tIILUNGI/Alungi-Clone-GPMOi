import { defineStore } from 'pinia';
import api from '@/services/api';

// Simple TTL cache for individual certifications to allow prefetch before navigation
// and reuse on edit/preview pages to avoid duplicate network calls.
export const useCertificationsStore = defineStore('certificationsCache', {
  state: () => ({
    items: {}, // id -> { data, fetchedAt }
    ttlMs: 30_000 // 30s default; short-lived because admin may change status rapidly
  }),
  getters: {
    getById: (state) => (id) => state.items[id]?.data || null,
    isFresh: (state) => (id) => {
      const entry = state.items[id];
      if(!entry) return false;
      return Date.now() - entry.fetchedAt < state.ttlMs;
    }
  },
  actions: {
    setTTL(ms){ this.ttlMs = ms; },
    prime(id, data){ this.items[id] = { data, fetchedAt: Date.now() }; },
    async fetch(id, { force=false }={}){
      if(!force && this.isFresh(id)) return this.getById(id);
      const data = await api.adminGetCertification(id);
      this.prime(id, data);
      return data;
    },
    async prefetch(ids=[]){
      const promises = ids.map(id => this.fetch(id).catch(()=>null));
      await Promise.all(promises);
    },
    invalidate(id){ if(id) delete this.items[id]; else this.items = {}; },
    updatePartial(id, patch){
      if(!this.items[id]) return;
      this.items[id] = { data: { ...this.items[id].data, ...patch }, fetchedAt: Date.now() };
    }
  },
  persist: false
});
