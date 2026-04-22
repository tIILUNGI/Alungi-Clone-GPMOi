<template>
  <div class="flex flex-wrap items-center gap-x-6 gap-y-2 text-sm text-gray-500 dark:text-gray-400" :class="wrapperClass">
    <span v-if="duration" class="flex items-center gap-1" :title="t('certifications.durationLabel')" aria-label="Duration">
      <ClockIcon class="w-4 h-4" /> {{ duration }}
    </span>
    <span v-if="validityYears" class="flex items-center gap-1" :title="t('certifications.yearsValidity', { years: validityYears })" aria-label="Validity">
      <CalendarDaysIcon class="w-4 h-4" /> {{ t('certifications.yearsValidity', { years: validityYears }) }}
    </span>
    <span v-if="enrollmentCount" class="flex items-center gap-1" :title="t('metrics.enrolled')" aria-label="Enrollments">
      <UsersIcon class="w-4 h-4" /> {{ formattedEnrollment }} {{ t('metrics.enrolledShort') }}
    </span>
    <span v-if="rating" class="flex items-center gap-1" :title="t('metrics.rating')" aria-label="Rating">
      <StarIcon class="w-4 h-4 text-yellow-400" /> {{ rating.toFixed(1) }}
    </span>
  </div>
</template>

<script setup>
import { computed } from 'vue';
import { useI18n } from 'vue-i18n';
import { ClockIcon, CalendarDaysIcon, UsersIcon, StarIcon } from '@heroicons/vue/24/outline';

const props = defineProps({
  duration: [String, Number],
  validityYears: [String, Number],
  enrollmentCount: Number,
  rating: Number,
  wrapperClass: { type: String, default: '' }
});

const { t } = useI18n();

const formattedEnrollment = computed(() => {
  const num = props.enrollmentCount || 0;
  if (num >= 1000000) return (num / 1000000).toFixed(1) + t('metrics.suffixM');
  if (num >= 1000) return (num / 1000).toFixed(1) + t('metrics.suffixK');
  return num.toString();
});
</script>
