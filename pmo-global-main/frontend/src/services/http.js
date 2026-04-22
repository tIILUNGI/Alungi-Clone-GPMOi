import axios from 'axios';
import { useAuthStore } from '../stores/auth';
import { useUiStore } from '../stores/ui';
import { isTokenExpired, getTokenExpirationTime } from '../utils/auth';
import i18n from '../plugins/i18n';
import mockResponses from './mockResponses';

// DISCONNECTED BACKEND MODE
const IS_OFFLINE = true;

const apiBase = import.meta.env.VITE_API_URL || '';
const http = axios.create({ baseURL: apiBase });

let refreshing = null;

http.interceptors.request.use(async config => {
  if (IS_OFFLINE) {
    // Intercept and return mock data if available
    const url = config.url.split('?')[0];
    const mockResponse = mockResponses[url] || mockResponses[url.replace(apiBase, '')];
    
    if (mockResponse) {
      console.log(`[MOCK] Intercepting request to ${url}`);
      config.adapter = async () => {
        return {
          data: mockResponse,
          status: 200,
          statusText: 'OK',
          headers: {},
          config: config,
          request: {}
        };
      };
    } else {
      console.warn(`[MOCK] No mock data for ${url}, returning empty success.`);
      config.adapter = async () => {
        return {
          data: { content: [], data: [] },
          status: 200,
          statusText: 'OK',
          headers: {},
          config: config,
          request: {}
        };
      };
    }
  }
  
  const auth = useAuthStore();
  try { const ui = useUiStore(); ui.beginRequest(); } catch {}
  
  // ... rest of the original logic (kept for when IS_OFFLINE is false)
  if (auth.token && !config.url.includes('/api/auth/refresh')) {
    config.headers = config.headers || {};
    config.headers.Authorization = 'Bearer ' + auth.token;
  }
  return config;
});


http.interceptors.response.use(
  r => { try { const ui = useUiStore(); ui.endRequest(); } catch {}; return r; },
  async error => {
    try { const ui = useUiStore(); ui.endRequest(); } catch {}
    const original = error.config || {};
    const resp = error.response;
    const auth = useAuthStore();

    const isRefreshCall = (original?.url || '').includes('/api/auth/refresh');
    const code = resp?.data?.code;

    // Special handling: user locked -> force logout and redirect
    if (resp && resp.status === 403 && code === 'user_locked') {
      try {
        const ui = useUiStore();
        const msg = i18n.global.te('error.user_locked') ? i18n.global.t('error.user_locked') : 'Your account is locked.';
        ui.pushToast(msg, 'error', 4500);
      } catch {}
      auth.clearAuth();
      redirectToLogin();
      return Promise.reject(error);
    }

    // Attempt token refresh only on 401 or when backend flags refresh token expiry via code
    const shouldTryRefresh = resp && (
      resp.status === 401 || (resp.status === 403 && code === 'refresh_token_expired')
    );

    if (shouldTryRefresh && !original._retry && auth.refreshToken && !isRefreshCall) {
      original._retry = true;

      if (!refreshing) {
        refreshing = http.post('/api/auth/refresh', { refreshToken: auth.refreshToken })
          .then(res => {
            auth.token = res.data.token;
            auth.refreshToken = res.data.refreshToken;
            auth.user = res.data.user;
            return res.data.token;
          })
          .catch(refreshError => {
            console.warn('Token refresh failed:', refreshError);
            auth.clearAuth();
            redirectToLogin();
            return null;
          })
          .finally(() => { refreshing = null; });
      }

      const newToken = await refreshing;
      if (newToken) {
        original.headers = original.headers || {};
        original.headers.Authorization = 'Bearer ' + newToken;
        return http(original);
      }
    }

    // Generic error toast handler
    try {
      if (resp && resp.status >= 400 && !original?.skipAutoToast) {
        // Skip noisy auth probe errors (e.g., profile check on startup)
        const url = original?.url || original?.baseURL + original?.url || '';
        if (url.includes('/api/users/me')) {
          return Promise.reject(error);
        }

        // Skip showing error toasts for authentication failures that result in redirect to login
        // This provides a better UX - users are silently redirected instead of seeing error messages
        const isAuthFailure = (resp.status === 401 || resp.status === 403) && 
                             !original._retry && // Only skip on the initial failure, not retry attempts
                             !isRefreshCall; // Allow refresh failures to show errors
        
        if (!isAuthFailure) {
          console.error('API Error for', url, ':', resp.status, resp.data);
          const ui = useUiStore();
          const code = resp.data?.code;
          let msg;
          if (code && i18n.global.te('error.' + code)) msg = i18n.global.t('error.' + code);
          else if (code && i18n.global.te('error.' + code?.replace(/\./g, '_'))) msg = i18n.global.t('error.' + code.replace(/\./g, '_'));
          else msg = i18n.global.t('toast.requestFailed');
          ui.pushToast(msg, 'error', 4000);
        }
      }
    } catch {}

    return Promise.reject(error);
  }
);

// Helper function to redirect to login
function redirectToLogin() {
  // Use setTimeout to avoid navigation during router guard execution
  setTimeout(() => {
    // Import router dynamically to avoid circular dependencies
    import('../router').then(({ default: router }) => {
      const currentRoute = router.currentRoute.value;
      // Only redirect if not already on auth pages
      if (!currentRoute.path.startsWith('/auth')) {
        console.log('Redirecting to login due to token expiration');
        router.push({ 
          name: 'sign-in', 
          query: { redirect: encodeURIComponent(currentRoute.fullPath) }
        });
      }
    }).catch(console.error);
  }, 100);
}

export default http;