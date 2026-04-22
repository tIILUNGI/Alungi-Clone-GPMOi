<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card border-none bg-gradient-to-r from-emerald-50 via-white to-sky-50 text-slate-900 shadow-xl dark:from-slate-900 dark:via-slate-800 dark:to-slate-900 dark:text-white">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 rounded-full bg-emerald-500/10 px-3 py-1.5 text-sm font-medium text-emerald-700 shadow-sm dark:bg-white/10 dark:text-emerald-300">
            <BoltIcon class="h-4 w-4" />
            {{ t('admin.examTemplates.preview.badge', 'Blueprint in action') }}
          </span>
          <div class="flex flex-col gap-2">
            <h1 class="text-3xl font-bold text-slate-900 dark:text-white">{{ template?.name }}</h1>
            <p class="text-base text-slate-600 dark:text-white/70">
              {{ template?.description || t('admin.examTemplates.preview.noDescription', 'This template has no description yet.') }}
            </p>
          </div>
          <div class="flex flex-wrap items-center gap-3 text-sm text-slate-600 dark:text-white/70">
            <span class="inline-flex items-center gap-2 rounded-full bg-emerald-600/10 px-3 py-1 text-emerald-700 dark:bg-white/10 dark:text-emerald-200">
              <AcademicCapIcon class="h-4 w-4" />
              {{ template?.certificationTitle || t('admin.examTemplates.preview.noCertification', 'Certification pending') }}
            </span>
            <span class="inline-flex items-center gap-2 rounded-full bg-sky-500/10 px-3 py-1 text-sky-700 dark:bg-white/10 dark:text-sky-200">
              <TagIcon class="h-4 w-4" />
              {{ template?.versionNumber || 'v1.0' }}
            </span>
            <span
              class="inline-flex items-center gap-2 rounded-full px-3 py-1"
              :class="template?.active
                ? 'bg-emerald-500/10 text-emerald-700 dark:bg-emerald-500/20 dark:text-emerald-100'
                : 'bg-amber-500/10 text-amber-700 dark:bg-amber-500/20 dark:text-amber-100'"
            >
              <component :is="template?.active ? CheckCircleIcon : PauseCircleIcon" class="h-4 w-4" />
              {{ template?.active ? t('admin.examTemplates.status.active', 'Active') : t('admin.examTemplates.status.inactive', 'Inactive') }}
            </span>
          </div>
        </div>
        <div class="flex flex-col items-stretch gap-3 sm:flex-row">
          <ActionButton
            :text="t('common.back', 'Back to list')"
            variant="ghost"
            size="sm"
            :left-icon="ArrowLeftIcon"
            @click="goBack"
          />
          <ActionButton
            :text="t('common.edit', 'Edit template')"
            variant="primary"
            size="sm"
            :left-icon="PencilSquareIcon"
            @click="goToEdit"
          />
        </div>
      </div>
    </section>

    <section class="grid gap-6 md:grid-cols-2 xl:grid-cols-4">
      <component
        :is="loading ? StatsCardSkeleton : StatsCard"
        :value="formatNumber(template?.totalQuestions)"
        :label="t('admin.examTemplates.preview.totalQuestions', 'Total questions')"
        :description="t('admin.examTemplates.preview.totalQuestionsDesc', 'Mapped across domains and difficulty')"
        :icon-component="QueueListIcon"
        variant="primary"
      />
      <component
        :is="loading ? StatsCardSkeleton : StatsCard"
        :value="formatDuration(template?.durationMinutes)"
        :label="t('admin.examTemplates.preview.duration', 'Duration')"
        :description="t('admin.examTemplates.preview.durationDesc', 'Allocated exam time for participants')"
        :icon-component="ClockIcon"
        variant="info"
      />
      <component
        :is="loading ? StatsCardSkeleton : StatsCard"
        :value="formatAttempts(template?.maxAttempts)"
        :label="t('admin.examTemplates.preview.attempts', 'Attempts')"
        :description="t('admin.examTemplates.preview.attemptsDesc', 'Allowed per candidate')"
        :icon-component="ArrowPathIcon"
        variant="warning"
      />
    </section>

    <section class="grid gap-6 lg:grid-cols-2">
      <div class="card space-y-5 p-6">
        <header class="flex flex-col gap-1 sm:flex-row sm:items-center sm:justify-between">
          <div class="flex items-center gap-3">
            <GlobeAltIcon class="h-5 w-5 text-brand-primary" />
            <div>
              <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
                {{ t('admin.examTemplates.preview.domainDistributionTitle', 'Domain distribution') }}
              </h2>
              <p class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.examTemplates.preview.domainDistributionSubtitle', 'Balance aligned with the certification blueprint.') }}
              </p>
            </div>
          </div>
        </header>
        <ul class="space-y-3">
          <li
            v-for="item in domainEntries"
            :key="item.name"
            class="flex items-center justify-between gap-4 rounded-2xl border border-slate-200 px-4 py-3 text-sm dark:border-slate-700"
          >
            <div class="flex flex-col">
              <span class="font-medium text-slate-800 dark:text-slate-100">{{ item.name }}</span>
              <span class="text-xs text-slate-500 dark:text-slate-400">{{ item.weight }}</span>
            </div>
            <span class="text-sm font-semibold text-slate-800 dark:text-slate-100">{{ item.questions }}</span>
          </li>
          <li v-if="!domainEntries.length" class="rounded-2xl border border-dashed border-slate-200 px-4 py-6 text-center text-sm text-slate-500 dark:border-slate-700 dark:text-slate-400">
            {{ t('admin.examTemplates.preview.noDomains', 'No domain mapping detected for this template.') }}
          </li>
        </ul>
      </div>

      <div class="card space-y-5 p-6">
        <header class="flex flex-col gap-1 sm:flex-row sm:items-center sm:justify-between">
          <div class="flex items-center gap-3">
            <ScaleIcon class="h-5 w-5 text-brand-primary" />
            <div>
              <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
                {{ t('admin.examTemplates.preview.difficultyDistributionTitle', 'Difficulty distribution') }}
              </h2>
              <p class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.examTemplates.preview.difficultyDistributionSubtitle', 'Keeps the exam challenge balanced.') }}
              </p>
            </div>
          </div>
        </header>
        <ul class="space-y-3">
          <li
            v-for="item in difficultyEntries"
            :key="item.label"
            class="flex items-center justify-between gap-4 rounded-2xl border border-slate-200 px-4 py-3 text-sm dark:border-slate-700"
          >
            <div class="flex flex-col">
              <span class="font-medium text-slate-800 dark:text-slate-100">{{ item.label }}</span>
            </div>
            <span class="text-sm font-semibold text-slate-800 dark:text-slate-100">{{ item.questions }}</span>
          </li>
        </ul>
      </div>
    </section>

    <section class="grid gap-6 lg:grid-cols-2">
      <div class="card space-y-4 p-6">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.examTemplates.preview.behaviourTitle', 'Exam behaviour') }}
        </h2>
        <ul class="space-y-3 text-sm text-gray-600 dark:text-gray-300">
          <li class="flex items-center gap-3">
            <component :is="template?.randomizeQuestions ? CheckBadgeIcon : XCircleIcon" class="h-5 w-5" :class="template?.randomizeQuestions ? 'text-emerald-500' : 'text-amber-500'" />
            <span>{{ template?.randomizeQuestions ? t('admin.examTemplates.preview.randomizeQuestionsYes', 'Questions are randomized for each attempt.') : t('admin.examTemplates.preview.randomizeQuestionsNo', 'Questions follow a fixed order.') }}</span>
          </li>
          <li class="flex items-center gap-3">
            <component :is="template?.randomizeOptions ? CheckBadgeIcon : XCircleIcon" class="h-5 w-5" :class="template?.randomizeOptions ? 'text-emerald-500' : 'text-amber-500'" />
            <span>{{ template?.randomizeOptions ? t('admin.examTemplates.preview.randomizeOptionsYes', 'Answer options are randomized.') : t('admin.examTemplates.preview.randomizeOptionsNo', 'Answer options keep the original order.') }}</span>
          </li>
          <li class="flex items-center gap-3">
            <component :is="template?.allowReview ? CheckBadgeIcon : XCircleIcon" class="h-5 w-5" :class="template?.allowReview ? 'text-emerald-500' : 'text-amber-500'" />
            <span>{{ template?.allowReview ? t('admin.examTemplates.preview.allowReviewYes', 'Participants can revisit questions before submitting.') : t('admin.examTemplates.preview.allowReviewNo', 'Participants submit without reviewing.') }}</span>
          </li>
          <li class="flex items-center gap-3">
            <component :is="template?.allowFlagging ? CheckBadgeIcon : XCircleIcon" class="h-5 w-5" :class="template?.allowFlagging ? 'text-emerald-500' : 'text-amber-500'" />
            <span>{{ template?.allowFlagging ? t('admin.examTemplates.preview.allowFlaggingYes', 'Participants can flag questions to review later.') : t('admin.examTemplates.preview.allowFlaggingNo', 'Flagging is disabled.') }}</span>
          </li>
        </ul>
      </div>

      <div class="card space-y-4 p-6">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.examTemplates.preview.metadataTitle', 'Metadata') }}
        </h2>
        <dl class="space-y-3 text-sm text-gray-600 dark:text-gray-300">
          <div class="flex items-center justify-between gap-4">
            <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.examTemplates.preview.createdAt', 'Created at') }}</dt>
            <dd class="font-medium text-gray-900 dark:text-white">{{ formatDate(template?.createdAt) }}</dd>
          </div>
          <div class="flex items-center justify-between gap-4">
            <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.examTemplates.preview.updatedAt', 'Last updated') }}</dt>
            <dd class="font-medium text-gray-900 dark:text-white">{{ formatDate(template?.updatedAt) }}</dd>
          </div>
          <div class="flex items-center justify-between gap-4">
            <dt class="text-gray-500 dark:text-gray-400">{{ t('admin.examTemplates.preview.id', 'Template ID') }}</dt>
            <dd class="font-mono text-xs text-gray-700 dark:text-gray-200">{{ template?.id }}</dd>
          </div>
        </dl>
      </div>
    </section>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useI18n } from 'vue-i18n'
import {
  AcademicCapIcon,
  ArrowLeftIcon,
  ArrowPathIcon,
  BoltIcon,
  CheckBadgeIcon,
  CheckCircleIcon,
  ClockIcon,
  ExclamationTriangleIcon,
  EyeIcon,
  GlobeAltIcon,
  PauseCircleIcon,
  PencilSquareIcon,
  QueueListIcon,
  ScaleIcon,
  TagIcon,
  XCircleIcon
} from '@heroicons/vue/24/outline'
import ActionButton from '@/components/ActionButton.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { toDayjs } from '@/utils/temporal'

const router = useRouter()
const route = useRoute()
const { t } = useI18n()
const { showToast } = useToast()

const template = ref(null)
const loading = ref(false)

const domainEntries = computed(() => {
  const distribution = template.value?.domainDistribution ?? {}
  return Object.entries(distribution).map(([name, value]) => ({
    name,
    questions: formatNumber(value),
    weight: calculateWeight(value)
  }))
})

const difficultyEntries = computed(() => {
  const distribution = template.value?.difficultyDistribution ?? {}
  const labels = {
    EASY: t('admin.examTemplates.form.difficultyEasy', 'Easy'),
    MEDIUM: t('admin.examTemplates.form.difficultyMedium', 'Medium'),
    HARD: t('admin.examTemplates.form.difficultyHard', 'Hard')
  }
  return Object.entries(distribution).map(([key, value]) => ({
    label: labels[key] || key,
    questions: formatNumber(value)
  }))
})

onMounted(() => {
  loadTemplate()
})

async function loadTemplate() {
  const id = String(route.params.id)
  if (!id) {
    goBack()
    return
  }
  loading.value = true
  try {
    const result = await api.getExamTemplate(id)
    if (!result) {
      showToast(t('admin.examTemplates.preview.notFound', 'Exam template not found.'), 'error')
      goBack()
      return
    }
    template.value = result
  } catch (error) {
    console.error('Falha ao carregar template de exame', error)
    showToast(t('admin.examTemplates.preview.genericError', 'Could not load the exam template.'), 'error')
    goBack()
  } finally {
    loading.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-templates' })
}

function goToEdit() {
  const id = String(route.params.id)
  if (!id) {
    return
  }
  router.push({ name: 'admin-templates-edit', params: { id } })
}

function formatNumber(value) {
  const numeric = Number(value)
  if (!Number.isFinite(numeric)) {
    return '0'
  }
  return numeric.toLocaleString()
}

function calculateWeight(value) {
  const total = Number(template.value?.totalQuestions) || 0
  const numeric = Number(value)
  if (!total || !Number.isFinite(numeric)) {
    return '0%'
  }
  return `${((numeric / total) * 100).toFixed(1)}%`
}

function formatDuration(value) {
  const numeric = Number(value)
  if (!Number.isFinite(numeric) || numeric <= 0) {
    return '—'
  }
  return `${numeric.toLocaleString()} ${t('admin.examTemplates.labels.minutes', 'min')}`
}

function formatAttempts(value) {
  const numeric = Number(value)
  if (!Number.isFinite(numeric) || numeric <= 0) {
    return t('admin.examTemplates.labels.unlimited', 'Unlimited')
  }
  return `${numeric.toLocaleString()} ${t('admin.examTemplates.labels.attempts', 'attempts')}`
}

function formatNegative(value) {
  const numeric = Number(value)
  if (!Number.isFinite(numeric) || numeric <= 0) {
    return t('admin.examTemplates.preview.noPenalty', 'No penalty')
  }
  return `-${numeric}`
}

function formatDate(value) {
  if (!value) {
    return t('admin.examTemplates.preview.noInfo', 'Not available')
  }
  const parsed = toDayjs(value)
  if (!parsed) {
    return t('admin.examTemplates.preview.noInfo', 'Not available')
  }
  return Intl.DateTimeFormat(undefined, {
    year: 'numeric',
    month: 'short',
    day: 'numeric',
    hour: '2-digit',
    minute: '2-digit'
  }).format(parsed.toDate())
}
</script>
