<template>
  <div class="min-h-screen bg-gradient-to-br from-blue-50 via-white to-indigo-50 dark:from-gray-900 dark:via-gray-800 dark:to-gray-900 flex items-center justify-center px-4 sm:px-6 lg:px-8">
    <div class="max-w-md w-full space-y-8">
      <!-- Header -->
      <div class="text-center">
        <div class="mx-auto h-16 w-16 bg-blue-100 dark:bg-blue-900/20 rounded-full flex items-center justify-center">
          <svg class="h-8 w-8 text-blue-600 dark:text-blue-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 4.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
          </svg>
        </div>
        <h2 class="mt-6 text-3xl font-bold text-gray-900 dark:text-white">
          {{ $t('auth.forgotPassword.title') }}
        </h2>
        <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
          {{ $t('auth.forgotPassword.subtitle') }}
        </p>
      </div>

      <!-- Success Message -->
      <div v-if="sent" class="bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-xl p-6">
        <div class="flex items-start">
          <svg class="w-6 h-6 text-green-500 mr-3 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <div class="flex-1">
            <h3 class="text-sm font-medium text-green-800 dark:text-green-200">
              {{ $t('auth.forgotPassword.success.title') }}
            </h3>
            <p class="mt-1 text-sm text-green-700 dark:text-green-300">
              {{ $t('auth.forgotPassword.success.message', { email: email }) }}
            </p>
            <div class="mt-3 text-xs text-green-600 dark:text-green-400 space-y-1">
              <p>• {{ $t('auth.forgotPassword.instructions.checkInbox') }}</p>
              <p>• {{ $t('auth.forgotPassword.instructions.checkSpam') }}</p>
              <p>• {{ $t('auth.forgotPassword.instructions.validTime') }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Form Card -->
      <div v-if="!sent" class="bg-white dark:bg-gray-800 shadow-2xl rounded-2xl border border-gray-200 dark:border-gray-700">
        <div class="px-6 py-8 sm:px-8">
          <form @submit.prevent="submit" class="space-y-6">
            <!-- Email Field -->
            <div>
              <label for="email" class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ $t('auth.email') }}
              </label>
              <input 
                id="email"
                v-model="email" 
                type="email" 
                class="input" 
                :placeholder="$t('auth.forgotPassword.emailPlaceholder')"
                required 
                autocomplete="email"
              />
              <p class="mt-2 text-xs text-gray-500 dark:text-gray-400">
                {{ $t('auth.forgotPassword.emailHint') }}
              </p>
            </div>

            <!-- Submit Button -->
            <button 
              type="submit"
              class="btn btn-primary btn-lg w-full focus:outline-none focus:ring-2 focus:ring-brand-primary/50 focus:ring-offset-2 dark:focus:ring-offset-gray-800"
              :disabled="loading || !email"
            >
              <span v-if="loading" class="flex items-center justify-center">
                <svg class="animate-spin -ml-1 mr-2 h-4 w-4" fill="none" viewBox="0 0 24 24">
                  <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                  <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                </svg>
                {{ $t('auth.forgotPassword.sending') }}
              </span>
              <span v-else>{{ $t('auth.forgotPassword.sendReset') }}</span>
            </button>
          </form>
        </div>
      </div>

      <!-- Back to Sign In -->
      <div class="text-center">
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ $t('auth.forgotPassword.backToSignIn.message') }}
          <RouterLink to="/auth/sign-in" class="font-medium link ml-1 focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded">
            {{ $t('auth.forgotPassword.backToSignIn.link') }}
          </RouterLink>
        </p>
      </div>

      <!-- Resend Button -->
      <div v-if="sent" class="text-center">
        <p class="text-sm text-gray-600 dark:text-gray-400 mb-2">
          {{ $t('auth.forgotPassword.resend.message') }}
        </p>
        <button 
          @click="resend" 
          :disabled="resendLoading || resendCooldown > 0"
          class="text-sm font-medium text-brand-primary hover:text-brand-primary-dark transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
        >
          <span v-if="resendCooldown > 0">
            {{ $t('auth.forgotPassword.resend.cooldown', { seconds: resendCooldown }) }}
          </span>
          <span v-else-if="resendLoading">
            {{ $t('auth.forgotPassword.resend.sending') }}
          </span>
          <span v-else>
            {{ $t('auth.forgotPassword.resend.button') }}
          </span>
        </button>
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRouter } from 'vue-router';
import { useUiStore } from '../../stores/ui';
import api from '../../services/api';

const { t } = useI18n();
const router = useRouter();
const ui = useUiStore();

// Form state
const email = ref('');
const loading = ref(false);
const sent = ref(false);

// Resend functionality
const resendLoading = ref(false);
const resendCooldown = ref(0);
let cooldownTimer = null;

async function submit() { 
  if (!email.value) return;
  
  loading.value = true; 
  
  try { 
    await api.forgotPassword(email.value); 
    sent.value = true;
    ui.pushToast(t('auth.forgotPassword.toast.success'), 'success', 4000);
  } catch (error) {
    console.error('Forgot password error:', error);
    const errorCode = error.response?.data?.code || 'forgot_password_failed';
    ui.pushToast(t(`auth.forgotPassword.errors.${errorCode}`), 'error', 5000);
  } finally { 
    loading.value = false; 
  } 
}

async function resend() {
  if (!email.value || resendCooldown.value > 0) return;
  
  resendLoading.value = true;
  
  try {
    await api.forgotPassword(email.value);
    ui.pushToast(t('auth.forgotPassword.resend.success'), 'success', 4000);
    
    // Start cooldown
    resendCooldown.value = 60;
    cooldownTimer = setInterval(() => {
      resendCooldown.value--;
      if (resendCooldown.value <= 0) {
        clearInterval(cooldownTimer);
      }
    }, 1000);
  } catch (error) {
    console.error('Resend forgot password error:', error);
    const errorCode = error.response?.data?.code || 'resend_failed';
    ui.pushToast(t(`auth.forgotPassword.errors.${errorCode}`), 'error', 5000);
  } finally {
    resendLoading.value = false;
  }
}

// Cleanup timer on unmount
import { onUnmounted } from 'vue';
onUnmounted(() => {
  if (cooldownTimer) {
    clearInterval(cooldownTimer);
  }
});
</script>
