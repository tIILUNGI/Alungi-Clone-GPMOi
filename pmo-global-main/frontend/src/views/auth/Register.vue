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
              {{ $t('auth.register.welcome') }}
            </h2>
             <p class="text-lg text-indigo-100 leading-relaxed mb-8">
              {{ $t('auth.register.subtitle') }}
            </p>
          </div>
        
          <div class="space-y-4">
            <div class="flex items-center text-emerald-100">
              <svg class="w-5 h-5 mr-3 text-white flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              {{ $t('auth.register.features.levels') }}
            </div>
            <div class="flex items-center text-emerald-100">
              <svg class="w-5 h-5 mr-3 text-white flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              {{ $t('auth.register.features.standards') }}
            </div>
            <div class="flex items-center text-emerald-100">
              <svg class="w-5 h-5 mr-3 text-white flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              {{ $t('auth.register.features.resources') }}
            </div>
            <div class="flex items-center text-emerald-100">
              <svg class="w-5 h-5 mr-3 text-white flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              {{ $t('auth.register.features.opportunities') }}
            </div>
          </div>

          <div class="mt-8 p-6 bg-white/10 backdrop-blur-sm rounded-2xl border border-white/20">
            <div class="flex items-center mb-3">
              <div class="flex -space-x-2">
                <div class="w-8 h-8 bg-emerald-300 rounded-full border-2 border-white"></div>
                <div class="w-8 h-8 bg-teal-300 rounded-full border-2 border-white"></div>
                <div class="w-8 h-8 bg-cyan-300 rounded-full border-2 border-white"></div>
              </div>
              <span class="ml-3 text-white font-medium">{{ $t('auth.register.community.title') }}</span>
            </div>
            <p class="text-emerald-100 text-sm">
              {{ $t('auth.register.community.description') }}
            </p>
          </div>
        </div>
      </div>
    </div>

    <!-- Right Panel - Registration Form -->
    <div class="flex-1 flex flex-col justify-center px-6 py-12 lg:px-12">
      <div class="mx-auto w-full max-w-md">
        <!-- Mobile Logo -->
        <div class="lg:hidden text-center mb-8">
          <h2 class="text-2xl font-bold text-gray-900 dark:text-white">{{ $t('auth.register.title') }}</h2>
        </div>

        <!-- Desktop Header -->
        <div class="hidden lg:block mb-8">
          <h2 class="text-3xl font-bold text-gray-900 dark:text-white">{{ $t('auth.register.title') }}</h2>
          <p class="mt-2 text-gray-600 dark:text-gray-400">
            {{ $t('auth.register.description') }}
          </p>
        </div>

        <!-- Form -->
        <form @submit.prevent="register" class="space-y-6" novalidate>
          <div>
            <label for="name" class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
              {{ $t('auth.name') }}
            </label>
            <input 
              id="name"
              ref="nameInput"
              v-model="name" 
              type="text" 
              autocomplete="name"
              required
              :maxlength="120"
              :aria-invalid="validation.name.error ? 'true' : 'false'"
              :aria-describedby="validation.name.error ? 'name-error' : undefined"
              class="input input-lg"
              :class="{ 
                'input-error': validation.name.error,
                'input-success': validation.name.valid && name && !validation.name.error
              }"
              :placeholder="$t('auth.register.namePlaceholder')"
              @blur="validateName"
              @input="clearFieldError('name')"
            />
            <div v-if="validation.name.error" id="name-error" class="mt-1 text-sm text-red-600 dark:text-red-400" role="alert">
              {{ validation.name.message }}
            </div>
          </div>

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
              :placeholder="$t('auth.register.emailPlaceholder')"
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
                autocomplete="new-password"
                required
                :maxlength="120"
                :aria-invalid="validation.password.error ? 'true' : 'false'"
                :aria-describedby="validation.password.error ? 'password-error' : 'password-requirements'"
                class="input input-lg pr-12"
                :class="{ 
                  'input-error': validation.password.error,
                  'input-success': validation.password.valid && password && !validation.password.error
                }"
                :placeholder="$t('auth.register.passwordPlaceholder')"
                @blur="validatePassword"
                @input="clearFieldError('password')"
              />
              <button
                type="button"
                @click="showPassword = !showPassword"
                class="absolute inset-y-0 right-0 flex items-center pr-3 text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
                :aria-label="showPassword ? $t('auth.register.hidePassword') : $t('auth.register.showPassword')"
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
              {{ $t('auth.register.passwordRequirements') }}
            </div>
            
            <!-- Password Strength Indicator -->
            <div v-if="password" class="mt-2">
              <div class="flex items-center justify-between text-xs mb-1">
                <span class="text-gray-500 dark:text-gray-400">{{ $t('auth.register.passwordStrength') }}</span>
                <span :class="passwordStrengthColor">{{ passwordStrengthText }}</span>
              </div>
              <div class="w-full bg-gray-200 dark:bg-gray-700 rounded-full h-2">
                <div 
                  class="h-2 rounded-full transition-all duration-300"
                  :class="passwordStrengthColor"
                  :style="{ width: passwordStrengthPercentage + '%' }"
                ></div>
              </div>
            </div>
          </div>

          <div>
            <label for="confirmPassword" class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
              {{ $t('auth.register.confirmPassword') }}
            </label>
            <div class="relative">
              <input 
                id="confirmPassword"
                ref="confirmPasswordInput"
                v-model="confirmPassword" 
                :type="showConfirmPassword ? 'text' : 'password'"
                autocomplete="new-password"
                required
                :maxlength="120"
                :aria-invalid="validation.confirmPassword.error ? 'true' : 'false'"
                :aria-describedby="validation.confirmPassword.error ? 'confirm-password-error' : undefined"
                class="input input-lg pr-12"
                :class="{ 
                  'input-error': validation.confirmPassword.error,
                  'input-success': validation.confirmPassword.valid && confirmPassword && !validation.confirmPassword.error
                }"
                :placeholder="$t('auth.register.confirmPasswordPlaceholder')"
                @blur="validateConfirmPassword"
                @input="clearFieldError('confirmPassword')"
              />
              <button
                type="button"
                @click="showConfirmPassword = !showConfirmPassword"
                class="absolute inset-y-0 right-0 flex items-center pr-3 text-gray-400 hover:text-gray-600 dark:hover:text-gray-300"
                :aria-label="showConfirmPassword ? $t('auth.register.hidePassword') : $t('auth.register.showPassword')"
              >
                <svg v-if="showConfirmPassword" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13.875 18.825A10.05 10.05 0 0112 19c-4.478 0-8.268-2.943-9.543-7a9.97 9.97 0 011.563-3.029m5.858.908a3 3 0 114.243 4.243M9.878 9.878l4.242 4.242M9.878 9.878L3 3m6.878 6.878L21 21" />
                </svg>
                <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z" />
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M2.458 12C3.732 7.943 7.523 5 12 5c4.478 0 8.268 2.943 9.542 7-1.274 4.057-5.064 7-9.542 7-4.477 0-8.268-2.943-9.542-7z" />
                </svg>
              </button>
            </div>
            <div v-if="validation.confirmPassword.error" id="confirm-password-error" class="mt-1 text-sm text-red-600 dark:text-red-400" role="alert">
              {{ validation.confirmPassword.message }}
            </div>
          </div>

          <!-- Error Messages -->
          <div v-if="auth.error && showErrorMessage" class="p-4 rounded-xl bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800" role="alert" aria-live="polite">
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

          <!-- Terms and Conditions -->
          <div class="space-y-4">
            <label class="flex items-start space-x-3 cursor-pointer">
              <input 
                v-model="agreeTerms"
                type="checkbox" 
                required
                class="rounded border-gray-300 text-brand-primary focus:ring-brand-primary/50 mt-1 focus:ring-offset-0"
                :aria-describedby="'terms-description'"
              />
              <span class="text-sm text-gray-600 dark:text-gray-400 leading-relaxed">
                {{ $t('auth.register.agreeTerms') }}
                <a
                  href="https://ailungi.org/legal/terms-and-conditions"
                  class="link focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded"
                  target="_blank"
                  rel="noopener noreferrer"
                >
                  {{ $t('auth.register.termsOfService') }}
                </a>
                {{ $t('auth.register.and') }}
                <a
                  href="https://ailungi.org/legal/privacy-policy"
                  class="link focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded"
                  target="_blank"
                  rel="noopener noreferrer"
                >
                  {{ $t('auth.register.privacyPolicy') }}
                </a>
              </span>
            </label>
            
            <label class="flex items-start space-x-3 cursor-pointer">
              <input 
                v-model="agreeConduct"
                type="checkbox" 
                required
                class="rounded border-gray-300 text-brand-primary focus:ring-brand-primary/50 mt-1 focus:ring-offset-0"
                :aria-describedby="'conduct-description'"
              />
              <span class="text-sm text-gray-600 dark:text-gray-400 leading-relaxed">
                {{ $t('auth.register.agreeConduct') }}
                <a
                  href="https://ailungi.org/legal/code-of-conduct"
                  class="link focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded"
                  target="_blank"
                  rel="noopener noreferrer"
                >
                  {{ $t('auth.register.codeOfConduct') }}
                </a>
                {{ $t('auth.register.and') }}
                <a
                  href="https://ailungi.org/legal/exam-policy"
                  class="link focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded"
                  target="_blank"
                  rel="noopener noreferrer"
                >
                  {{ $t('auth.register.examPolicies') }}
                </a>
              </span>
            </label>

            <label class="flex items-start space-x-3 cursor-pointer">
              <input 
                v-model="agreeMarketing"
                type="checkbox" 
                class="rounded border-gray-300 text-brand-primary focus:ring-brand-primary/50 mt-1 focus:ring-offset-0"
                :aria-describedby="'marketing-description'"
              />
              <span class="text-sm text-gray-600 dark:text-gray-400 leading-relaxed">
                {{ $t('auth.register.agreeMarketing') }}
              </span>
            </label>
          </div>

          <button 
            type="submit"
            class="btn btn-secondary btn-lg w-full focus:outline-none focus:ring-2 focus:ring-brand-secondary/50 focus:ring-offset-2 dark:focus:ring-offset-gray-900"
            :disabled="loading || !isFormValid"
            :aria-describedby="loading ? 'loading-description' : undefined"
          >
            <span v-if="loading" class="flex items-center justify-center" :aria-label="$t('auth.register.creatingAccount')">
              <svg class="animate-spin -ml-1 mr-2 h-4 w-4" fill="none" viewBox="0 0 24 24" aria-hidden="true">
                <circle class="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" stroke-width="4"></circle>
                <path class="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
              </svg>
              {{ $t('auth.register.creatingAccount') }}
            </span>
            <span v-else>{{ $t('auth.register.createAccount') }}</span>
          </button>
          <div v-if="loading" id="loading-description" class="sr-only">
            {{ $t('auth.register.loadingDescription') }}
          </div>
        </form>

        <!-- Sign In Link -->
        <div class="mt-8 text-center">
          <p class="text-sm text-gray-600 dark:text-gray-400">
            {{ $t('auth.register.haveAccount') }}
            <RouterLink to="/auth/sign-in" class="font-medium link ml-1 focus:outline-none focus:ring-2 focus:ring-brand-primary/50 rounded">
              {{ $t('auth.register.signInLink') }}
            </RouterLink>
          </p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted, nextTick } from 'vue';
import { useI18n } from 'vue-i18n';
import { useAuthStore } from '../../stores/auth';
import { useRouter } from 'vue-router';

const { t } = useI18n();
const name = ref('');
const email = ref('');
const password = ref('');
const confirmPassword = ref('');
const showPassword = ref(false);
const showConfirmPassword = ref(false);
const agreeTerms = ref(false);
const agreeConduct = ref(false);
const agreeMarketing = ref(false);
const loading = ref(false);
const showErrorMessage = ref(false);

const auth = useAuthStore();
const router = useRouter();

// Form validation state
const validation = reactive({
  name: { error: false, valid: false, message: '' },
  email: { error: false, valid: false, message: '' },
  password: { error: false, valid: false, message: '' },
  confirmPassword: { error: false, valid: false, message: '' }
});

// Refs for accessibility
const nameInput = ref(null);
const emailInput = ref(null);
const passwordInput = ref(null);
const confirmPasswordInput = ref(null);

// Computed form validation
const isFormValid = computed(() => {
  return name.value && 
         email.value && 
         password.value && 
         confirmPassword.value &&
         agreeTerms.value && 
         agreeConduct.value &&
         !validation.name.error && 
         !validation.email.error &&
         !validation.password.error &&
         !validation.confirmPassword.error &&
         validateNameFormat(name.value) &&
         validateEmailFormat(email.value) &&
         validatePasswordFormat(password.value) &&
         password.value === confirmPassword.value;
});

// Password strength computation
const passwordStrength = computed(() => {
  if (!password.value) return { score: 0, text: '', color: '', percentage: 0 };
  
  let score = 0;
  const pwd = password.value;
  
  // Length check
  if (pwd.length >= 8) score += 1;
  if (pwd.length >= 12) score += 1;
  
  // Character variety checks
  if (/[a-z]/.test(pwd)) score += 1;
  if (/[A-Z]/.test(pwd)) score += 1;
  if (/[0-9]/.test(pwd)) score += 1;
  if (/[^a-zA-Z0-9]/.test(pwd)) score += 1;
  
  // Common patterns penalty
  if (/^123|^abc|^password/i.test(pwd)) score -= 2;
  
  score = Math.max(0, Math.min(6, score));
  
  const levels = [
    { text: t('auth.register.strength.veryWeak'), color: 'bg-red-500 text-red-500', percentage: 15 },
    { text: t('auth.register.strength.weak'), color: 'bg-red-400 text-red-400', percentage: 30 },
    { text: t('auth.register.strength.fair'), color: 'bg-yellow-500 text-yellow-500', percentage: 50 },
    { text: t('auth.register.strength.good'), color: 'bg-yellow-400 text-yellow-400', percentage: 70 },
    { text: t('auth.register.strength.strong'), color: 'bg-green-500 text-green-500', percentage: 85 },
    { text: t('auth.register.strength.veryStrong'), color: 'bg-green-600 text-green-600', percentage: 100 }
  ];
  
  return { 
    score, 
    text: levels[score]?.text || levels[0].text,
    color: levels[score]?.color || levels[0].color,
    percentage: levels[score]?.percentage || levels[0].percentage
  };
});

const passwordStrengthText = computed(() => passwordStrength.value.text);
const passwordStrengthColor = computed(() => passwordStrength.value.color);
const passwordStrengthPercentage = computed(() => passwordStrength.value.percentage);

// Validation functions
function validateNameFormat(nameValue) {
  return nameValue && nameValue.trim().length >= 2 && nameValue.length <= 120;
}

function validateEmailFormat(emailValue) {
  const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
  return emailRegex.test(emailValue) && emailValue.length <= 254;
}

function validatePasswordFormat(passwordValue) {
  return passwordValue && passwordValue.length >= 6 && passwordValue.length <= 120;
}

function validateName() {
  const nameValue = name.value.trim();
  
  if (!nameValue) {
    validation.name.error = true;
    validation.name.valid = false;
    validation.name.message = t('auth.validation.nameRequired');
    return false;
  }
  
  if (nameValue.length < 2) {
    validation.name.error = true;
    validation.name.valid = false;
    validation.name.message = t('auth.validation.nameTooShort');
    return false;
  }
  
  if (nameValue.length > 120) {
    validation.name.error = true;
    validation.name.valid = false;
    validation.name.message = t('auth.validation.nameTooLong');
    return false;
  }
  
  validation.name.error = false;
  validation.name.valid = true;
  validation.name.message = '';
  return true;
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
  
  if (passwordValue.length < 6) {
    validation.password.error = true;
    validation.password.valid = false;
    validation.password.message = t('auth.validation.passwordTooShort');
    return false;
  }
  
  if (passwordValue.length > 120) {
    validation.password.error = true;
    validation.password.valid = false;
    validation.password.message = t('auth.validation.passwordTooLong');
    return false;
  }
  
  // Check password strength with same logic as backend
  const strengthResult = checkPasswordStrength(passwordValue);
  if (!strengthResult.valid) {
    validation.password.error = true;
    validation.password.valid = false;
    validation.password.message = strengthResult.message;
    return false;
  }
  
  validation.password.error = false;
  validation.password.valid = true;
  validation.password.message = '';
  
  // Re-validate confirm password if it exists
  if (confirmPassword.value) {
    validateConfirmPassword();
  }
  
  return true;
}

// Password strength validation aligned with backend
function checkPasswordStrength(passwordValue) {
  const lower = passwordValue.toLowerCase();
  
  // Check for common weak passwords
  const weakPasswords = [
    'password', '123456', '12345678', 'qwerty', 'abc123', 'password123',
    'admin', 'letmein', 'welcome', 'monkey', '1234567890', 'password1',
    '123456789', 'welcome123', 'admin123', 'qwerty123', '111111', '000000'
  ];
  
  for (const weak of weakPasswords) {
    if (lower === weak || lower.includes(weak)) {
      return {
        valid: false,
        message: t('error.user.password.too_common')
      };
    }
  }
  
  // Check for sequential patterns
  if (hasSequentialPattern(passwordValue)) {
    return {
      valid: false,
      message: t('error.user.password.sequential')
    };
  }
  
  // Check for repeated characters (more than 3 in a row)
  if (hasRepeatedChars(passwordValue)) {
    return {
      valid: false,
      message: t('error.user.password.repeated')
    };
  }
  
  // Check character type complexity
  const characterTypes = countCharacterTypes(passwordValue);
  
  // For passwords 6-7 characters, require at least 3 character types
  if (passwordValue.length <= 7 && characterTypes < 3) {
    return {
      valid: false,
      message: t('error.user.password.complexity')
    };
  }
  
  // For passwords 8+ characters, require at least 2 character types
  if (passwordValue.length >= 8 && characterTypes < 2) {
    return {
      valid: false,
      message: t('error.user.password.complexity')
    };
  }
  
  return { valid: true };
}

function hasSequentialPattern(password) {
  const lower = password.toLowerCase();
  
  // Check for ascending sequences (abc, 123, etc)
  for (let i = 0; i < lower.length - 2; i++) {
    const c1 = lower.charCodeAt(i);
    const c2 = lower.charCodeAt(i + 1);
    const c3 = lower.charCodeAt(i + 2);
    
    if (c2 === c1 + 1 && c3 === c2 + 1) {
      return true;
    }
  }
  
  // Check for descending sequences (cba, 321, etc)
  for (let i = 0; i < lower.length - 2; i++) {
    const c1 = lower.charCodeAt(i);
    const c2 = lower.charCodeAt(i + 1);
    const c3 = lower.charCodeAt(i + 2);
    
    if (c2 === c1 - 1 && c3 === c2 - 1) {
      return true;
    }
  }
  
  return false;
}

function hasRepeatedChars(password) {
  for (let i = 0; i < password.length - 3; i++) {
    const c = password.charAt(i);
    if (password.charAt(i + 1) === c && 
        password.charAt(i + 2) === c && 
        password.charAt(i + 3) === c) {
      return true;
    }
  }
  return false;
}

function countCharacterTypes(password) {
  let types = 0;
  if (/[A-Z]/.test(password)) types++;
  if (/[a-z]/.test(password)) types++;
  if (/[0-9]/.test(password)) types++;
  if (/[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/.test(password)) types++;
  return types;
}

function validateConfirmPassword() {
  const confirmPasswordValue = confirmPassword.value;
  
  if (!confirmPasswordValue) {
    validation.confirmPassword.error = true;
    validation.confirmPassword.valid = false;
    validation.confirmPassword.message = t('auth.validation.confirmPasswordRequired');
    return false;
  }
  
  if (confirmPasswordValue !== password.value) {
    validation.confirmPassword.error = true;
    validation.confirmPassword.valid = false;
    validation.confirmPassword.message = t('auth.validation.passwordsNotMatch');
    return false;
  }
  
  validation.confirmPassword.error = false;
  validation.confirmPassword.valid = true;
  validation.confirmPassword.message = '';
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
  }
}

// Form submission
async function register() {
  // Validate all fields before submission
  const isNameValid = validateName();
  const isEmailValid = validateEmail();
  const isPasswordValid = validatePassword();
  const isConfirmPasswordValid = validateConfirmPassword();
  
  if (!isNameValid || !isEmailValid || !isPasswordValid || !isConfirmPasswordValid) {
    // Focus on first invalid field
    await nextTick();
    if (!isNameValid && nameInput.value) {
      nameInput.value.focus();
    } else if (!isEmailValid && emailInput.value) {
      emailInput.value.focus();
    } else if (!isPasswordValid && passwordInput.value) {
      passwordInput.value.focus();
    } else if (!isConfirmPasswordValid && confirmPasswordInput.value) {
      confirmPasswordInput.value.focus();
    }
    return;
  }
  
  loading.value = true;
  showErrorMessage.value = false;
  
  try {
    // Normalize inputs
    const normalizedName = name.value.trim();
    const normalizedEmail = email.value.trim().toLowerCase();
    
    const ok = await auth.register(normalizedName, normalizedEmail, password.value);
    
    if (ok) {
      // Always redirect to email verification page after successful registration
      router.push({
        name: 'email-verification',
        query: { email: normalizedEmail }
      });
    } else {
      // Show error messages only after failed registration attempt
      showErrorMessage.value = true;
    }
  } catch (error) {
    showErrorMessage.value = true;
    console.error('Registration error:', error);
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
    'user_already_exists': t('auth.register.errors.emailExists'),
    'user.email.already_exists': t('auth.register.errors.emailExists'),
    'email_invalid': t('auth.register.errors.emailInvalid'),
    'password_weak': t('auth.register.errors.passwordWeak'),
    'validation_failed': t('auth.register.errors.validationFailed'),
    'validation_error': t('auth.register.errors.validationFailed'),
    'server_error': t('auth.register.errors.serverError'),
    'register_failed': t('auth.register.errors.registerFailed')
  };
  
  return fallbackMessages[error] || t('auth.register.errors.unknown');
}

function getErrorHint(error) {
  const hints = {
    'user_already_exists': t('auth.register.hints.trySignIn'),
    'user.email.already_exists': t('auth.register.hints.trySignIn'),
    'email_invalid': t('auth.register.hints.checkEmail'),
    'password_weak': t('auth.register.hints.strengthenPassword'),
    'server_error': t('auth.register.hints.tryAgainLater')
  };
  
  return hints[error] || '';
}

// Initialize component
onMounted(() => {
  // Clear any existing auth errors when component mounts
  if (auth.error) {
    auth.error = null;
  }
  
  // Reset error display flags
  showErrorMessage.value = false;
  
  // Focus on name field
  if (nameInput.value) {
    nameInput.value.focus();
  }
});
</script>
