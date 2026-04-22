<template>
  <div class="min-h-screen bg-gradient-to-br from-red-50 via-white to-rose-50 dark:from-gray-900 dark:via-gray-800 dark:to-gray-900 flex items-center justify-center px-4 sm:px-6 lg:px-8">
    <div class="max-w-md w-full space-y-8">
      <!-- Header -->
      <div class="text-center">
        <div class="mx-auto h-16 w-16 bg-red-100 dark:bg-red-900/20 rounded-full flex items-center justify-center">
          <svg class="h-8 w-8 text-red-600 dark:text-red-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 15v2m-6 4h12a2 2 0 002-2v-6a2 2 0 00-2-2H6a2 2 0 00-2 2v6a2 2 0 002 2zm10-10V7a4 4 0 00-8 0v4h8z" />
          </svg>
        </div>
        <h2 class="mt-6 text-3xl font-bold text-gray-900 dark:text-white">
          {{ $t('auth.resetPassword.title') }}
        </h2>
        <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
          {{ $t('auth.resetPassword.subtitle') }}
        </p>
      </div>

      <!-- Success Message -->
      <div v-if="done" class="bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-xl p-6">
        <div class="flex items-start">
          <svg class="w-6 h-6 text-green-500 mr-3 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <div class="flex-1">
            <h3 class="text-sm font-medium text-green-800 dark:text-green-200">
              {{ $t('auth.resetPassword.success.title') }}
            </h3>
            <p class="mt-1 text-sm text-green-700 dark:text-green-300">
              {{ $t('auth.resetPassword.success.message') }}
            </p>
            <div class="mt-4">
              <RouterLink to="/auth/sign-in" class="text-sm font-medium text-green-600 hover:text-green-500">
                {{ $t('auth.resetPassword.success.goToLogin') }} →
              </RouterLink>
            </div>
          </div>
        </div>
      </div>

      <!-- Error Message -->
      <div v-if="error" class="bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800 rounded-xl p-6">
        <div class="flex items-start">
          <svg class="w-6 h-6 text-red-500 mr-3 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L3.732 16.5c-.77.833.192 2.5 1.732 2.5z" />
          </svg>
          <div class="flex-1">
            <h3 class="text-sm font-medium text-red-800 dark:text-red-200">
              {{ $t('auth.resetPassword.error.title') }}
            </h3>
            <p class="mt-1 text-sm text-red-700 dark:text-red-300">
              {{ getErrorMessage() }}
            </p>
          </div>
        </div>
      </div>

      <!-- Form Card -->
      <div v-if="!done && !error" class="bg-white dark:bg-gray-800 shadow-2xl rounded-2xl border border-gray-200 dark:border-gray-700">
        <div class="px-6 py-8 sm:px-8">
          <form @submit.prevent="submit" class="space-y-6">
            <!-- Password Field -->
            <div>
              <label for="password" class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ $t('auth.resetPassword.newPassword') }}
              </label>
              <input 
                id="password"
                v-model="password" 
                type="password" 
                class="input" 
                :placeholder="$t('auth.resetPassword.passwordPlaceholder')"
                required 
                autocomplete="new-password"
                @input="handlePasswordInput"
              />
              
              <!-- Password Strength Indicator -->
              <div v-if="password" class="mt-3">
                <div class="flex items-center justify-between mb-2">
                  <span class="text-xs font-medium text-gray-700 dark:text-gray-300">
                    {{ $t('auth.passwordStrength.label') }}
                  </span>
                  <span class="text-xs font-medium" :class="strengthLabel.color">
                    {{ strengthLabel.text }}
                  </span>
                </div>
                <div class="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2">
                  <div 
                    class="h-2 rounded-full transition-all duration-300" 
                    :class="{
                      'bg-red-500': passwordStrength < 40,
                      'bg-yellow-500': passwordStrength >= 40 && passwordStrength < 70,
                      'bg-green-500': passwordStrength >= 70
                    }"
                    :style="{ width: passwordStrength + '%' }"
                  ></div>
                </div>
              </div>

              <!-- Password Requirements -->
              <div v-if="password" class="mt-3 space-y-2">
                <div class="grid grid-cols-2 gap-2 text-xs">
                  <div class="flex items-center space-x-2">
                    <svg :class="validationResults.length ? 'text-green-500' : 'text-gray-400'" class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                    </svg>
                    <span :class="validationResults.length ? 'text-green-700 dark:text-green-400' : 'text-gray-500'">
                      {{ $t('auth.passwordValidation.minLength') }}
                    </span>
                  </div>
                  <div class="flex items-center space-x-2">
                    <svg :class="validationResults.uppercase ? 'text-green-500' : 'text-gray-400'" class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                    </svg>
                    <span :class="validationResults.uppercase ? 'text-green-700 dark:text-green-400' : 'text-gray-500'">
                      {{ $t('auth.passwordValidation.uppercase') }}
                    </span>
                  </div>
                  <div class="flex items-center space-x-2">
                    <svg :class="validationResults.lowercase ? 'text-green-500' : 'text-gray-400'" class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                    </svg>
                    <span :class="validationResults.lowercase ? 'text-green-700 dark:text-green-400' : 'text-gray-500'">
                      {{ $t('auth.passwordValidation.lowercase') }}
                    </span>
                  </div>
                  <div class="flex items-center space-x-2">
                    <svg :class="validationResults.number ? 'text-green-500' : 'text-gray-400'" class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7"></path>
                    </svg>
                    <span :class="validationResults.number ? 'text-green-700 dark:text-green-400' : 'text-gray-500'">
                      {{ $t('auth.passwordValidation.number') }}
                    </span>
                  </div>
                </div>
                
                <!-- Validation Errors -->
                <div v-if="validationErrors.length" class="mt-3 space-y-1">
                  <div v-for="error in validationErrors" :key="error" class="flex items-start space-x-2 text-xs text-red-600 dark:text-red-400">
                    <svg class="h-4 w-4 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L3.732 16.5c-.77.833.192 2.5 1.732 2.5z"></path>
                    </svg>
                    <span>{{ error }}</span>
                  </div>
                </div>
              </div>
              
              <p v-if="!password" class="mt-2 text-xs text-gray-500 dark:text-gray-400">
                {{ $t('auth.resetPassword.passwordHint') }}
              </p>
            </div>

            <!-- Submit Button -->
            <button 
              type="submit"
              class="btn btn-primary btn-lg w-full focus:outline-none focus:ring-2 focus:ring-brand-primary/50 focus:ring-offset-2 dark:focus:ring-offset-gray-800"
              :disabled="loading || !password || !isPasswordStrong"
            >
              <span v-if="loading" class="flex items-center justify-center">
                <svg class="animate-spin -ml-1 mr-2 h-4 w-4" fill="none" viewBox="0 0 24 24">
                  <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                  <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                </svg>
                {{ $t('auth.resetPassword.resetting') }}
              </span>
              <span v-else>{{ $t('auth.resetPassword.resetButton') }}</span>
            </button>
          </form>
        </div>
      </div>

      <!-- Back to Sign In -->
      <div class="text-center">
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ $t('auth.resetPassword.backToSignIn.message') }}
          <RouterLink to="/auth/sign-in" class="font-medium link ml-1 focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded">
            {{ $t('auth.resetPassword.backToSignIn.link') }}
          </RouterLink>
        </p>
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';
import { useUiStore } from '../../stores/ui';
import { usePasswordValidation } from '../../composables/usePasswordValidation';
import api from '../../services/api';

const { t } = useI18n();
const route = useRoute();
const router = useRouter();
const ui = useUiStore();

// Password validation
const {
  validationResults,
  validatePassword,
  isPasswordStrong,
  passwordStrength,
  strengthLabel,
  getValidationErrors
} = usePasswordValidation();

// Form state
const token = ref('');
const password = ref('');
const loading = ref(false);
const done = ref(false);
const error = ref(null);

// Computed validation errors
const validationErrors = computed(() => getValidationErrors(password.value));

// Extract token from URL on mount
onMounted(() => {
  token.value = route.query.token || '';
  
  if (!token.value) {
    error.value = 'missing_token';
  }
});

// Handle password input changes
function handlePasswordInput() {
  validatePassword(password.value);
}

async function submit() { 
  if (!token.value || !password.value || !isPasswordStrong.value) return;
  
  loading.value = true;
  error.value = null;
  
  try { 
    await api.resetPassword(token.value, password.value); 
    done.value = true;
    ui.pushToast(t('auth.resetPassword.toast.success'), 'success', 4000);
    
    // Redirect to login after 3 seconds
    setTimeout(() => {
      router.push('/auth/sign-in');
    }, 3000);
  } catch (err) {
    console.error('Reset password error:', err);
    const errorCode = err.response?.data?.code || 'reset_failed';
    
    // Handle validation errors from backend
    if (err.response?.data?.errors) {
      const backendErrors = err.response.data.errors;
      if (backendErrors.some(e => e.includes('password'))) {
        error.value = 'password_weak';
      } else {
        error.value = errorCode;
      }
    } else {
      error.value = errorCode;
    }
    
    ui.pushToast(t(`auth.resetPassword.errors.${error.value}`), 'error', 5000);
  } finally { 
    loading.value = false; 
  } 
}

function getErrorMessage() {
  if (!error.value) return '';
  
  const errorMessages = {
    'missing_token': t('auth.resetPassword.errors.missingToken'),
    'reset_token.invalid': t('auth.resetPassword.errors.invalidToken'),
    'reset_token.expired': t('auth.resetPassword.errors.expiredToken'),
    'reset_failed': t('auth.resetPassword.errors.resetFailed'),
    'password_weak': t('auth.resetPassword.errors.passwordWeak')
  };
  
  return errorMessages[error.value] || t('auth.resetPassword.errors.unknown');
}
</script>
