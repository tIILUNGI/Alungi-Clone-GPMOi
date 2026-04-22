// Simple in-memory cache/computed helpers for enum localization maps
import { computed } from 'vue';
import { useI18n } from 'vue-i18n';

// Provides centralized reactive maps for enums to avoid repetition across components
export function useEnumMaps(){
  const { t } = useI18n();
  const levelMap = computed(() => ({
    BASIC: t('level.BASIC'),
    INTERMEDIATE: t('level.INTERMEDIATE'),
    ADVANCED: t('level.ADVANCED'),
    EXPERT: t('level.EXPERT')
  }));
  const domainMap = computed(() => ({
    GEN: t('q.domain.GEN'),
    NET: t('q.domain.NET'),
    SEC: t('q.domain.SEC'),
    DEV: t('q.domain.DEV')
  }));
  const typeMap = computed(() => ({
    SINGLE_CHOICE: t('q.type.SINGLE_CHOICE'),
    MULTIPLE_CHOICE: t('q.type.MULTIPLE_CHOICE'),
    TRUE_FALSE: t('q.type.TRUE_FALSE')
  }));
  const difficultyMap = computed(() => ({
    EASY: t('q.diff.EASY'),
    MEDIUM: t('q.diff.MEDIUM'),
    HARD: t('q.diff.HARD')
  }));
  return { levelMap, domainMap, typeMap, difficultyMap };
}
