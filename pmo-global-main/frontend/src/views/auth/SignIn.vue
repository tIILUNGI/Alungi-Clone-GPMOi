<template>
  <div class="min-h-screen flex">
    <!-- Left Panel - Branding -->
    <div class="hidden lg:flex lg:w-1/2 bg-[#0B1120] relative overflow-hidden">
      <!-- Background Pattern and Glows -->
      <div class="pointer-events-none absolute inset-0 opacity-[0.04]"
           style="background-image: linear-gradient(rgba(99,102,241,.6) 1px, transparent 1px), linear-gradient(90deg, rgba(99,102,241,.6) 1px, transparent 1px); background-size: 40px 40px;" />
      <div class="absolute -left-32 -top-32 h-96 w-96 rounded-full bg-[#3F51B5]/20 blur-3xl opacity-60" />
      <div class="absolute -right-20 top-1/4 h-80 w-80 rounded-full bg-[#00BFA5]/20 blur-3xl opacity-50" />
      <div class="absolute bottom-0 left-1/4 h-64 w-64 rounded-full bg-indigo-600/10 blur-3xl" />
      
      <div class="relative flex flex-col justify-center px-12 py-24 w-full z-10">
        <div class="max-w-md">
          <div class="mb-8">
            <h2 class="text-3xl font-extrabold text-white mb-4">
              {{ $t('auth.signin.welcome') }}
            </h2>
            <p class="text-lg text-purple-100 leading-relaxed mb-8">
              {{ $t('auth.signin.subtitle') }}
            </p>
          </div>
        
          <div class="space-y-4">
            <div class="flex items-center text-purple-100">
              <svg class="w-5 h-5 mr-3 text-emerald-400 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
              </svg>
              {{ $t('auth.signin.features.dashboard') }}
            </div>
            <div class="flex items-center text-purple-100">
              <svg class="w-5 h-5 mr-3 text-emerald-400 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
              </svg>
              {{ $t('auth.signin.features.progress') }}
            </div>
            <div class="flex items-center text-purple-100">
              <svg class="w-5 h-5 mr-3 text-emerald-400 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
              </svg>
              {{ $t('auth.signin.features.exams') }}
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Right Panel - Sign In Form -->
    <div class="flex-1 flex flex-col justify-center px-6 py-12 lg:px-12">
      <div class="mx-auto w-full max-w-md">
        <!-- Mobile Logo -->
        <div class="lg:hidden text-center mb-8">
          <h2 class="text-2xl font-bold text-gray-900 dark:text-white">{{ $t('auth.signin.title') }}</h2>
        </div>

        <!-- Desktop Header -->
        <div class="hidden lg:block mb-8">
          <h2 class="text-3xl font-bold text-gray-900 dark:text-white">{{ $t('auth.signin.title') }}</h2>
          <p class="mt-2 text-gray-600 dark:text-gray-400">
            {{ $t('auth.signin.description') }}
          </p>
        </div>

        <!-- Form -->
        <form @submit.prevent="login" class="space-y-6" novalidate>
          <div>
            <label for="email" class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
              {{ $t('auth.email') }}
            </label>
            <input 
              id="email"
              ref="emailInput"
              v-model="email" 
              type="email" 
              autocomplete="email"
              required
              :maxlength="254"
              :aria-invalid="validation.email.error ? 'true' : 'false'"
              :aria-describedby="validation.email.error ? 'email-error' : undefined"
              class="input input-lg"
              :class="{ 
                'input-error': validation.email.error,
                'input-success': validation.email.valid && email && !validation.email.error
              }"
              :placeholder="$t('auth.signin.emailPlaceholder')"
              @blur="validateEmail"
              @input="clearFieldError('email')"
            />
            <div v-if="validation.email.error" id="email-error" class="mt-1 text-sm text-red-600 dark:text-red-400" role="alert">
              {{ validation.email.message }}
            </div>
          </div>

          <div>
            <label for="password" class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
              {{ $t('auth.password') }}
            </label>
            <div class="relative">
              <input 
                id="password"
                ref="passwordInput"
                v-model="password" 
                :type="showPassword ? 'text' : 'password'"
                autocomplete="current-password"
                required
                :maxlength="120"
                :aria-invalid="validation.password.error ? 'true' : 'false'"
                :aria-describedby="validation.password.error ? 'password-error' : 'password-requirements'"
                class="input input-lg pr-12"
                :class="{ 
                  'input-error': validation.password.error,
                  'input-success': validation.password.valid && password && !validation.password.error
                }"
                :placeholder="$t('auth.signin.passwordPlaceholder')"
                @blur="validatePassword"
                @input="clearFieldError('password')"
              />
              <button
                type="button"
                @click="showPassword = !showPassword"
                class="absolute inset-y-0 right-0 flex items-center pr-3 text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
                :aria-label="showPassword ? $t('auth.signin.hidePassword') : $t('auth.signin.showPassword')"
              >
                <svg v-if="showPassword" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.875 18.825A10.05 10.05 0 0112 19c-4.478 0-8.268-2.943-9.543-7a9.97 9.97 0 011.563-3.029m5.858.908a3 3 0 114.243 4.243M9.878 9.878l4.242 4.242M9.878 9.878L3 3m6.878 6.878L21 21" />
                </svg>
                <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z" />
                </svg>
              </button>
            </div>
            <div v-if="validation.password.error" id="password-error" class="mt-1 text-sm text-red-600 dark:text-red-400" role="alert">
              {{ validation.password.message }}
            </div>
            <div v-else id="password-requirements" class="mt-1 text-xs text-gray-500 dark:text-gray-400">
              {{ $t('auth.signin.passwordRequirements') }}
            </div>
          </div>

          <div class="flex items-center justify-between">
            <label class="flex items-center cursor-pointer">
              <input 
                v-model="rememberMe"
                type="checkbox" 
                class="rounded border-gray-300 text-brand-primary focus:ring-brand-primary/50 focus:ring-offset-0"
                :aria-describedby="'remember-me-description'"
              />
              <span class="ml-2 text-sm text-gray-600 dark:text-gray-400">{{ $t('auth.signin.rememberMe') }}</span>
            </label>
            <RouterLink to="/auth/forgot-password" class="text-sm link focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded">
              {{ $t('auth.signin.forgotPassword') }}
            </RouterLink>
          </div>

          <!-- Rate Limit Warning -->
          <div v-if="rateLimitWarning" class="p-4 rounded-xl bg-amber-50 dark:bg-amber-900/20 border border-amber-200 dark:border-amber-800">
            <div class="flex items-center">
              <svg class="w-5 h-5 text-amber-500 mr-2 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L3.732 16.5c-.77.833.192 2.5 1.732 2.5z" />
              </svg>
              <span class="text-sm text-amber-700 dark:text-amber-300">
                {{ $t('auth.signin.rateLimitWarning') }}
              </span>
            </div>
          </div>

          <!-- Error Messages (exclude email_not_verified as it has its own notice) -->
          <div v-if="auth.error && showErrorMessage && auth.error !== 'email_not_verified'" class="p-4 rounded-xl bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800" role="alert" aria-live="polite">
            <div class="flex items-start">
              <svg class="w-5 h-5 text-red-500 mr-2 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L3.732 16.5c-.77.833.192 2.5 1.732 2.5z" />
              </svg>
              <div class="flex-1">
                <p class="text-sm text-red-700 dark:text-red-300 font-medium">
                  {{ getErrorMessage(auth.error) }}
                </p>
                <p v-if="getErrorHint(auth.error)" class="text-xs text-red-600 dark:text-red-400 mt-1">
                  {{ getErrorHint(auth.error) }}
                </p>
              </div>
            </div>
          </div>

          <button 
            type="submit"
            class="btn btn-primary btn-lg w-full focus:outline-none focus:ring-2 focus:ring-brand-primary/50 focus:ring-offset-2 dark:focus:ring-offset-gray-900"
            :disabled="loading || !isFormValid"
            :aria-describedby="loading ? 'loading-description' : undefined"
          >
            <span v-if="loading" class="flex items-center justify-center" :aria-label="$t('auth.signin.signingIn')">
              <svg class="animate-spin -ml-1 mr-2 h-4 w-4" fill="none" viewBox="0 0 24 24" aria-hidden="true">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
              </svg>
              {{ $t('auth.signin.signingIn') }}
            </span>
            <span v-else>{{ $t('auth.signIn') }}</span>
          </button>
          <div v-if="loading" id="loading-description" class="sr-only">
            {{ $t('auth.signin.loadingDescription') }}
          </div>
        </form>

        <!-- Sign Up Link -->
        <div class="mt-8 text-center">
          <p class="text-sm text-gray-600 dark:text-gray-400">
            {{ $t('auth.signin.noAccount') }}
            <RouterLink to="/auth/register" class="font-medium link ml-1 focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded">
              {{ $t('auth.signin.createAccount') }}
            </RouterLink>
          </p>
        </div>

        <!-- Email Verification Notice -->
        <div v-if="auth.error === 'email_not_verified' && showEmailVerificationNotice" class="mt-6 p-4 rounded-xl bg-amber-50 dark:bg-amber-900/20 border border-amber-200 dark:border-amber-800">
          <div class="flex items-start">
            <svg class="w-5 h-5 text-amber-500 mr-2 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L3.732 16.5c-.77.833.192 2.5 1.732 2.5z" />
            </svg>
            <div>
              <p class="text-sm text-amber-700 dark:text-amber-300 font-medium">
                {{ $t('auth.signin.emailNotVerified') }}
              </p>
              <RouterLink 
                :to="`/auth/email-verification${email ? `?email=${encodeURIComponent(email)}` : ''}`"
                class="text-sm text-amber-800 dark:text-amber-200 underline mt-1 inline-block focus:outline-none focus:ring-2 focus:ring-amber-500/50 rounded"
              >
                {{ $t('auth.signin.verifyNow') }}
              </RouterLink>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, nextTick } from 'vue';
import { useI18n } from 'vue-i18n';
import { useAuthStore } from '../../stores/auth';
import { useRouter, useRoute } from 'vue-router';

const { t } = useI18n();
const email = ref('');
const password = ref('');
const showPassword = ref(false);
const rememberMe = ref(false);
const loading = ref(false);
const rateLimitWarning = ref(false);
const attemptCount = ref(0);
const showErrorMessage = ref(false);
const showEmailVerificationNotice = ref(false);
const auth = useAuthStore();
const router = useRouter();
const route = useRoute();

// Form validation state
const validation = reactive({
  email: { error: false, valid: false, message: '' },
  password: { error: false, valid: false, message: '' }
});

// Refs for accessibility
const emailInput = ref(null);
const passwordInput = ref(null);

// Computed form validation
const isFormValid = computed(() => {
  return email.value && 
         password.value && 
         !validation.email.error && 
         !validation.password.error &&
         validateEmailFormat(email.value) &&
         password.value.length >= 1;
});

// Email validation
function validateEmailFormat(emailValue) {
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  return emailRegex.test(emailValue) && emailValue.length <= 254;
}

function validateEmail() {
  const emailValue = email.value.trim();
  
  if (!emailValue) {
    validation.email.error = true;
    validation.email.valid = false;
    validation.email.message = t('auth.validation.emailRequired');
    return false;
  }
  
  if (!validateEmailFormat(emailValue)) {
    validation.email.error = true;
    validation.email.valid = false;
    validation.email.message = t('auth.validation.emailInvalid');
    return false;
  }
  
  validation.email.error = false;
  validation.email.valid = true;
  validation.email.message = '';
  return true;
}

function validatePassword() {
  const passwordValue = password.value;
  
  if (!passwordValue) {
    validation.password.error = true;
    validation.password.valid = false;
    validation.password.message = t('auth.validation.passwordRequired');
    return false;
  }
  
  if (passwordValue.length > 120) {
    validation.password.error = true;
    validation.password.valid = false;
    validation.password.message = t('auth.validation.passwordTooLong');
    return false;
  }
  
  validation.password.error = false;
  validation.password.valid = true;
  validation.password.message = '';
  return true;
}

function clearFieldError(field) {
  if (validation[field]) {
    validation[field].error = false;
    validation[field].message = '';
  }
  
  // Clear auth store error when user starts typing
  if (auth.error) {
    auth.error = null;
    showErrorMessage.value = false;
    showEmailVerificationNotice.value = false;
  }
}

// Form submission
async function login() {
  // Validate all fields before submission
  const isEmailValid = validateEmail();
  const isPasswordValid = validatePassword();
  
  if (!isEmailValid || !isPasswordValid) {
    // Focus on first invalid field
    await nextTick();
    if (!isEmailValid && emailInput.value) {
      emailInput.value.focus();
    } else if (!isPasswordValid && passwordInput.value) {
      passwordInput.value.focus();
    }
    return;
  }
  
  loading.value = true;
  attemptCount.value++;
  showErrorMessage.value = false;
  showEmailVerificationNotice.value = false;
  
  // Show rate limit warning after 3 attempts
  if (attemptCount.value >= 3) {
    rateLimitWarning.value = true;
  }
  
  try {
    // Normalize email
    const normalizedEmail = email.value.trim().toLowerCase();
    const ok = await auth.login(normalizedEmail, password.value);
    
    if (ok) {
      // Save remember me preference
      if (rememberMe.value) {
        localStorage.setItem('Academia Ilungi_remember_email', normalizedEmail);
      } else {
        localStorage.removeItem('Academia Ilungi_remember_email');
      }
      
      // Redirect logic: Admins land on Admin Overview by default
      const redirectUrl = route.query.redirect ? decodeURIComponent(route.query.redirect) : null;
      if (auth.isAdmin()) {
        // If there is a redirect and it's an admin route, honor it; otherwise go to /admin
        if (redirectUrl && redirectUrl.startsWith('/admin')) {
          router.push(redirectUrl);
        } else {
          router.push('/admin');
        }
      } else {
        // Non-admin users: honor redirect if present, else go to /app
        if (redirectUrl) {
          router.push(redirectUrl);
        } else {
          router.push('/app');
        }
      }
    } else {
      // Show error messages only after failed login attempt
      showErrorMessage.value = true;
      if (auth.error === 'email_not_verified') {
        showEmailVerificationNotice.value = true;
      }
    }
  } catch (error) {
    showErrorMessage.value = true;
    // Handle rate limiting specifically
    if (error.message === 'attempt.retry_limit_reached') {
      rateLimitWarning.value = true;
      // Disable form for 60 seconds
      setTimeout(() => {
        rateLimitWarning.value = false;
        attemptCount.value = 0;
      }, 60000);
    }
  } finally {
    loading.value = false;
  }
}

// Enhanced error handling
function getErrorMessage(error) {
  // Try to get translation first, fallback to error key if not found
  const translationKey = `error.${error}`;
  const translated = t(translationKey);
  
  // If translation exists and is different from the key, use it
  if (translated !== translationKey) {
    return translated;
  }
  
  // Enhanced fallback messages aligned with backend
  const fallbackMessages = {
    'invalid_credentials': t('auth.signin.errors.invalidCredentials'),
    'email_not_verified': t('auth.signin.errors.emailNotVerified'),
    'user_locked': t('auth.signin.errors.accountLocked'),
    'attempt.retry_limit_reached': t('auth.signin.errors.rateLimitReached'),
    'server_error': t('auth.signin.errors.serverError'),
    'login_failed': t('auth.signin.errors.loginFailed')
  };
  
  return fallbackMessages[error] || t('auth.signin.errors.unknown');
}

function getErrorHint(error) {
  const hints = {
    'invalid_credentials': t('auth.signin.hints.checkCredentials'),
    'user_locked': t('auth.signin.hints.contactSupport'),
    'attempt.retry_limit_reached': t('auth.signin.hints.waitAndRetry'),
    'server_error': t('auth.signin.hints.tryAgainLater')
  };
  
  return hints[error] || '';
}

// Load remembered email on mount
onMounted(() => {
  // Clear any existing auth errors when component mounts
  if (auth.error) {
    auth.error = null;
  }
  
  // Reset error display flags
  showErrorMessage.value = false;
  showEmailVerificationNotice.value = false;
  
  const rememberedEmail = localStorage.getItem('Academia Ilungi_remember_email');
  if (rememberedEmail) {
    email.value = rememberedEmail;
    rememberMe.value = true;
    // Focus on password field if email is pre-filled
    nextTick(() => {
      if (passwordInput.value) {
        passwordInput.value.focus();
      }
    });
  } else if (emailInput.value) {
    // Focus on email field if no remembered email
    emailInput.value.focus();
  }
});
</script>