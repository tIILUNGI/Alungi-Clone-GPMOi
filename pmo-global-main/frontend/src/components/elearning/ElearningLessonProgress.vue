<template>
  <div class="space-y-3">
    <!-- Progress Bar Display -->
    <div v-if="lesson.progress" class="space-y-2">
      <div class="flex items-center justify-between">
        <span class="text-xs font-medium text-gray-600 dark:text-gray-400">
          {{ t('elearning.labels.progress', 'Progress') }}
        </span>
        <span class="text-xs font-bold text-brand-primary">
          {{ currentProgress }}%
        </span>
      </div>
      <div class="w-full bg-gray-200 rounded-full h-2 overflow-hidden dark:bg-gray-700">
        <div
          class="h-full bg-gradient-to-r from-brand-primary to-brand-primary/70 transition-all duration-300"
          :style="{ width: currentProgress + '%' }"
        />
      </div>
    </div>

    <!-- Progress Slider -->
    <div class="space-y-2">
      <label class="flex items-center justify-between text-xs font-medium text-gray-500 dark:text-gray-400">
        <span>{{ t('elearning.labels.adjustProgress', 'Adjust progress') }}</span>
        <span class="text-brand-primary">{{ progressDraft }}%</span>
      </label>
      <input
        type="range"
        min="0"
        max="100"
        step="5"
        class="w-full accent-brand-primary rounded cursor-pointer"
        :value="progressDraft"
        :disabled="isLocked || isSaving"
        @change="commitProgress"
      />
    </div>

    <!-- Status and Action Button -->
    <div class="flex items-center justify-between pt-2">
      <div class="text-xs font-medium text-gray-600 dark:text-gray-400">
        <span v-if="lesson.progress?.completed" class="flex items-center gap-1 text-emerald-600 dark:text-emerald-400">
          <CheckCircleIcon class="h-4 w-4" />
          {{ t('elearning.labels.completed', 'Completed') }}
        </span>
        <span v-else-if="lesson.progress?.progressPercent > 0" class="text-amber-600 dark:text-amber-400">
          {{ t('elearning.labels.inProgress', 'In progress') }}
        </span>
        <span v-else class="text-gray-500 dark:text-gray-400">
          {{ t('elearning.labels.notStarted', 'Not started') }}
        </span>
      </div>
      <ActionButton
        v-if="!lesson.progress?.completed"
        :text="t('elearning.actions.markComplete', 'Mark complete')"
        variant="primary"
        size="sm"
        :disabled="isLocked || isSaving"
        :loading="isSaving"
        @click="markAsComplete"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import { CheckCircleIcon } from '@heroicons/vue/24/outline'
import ActionButton from '@/components/ActionButton.vue'

const { t } = useI18n()

const props = defineProps({
  lesson: {
    type: Object,
    required: true
  },
  isLocked: {
    type: Boolean,
    default: false
  },
  isSaving: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['update-progress', 'mark-complete'])

const progressDraft = ref(0)

const currentProgress = computed(() => props.lesson.progress?.progressPercent ?? 0)

watch(
  () => currentProgress.value,
  (newVal) => {
    progressDraft.value = newVal
  },
  { immediate: true }
)

function commitProgress(event) {
  const newProgress = parseInt(event.target.value, 10)
  progressDraft.value = newProgress
  emit('update-progress', newProgress)
}

function markAsComplete() {
  emit('mark-complete')
}
</script>
