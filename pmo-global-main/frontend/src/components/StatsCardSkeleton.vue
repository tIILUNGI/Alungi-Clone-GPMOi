<template>
  <div class="stats-card group skeleton-card">
    <div class="stats-icon">
      <div class="skeleton-circle"></div>
    </div>
    <div class="stats-content">
      <div class="skeleton-line h-7 w-24"></div>
      <div class="skeleton-line h-3 w-40" style="margin-top: 0.5rem;"></div>
      <div class="skeleton-line h-2 w-20" style="margin-top: 0.75rem;"></div>
    </div>
    <div class="stats-progress" v-if="showProgress">
      <div class="stats-progress-track">
        <div class="stats-progress-fill" :style="{ width: '60%' }"></div>
      </div>
      <div class="stats-progress-label">
        <span class="skeleton-line h-3 w-10 inline-block"></span>
      </div>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({ showProgress: { type: Boolean, default: false } })
</script>

<style scoped>
/* Reuse card layout classes for structure */
.stats-card {
  border-radius: 1rem;
  border: 1px solid rgba(229, 231, 235, 0.7);
  background: #fff;
  padding: 1.5rem;
  min-height: 8rem;
}
:where(.dark) .stats-card {
  background: #1f2937;
  border-color: rgba(55, 65, 81, 0.5);
}

/* Skeleton shimmer on container */
.skeleton-card {
  position: relative;
  overflow: hidden;
  /* Local fallback colors for skeleton */
  --skel-bg: #e5e7eb;
  --skel-fg: #d1d5db;
}
.skeleton-card::before {
  content: '';
  position: absolute;
  inset: 0;
  background: linear-gradient(110deg, rgba(0,0,0,0) 25%, rgba(255,255,255,0.5) 50%, rgba(0,0,0,0) 75%);
  transform: translateX(-100%);
  animation: shimmer 1.6s ease-in-out infinite;
}
:where(.dark) .skeleton-card::before { background: linear-gradient(110deg, rgba(0,0,0,0) 25%, rgba(255,255,255,0.12) 50%, rgba(0,0,0,0) 75%); }

@keyframes shimmer {
  100% { transform: translateX(100%); }
}

/* Icon section placeholder */
.stats-icon { display: inline-flex; align-items: center; justify-content: center; margin-bottom: 1rem; }
.skeleton-circle { width: 2rem; height: 2rem; border-radius: 9999px; background: var(--skel-bg, #e5e7eb); }

/* Lines */
.skeleton-line { border-radius: 0.375rem; background: var(--skel-bg, #e5e7eb); }

/* Progress */
.stats-progress { margin-top: 1rem; }
.stats-progress-track { width: 100%; height: 0.5rem; border-radius: 9999px; overflow: hidden; background: var(--skel-bg, #e5e7eb); }
.stats-progress-fill { height: 100%; border-radius: 9999px; background: var(--skel-fg, #d1d5db); }
.stats-progress-label { text-align: right; font-size: 0.75rem; color: #6b7280; }
:where(.dark) .stats-progress-label { color: #9ca3af; }

/* Dark theme overrides */
:where(.dark) .skeleton-card { --skel-bg: #374151; --skel-fg: #4b5563; }
</style>
