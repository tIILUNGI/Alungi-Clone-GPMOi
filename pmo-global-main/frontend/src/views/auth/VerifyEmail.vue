<template>
  <div class="min-h-screen bg-gradient-to-br from-blue-50 via-white to-indigo-50 dark:from-gray-900 dark:via-gray-800 dark:to-gray-900 flex items-center justify-center px-4 sm:px-6 lg:px-8">
    <div class="max-w-lg w-full space-y-8">
      <!-- Loading State -->
      <div v-if="loading" class="text-center">
        <div class="mx-auto h-16 w-16 bg-blue-100 dark:bg-blue-900/20 rounded-full flex items-center justify-center">
          <svg class="animate-spin h-8 w-8 text-blue-600 dark:text-blue-400" fill="none" viewBox="0 0 24 24">
            <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
            <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
          </svg>
        </div>
        <h2 class="mt-6 text-3xl font-bold text-gray-900 dark:text-white">
          {{ $t('emailVerification.verify.verifying') }}
        </h2>
        <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
          {{ $t('emailVerification.instructions.checkInbox') }}
        </p>
      </div>

      <!-- Success State -->
      <div v-else-if="success" class="text-center">
        <div class="mx-auto h-16 w-16 bg-green-100 dark:bg-green-900/20 rounded-full flex items-center justify-center">
          <svg class="h-8 w-8 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
        </div>
        <h2 class="mt-6 text-3xl font-bold text-gray-900 dark:text-white">
          {{ $t('emailVerification.success.verified') }}
        </h2>
        <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
          {{ $t('emailVerification.navigation.alreadyVerified') }}
        </p>

        <!-- Success Card -->
        <div class="mt-8 bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-xl p-6">
          <div class="flex items-center justify-center">
            <svg class="w-6 h-6 text-green-500 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
            <p class="text-sm text-green-700 dark:text-green-300 font-medium">
              {{ $t('emailVerification.success.verified') }}
            </p>
          </div>
        </div>

        <!-- Action Buttons -->
        <div class="mt-8">
          <button 
            @click="goToLogin"
            class="w-full btn btn-primary btn-lg"
          >
            {{ $t('authViews.signInTitle') }}
          </button>
        </div>
      </div>

      <!-- Error State -->
      <div v-else class="text-center">
        <div class="mx-auto h-16 w-16 bg-red-100 dark:bg-red-900/20 rounded-full flex items-center justify-center">
          <svg class="h-8 w-8 text-red-600 dark:text-red-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L3.732 16.5c-.77.833.192 2.5 1.732 2.5z" />
          </svg>
        </div>
        <h2 class="mt-6 text-3xl font-bold text-gray-900 dark:text-white">
          {{ $t('emailVerification.errors.verificationFailed') }}
        </h2>
        <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
          {{ getErrorMessage(error) }}
        </p>

        <!-- Error Card -->
        <div class="mt-8 bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800 rounded-xl p-6">
          <div class="flex items-start">
            <svg class="w-6 h-6 text-red-500 mr-3 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-2.5L13.732 4c-.77-.833-1.964-.833-2.732 0L3.732 16.5c-.77.833.192 2.5 1.732 2.5z" />
            </svg>
            <div class="flex-1">
              <p class="text-sm text-red-700 dark:text-red-300 font-medium">
                {{ getErrorMessage(error) }}
              </p>
            </div>
          </div>
        </div>

        <!-- Action Buttons -->
        <div class="mt-8 space-y-4">
          <router-link 
            to="/auth/register"
            class="w-full btn btn-primary btn-lg"
          >
            {{ $t('authViews.registerTitle') }}
          </router-link>
          <router-link 
            to="/auth/sign-in"
            class="w-full btn btn-secondary btn-lg"
          >
            {{ $t('authViews.signInTitle') }}
          </router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { useAuthStore } from '../../stores/auth';
import { useUiStore } from '../../stores/ui';
import api from '../../services/api';

const route = useRoute();
const router = useRouter();
const { t } = useI18n();
const auth = useAuthStore();
const ui = useUiStore();

// State
const loading = ref(true);
const success = ref(false);
const error = ref('');
const verificationAttempted = ref(false);

// Get token from route params
const token = route.params.token;

// Methods
async function verifyEmail() {
  // Prevent multiple executions
  if (verificationAttempted.value) {
    return;
  }
  
  if (!token) {
    error.value = 'verification_token.required';
    loading.value = false;
    verificationAttempted.value = true;
    return;
  }

  try {
    loading.value = true;
    verificationAttempted.value = true;
    const response = await api.verifyEmail(token);
    
    if (response.verified) {
      success.value = true;
      ui.pushToast(t('emailVerification.success.verified'), 'success', 5000);
      
      // Clear any existing auth state to ensure fresh login
      await auth.logout();
    } else {
      error.value = 'verification_failed';
      ui.pushToast(t('emailVerification.errors.verificationFailed'), 'error', 5000);
    }
  } catch (err) {
    console.error('Email verification error:', err);
    const errorCode = err.response?.data?.code || 'verification_failed';
    error.value = errorCode;
    
    // Show specific error message for toasts using detailed translations
    let errorMessage = t('emailVerification.errors.verificationFailed');
    if (errorCode === 'verification_token.invalid') {
      errorMessage = t('emailVerification.errors.tokenInvalid');
    } else if (errorCode === 'verification_token.expired') {
      errorMessage = t('emailVerification.errors.tokenExpired');
    }
    
    ui.pushToast(errorMessage, 'error', 5000);
  } finally {
    loading.value = false;
  }
}

function getErrorMessage(errorCode) {
  // Use specific emailVerification error messages
  if (errorCode === 'verification_token.invalid') {
    return t('emailVerification.errors.tokenInvalid');
  }
  if (errorCode === 'verification_token.expired') {
    return t('emailVerification.errors.tokenExpired');
  }
  if (errorCode === 'verification_token.required') {
    return t('emailVerification.errors.tokenRequired');
  }
  if (errorCode === 'verification_failed') {
    return t('emailVerification.errors.verificationFailed');
  }
  
  return t('emailVerification.errors.unknown');
}

function goToLogin() {
  router.push('/auth/sign-in');
}

// Lifecycle
onMounted(() => {
  // Clear any existing toasts
  ui.clearToasts();
  verifyEmail();
});
</script>
