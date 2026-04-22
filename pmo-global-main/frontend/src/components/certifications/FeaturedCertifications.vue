<template>
  <div v-if="featured.length > 0" class="mb-12">
    <div class="flex items-center justify-between mb-6">
      <h2 class="text-2xl font-bold text-gray-900 dark:text-white">{{ $t('certifications.featured') }}</h2>
    </div>
    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 items-stretch">
  <div v-for="cert in featured" :key="`featured-${cert.id}`" class="card card-interactive group relative flex flex-col shadow-sm transition-shadow duration-200 hover:shadow-md">
        <div class="absolute top-4 right-4 z-10">
          <span class="badge bg-gradient-to-r from-yellow-400 to-orange-500 text-white text-xs font-bold px-2 py-1">
            {{ $t('certifications.featured') }}
          </span>
        </div>
        <div class="relative flex flex-col h-full">
          <div class="flex items-start justify-between mb-4">
            <div class="flex-1 pr-4">
              <h3 class="text-xl font-bold text-gray-900 dark:text-white mb-2 group-hover:text-brand-primary transition-colors">
                {{ cert.title }}
              </h3>
              <CertificationBadges class="mb-3" :level="cert.level" :category="cert.category" :tags="cert.tags" />
            </div>
          </div>
          <p class="text-gray-600 dark:text-gray-300 mb-4 line-clamp-2 min-h-[3.25rem]">
            {{ cert.description }}
          </p>
          <CertificationMetrics class="mb-4" :duration="cert.duration" :enrollment-count="cert.enrollmentCount" :rating="cert.rating" />
          <div class="mt-auto pt-4 border-t border-gray-100 dark:border-gray-700">
            <div class="flex flex-col gap-3">
              <div class="text-sm leading-tight">
                <PriceBadge :cert="cert" />
              </div>
              <router-link :to="`/certifications/${cert.id}`" class="btn btn-primary btn-sm w-full">
                {{ $t('certifications.viewDetails') }}
              </router-link>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import api from '../../services/api';
import PriceBadge from '../PriceBadge.vue';
import CertificationBadges from './CertificationBadges.vue';
import CertificationMetrics from './CertificationMetrics.vue';

const { t } = useI18n();
const featured = ref([]);
const loading = ref(true);

async function load() {
  try {
    const data = await api.getFeaturedCertifications(3);
    featured.value = data.map(cert => ({
      ...cert,
      enrollmentCount: cert.totalEnrollments ?? 0,
      rating: cert.averageRating ?? null,
      isPopular: cert.isPopular || false,
      isFree: cert.isFree || false,
      tags: cert.tags || []
    }));
  } catch (e) {
    console.error('Failed to load featured certifications', e);
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>
