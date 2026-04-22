<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card border-none bg-gradient-to-r from-amber-200/30 via-amber-100/40 to-transparent shadow-xl">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-3">
          <span class="inline-flex items-center gap-2 rounded-full bg-white/90 px-3 py-1.5 text-sm font-medium text-amber-600 shadow-sm">
            <PencilSquareIcon class="h-4 w-4" />
            {{ t('admin.questions.edit.badge', 'Revision in progress') }}
          </span>
          <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
            <AdjustmentsHorizontalIcon class="h-9 w-9 text-amber-600" />
            {{ t('admin.questions.edit.title', 'Edit question') }}
          </h1>
          <p class="max-w-2xl text-base text-gray-600 dark:text-gray-300">
            {{ t('admin.questions.edit.subtitle', 'Refine statements, update metadata and keep the bank consistent with blueprint needs.') }}
          </p>
        </div>
        <div class="flex flex-wrap items-center gap-3">
          <ActionButton
            :text="t('admin.questions.edit.preview', 'Preview question')"
            variant="outline"
            size="sm"
            :left-icon="EyeIcon"
            :disabled="!question"
            @click="openPreview"
          />
          <ActionButton
            :text="t('common.back', 'Back to list')"
            variant="ghost"
            size="sm"
            :left-icon="ArrowLeftIcon"
            @click="goBack"
          />
        </div>
      </div>
    </section>

    <section v-if="loading" class="card p-8">
      <div class="space-y-4 animate-pulse">
        <div class="h-5 w-1/3 rounded bg-slate-200 dark:bg-slate-700" />
        <div class="h-4 w-full rounded bg-slate-200 dark:bg-slate-700" />
        <div class="h-4 w-2/3 rounded bg-slate-200 dark:bg-slate-700" />
        <div class="h-4 w-1/2 rounded bg-slate-200 dark:bg-slate-700" />
      </div>
    </section>

    <section v-else-if="error" class="card border-red-200 bg-red-50 p-8 text-red-700">
      <p class="font-medium">{{ error }}</p>
      <ActionButton
        :text="t('common.back', 'Back to list')"
        variant="ghost"
        size="sm"
        class="mt-4"
        :left-icon="ArrowLeftIcon"
        @click="goBack"
      />
    </section>

    <section v-else class="card p-8">
      <header class="mb-6 border-b border-slate-200 pb-4 dark:border-slate-700">
        <p class="text-sm font-medium text-amber-600">
          {{ t('admin.questions.edit.currentCertification', 'Current certification: {name}', { name: certificationTitle }) }}
        </p>
        <h2 class="mt-2 text-xl font-semibold text-gray-900 dark:text-white">
          {{ truncatedContent }}
        </h2>
      </header>
      <QuestionForm ref="formRef" :question="question" @saved="onSaved" @cancel="goBack" />
    </section>
  </div>
</template>

<script setup>
import { computed, ref, onMounted } from 'vue'
import { useRoute, useRouter, onBeforeRouteLeave } from 'vue-router'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'
import QuestionForm from './QuestionForm.vue'
import api from '@/services/api'
import { useUiStore } from '@/stores/ui'
import { AdjustmentsHorizontalIcon, PencilSquareIcon, ArrowLeftIcon, EyeIcon } from '@heroicons/vue/24/outline'

const route = useRoute()
const router = useRouter()
const ui = useUiStore()
const { t } = useI18n()

const question = ref(null)
const loading = ref(true)
const error = ref('')
const formRef = ref(null)

const certificationTitle = computed(() => question.value?.certificationTitle || t('admin.questions.edit.unknownCertification', 'Unknown certification'))
const truncatedContent = computed(() => {
  const text = question.value?.content || ''
  return text.length > 140 ? `${text.slice(0, 137)}…` : text
})

async function loadQuestion() {
  loading.value = true
  error.value = ''
  try {
    const data = await api.adminGetQuestion(route.params.id)
    question.value = data
  } catch (err) {
    console.error('Failed to load question', err)
    error.value = err?.response?.data?.message || t('admin.questions.edit.loadFailed', 'Unable to load this question. It may have been removed.')
  } finally {
    loading.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-questions' })
}

function openPreview() {
  if (!question.value) {
    return
  }
  router.push({ name: 'admin-questions-view', params: { id: question.value.id } })
}

function onSaved() {
  ui.addNotification({
    type: 'success',
    title: t('admin.questions.edit.successTitle', 'Question updated'),
    message: t('admin.questions.edit.successMessage', 'Changes saved. The bank now reflects the latest version.')
  })
  goBack()
}

onBeforeRouteLeave(async (to, from, next) => {
  const form = formRef.value
  if (form?.isDirty) {
    const confirmed = await ui.confirm({
      title: t('admin.questions.edit.confirmLeaveTitle', 'Discard changes?'),
      message: t('admin.questions.edit.confirmLeaveMessage', 'You have unsaved edits. Do you really want to leave?'),
      confirmText: t('admin.questions.edit.confirmLeaveConfirm', 'Discard'),
      cancelText: t('admin.questions.edit.confirmLeaveCancel', 'Stay')
    })
    if (!confirmed) {
      next(false)
      return
    }
  }
  next()
})

onMounted(loadQuestion)
</script>
