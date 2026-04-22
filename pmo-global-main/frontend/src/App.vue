<template>
  <div>
    <a href="#main-content" class="skip-link fixed left-2 top-2 -translate-y-20 focus:translate-y-0 bg-primary-600 text-white px-3 py-1 rounded shadow transition-transform">{{ t('common.skipToContent','Skip to content') }}</a>
    <div :class="[theme]" class="min-h-screen flex flex-col">
      <div v-if="debouncedLoading" class="fixed top-0 left-0 right-0 h-0.5 z-50" aria-hidden="true">
        <div class="h-full bg-primary-500 animate-pulse w-full origin-left"></div>
      </div>
      <Transition
        enter-active-class="transition-opacity duration-150"
        leave-active-class="transition-opacity duration-150"
        enter-from-class="opacity-0"
        leave-to-class="opacity-0"
      >
        <div
          v-if="routeLoaderVisible"
          class="fixed inset-0 z-40 flex items-center justify-center bg-white/80 dark:bg-gray-900/80 backdrop-blur-sm"
        >
          <div class="flex flex-col items-center gap-4" role="status" aria-live="assertive">
            <div class="mx-auto h-20 w-20 bg-blue-100 dark:bg-blue-900/20 rounded-full flex items-center justify-center shadow-lg shadow-blue-500/10">
              <svg class="animate-spin h-10 w-10 text-blue-600 dark:text-blue-400" fill="none" viewBox="0 0 24 24">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
              </svg>
            </div>
            <p class="text-sm font-medium text-gray-700 dark:text-gray-200">
              {{ t('common.loading', 'Loading...') }}
            </p>
          </div>
        </div>
      </Transition>
      <span class="sr-only" aria-live="polite">{{ srLoadingActive ? t('common.loading') : '' }}</span>
      <div v-if="examError" class="bg-red-600 text-white text-xs px-4 py-2 flex items-center justify-between">
        <span>{{ humanExamError(examError) }}</span>
        <button class="opacity-70 hover:opacity-100" @click="clearExamError">×</button>
      </div>
      <component :is="layoutComponent" v-if="layoutComponent">
        <RouterView />
      </component>
      <Toaster />
      <ConfirmDialog />
    </div>
  </div>
</template>
<script setup>
import { useUiStore } from './stores/ui';
import { storeToRefs } from 'pinia';
import { useRoute } from 'vue-router';
import AppShell from './layouts/AppShell.vue';
import ExamShell from './layouts/ExamShell.vue';
import Toaster from './components/Toaster.vue';
import ConfirmDialog from './components/ConfirmDialog.vue';
import { useExamStore } from './stores/exam';
import { useAuthStore } from './stores/auth';
import { computed, ref, watch, onMounted, nextTick } from 'vue';
import { useI18n } from 'vue-i18n';
const { t, locale: i18nLocale } = useI18n();
const ui = useUiStore();
const auth = useAuthStore();
const route = useRoute();
const { theme, locale, routeTransitioning } = storeToRefs(ui);

// Initialize theme and locale on app load
onMounted(async () => {
  document.documentElement.classList.toggle('dark', theme.value === 'dark');
  i18nLocale.value = locale.value;
  // Clear any stale toasts on initial mount
  try { ui.clearToasts(); } catch {}
  
  // Validate authentication state on app startup
  await validateAuthState();
  
  // Mark app as initialized
  ui.markAppInitialized();
});

// Validate authentication state and clear if invalid
const validateAuthState = async () => {
  if (auth.isAuthenticated()) {
    try {
      // Try to fetch user profile to validate token
      await auth.refreshProfile();
      // Se a validação foi bem-sucedida, configurar auto-refresh
      auth.setupAutoRefresh();
    } catch (error) {
      // If profile fetch fails, tokens are likely expired
      console.warn('Token validation failed on startup:', error);
      auth.clearAuth();
      
      // Force redirect to login if we're on a protected route
      await nextTick(); // Wait for any reactive updates
      if (route.meta?.requiresAuth) {
        const router = await import('./router');
        router.default.push({ 
          name: 'sign-in', 
          query: { redirect: encodeURIComponent(route.fullPath) }
        });
      }
    }
  }
};

const loadingGlobal = computed(()=> ui.loadingGlobal);
const debouncedLoading = ref(false);
let hideTimer;
watch(loadingGlobal, (val)=>{
  if(val){
    clearTimeout(hideTimer);
    debouncedLoading.value = true;
  } else {
    // delay hide to prevent flicker
    hideTimer = setTimeout(()=>{ debouncedLoading.value = false; }, 120);
  }
});

const routeLoaderVisible = ref(routeTransitioning.value);
watch(routeTransitioning, (val) => {
  routeLoaderVisible.value = val;
});

const srLoadingActive = computed(() => loadingGlobal.value || routeLoaderVisible.value);

const layoutComponent = computed(() => {
  // Immediate check to prevent flash
  const layout = route.meta?.layout;
  if (layout === 'public') return 'div';
  if (layout === 'auth') return 'div';
  if (layout === 'app') return AppShell;
  if (layout === 'exam') return ExamShell;
  return AppShell; // Default to AppShell for authenticated routes
});
const examStore = useExamStore();
const examError = computed(()=> examStore.lastError);
function clearExamError(){ examStore.lastError=null; }
function humanExamError(code){
  const key = `error.${code}`;
  const fallback = code==='attempt.in_progress_exists'? 'Já existe uma tentativa em progresso.' : t('error.requestFailed','Erro');
  const translated = t(key, key);
  return translated===key ? fallback : translated;
}
</script>
