<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <div class="flex items-center gap-4">
      <button
        @click="goBack"
        class="p-2 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg transition-colors"
      >
        <svg class="w-6 h-6 text-gray-600 dark:text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7" />
        </svg>
      </button>
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white">
          {{ partner?.legalOrganizationName }}
        </h1>
        <p class="mt-1 text-gray-600 dark:text-gray-400">
          {{ t('admin.partners.detail.subtitle', 'Partnership Details') }}
        </p>
      </div>
    </div>

    <!-- Loading State -->
    <div v-if="loading" class="flex items-center justify-center py-12">
      <div class="animate-spin">
        <svg class="w-8 h-8 text-brand-primary" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 4v5h.582m15.356 2A8.001 8.001 0 004.582 9m0 0H9m11 11v-5h-.581m0 0a8.003 8.003 0 01-15.357-2m15.357 2H15" />
        </svg>
      </div>
    </div>

    <!-- Partner Details -->
    <template v-else-if="partner">
      <!-- Organization Information -->
      <div class="card p-6 space-y-6">
        <div>
          <h2 class="text-xl font-bold text-gray-900 dark:text-white mb-4">
            {{ t('admin.partners.sections.organization', 'Organization Information') }}
          </h2>
          <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.legalName', 'Legal Organization Name') }}
              </label>
              <p class="text-gray-900 dark:text-white">{{ partner.legalOrganizationName }}</p>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.tradingName', 'Trading Name') }}
              </label>
              <p class="text-gray-900 dark:text-white">{{ partner.tradingName || '-' }}</p>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.organizationType', 'Organization Type') }}
              </label>
              <p class="text-gray-900 dark:text-white">{{ partner.organizationType }}</p>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.country', 'Country of Registration') }}
              </label>
              <p class="text-gray-900 dark:text-white">{{ partner.countryOfRegistration }}</p>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.yearEstablished', 'Year Established') }}
              </label>
              <p class="text-gray-900 dark:text-white">{{ partner.yearEstablished || '-' }}</p>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.website', 'Website') }}
              </label>
              <p v-if="partner.website" class="text-blue-600 dark:text-blue-400 hover:underline">
                <a :href="partner.website" target="_blank" rel="noopener noreferrer">{{ partner.website }}</a>
              </p>
              <p v-else class="text-gray-900 dark:text-white">-</p>
            </div>
            <div class="md:col-span-2">
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.hqAddress', 'Headquarters Address') }}
              </label>
              <p class="text-gray-900 dark:text-white">{{ partner.headquartersAddress || '-' }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Contact Information -->
      <div class="card p-6 space-y-6">
        <div>
          <h2 class="text-xl font-bold text-gray-900 dark:text-white mb-4">
            {{ t('admin.partners.sections.contacts', 'Contact Information') }}
          </h2>
          <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
            <!-- General Contact -->
            <div class="md:col-span-2">
              <h3 class="text-sm font-semibold text-gray-700 dark:text-gray-300 mb-3">
                {{ t('admin.partners.sections.generalContact', 'General Contact') }}
              </h3>
              <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.generalEmail', 'Email') }}
                  </label>
                  <p class="text-gray-900 dark:text-white break-all">{{ partner.generalEmailContact || '-' }}</p>
                </div>
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.phoneNumber', 'Phone') }}
                  </label>
                  <p class="text-gray-900 dark:text-white">{{ partner.phoneNumber || '-' }}</p>
                </div>
              </div>
            </div>

            <!-- Primary Contact -->
            <div class="md:col-span-2">
              <h3 class="text-sm font-semibold text-gray-700 dark:text-gray-300 mb-3">
                {{ t('admin.partners.sections.primaryContact', 'Primary Contact') }}
              </h3>
              <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.contactName', 'Name') }}
                  </label>
                  <p class="text-gray-900 dark:text-white">{{ partner.primaryContactName }}</p>
                </div>
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.contactTitle', 'Title') }}
                  </label>
                  <p class="text-gray-900 dark:text-white">{{ partner.primaryContactTitle || '-' }}</p>
                </div>
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.contactEmail', 'Email') }}
                  </label>
                  <p class="text-gray-900 dark:text-white break-all">{{ partner.primaryContactEmail }}</p>
                </div>
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.contactPhone', 'Phone') }}
                  </label>
                  <p class="text-gray-900 dark:text-white">{{ partner.primaryContactPhone || '-' }}</p>
                </div>
              </div>
            </div>

            <!-- Authorized Representative -->
            <div class="md:col-span-2">
              <h3 class="text-sm font-semibold text-gray-700 dark:text-gray-300 mb-3">
                {{ t('admin.partners.sections.authorizedRep', 'Authorized Representative') }}
              </h3>
              <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.repName', 'Name') }}
                  </label>
                  <p class="text-gray-900 dark:text-white">{{ partner.authorizedRepresentativeName }}</p>
                </div>
                <div>
                  <label class="block text-xs font-medium text-gray-600 dark:text-gray-400 mb-1">
                    {{ t('admin.partners.fields.repTitle', 'Title') }}
                  </label>
                  <p class="text-gray-900 dark:text-white">{{ partner.authorizedRepresentativeTitle }}</p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Partnership Details -->
      <div class="card p-6 space-y-6">
        <div>
          <h2 class="text-xl font-bold text-gray-900 dark:text-white mb-4">
            {{ t('admin.partners.sections.partnership', 'Partnership Details') }}
          </h2>
          <div class="space-y-6">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.category', 'Partnership Category') }}
              </label>
              <div class="flex gap-2">
                <span class="inline-flex items-center px-3 py-1 rounded-full text-sm font-medium bg-blue-100 text-blue-800 dark:bg-blue-900 dark:text-blue-200">
                  {{ getCategoryLabel(partner.partnershipCategory) }}
                </span>
              </div>
            </div>

            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.benefits', 'Partnership Benefits') }}
              </label>
              <div class="flex flex-wrap gap-2">
                <span
                  v-for="benefit in partner.benefits"
                  :key="benefit"
                  class="inline-flex items-center px-3 py-1 rounded-full text-sm font-medium bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-200"
                >
                  {{ formatBenefit(benefit) }}
                </span>
              </div>
            </div>

            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
                {{ t('admin.partners.fields.rationale', 'Partnership Rationale') }}
              </label>
              <p class="text-gray-900 dark:text-white whitespace-pre-wrap">{{ partner.partnershipRationale }}</p>
            </div>
          </div>
        </div>
      </div>

      <!-- Submission Information -->
      <div class="card p-6">
        <h2 class="text-lg font-bold text-gray-900 dark:text-white mb-4">
          {{ t('admin.partners.sections.submission', 'Submission Information') }}
        </h2>
        <div class="grid grid-cols-1 md:grid-cols-2 gap-6">
          <div>
            <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
              {{ t('admin.partners.fields.submittedAt', 'Submitted Date') }}
            </label>
            <p class="text-gray-900 dark:text-white">{{ formatFullDate(partner.submittedAt) }}</p>
          </div>
          <div>
            <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
              {{ t('admin.partners.fields.updatedAt', 'Last Updated') }}
            </label>
            <p class="text-gray-900 dark:text-white">{{ formatFullDate(partner.updatedAt) }}</p>
          </div>
          <div>
            <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
              {{ t('admin.partners.fields.termsAcknowledged', 'Terms Acknowledged') }}
            </label>
            <span
              :class="[
                'inline-flex items-center px-3 py-1 rounded-full text-sm font-medium',
                partner.acknowledgedTerms
                  ? 'bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-200'
                  : 'bg-red-100 text-red-800 dark:bg-red-900 dark:text-red-200'
              ]"
            >
              {{ partner.acknowledgedTerms ? t('common.yes', 'Yes') : t('common.no', 'No') }}
            </span>
          </div>
        </div>
      </div>
    </template>

    <!-- Error State -->
    <div v-else class="card p-12 text-center">
      <svg class="w-16 h-16 text-gray-400 mx-auto mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4m0 4v.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
      </svg>
      <h3 class="text-lg font-medium text-gray-900 dark:text-white">
        {{ t('admin.partners.error.notFound', 'Partner not found') }}
      </h3>
      <p class="mt-2 text-gray-600 dark:text-gray-400">
        {{ t('admin.partners.error.description', 'The requested partner could not be found') }}
      </p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import { useI18n } from 'vue-i18n';
import api from '../../services/api';
import { toDayjs } from '@/utils/temporal';

const { t } = useI18n();
const router = useRouter();
const route = useRoute();

const partner = ref(null);
const loading = ref(false);

const categoryLabels = {
  ACCREDITED_TRAINING_AND_EXAM_PARTNER: 'Training & Exam Partner',
  ACADEMIC_PARTNER: 'Academic Partner',
  CORPORATE_PARTNER: 'Corporate Partner',
  GOVERNMENT_PARTNER: 'Government Partner'
};

const benefitLabels = {
  DISCOUNTED_EXAM_FEES: 'Discounted Exam Fees',
  EXCLUSIVE_EXAM_SESSIONS: 'Exclusive Exam Sessions',
  TRAINING_DISCOUNTS: 'Training Discounts',
  EARLY_PRODUCT_ACCESS: 'Early Product Access',
  CO_MARKETING_OPPORTUNITIES: 'Co-Marketing Opportunities',
  REVENUE_SHARING: 'Revenue Sharing'
};

const toTitleCase = (value = '') =>
  value
    .toString()
    .toLowerCase()
    .split('_')
    .filter(Boolean)
    .map((word) => word.charAt(0).toUpperCase() + word.slice(1))
    .join(' ');

const getCategoryLabel = (category) => {
  return categoryLabels[category] || toTitleCase(category);
};

const formatBenefit = (benefit) => {
  return benefitLabels[benefit] || toTitleCase(benefit);
};

const partnerDateFormatter = new Intl.DateTimeFormat(undefined, {
  year: 'numeric',
  month: 'short',
  day: 'numeric'
});

const partnerDateTimeFormatter = new Intl.DateTimeFormat(undefined, {
  year: 'numeric',
  month: 'short',
  day: 'numeric',
  hour: '2-digit',
  minute: '2-digit'
});

const formatDate = (dateString) => {
  if (!dateString) return '-';
  const parsed = toDayjs(dateString);
  if (!parsed) {
    return '-';
  }
  return partnerDateFormatter.format(parsed.toDate());
};

const formatFullDate = (dateString) => {
  if (!dateString) return '-';
  const parsed = toDayjs(dateString);
  if (!parsed) {
    return '-';
  }
  return partnerDateTimeFormatter.format(parsed.toDate());
};

const loadPartner = async () => {
  loading.value = true;
  try {
    partner.value = await api.adminGetPartner(route.params.id);
  } catch (error) {
    console.error('Failed to load partner:', error);
  } finally {
    loading.value = false;
  }
};

const goBack = () => {
  router.back();
};

onMounted(() => {
  loadPartner();
});
</script>
