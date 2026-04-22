<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card bg-gradient-to-r from-brand-primary/15 via-brand-primary/10 to-transparent border-none shadow-xl">
      <div class="px-8 py-10 flex flex-col lg:flex-row lg:items-center lg:justify-between gap-6">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 px-3 py-1.5 bg-white/90 backdrop-blur-sm rounded-full text-sm font-medium text-brand-primary">
            <SparklesIcon class="w-4 h-4" />
            {{ t('admin.certifications.create.badge', 'New certification launch') }}
          </span>
          <h1 class="text-3xl lg:text-4xl font-bold text-gray-900 flex items-center gap-3">
            <AcademicCapIcon class="w-9 h-9 text-brand-primary" />
            {{ t('admin.certifications.create.title', 'Create a certification') }}
          </h1>
          <p class="text-base text-gray-600 max-w-2xl">
            {{ t('admin.certifications.create.subtitle', 'Define a compelling learning journey, align objectives, and make the certification available for candidates in just a few steps.') }}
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
      <section class="card p-8 space-y-8">
        <header class="flex flex-col md:flex-row md:items-center md:justify-between gap-4">
          <div>
            <h2 class="text-xl font-semibold text-gray-900">
              {{ t('admin.certifications.create.formTitle', 'Certification information') }}
            </h2>
            <p class="text-sm text-gray-500">
              {{ t('admin.certifications.create.formSubtitle', 'Complete the details below to make the certification available in the catalog.') }}
            </p>
          </div>
          <ActionButton
            :text="t('common.cancel', 'Cancel')"
            variant="outline"
            size="sm"
            @click="goBack"
          />
        </header>

        <CertificationsForm ref="formRef" @saved="onSaved" @cancel="goBack" />
      </section>

      <aside class="space-y-6">
        <section class="card p-6 space-y-4">
          <div class="flex items-center gap-3">
            <InformationCircleIcon class="w-6 h-6 text-brand-primary" />
            <h3 class="text-lg font-semibold text-gray-900">
              {{ t('admin.certifications.create.guidelinesTitle', 'Publishing checklist') }}
            </h3>
          </div>
          <ul class="space-y-3 text-sm text-gray-600">
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="w-5 h-5 text-green-500 mt-0.5" />
              <span>{{ t('admin.certifications.create.guidelineDetails', 'Use a descriptive title and highlight key benefits for participants.') }}</span>
            </li>
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="w-5 h-5 text-green-500 mt-0.5" />
              <span>{{ t('admin.certifications.create.guidelineObjectives', 'Ensure objectives are achievable and measurable to align expectations.') }}</span>
            </li>
            <li class="flex items-start gap-2">
              <CheckCircleIcon class="w-5 h-5 text-green-500 mt-0.5" />
              <span>{{ t('admin.certifications.create.guidelineAssets', 'Add pricing, domains and assets so candidates can prepare properly.') }}</span>
            </li>
          </ul>
        </section>

        <section class="card p-6 space-y-4">
          <div class="flex items-center gap-3">
            <ClipboardDocumentListIcon class="w-6 h-6 text-brand-primary" />
            <h3 class="text-lg font-semibold text-gray-900">
              {{ t('admin.certifications.create.nextStepsTitle', 'Next steps after publishing') }}
            </h3>
          </div>
          <p class="text-sm text-gray-600">
            {{ t('admin.certifications.create.nextStepsDescription', 'Align the new certification with exam templates, study materials, and marketing campaigns to maximise adoption.') }}
          </p>
          <div class="bg-slate-50 border border-slate-200 rounded-xl p-4 text-xs text-slate-600 space-y-2">
            <p>
              <span class="font-semibold text-slate-900">1.</span>
              {{ t('admin.certifications.create.nextStepsBlueprint', 'Configure question blueprints and difficulty levels before opening enrolments.') }}
            </p>
            <p>
              <span class="font-semibold text-slate-900">2.</span>
              {{ t('admin.certifications.create.nextStepsMaterials', 'Upload study guides and supportive materials to the materials catalog.') }}
            </p>
            <p>
              <span class="font-semibold text-slate-900">3.</span>
              {{ t('admin.certifications.create.nextStepsCommunication', 'Share the launch internally and schedule communication with candidates.') }}
            </p>
          </div>
        </section>
      </aside>
    </div>
  </div>
</template>
<script setup>
import { useRouter, onBeforeRouteLeave } from 'vue-router'
import { ref } from 'vue'
import { useI18n } from 'vue-i18n'
import CertificationsForm from './CertificationsForm.vue'
import ActionButton from '@/components/ActionButton.vue'
import { AcademicCapIcon, SparklesIcon, ArrowLeftIcon, InformationCircleIcon, CheckCircleIcon, ClipboardDocumentListIcon } from '@heroicons/vue/24/outline'
import { useUiStore } from '@/stores/ui'

const router = useRouter()
const ui = useUiStore()
const formRef = ref(null)
const { t } = useI18n()

function goBack(){ router.push({ name:'admin-certs' }) }

function onSaved(){
  ui.addNotification({
    type: 'success',
    title: t('admin.certifications.create.notifications.successTitle', 'Certification created'),
    message: t('admin.certifications.create.notifications.successMessage', 'Your certification is now live for configuration and publication.')
  })
  goBack()
}

onBeforeRouteLeave(async (to, from, next) => {
  const form = formRef.value
  if(form && form.isDirty){
    const confirmed = await ui.confirm({
      title: t('admin.certifications.create.confirmLeaveTitle', 'Discard changes?'),
      message: t('admin.certifications.create.confirmLeaveMessage', 'You have unsaved progress. Are you sure you want to leave this page?'),
      confirmText: t('admin.certifications.create.confirmLeaveConfirm', 'Discard'),
      cancelText: t('admin.certifications.create.confirmLeaveCancel', 'Stay')
    })
    if(!confirmed) return next(false)
  }
  next()
})
</script>
