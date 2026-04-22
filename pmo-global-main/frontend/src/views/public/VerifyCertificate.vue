<template>
  <div class="min-h-screen bg-gray-50 dark:bg-gray-900">
    <!-- Header -->
    <header class="glassmorphism sticky top-0 z-50 border-b border-gray-200/70 dark:border-gray-700/50">
      <div class="max-w-7xl mx-auto px-6 lg:px-8">
        <div class="flex justify-between items-center h-16">
          <router-link to="/" class="flex items-center gap-3 group">
            <img src="/Logo.jpg" alt="Academia Ilungi" class="h-10 w-10 object-contain transition-transform group-hover:scale-105" />
            <div>
              <h1 class="text-xl font-bold text-gray-900 dark:text-white group-hover:text-brand-primary transition-colors">Academia Ilungi</h1>
              <p class="text-xs text-gray-500 dark:text-gray-400">Setting the global standard for next-generation PMOs</p>
            </div>
          </router-link>

          <div class="flex items-center gap-4">
            <NavControls />
            <router-link to="/auth/sign-in" class="btn btn-outline btn-sm">Sign In</router-link>
            <router-link to="/auth/register" class="btn btn-primary btn-sm">Get Certified</router-link>
          </div>
        </div>
      </div>
    </header>

    <!-- Main Content -->
    <main class="py-20">
      <div class="max-w-2xl mx-auto px-6">
        <!-- Header -->
        <div class="text-center mb-12">
          <div class="w-16 h-16 mx-auto mb-6 rounded-full bg-brand-primary flex items-center justify-center">
            <svg class="w-8 h-8 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
          </div>
          <h1 class="text-3xl font-bold text-gray-900 dark:text-white mb-4">
            Certificate Verification
          </h1>
          <p class="text-lg text-gray-600 dark:text-gray-300">
            Verify the authenticity of Academia Ilungi certificates
          </p>
        </div>

        <!-- Loading State -->
        <div v-if="!status" class="card text-center py-12">
          <div class="animate-spin w-8 h-8 border-4 border-brand-primary border-t-transparent rounded-full mx-auto mb-4"></div>
          <p class="text-gray-600 dark:text-gray-300">Verifying certificate...</p>
        </div>

        <!-- Verification Result -->
        <div v-else class="space-y-6">
          <!-- Status Card -->
          <div class="card">
            <div class="flex items-center gap-4 mb-6">
              <div v-if="status.valid" class="w-12 h-12 rounded-full bg-green-100 dark:bg-green-900/20 flex items-center justify-center">
                <svg class="w-6 h-6 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" />
                </svg>
              </div>
              <div v-else class="w-12 h-12 rounded-full bg-red-100 dark:bg-red-900/20 flex items-center justify-center">
                <svg class="w-6 h-6 text-red-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
                </svg>
              </div>
              <div>
                <h2 class="text-xl font-bold" :class="status.valid ? 'text-green-600' : 'text-red-600'">
                  {{ status.valid ? 'Valid Certificate' : 'Invalid Certificate' }}
                </h2>
                <p class="text-gray-600 dark:text-gray-300">
                  {{ status.valid ? 'This certificate is authentic and verified' : 'This certificate is not valid or has been revoked' }}
                </p>
              </div>
            </div>

            <!-- Certificate Details -->
            <div v-if="status.valid" class="space-y-4">
              <div class="grid sm:grid-cols-2 gap-4">
                <div>
                  <h3 class="font-medium text-gray-900 dark:text-white mb-1">Certificate Serial</h3>
                  <p class="text-sm text-gray-600 dark:text-gray-300 font-mono">{{ $route.params.serial }}</p>
                </div>
                <div v-if="status.certificationTitle">
                  <h3 class="font-medium text-gray-900 dark:text-white mb-1">Certification</h3>
                  <p class="text-sm text-gray-600 dark:text-gray-300">{{ status.certificationTitle }}</p>
                </div>
                <div v-if="status.holderName">
                  <h3 class="font-medium text-gray-900 dark:text-white mb-1">Certificate Holder</h3>
                  <p class="text-sm text-gray-600 dark:text-gray-300">{{ status.holderName }}</p>
                </div>
                <div v-if="status.level">
                  <h3 class="font-medium text-gray-900 dark:text-white mb-1">Level</h3>
                  <p class="text-sm text-gray-600 dark:text-gray-300">{{ formatLevel(status.level) }}</p>
                </div>
                <div v-if="status.issuedAt">
                  <h3 class="font-medium text-gray-900 dark:text-white mb-1">Issued Date</h3>
                  <p class="text-sm text-gray-600 dark:text-gray-300">{{ fmt(status.issuedAt) }}</p>
                </div>
                <div v-if="status.validUntil">
                  <h3 class="font-medium text-gray-900 dark:text-white mb-1">Valid Until</h3>
                  <p class="text-sm text-gray-600 dark:text-gray-300">{{ fmt(status.validUntil) }}</p>
                </div>
              </div>

              <!-- Verification Badge -->
              <div class="border-t border-gray-200 dark:border-gray-700 pt-4">
                <div class="flex items-center gap-3">
                  <img src="/Logo.jpg" alt="Academia Ilungi" class="h-8 w-8 object-contain" />
                  <div class="text-sm text-gray-600 dark:text-gray-300">
                    <p class="font-medium">Verified by Academia Ilungi</p>
                    <p>This certificate has been independently verified</p>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- Additional Actions -->
          <div class="flex flex-col sm:flex-row gap-4 justify-center">
            <router-link to="/certifications" class="btn btn-outline">
              View All Certifications
            </router-link>
            <router-link to="/auth/register" class="btn btn-primary">
              Get Your Certification
            </router-link>
          </div>

          <!-- Verify Another Certificate -->
          <div class="card text-center bg-gray-50 dark:bg-gray-800">
            <h3 class="font-medium text-gray-900 dark:text-white mb-4">Verify Another Certificate</h3>
            <div class="flex gap-2 max-w-md mx-auto">
              <input 
                v-model="newSerial"
                type="text" 
                placeholder="Enter certificate serial number"
                class="input flex-1"
                @keyup.enter="verifyNew"
              />
              <button @click="verifyNew" class="btn btn-primary">Verify</button>
            </div>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>
<script setup>
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { toDayjs } from '@/utils/temporal';
import api from '../../services/api';
import NavControls from '../../components/NavControls.vue';

const route = useRoute();
const router = useRouter();
const { t } = useI18n();

const status = ref(null);
const newSerial = ref('');
const verificationDateFormatter = new Intl.DateTimeFormat('en-US', {
  year: 'numeric',
  month: 'long',
  day: 'numeric'
});

function fmt(ts) {
  const parsed = toDayjs(ts);
  if (!parsed) {
    return ts;
  }
  return verificationDateFormatter.format(parsed.toDate());
}

function formatLevel(level) {
  return level?.replace(/_/g, '-') || level;
}

async function verifyNew() {
  if (!newSerial.value.trim()) return;
  router.push(`/verify/${newSerial.value.trim()}`);
}

onMounted(async () => { 
  try {
    status.value = await api.verifyCertificate(route.params.serial);
  } catch (error) {
    console.error('Error verifying certificate:', error);
    status.value = { valid: false };
  }
});
</script>