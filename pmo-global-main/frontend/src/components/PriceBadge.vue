<template>
  <div class="flex items-center gap-2" v-if="showPrice" :title="tooltip">
    <div class="flex items-baseline gap-2">
      <span class="text-lg font-semibold" :class="mainPriceClass">{{ mainPrice }}</span>
      <span v-if="originalPrice" class="text-sm line-through text-gray-400 dark:text-gray-500">{{ originalPrice }}</span>
      <span v-if="discountPercent" class="text-xs font-medium bg-red-100 text-red-700 dark:bg-red-900/30 dark:text-red-300 px-2 py-0.5 rounded-full">
        -{{ discountPercent }}%
      </span>
    </div>
    <span v-if="badge" class="text-[10px] uppercase tracking-wide font-bold px-2 py-0.5 rounded bg-brand-primary text-white dark:bg-brand-accent">
      {{ badgeLabel }}
    </span>
  </div>
</template>

<script setup>
import { computed } from 'vue';
import { useI18n } from 'vue-i18n';
import { usePriceDisplay } from '@/composables/usePriceDisplay';
import { diffInMilliseconds } from '@/utils/temporal';

const props = defineProps({
  cert: { type: Object, required: true },
  currency: { type: String, default: 'USD' },
  locale: { type: String, default: undefined },
  emphasize: { type: Boolean, default: true }
});

const { t } = useI18n();
const certRef = computed(() => props.cert);
const { mainPrice, originalPrice, badge, discountPercent, hasDiscount } = usePriceDisplay(certRef, { currency: props.currency, locale: props.locale, t });

function remaining(ms){
  if(ms <= 0) return t('pricing.expired');
  const d = Math.floor(ms/86400000);
  const h = Math.floor((ms%86400000)/3600000);
  if(d>0) return t('pricing.timeLeftDays', { days: d });
  if(h>0) return t('pricing.timeLeftHours', { hours: h });
  const m = Math.floor((ms%3600000)/60000);
  return t('pricing.timeLeftMinutes', { minutes: m });
}

const tooltip = computed(()=>{
  const c = certRef.value;
  if(!c) return '';
  if(c.isEarlyBirdActive && c.earlyBirdValidUntil){
    const diff = diffInMilliseconds(c.earlyBirdValidUntil);
    if(diff != null){
      return t('pricing.earlyBirdEndsIn', { time: remaining(diff) });
    }
  }
  if(c.isDiscountActive && c.discountValidUntil){
    const diff = diffInMilliseconds(c.discountValidUntil);
    if(diff != null){
      return t('pricing.discountEndsIn', { time: remaining(diff) });
    }
  }
  if(c.isFree) return t('pricing.free');
  return '';
});

const showPrice = computed(() => !!mainPrice.value || badge.value);
const mainPriceClass = computed(() => props.emphasize ? 'text-brand-primary' : 'text-gray-800 dark:text-gray-100');

const badgeLabel = computed(() => {
  if (!badge.value) return '';
  if (badge.value === 'FREE') return t('pricing.free');
  if (badge.value === 'EARLY BIRD') return t('pricing.earlyBird');
  if (badge.value === 'PROMO') return t('pricing.promo');
  return badge.value;
});
</script>
