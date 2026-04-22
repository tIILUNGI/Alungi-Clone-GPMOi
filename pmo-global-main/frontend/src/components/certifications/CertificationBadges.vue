<template>
  <div class="flex flex-wrap items-center gap-2" :class="wrapperClass">
    <span v-for="b in limitedBadges" :key="b.key" :class="['badge', b.class]" :title="b.fullLabel">
      {{ b.label }}
    </span>
    <button
      v-if="extraCount > 0"
      type="button"
      class="badge badge-outline relative group"
      :aria-label="t('certifications.moreTags', { count: extraCount })"
    >
      {{ t('certifications.moreTags', { count: extraCount }) }}
      <div class="invisible opacity-0 group-hover:visible group-hover:opacity-100 transition-opacity absolute z-50 top-full mt-1 left-0 min-w-[12rem] max-w-[16rem] p-3 rounded-md shadow-lg bg-white dark:bg-gray-800 border border-gray-200 dark:border-gray-700 text-xs text-gray-700 dark:text-gray-200">
        <div class="font-medium mb-1">{{ t('certifications.additionalTags') }}</div>
        <ul class="list-disc list-inside space-y-0.5">
          <li v-for="tag in overflowTags" :key="tag">{{ tag }}</li>
        </ul>
      </div>
    </button>
  </div>
</template>

<script setup>
import { computed } from 'vue';
import { useI18n } from 'vue-i18n';

const props = defineProps({
  level: String,
  difficulty: String,
  category: String,
  tags: { type: Array, default: () => [] },
  maxExtraTags: { type: Number, default: 2 },
  wrapperClass: { type: String, default: '' }
});

const { t } = useI18n();

function formatLevel(level) {
  return level ? level.replace(/_/g, '-') : '';
}

const baseBadges = computed(() => {
  const arr = [];
  if (props.level) arr.push({ key: 'level', label: formatLevel(props.level), fullLabel: formatLevel(props.level), class: 'badge-primary' });
  if (props.difficulty) {
    const diffKey = `certDetail.levels.${props.difficulty}`;
    arr.push({ key: 'difficulty', label: t(diffKey), fullLabel: t(diffKey), class: 'badge-outline' });
  }
  if (props.category) {
    const catKey = `certifications.categories.${props.category}`;
    arr.push({ key: 'category', label: t(catKey), fullLabel: t(catKey), class: 'badge-secondary' });
  }
  return arr;
});

const tagBadges = computed(() => (props.tags || []).map(tag => ({ key: `tag-${tag}`, label: tag, fullLabel: tag, class: 'badge-soft' })));

const allBadges = computed(() => [...baseBadges.value, ...tagBadges.value]);

const limitedBadges = computed(() => {
  if (tagBadges.value.length <= props.maxExtraTags) return allBadges.value;
  const allowedTagCount = props.maxExtraTags;
  const keptTags = tagBadges.value.slice(0, allowedTagCount);
  return [...baseBadges.value, ...keptTags];
});

const extraCount = computed(() => {
  const overflow = tagBadges.value.length - props.maxExtraTags;
  return overflow > 0 ? overflow : 0;
});

const overflowTags = computed(() => tagBadges.value.slice(props.maxExtraTags).map(t => t.label));
</script>

<style scoped>
.badge-soft {
  @apply bg-brand-primary/10 text-brand-primary dark:bg-brand-primary/20 dark:text-brand-primary;
}
</style>
