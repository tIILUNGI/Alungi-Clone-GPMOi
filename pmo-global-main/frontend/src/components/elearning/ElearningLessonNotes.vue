<template>
  <div class="space-y-2">
    <label class="text-xs font-medium text-gray-500 dark:text-gray-400">
      {{ t('elearning.labels.personalNotes', 'Personal notes') }}
    </label>
    <textarea
      :value="noteDraft"
      rows="3"
      class="w-full rounded-2xl border border-gray-200 bg-white px-4 py-3 text-sm shadow-sm focus:border-brand-primary focus:outline-none focus:ring-1 focus:ring-brand-primary/40 dark:border-gray-700 dark:bg-gray-900 dark:text-gray-100"
      :placeholder="t('elearning.labels.notePlaceholder', 'Capture key takeaways, reminders or action points for this lesson...')"
      :disabled="isSaving"
      @input="noteDraft = $event.target.value"
    ></textarea>
    <div class="flex flex-wrap gap-2">
      <ActionButton
        :text="t('elearning.actions.saveNote', 'Save note')"
        variant="secondary"
        size="sm"
        :loading="isSaving"
        :disabled="isSaving || !noteDraft.trim()"
        @click="saveNote"
      />
      <ActionButton
        v-if="lesson.note"
        :text="t('elearning.actions.removeNote', 'Delete note')"
        variant="ghost"
        size="sm"
        :disabled="isSaving"
        @click="deleteNote"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'

const { t } = useI18n()

const props = defineProps({
  lesson: {
    type: Object,
    required: true
  },
  isSaving: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['save-note', 'delete-note'])

const noteDraft = ref('')

watch(
  () => props.lesson.note?.content,
  (newVal) => {
    noteDraft.value = newVal ?? ''
  },
  { immediate: true }
)

function saveNote() {
  emit('save-note', noteDraft.value)
}

function deleteNote() {
  emit('delete-note')
}
</script>
