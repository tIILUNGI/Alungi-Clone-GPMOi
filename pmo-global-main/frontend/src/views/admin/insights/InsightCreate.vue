<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card bg-gradient-to-r from-brand-primary/15 via-brand-primary/10 to-transparent border-none shadow-xl">
      <div class="px-8 py-10 flex flex-col lg:flex-row lg:items-center lg:justify-between gap-6">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 px-3 py-1.5 bg-white/90 backdrop-blur-sm rounded-full text-sm font-medium text-brand-primary">
            <SparklesIcon class="w-4 h-4" />
            {{ t('admin.insights.create.badge', 'New content') }}
          </span>
          <h1 class="text-3xl lg:text-4xl font-bold text-gray-900 flex items-center gap-3">
            <NewspaperIcon class="w-9 h-9 text-brand-primary" />
            {{ t('admin.insights.create.title', 'Create insight') }}
          </h1>
          <p class="text-base text-gray-600 max-w-2xl">
            {{ t('admin.insights.create.subtitle', 'Write an article, case study, whitepaper, interview or report for the Academia Ilungi Insights Hub.') }}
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
        <InsightForm
          ref="formRef"
          :submit-label="t('admin.insights.create.submit', 'Create insight')"
          @saved="onSaved"
          @cancel="goBack"
        />
      </section>

      <aside class="space-y-6">
        <section class="card p-6 space-y-4">
          <div class="flex items-center gap-3">
            <InformationCircleIcon class="w-6 h-6 text-brand-primary" />
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.insights.create.guidelinesTitle', 'Writing guidelines') }}
            </h3>
          </div>
          <ul class="space-y-3 text-sm text-gray-600 dark:text-gray-400">
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="w-5 h-5 text-green-500 mt-0.5 shrink-0" />
              <span>{{ t('admin.insights.create.guideline1', 'Use clear, actionable titles that convey the main takeaway.') }}</span>
            </li>
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="w-5 h-5 text-green-500 mt-0.5 shrink-0" />
              <span>{{ t('admin.insights.create.guideline2', 'Include relevant tags to improve discoverability and related content matching.') }}</span>
            </li>
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="w-5 h-5 text-green-500 mt-0.5 shrink-0" />
              <span>{{ t('admin.insights.create.guideline3', 'Add a high-quality featured image for better visual engagement.') }}</span>
            </li>
          </ul>
        </section>

        <section class="card p-6 space-y-4">
          <div class="flex items-center gap-3">
            <ClipboardDocumentListIcon class="w-6 h-6 text-brand-primary" />
            <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
              {{ t('admin.insights.create.workflowTitle', 'Publication workflow') }}
            </h3>
          </div>
          <div class="bg-slate-50 dark:bg-slate-800/50 border border-slate-200 dark:border-slate-700 rounded-xl p-4 text-xs text-slate-600 dark:text-slate-400 space-y-2">
            <p><span class="font-semibold text-slate-900 dark:text-slate-200">1.</span> {{ t('admin.insights.create.step1', 'Create as draft — review content and metadata.') }}</p>
            <p><span class="font-semibold text-slate-900 dark:text-slate-200">2.</span> {{ t('admin.insights.create.step2', 'Publish when ready — it becomes visible on the website.') }}</p>
            <p><span class="font-semibold text-slate-900 dark:text-slate-200">3.</span> {{ t('admin.insights.create.step3', 'Archive when outdated — retained for reference only.') }}</p>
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
import { useUiStore } from '@/stores/ui'
import InsightForm from './InsightForm.vue'
import ActionButton from '@/components/ActionButton.vue'
import {
  NewspaperIcon,
  SparklesIcon,
  ArrowLeftIcon,
  InformationCircleIcon,
  CheckCircleIcon,
  ClipboardDocumentListIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()
const router = useRouter()
const ui = useUiStore()
const formRef = ref(null)

function goBack() {
  router.push({ name: 'admin-insights' })
}

function onSaved() {
  ui.addNotification({
    type: 'success',
    title: t('admin.insights.create.notifications.successTitle', 'Insight created'),
    message: t('admin.insights.create.notifications.successMessage', 'Your insight has been saved as a draft. You can publish it from the list.')
  })
  goBack()
}

onBeforeRouteLeave(async (to, from, next) => {
  const form = formRef.value
  if (form && form.isDirty) {
    const confirmed = await ui.confirm({
      title: t('admin.insights.create.confirmLeaveTitle', 'Discard changes?'),
      message: t('admin.insights.create.confirmLeaveMessage', 'You have unsaved progress. Are you sure you want to leave this page?'),
      confirmText: t('admin.insights.create.confirmLeaveConfirm', 'Discard'),
      cancelText: t('admin.insights.create.confirmLeaveCancel', 'Stay')
    })
    if (!confirmed) return next(false)
  }
  next()
})
</script>
