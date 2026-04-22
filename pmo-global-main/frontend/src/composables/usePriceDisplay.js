// Centralized price formatting and badge logic for certifications
import { computed } from 'vue';

export function usePriceDisplay(certRef, { currency = 'USD', locale = undefined, t } = {}) {
  // Basic ISO 4217 pattern (3 uppercase letters)
  const safeCurrency = (typeof currency === 'string' && /^[A-Z]{3}$/.test(currency)) ? currency : 'USD';
  let formatter;
  try {
    formatter = new Intl.NumberFormat(locale, { style: 'currency', currency: safeCurrency });
  } catch {
    formatter = new Intl.NumberFormat(undefined, { style: 'currency', currency: 'USD' });
  }

  const hasDiscount = computed(() => {
    const c = certRef.value;
    if (!c) return false;
    if (c.isFree) return false;
    if (c.effectivePrice == null || c.price == null) return false;
    return c.effectivePrice < c.price;
  });

  const mainPrice = computed(() => {
    const c = certRef.value;
    if (!c) return '';
    if (c.isFree) return t ? t('pricing.free') : 'Free';
    const base = c.effectivePrice ?? c.price;
    if (base == null) return '';
    try { return formatter.format(base); } catch { return String(base); }
  });

  const originalPrice = computed(() => {
    const c = certRef.value;
    if (!c) return '';
    if (!hasDiscount.value) return '';
    try { return formatter.format(c.price); } catch { return String(c.price); }
  });

  const badge = computed(() => {
    const c = certRef.value;
    if (!c) return null;
    if (c.isFree) return 'FREE';
    if (c.isEarlyBirdActive) return 'EARLY BIRD';
    if (c.isDiscountActive) return 'PROMO';
    return null;
  });

  const discountPercent = computed(() => {
    const c = certRef.value;
    if (!c || !hasDiscount.value) return null;
    const diff = c.price - (c.effectivePrice ?? c.price);
    if (diff <= 0) return null;
    return Math.round((diff / c.price) * 100);
  });

  return { mainPrice, originalPrice, badge, discountPercent, hasDiscount };
}
