<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card border-none bg-gradient-to-r from-brand-primary/15 via-brand-primary/10 to-transparent shadow-xl">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 rounded-full bg-white/90 px-3 py-1.5 text-sm font-medium text-brand-primary shadow-sm">
            <SparklesIcon class="h-4 w-4" />
            {{ t('admin.questions.create.badge', 'Fresh content opportunity') }}
          </span>
          <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
            <QuestionMarkCircleIcon class="h-9 w-9 text-brand-primary" />
            {{ t('admin.questions.create.title', 'Create a new question') }}
          </h1>
          <p class="max-w-2xl text-base text-gray-600 dark:text-gray-300">
            {{ t('admin.questions.create.subtitle', 'Build high-quality questions that match the certification blueprint and feed future exams.') }}
          </p>
        </div>
        <div class="flex items-center gap-3">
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

    <div class="grid gap-8 lg:grid-cols-[2fr,1fr]">
      <section class="card p-8">
        <header class="mb-6 flex flex-col gap-3 border-b border-slate-200 pb-4 dark:border-slate-700">
          <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
            {{ t('admin.questions.create.formTitle', 'Question configuration') }}
          </h2>
          <p class="text-sm text-gray-500 dark:text-gray-400">
            {{ t('admin.questions.create.formSubtitle', 'Fill the details below to make the question available to exam builders.') }}
          </p>
        </header>
        <QuestionForm ref="formRef" @saved="onSaved" @cancel="goBack" />
      </section>

      <aside class="space-y-6">
        <section class="card space-y-4 p-6">
          <div class="flex items-center gap-3">
            <LightBulbIcon class="h-6 w-6 text-brand-primary" />
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.questions.create.guidelinesTitle', 'Quality checklist') }}
            </h3>
          </div>
          <ul class="space-y-3 text-sm text-gray-600 dark:text-gray-300">
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="mt-0.5 h-5 w-5 text-emerald-500" />
              <span>{{ t('admin.questions.create.guidelineCover', 'Align the domain and difficulty with the certification blueprint.') }}</span>
            </li>
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="mt-0.5 h-5 w-5 text-emerald-500" />
              <span>{{ t('admin.questions.create.guidelineOptions', 'Write concise options and keep distractors plausible.') }}</span>
            </li>
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="mt-0.5 h-5 w-5 text-emerald-500" />
              <span>{{ t('admin.questions.create.guidelineExplanation', 'Add explanations to speed up future reviews and audits.') }}</span>
            </li>
          </ul>
        </section>

        <section class="card space-y-4 p-6">
          <div class="flex items-center gap-3">
            <ClipboardDocumentListIcon class="h-6 w-6 text-brand-primary" />
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.questions.create.nextStepsTitle', 'Next steps after publishing') }}
            </h3>
          </div>
          <div class="space-y-2 text-sm text-gray-600 dark:text-gray-300">
            <p>{{ t('admin.questions.create.nextStepsBlueprint', 'Sync the question with blueprints to keep distributions balanced.') }}</p>
            <p>{{ t('admin.questions.create.nextStepsReview', 'Schedule peer review sessions to validate clarity and difficulty.') }}</p>
            <p>{{ t('admin.questions.create.nextStepsAssignments', 'Monitor exam assignments to ensure fresh content rotation.') }}</p>
          </div>
        </section>
      </aside>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter, onBeforeRouteLeave } from 'vue-router'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'
import QuestionForm from './QuestionForm.vue'
import { useUiStore } from '@/stores/ui'
import { QuestionMarkCircleIcon, SparklesIcon, ArrowLeftIcon, LightBulbIcon, CheckCircleIcon, ClipboardDocumentListIcon } from '@heroicons/vue/24/outline'

const router = useRouter()
const { t } = useI18n()
const ui = useUiStore()
const formRef = ref(null)

function goBack() {
  router.push({ name: 'admin-questions' })
}

function onSaved() {
  ui.addNotification({
    type: 'success',
    title: t('admin.questions.create.successTitle', 'Question created'),
    message: t('admin.questions.create.successMessage', 'The question is now part of the pool and ready for blueprint alignment.')
  })
  goBack()
}

onBeforeRouteLeave(async (to, from, next) => {
  const form = formRef.value
  if (form?.isDirty) {
    const confirmed = await ui.confirm({
      title: t('admin.questions.create.confirmLeaveTitle', 'Discard changes?'),
      message: t('admin.questions.create.confirmLeaveMessage', 'You have unsaved progress. Are you sure you want to leave?'),
      confirmText: t('admin.questions.create.confirmLeaveConfirm', 'Discard'),
      cancelText: t('admin.questions.create.confirmLeaveCancel', 'Stay')
    })
    if (!confirmed) {
      next(false)
      return
    }
  }
  next()
})
</script>
