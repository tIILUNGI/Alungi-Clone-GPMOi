import { defineStore } from 'pinia';
import api from '../services/api';
import { isTokenExpired, getTokenExpirationTime } from '../utils/auth';

export const useAuthStore = defineStore('auth', {
  state: () => ({ 
    user: null, 
    token: null, 
    refreshToken: null, 
    loading: false, 
    error: null,
    refreshTimeoutId: null // Para controle do refresh automático
  }),
  actions: {
    async login(email, password) {
      this.loading = true; this.error = null;
      try {
        const res = await api.login(email, password);
        if (!res) { this.error = 'invalid_credentials'; return false; }
        this.user = res.user; this.token = res.token; this.refreshToken = res.refreshToken; const profile = await api.me(); if(profile) this.user = { ...this.user, ...profile }; 
        // Note: No longer need to check emailVerified here since backend now blocks unverified logins
        this.setupAutoRefresh(); // Configurar refresh automático
        return true;
      } catch (e) { 
        // Handle different error structures from backend
        if (e.response?.data?.code) {
          this.error = e.response.data.code;
        } else if (e.response?.data?.message) {
          this.error = e.response.data.message;
        } else {
          this.error = e.message || 'login_failed';
        }
        return false; 
      }
      finally { this.loading = false; }
    },
    async register(name, email, password) {
      this.loading = true; this.error = null;
      try {
        const res = await api.register(name, email, password);
        this.user = res.user; 
        this.token = res.token; 
        this.refreshToken = res.refreshToken; 
        const profile = await api.me(); 
        if(profile) this.user = { ...this.user, ...profile }; 
        if(!this.user.emailVerified){ 
          this.error = 'email_not_verified'; 
        }
        this.setupAutoRefresh(); // Configurar refresh automático
        return true;
      } catch (e) { 
        // Handle different error structures from backend
        if (e.response?.data?.code) {
          this.error = e.response.data.code;
        } else if (e.response?.data?.violations && e.response.data.violations.length > 0) {
          // Handle validation errors - use the first field violation
          const firstViolation = e.response.data.violations[0];
          this.error = firstViolation.message || 'validation_error';
        } else if (e.response?.data?.message) {
          this.error = e.response.data.message;
        } else {
          this.error = e.message || 'register_failed';
        }
        return false; 
      }
      finally { this.loading = false; }
    },
    async verifyAndRefresh(token){
      try {
        await api.verifyEmail(token);
        const profile = await api.me();
        if(this.user && profile){ this.user = { ...this.user, ...profile, emailVerified: profile.emailVerified ?? true }; }
      } catch(e){ this.error = e.message; }
    },
    async refreshProfile(){
      try {
        const profile = await api.me();
        if(this.user && profile){ 
          this.user = { ...this.user, ...profile }; 
          this.error = null; // Clear any previous errors
        }
        return profile;
      } catch(e){ 
        this.error = e.message;
        // Re-throw error so calling code can handle it
        throw e;
      }
    },
    async logout(){ 
      try { 
        if(this.refreshToken) await api.logout(this.refreshToken); 
      } catch {} 
      this.clearAuth();
    },
    
    // Clear authentication state (for forced logout scenarios)
    clearAuth() {
      this.user = null; 
      this.token = null; 
      this.refreshToken = null;
      this.error = null;
      this.clearAutoRefresh(); // Limpar refresh automático
    },
    
    // Setup automatic token refresh based on expiration time
    setupAutoRefresh() {
      this.clearAutoRefresh(); // Clear any existing timeout
      
      if (!this.token || !this.refreshToken) return;
      
      const timeUntilExpiration = getTokenExpirationTime(this.token);
      if (timeUntilExpiration <= 0) return; // Token já expirado
      
      // Agendar refresh para 5 minutos antes da expiração (mínimo 1 minuto)
      const refreshTime = Math.max(60, timeUntilExpiration - 300) * 1000; // converter para ms
      
      console.log(`Auto-refresh scheduled in ${Math.floor(refreshTime / 1000)} seconds`);
      
      this.refreshTimeoutId = setTimeout(() => {
        this.performAutoRefresh();
      }, refreshTime);
    },
    
    // Clear the auto-refresh timeout
    clearAutoRefresh() {
      if (this.refreshTimeoutId) {
        clearTimeout(this.refreshTimeoutId);
        this.refreshTimeoutId = null;
      }
    },
    
    // Perform automatic token refresh
    async performAutoRefresh() {
      if (!this.refreshToken) {
        console.warn('No refresh token available for auto-refresh');
        this.clearAuth();
        return;
      }
      
      try {
        console.log('Performing automatic token refresh...');
        const { default: http } = await import('../services/http');
        
        const response = await http.post('/api/auth/refresh', { 
          refreshToken: this.refreshToken 
        });
        
        this.token = response.data.token;
        this.refreshToken = response.data.refreshToken;
        this.user = response.data.user;
        
        console.log('Automatic token refresh successful');
        
        // Agendar próximo refresh
        this.setupAutoRefresh();
        
      } catch (error) {
        console.error('Automatic token refresh failed:', error);
        this.clearAuth();
        
        // Redirecionar para login
        setTimeout(() => {
          import('../router').then(({ default: router }) => {
            const currentRoute = router.currentRoute.value;
            if (!currentRoute.path.startsWith('/auth')) {
              router.push({ 
                name: 'sign-in', 
                query: { redirect: encodeURIComponent(currentRoute.fullPath) }
              });
            }
          }).catch(console.error);
        }, 100);
      }
    },
    
    // Refresh user data from backend (useful after profile updates)
    async refreshUserData() {
      if (!this.token) return false;
      
      try {
        const profile = await api.me();
        if (profile) {
          this.user = { ...this.user, ...profile };
          return true;
        }
      } catch (e) {
        console.error('Failed to refresh user data:', e);
      }
      return false;
    },
    
    // Check if user is authenticated with valid tokens
    isAuthenticated() {
      // Check if we have basic auth data
      if (!(this.user && this.token && this.refreshToken)) {
        return false;
      }
      
      // Check if token is expired (mais rigoroso - sem buffer aqui)
      const timeUntilExpiration = isTokenExpired(this.token);
      if (timeUntilExpiration) {
        console.warn('Token is expired, clearing auth state');
        this.clearAuth();
        return false;
      }
      
      return true;
    },
    
    // Check if user has admin role
    isAdmin() {
      return this.user?.role === 'ADMIN';
    }
  },
  persist: true
});
