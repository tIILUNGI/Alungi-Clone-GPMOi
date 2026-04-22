import { defineStore } from 'pinia';

export const useUiStore = defineStore('ui', {
  state: () => ({
    theme: localStorage.getItem('theme') || 'light',
    locale: localStorage.getItem('locale') || 'pt-AO',
    toasts: [],
    inFlight: 0,
    toastPosition: 'top-right', // top-left, top-right, bottom-left, bottom-right
    // Global confirm dialog state (null when not visible)
    confirmState: null,
    // Global prompt dialog state (null when not visible)
    promptState: null,
    // App initialization state
    appInitialized: false,
    // Route transition overlay state
    routeTransitioning: false
  }),
  getters: {
    loadingGlobal: (state) => state.inFlight > 0
  },
  actions: {
    toggleTheme() {
      this.theme = this.theme === 'dark' ? 'light' : 'dark';
      localStorage.setItem('theme', this.theme);
      document.documentElement.classList.toggle('dark', this.theme === 'dark');
    },
    setLocale(l) { this.locale = l; localStorage.setItem('locale', l); },
    setToastPosition(position) { this.toastPosition = position; },
    pushToast(msg, type='info', timeout=3000, position=null, options={}){
      const id = Date.now()+Math.random();
      const toast = { 
        id, 
        msg, 
        type, 
        position: position || this.toastPosition,
        timeout,
        startTime: Date.now(),
        ...options // shake, priority, etc.
      };
      
      this.toasts.push(toast);
      
      // Add shake effect for errors
      if (type === 'error' && options.shake !== false) {
        setTimeout(() => {
          const toastEl = document.querySelector(`[data-toast-id="${id}"]`);
          if (toastEl) {
            toastEl.classList.add('shake');
            setTimeout(() => toastEl.classList.remove('shake'), 500);
          }
        }, 100);
      }
      
      setTimeout(()=>{ this.toasts = this.toasts.filter(t=>t.id!==id); }, timeout);
      return id;
    },
    addNotification(notification = {}) {
      const {
        type = 'info',
        title,
        message,
        timeout = 4000,
        position = null,
        priority,
        shake
      } = notification;
      const parts = [title, message]
        .filter((value) => typeof value === 'string' && value.trim())
        .map((value) => value.trim());
      const payload = parts.join(': ');
      const finalMessage = payload || title || message || 'Notification';
      return this.pushToast(finalMessage, type, timeout, position, { priority, shake });
    },
    clearToasts(){ this.toasts = []; this.confirmState = null; this.promptState = null; },
    beginRequest(){ this.inFlight++; },
    endRequest(){ if(this.inFlight>0) this.inFlight--; },
    beginRouteTransition(){ this.routeTransitioning = true; },
    endRouteTransition(){ this.routeTransitioning = false; },

    // Global confirm API: returns a Promise<boolean>
    confirm(opts){
      return new Promise((resolve) => {
        // Only one confirm at a time; overwrite any existing with cancel=false
        if (this.confirmState && typeof this.confirmState._resolver === 'function') {
          try { this.confirmState._resolver(false); } catch {}
        }
        const { title, message, confirmText, cancelText, intent } = opts || {};
        this.confirmState = {
          title, message, confirmText, cancelText, intent,
          _resolver: resolve
        };
      });
    },
    resolveConfirm(){
      try { this.confirmState?._resolver?.(true); } finally { this.confirmState = null; }
    },
    rejectConfirm(){
      try { this.confirmState?._resolver?.(false); } finally { this.confirmState = null; }
    },
    
    // Global prompt API: returns a Promise<string|null>
    prompt(opts){
      return new Promise((resolve) => {
        // Only one prompt at a time; overwrite any existing with cancel=null
        if (this.promptState && typeof this.promptState._resolver === 'function') {
          try { this.promptState._resolver(null); } catch {}
        }
        const { title, message, placeholder, confirmText, cancelText, intent } = opts || {};
        this.promptState = {
          title, message, placeholder, confirmText, cancelText, intent,
          value: '',
          _resolver: resolve
        };
      });
    },
    resolvePrompt(value){
      try { this.promptState?._resolver?.(value || null); } finally { this.promptState = null; }
    },
    rejectPrompt(){
      try { this.promptState?._resolver?.(null); } finally { this.promptState = null; }
    },
    
    // App initialization methods
    markAppInitialized() {
      this.appInitialized = true;
      this.routeTransitioning = false;
    }
  },
  persist: true
});
