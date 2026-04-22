<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <div class="border-b border-gray-200 dark:border-gray-700 pb-6">
      <h1 class="text-3xl font-bold text-gray-900 dark:text-gray-100 flex items-center gap-3">
        {{ $t('application.title') }}
      </h1>
      <p class="mt-2 text-gray-600 dark:text-gray-400">
        {{ $t('application.subtitle') }}
      </p>
    </div>

    <!-- Profile Verification Warning -->
    <div v-if="!isProfileComplete" class="bg-amber-50 border border-amber-200 rounded-lg p-6 dark:bg-amber-900/20 dark:border-amber-800">
      <div class="flex items-start gap-3">
        <ExclamationTriangleIcon class="h-6 w-6 text-amber-600 dark:text-amber-500 flex-shrink-0 mt-0.5" />
        <div class="flex-1">
          <h3 class="text-lg font-semibold text-amber-800 dark:text-amber-300 mb-2">
            {{ $t('application.profileIncomplete.title') }}
          </h3>
          <p class="text-amber-700 dark:text-amber-400 mb-4">
            {{ $t('application.profileIncomplete.description') }}
          </p>
          <div class="space-y-2 text-sm text-amber-700 dark:text-amber-400 mb-4">
            <p class="font-medium">{{ $t('application.profileIncomplete.missingFields') }}:</p>
            <div v-if="!auth.user?.dateOfBirth" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.dateOfBirth') }}</span>
            </div>
            <div v-if="!auth.user?.phone" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.phone') }}</span>
            </div>
            <div v-if="!auth.user?.address" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.address') }}</span>
            </div>
            <div v-if="!auth.user?.city" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.city') }}</span>
            </div>
            <div v-if="!auth.user?.state" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.state') }}</span>
            </div>
            <div v-if="!auth.user?.country" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.country') }}</span>
            </div>
            <div v-if="!auth.user?.currentJobTitle" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.currentJobTitle') }}</span>
            </div>
            <div v-if="!auth.user?.currentCompany" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.currentCompany') }}</span>
            </div>
            <div v-if="!auth.user?.yearsOfExperience" class="flex items-center gap-2">
              <XMarkIcon class="h-4 w-4" />
              <span>{{ $t('application.profileIncomplete.yearsOfExperience') }}</span>
            </div>
          </div>
          <div class="flex gap-3">
            <ActionButton
              :text="$t('application.profileIncomplete.updateProfile')"
              variant="primary"
              size="sm"
              @click="$router.push('/app/profile')"
            />
            <ActionButton
              :text="$t('application.profileIncomplete.continueAnyway')"
              variant="outline"
              size="sm"
              @click="continueWithIncompleteProfile = true"
            />
          </div>
        </div>
      </div>
    </div>

    <!-- Application Form -->
    <section v-if="!applicationSubmitted && selectedCert && (isProfileComplete || continueWithIncompleteProfile)" class="card p-8 space-y-8">
      <div class="border-b border-gray-200 dark:border-gray-700 pb-6">
        <h2 class="text-2xl font-semibold text-gray-900 dark:text-gray-100 flex items-center gap-3">
          <div class="w-10 h-10 rounded-full flex items-center justify-center text-white font-bold"
               :class="getCertificationColor(selectedCert.level)">
            {{ getCertificationInitials(selectedCert.code) }}
          </div>
          {{ $t('application.applyFor', { code: selectedCert.code }) }}
        </h2>
        <p class="mt-2 text-gray-600 dark:text-gray-400">{{ selectedCert.title }}</p>
      </div>

      <form @submit.prevent="submitApplication" class="space-y-8">
        <!-- Application Type Selection -->
        <div class="space-y-4">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-gray-100">{{ $t('application.choosePathway') }}</h3>
          
          <div class="grid md:grid-cols-2 gap-4">
            <div class="border rounded-lg p-6 cursor-pointer transition-all"
                 :class="{ 'border-brand-primary bg-brand-primary/5': applicationForm.applicationType === 'EXAM_WITH_TRAINING' }"
                 @click="applicationForm.applicationType = 'EXAM_WITH_TRAINING'">
              <div class="flex items-center gap-3 mb-3">
                <input type="radio" v-model="applicationForm.applicationType" value="EXAM_WITH_TRAINING" class="text-brand-primary" />
                <h4 class="font-semibold text-gray-900 dark:text-gray-100">{{ $t('application.courseExam.title') }}</h4>
              </div>
              <p class="text-sm text-gray-600 dark:text-gray-400 mb-3">
                {{ $t('application.courseExam.description') }}
              </p>
              <div class="space-y-2 text-sm">
                <div v-if="isActiveMember && selectedCert.memberExamWithTrainingPrice" class="space-y-1">
                  <div class="flex justify-between items-center">
                    <span>{{ $t('application.price') }}:</span>
                    <span class="font-medium text-green-600 dark:text-green-400">${{ Number(selectedCert.memberExamWithTrainingPrice).toFixed(2) }}</span>
                  </div>
                  <div class="flex justify-between items-center text-xs text-gray-400">
                    <span class="inline-flex items-center gap-1 text-green-600 dark:text-green-400">
                      <svg class="w-3 h-3" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.857-9.809a.75.75 0 00-1.214-.882l-3.483 4.79-1.88-1.88a.75.75 0 10-1.06 1.061l2.5 2.5a.75.75 0 001.137-.089l4-5.5z" clip-rule="evenodd" /></svg>
                      {{ $t('application.memberPricing', 'Member pricing applied') }}
                    </span>
                    <span class="line-through">${{ Number(selectedCert.examWithTrainingPrice).toFixed(2) }}</span>
                  </div>
                </div>
                <div v-else class="flex justify-between">
                  <span>{{ $t('application.price') }}:</span>
                  <span class="font-medium text-brand-primary">{{ selectedCert.examWithTrainingPrice ? `$${Number(selectedCert.examWithTrainingPrice).toFixed(2)}` : $t('application.contactUs') }}</span>
                </div>
              </div>
            </div>

            <div class="border rounded-lg p-6 cursor-pointer transition-all"
                 :class="{ 'border-brand-primary bg-brand-primary/5': applicationForm.applicationType === 'EXAM_ONLY' }"
                 @click="applicationForm.applicationType = 'EXAM_ONLY'">
              <div class="flex items-center gap-3 mb-3">
                <input type="radio" v-model="applicationForm.applicationType" value="EXAM_ONLY" class="text-brand-primary" />
                <h4 class="font-semibold text-gray-900 dark:text-gray-100">{{ $t('application.examOnly.title') }}</h4>
              </div>
              <p class="text-sm text-gray-600 dark:text-gray-400 mb-3">
                {{ $t('application.examOnly.description') }}
              </p>
              <div class="space-y-2 text-sm">
                <div v-if="isActiveMember && selectedCert.memberExamOnlyPrice" class="space-y-1">
                  <div class="flex justify-between items-center">
                    <span>{{ $t('application.price') }}:</span>
                    <span class="font-medium text-green-600 dark:text-green-400">${{ Number(selectedCert.memberExamOnlyPrice).toFixed(2) }}</span>
                  </div>
                  <div class="flex justify-between items-center text-xs text-gray-400">
                    <span class="inline-flex items-center gap-1 text-green-600 dark:text-green-400">
                      <svg class="w-3 h-3" fill="currentColor" viewBox="0 0 20 20"><path fill-rule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.857-9.809a.75.75 0 00-1.214-.882l-3.483 4.79-1.88-1.88a.75.75 0 10-1.06 1.061l2.5 2.5a.75.75 0 001.137-.089l4-5.5z" clip-rule="evenodd" /></svg>
                      {{ $t('application.memberPricing', 'Member pricing applied') }}
                    </span>
                    <span class="line-through">${{ Number(selectedCert.examOnlyPrice).toFixed(2) }}</span>
                  </div>
                </div>
                <div v-else class="flex justify-between">
                  <span>{{ $t('application.price') }}:</span>
                  <span class="font-medium text-brand-primary">{{ selectedCert.examOnlyPrice ? `$${Number(selectedCert.examOnlyPrice).toFixed(2)}` : $t('application.contactUs') }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- Prerequisites -->
        <div v-if="selectedCert.prerequisites" class="space-y-4">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-gray-100">{{ $t('application.prerequisites.title') }}</h3>
          
          <div class="bg-amber-50 dark:bg-amber-900/20 border border-amber-200 dark:border-amber-800 rounded-lg p-4">
            <h4 class="font-medium text-amber-800 dark:text-amber-200 mb-2">{{ $t('application.prerequisites.required', { code: selectedCert.code }) }}:</h4>
            <div class="text-sm text-amber-700 dark:text-amber-300 whitespace-pre-line">{{ selectedCert.prerequisites }}</div>
          </div>
          
          <label class="flex items-start gap-3 cursor-pointer">
            <input type="checkbox" v-model="applicationForm.prerequisitesConfirmed" required 
                   class="mt-1 rounded border-gray-300 text-brand-primary focus:ring-brand-primary/50" />
            <span class="text-sm text-gray-700 dark:text-gray-300">
              {{ $t('application.prerequisites.confirmation') }}
            </span>
          </label>
        </div>

        <!-- Terms and Conditions -->
        <div class="space-y-4">
          <h3 class="text-lg font-semibold text-gray-900 dark:text-gray-100">{{ $t('application.agreement.title') }}</h3>
          
          <div class="space-y-3">
            <label class="flex items-start gap-3 cursor-pointer">
              <input type="checkbox" v-model="applicationForm.termsAccepted" required 
                     class="mt-1 rounded border-gray-300 text-brand-primary focus:ring-brand-primary/50" />
              <span class="text-sm text-gray-700 dark:text-gray-300">
                {{ $t('application.agreement.terms') }}
              </span>
            </label>
          </div>
        </div>

        <!-- Submit Button -->
        <div class="border-t border-gray-200 dark:border-gray-700 pt-6">
          <div class="flex justify-between items-center">
            <ActionButton
              :text="$t('application.backToCertifications')"
              variant="outline"
              @click="$router.push('/app/certifications')"
            />
            
            <ActionButton
              :text="submitting ? $t('application.processing') : $t('application.submit')"
              variant="primary"
              type="submit"
              :disabled="submitting || !isFormValid"
              class="px-8"
            />
          </div>
        </div>
      </form>
    </section>

    <!-- Success Message -->
    <div v-if="applicationSubmitted" class="card p-8 bg-emerald-50 dark:bg-emerald-900/20 border-emerald-200 dark:border-emerald-800">
      <div class="text-center space-y-4">
        <div class="w-16 h-16 mx-auto bg-emerald-500 rounded-full flex items-center justify-center">
          <CheckIcon class="w-8 h-8 text-white" />
        </div>
        <h3 class="text-xl font-semibold text-emerald-800 dark:text-emerald-200">{{ $t('application.success.title') }}</h3>
        <p class="text-emerald-700 dark:text-emerald-300">
          {{ $t('application.success.message', { code: applicationSubmitted.certificationCode || selectedCert.code }) }}
        </p>
        <div class="space-y-2 text-sm text-emerald-600 dark:text-emerald-400">
          <p><strong>{{ $t('application.success.applicationId') }}:</strong> {{ applicationSubmitted.applicationCode || applicationSubmitted.id?.substring(0, 8).toUpperCase() }}</p>
        </div>
        <ActionButton
          :text="$t('application.success.applyAnother')"
          variant="primary"
          @click="$router.push('/app/available-certifications')"
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { ExclamationTriangleIcon, XMarkIcon, CheckIcon } from '@heroicons/vue/24/outline';
import ActionButton from '../../components/ActionButton.vue';
import api from '../../services/api';
import { useUiStore } from '../../stores/ui';
import { useAuthStore } from '../../stores/auth';
import { useMembershipStore } from '../../stores/membership';

const route = useRoute();
const router = useRouter();
const { t } = useI18n();
const ui = useUiStore();
const auth = useAuthStore();
const membershipStore = useMembershipStore();

const isActiveMember = ref(false);

const loading = ref(false);
const submitting = ref(false);
const availableCerts = ref([]);
const selectedCert = ref(null);
const applicationSubmitted = ref(null);
const continueWithIncompleteProfile = ref(false);

// Profile completeness check - usa o campo profileCompleted do backend
const isProfileComplete = computed(() => {
  const completed = auth.user?.profileCompleted;
  // Se profileCompleted não existe ou é false, considera incompleto
  return completed === true;
});

const applicationForm = ref({
  applicationType: 'EXAM_WITH_TRAINING',
  prerequisitesConfirmed: false,
  termsAccepted: false
});

// Validação: botão só habilitado se todos os checkboxes obrigatórios estiverem marcados
const isFormValid = computed(() => {
  // Terms é sempre obrigatório
  if (!applicationForm.value.termsAccepted) return false;
  
  // Prerequisites só é obrigatório se a certificação tiver pré-requisitos
  if (selectedCert.value?.prerequisites && !applicationForm.value.prerequisitesConfirmed) {
    return false;
  }
  
  return true;
});

// Load available certifications
async function loadCertifications() {
  try {
    loading.value = true;
    const response = await api.getCertifications({ size: 20 });
    availableCerts.value = response.content || response.items || [];
  } catch (e) {
    console.error('Failed to load certifications:', e);
    ui.pushToast('Failed to load certifications', 'error');
  } finally {
    loading.value = false;
  }
}

function selectCertification(cert) {
  selectedCert.value = cert;
}

function getCertificationColor(level) {
  const colors = {
    'CI_PMO': 'bg-blue-500',
    'QP_PMO': 'bg-emerald-500', 
    'EP_PMO': 'bg-purple-500',
    'CPMO_A': 'bg-orange-500',
    'CR_PMO': 'bg-teal-500',
    'PS_PMO': 'bg-rose-500',
    'AI_PMO': 'bg-gradient-to-r from-yellow-400 to-orange-500',
    'BEGINNER': 'bg-green-500',
    'INTERMEDIATE': 'bg-blue-500',
    'ADVANCED': 'bg-purple-500',
    'EXPERT': 'bg-red-500'
  };
  return colors[level] || 'bg-gray-500';
}

function getCertificationBadgeClass(level) {
  const classes = {
    'CI_PMO': 'bg-blue-100 text-blue-800',
    'QP_PMO': 'bg-emerald-100 text-emerald-800',
    'EP_PMO': 'bg-purple-100 text-purple-800',
    'CPMO_A': 'bg-orange-100 text-orange-800',
    'CR_PMO': 'bg-teal-100 text-teal-800',
    'PS_PMO': 'bg-rose-100 text-rose-800',
    'AI_PMO': 'bg-gradient-to-r from-yellow-100 to-orange-100 text-orange-800',
    'BEGINNER': 'bg-green-100 text-green-800',
    'INTERMEDIATE': 'bg-blue-100 text-blue-800',
    'ADVANCED': 'bg-purple-100 text-purple-800',
    'EXPERT': 'bg-red-100 text-red-800'
  };
  return classes[level] || 'bg-gray-100 text-gray-800';
}

function getCertificationInitials(code) {
  if (code.includes('-')) {
    return code.split('-')[0];
  }
  return code.substring(0, 2);
}

function formatLevel(level) {
  const formats = {
    'CI_PMO': 'Entry Level',
    'QP_PMO': 'Quality Focus',
    'EP_PMO': 'Experienced',
    'CPMO_A': 'Analyst',
    'CR_PMO': 'Representative',
    'PS_PMO': 'Specialist',
    'AI_PMO': 'Master Level',
    'BEGINNER': 'Beginner',
    'INTERMEDIATE': 'Intermediate', 
    'ADVANCED': 'Advanced',
    'EXPERT': 'Expert'
  };
  return formats[level] || level;
}

async function submitApplication() {
  try {
    submitting.value = true;
    
    const payload = {
      certificationId: selectedCert.value.id,
      applicationType: applicationForm.value.applicationType
    };
    
    const result = await api.applyForExam(payload);
    
    if (result.error) {
      ui.pushToast(t('application.error.submitFailed'), 'error');
      return;
    }
    
    applicationSubmitted.value = {
      ...selectedCert.value,
      id: result.id,
      applicationCode: result.applicationCode,
      applicationStatus: result.status
    };
    
    ui.pushToast(t('application.success.submitted'), 'success');
    
  } catch (e) {
    console.error('Failed to submit application:', e);
    ui.pushToast(t('application.error.submitFailed'), 'error');
  } finally {
    submitting.value = false;
  }
}

function resetForm() {
  selectedCert.value = null;
  applicationSubmitted.value = null;
  applicationForm.value = {
    applicationType: 'EXAM_WITH_TRAINING',
    prerequisitesConfirmed: false,
    termsAccepted: false
  };
}

onMounted(async () => {
  // Recarregar perfil do usuário para garantir dados atualizados
  try {
    await auth.refreshProfile();
  } catch (error) {
    console.error('Failed to refresh profile:', error);
  }

  // Check active membership for member pricing
  try {
    await membershipStore.fetchMyMembership()
    const membership = membershipStore.myMembership?.currentMembership
    isActiveMember.value = membership?.status === 'ACTIVE'
  } catch (e) {
    // User has no membership – keep isActiveMember false
  }
  
  // Load certifications
  await loadCertifications();
  
  // Pre-select certification if certId is provided in URL
  const certId = route.query.certId;
  if (certId && availableCerts.value.length > 0) {
    const cert = availableCerts.value.find(c => c.id === certId);
    if (cert) {
      selectCertification(cert);
    }
  }
});
</script>
