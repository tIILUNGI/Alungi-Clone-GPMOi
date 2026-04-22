<template>
  <div class="min-h-screen bg-gradient-to-br from-blue-50 via-white to-indigo-50 dark:from-gray-900 dark:via-gray-800 dark:to-gray-900 flex items-center justify-center px-4 sm:px-6 lg:px-8">
    <div class="max-w-lg w-full space-y-8">
      <!-- Header -->
      <div class="text-center">
        <div class="mx-auto h-16 w-16 bg-green-100 dark:bg-green-900/20 rounded-full flex items-center justify-center">
          <svg class="h-8 w-8 text-green-600 dark:text-green-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
        </div>
        <h2 class="mt-6 text-3xl font-bold text-gray-900 dark:text-white">
          {{ $t('emailVerification.title') }}
        </h2>
        <p class="mt-2 text-sm text-gray-600 dark:text-gray-400">
          {{ $t('emailVerification.subtitle') }}
        </p>
      </div>

      <!-- Success Message -->
      <div class="bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-xl p-6">
        <div class="flex items-start">
          <svg class="w-6 h-6 text-green-500 mr-3 flex-shrink-0 mt-0.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
          </svg>
          <div class="flex-1">
            <h3 class="text-sm font-medium text-green-800 dark:text-green-200">
              {{ $t('emailVerification.success.title') }}
            </h3>
            <p class="mt-1 text-sm text-green-700 dark:text-green-300">
              {{ $t('emailVerification.success.message', { email: userEmail }) }}
            </p>
            <div class="mt-3 text-xs text-green-600 dark:text-green-400 space-y-1">
              <p>• {{ $t('emailVerification.instructions.checkInbox') }}</p>
              <p>• {{ $t('emailVerification.instructions.checkSpam') }}</p>
              <p>• {{ $t('emailVerification.instructions.checkCorporate') }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Resend Email -->
      <div class="text-center">
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ $t('emailVerification.resend.message') }}
        </p>
        <button 
          @click="resendEmail" 
          :disabled="resendLoading || resendCooldown > 0"
          class="mt-2 text-sm font-medium text-brand-primary hover:text-brand-primary-dark transition-colors disabled:opacity-50 disabled:cursor-not-allowed"
        >
          <span v-if="resendLoading">{{ $t('emailVerification.resend.sending') }}</span>
          <span v-else-if="resendCooldown > 0">{{ $t('emailVerification.resend.cooldown', { seconds: resendCooldown }) }}</span>
          <span v-else>{{ $t('emailVerification.resend.button') }}</span>
        </button>
      </div>

      <!-- Navigation -->
      <div class="text-center space-y-3">
        <div class="text-sm text-gray-600 dark:text-gray-400">
          {{ $t('emailVerification.navigation.alreadyVerified') }}
          <router-link to="/auth/sign-in" class="text-brand-primary hover:text-brand-primary-dark transition-colors ml-1">
            {{ $t('emailVerification.navigation.signIn') }}
          </router-link>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onUnmounted } from 'vue';
import { useRoute } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { useUiStore } from '../../stores/ui';
import api from '../../services/api';

const route = useRoute();
const { t } = useI18n();
const ui = useUiStore();

// Props from route params/query
const userEmail = ref(route.query.email || '');

// State
const resendLoading = ref(false);
const resendCooldown = ref(0);

// Timer for resend cooldown
let cooldownTimer = null;

// Methods
async function resendEmail() {
  if (!userEmail.value) {
    ui.pushToast(t('emailVerification.errors.emailRequired'), 'error', 5000);
    return;
  }

  resendLoading.value = true;

  try {
    await api.requestEmailVerification(userEmail.value);
    // Show success toast
    ui.pushToast(t('emailVerification.resend.success'), 'success', 4000);
    
    // Start cooldown
    resendCooldown.value = 60;
    cooldownTimer = setInterval(() => {
      resendCooldown.value--;
      if (resendCooldown.value <= 0) {
        clearInterval(cooldownTimer);
      }
    }, 1000);
  } catch (err) {
    console.error('Resend email error:', err);
    const errorCode = err.response?.data?.code || 'resend_failed';
    ui.pushToast(t(`emailVerification.errors.${errorCode}`), 'error', 5000);
  } finally {
    resendLoading.value = false;
  }
}

// Lifecycle
onUnmounted(() => {
  if (cooldownTimer) {
    clearInterval(cooldownTimer);
  }
});
</script>
import { ref, onMounted, onUnmounted } from 'vue';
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

// Props from route params/query
const userEmail = ref(route.query.email || '');
const token = ref(route.query.token || '');

// State
const loading = ref(false);
const resendLoading = ref(false);
const tokenError = ref('');
const error = ref('');
const verificationSuccess = ref(false);
const resendCooldown = ref(0);

// Refs
const tokenInput = ref(null);

// Timer for resend cooldown
let cooldownTimer = null;

// Methods
async function verifyEmail() {
  if (!token.value.trim()) {
    tokenError.value = 'verification_token.required';
    return;
  }

  loading.value = true;
  error.value = '';
  tokenError.value = '';

  try {
    const response = await api.verifyEmail(token.value.trim());
