<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card border-none bg-gradient-to-r from-sky-200/40 via-sky-100/40 to-transparent shadow-xl">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-3">
          <span class="inline-flex items-center gap-2 rounded-full bg-white/90 px-3 py-1.5 text-sm font-medium text-sky-600 shadow-sm">
            <EyeIcon class="h-4 w-4" />
            {{ t('admin.questions.preview.badge', 'Review mode') }}
          </span>
          <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
            <DocumentMagnifyingGlassIcon class="h-9 w-9 text-sky-600" />
            {{ t('admin.questions.preview.title', 'Question preview') }}
          </h1>
          <p class="max-w-3xl text-base text-gray-600 dark:text-gray-300">
            {{ t('admin.questions.preview.subtitle', 'Inspect the current version, validate metadata and share feedback with the exam design team.') }}
          </p>
        </div>
        <div class="flex flex-wrap items-center gap-3">
          <ActionButton
            :text="t('admin.questions.preview.edit', 'Edit question')"
            variant="outline"
            size="sm"
            :left-icon="PencilSquareIcon"
            :disabled="!question"
            @click="openEdit"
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
        <div class="h-6 w-3/4 rounded bg-slate-200 dark:bg-slate-700" />
        <div class="h-4 w-full rounded bg-slate-200 dark:bg-slate-700" />
        <div class="h-4 w-2/3 rounded bg-slate-200 dark:bg-slate-700" />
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

    <section v-else class="space-y-6">
      <article class="card p-8 space-y-6">
        <header class="space-y-3">
          <div class="flex flex-wrap items-center gap-3 text-sm text-gray-500 dark:text-gray-400">
            <span class="inline-flex items-center gap-1 rounded-full bg-slate-100 px-3 py-1 font-medium text-slate-600 dark:bg-slate-800 dark:text-slate-300">
              <AcademicCapIcon class="h-4 w-4" />
              {{ question.certificationTitle || t('admin.questions.preview.unknownCertification', 'Unknown certification') }}
            </span>
            <span class="inline-flex items-center gap-1 rounded-full bg-slate-100 px-3 py-1 font-medium text-slate-600 dark:bg-slate-800 dark:text-slate-300">
              <TagIcon class="h-4 w-4" />
              {{ domainLabel }} · {{ difficultyLabel }} · {{ typeLabel }}
            </span>
            <span class="inline-flex items-center gap-1 rounded-full px-3 py-1 font-medium"
              :class="question.active ? 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-300' : 'bg-amber-100 text-amber-700 dark:bg-amber-900/40 dark:text-amber-200'">
              <BoltIcon class="h-4 w-4" />
              {{ question.active ? t('admin.questions.preview.statusActive', 'Active') : t('admin.questions.preview.statusInactive', 'Inactive') }}
            </span>
          </div>
          <h2 class="text-2xl font-semibold text-gray-900 dark:text-white">
            {{ question.content }}
          </h2>
        </header>
        <p v-if="question.explanation" class="rounded-xl bg-slate-50 p-4 text-sm text-slate-600 dark:bg-slate-800 dark:text-slate-300">
          {{ question.explanation }}
        </p>
      </article>

      <section class="grid gap-6 md:grid-cols-2">
        <div class="card space-y-4 p-6">
          <h3 class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
            <SquaresPlusIcon class="h-6 w-6 text-brand-primary" />
            {{ t('admin.questions.preview.optionsTitle', 'Answer options') }}
          </h3>
          <ul class="space-y-3">
            <li
              v-for="(option, index) in question.options"
              :key="`preview-option-${index}`"
              class="rounded-xl border px-4 py-3 text-sm"
              :class="option.correct ? 'border-emerald-200 bg-emerald-50 text-emerald-700 dark:border-emerald-900/40 dark:bg-emerald-900/20 dark:text-emerald-200' : 'border-slate-200 bg-white text-slate-700 dark:border-slate-800 dark:bg-slate-900/40 dark:text-slate-200'"
            >
              <div class="flex items-start justify-between gap-3">
                <p class="font-medium">
                  <span class="mr-2 inline-flex h-6 w-6 items-center justify-center rounded-full bg-slate-100 font-semibold text-slate-600 dark:bg-slate-800 dark:text-slate-200">
                    {{ String.fromCharCode(65 + index) }}
                  </span>
                  {{ option.text }}
                </p>
                <span v-if="option.correct" class="inline-flex items-center gap-1 rounded-full bg-emerald-100 px-2.5 py-1 text-xs font-semibold text-emerald-700 dark:bg-emerald-900/40 dark:text-emerald-200">
                  <CheckCircleIcon class="h-4 w-4" />
                  {{ t('admin.questions.preview.correct', 'Correct') }}
                </span>
              </div>
              <p v-if="option.explanation" class="mt-2 text-xs text-slate-500 dark:text-slate-300">
                {{ option.explanation }}
              </p>
            </li>
          </ul>
        </div>

        <div class="card space-y-4 p-6">
          <h3 class="flex items-center gap-2 text-lg font-semibold text-gray-900 dark:text-white">
            <ChartBarIcon class="h-6 w-6 text-brand-primary" />
            {{ t('admin.questions.preview.metricsTitle', 'Question metrics') }}
          </h3>
          <dl class="grid gap-4">
            <div class="flex items-center justify-between rounded-xl bg-slate-50 p-4 dark:bg-slate-800">
              <dt class="text-sm text-slate-600 dark:text-slate-300">{{ t('admin.questions.preview.domain', 'Domain') }}</dt>
              <dd class="text-sm font-semibold text-slate-900 dark:text-white">{{ domainLabel }}</dd>
            </div>
            <div class="flex items-center justify-between rounded-xl bg-slate-50 p-4 dark:bg-slate-800">
              <dt class="text-sm text-slate-600 dark:text-slate-300">{{ t('admin.questions.preview.difficulty', 'Difficulty') }}</dt>
              <dd class="text-sm font-semibold text-slate-900 dark:text-white">{{ difficultyLabel }}</dd>
            </div>
          </dl>
          <div v-if="question.tags && question.tags.length" class="space-y-2">
            <p class="text-sm font-semibold text-gray-900 dark:text-white">{{ t('admin.questions.preview.tags', 'Tags') }}</p>
            <div class="flex flex-wrap gap-2">
              <span
                v-for="tag in question.tags"
                :key="`tag-${tag}`"
                class="inline-flex items-center gap-1 rounded-full bg-slate-100 px-3 py-1 text-xs font-medium text-slate-700 dark:bg-slate-800 dark:text-slate-200"
              >
                <TagIcon class="h-3.5 w-3.5" />
                {{ tag }}
              </span>
            </div>
          </div>
        </div>
      </section>
    </section>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import ActionButton from '@/components/ActionButton.vue'
import api from '@/services/api'
import { useEnumMaps } from '@/services/enumsCache'
import { EyeIcon, DocumentMagnifyingGlassIcon, PencilSquareIcon, ArrowLeftIcon, AcademicCapIcon, TagIcon, BoltIcon, SquaresPlusIcon, ChartBarIcon, CheckCircleIcon } from '@heroicons/vue/24/outline'

const route = useRoute()
const router = useRouter()
const { t } = useI18n()
const { domainMap, difficultyMap, typeMap } = useEnumMaps()

const question = ref(null)
const loading = ref(true)
const error = ref('')

const domainLabel = computed(() => {
  const key = question.value?.domain
  return domainMap.value?.[key] || key || t('admin.questions.preview.unknownDomain', 'Unknown domain')
})
const difficultyLabel = computed(() => {
  const key = question.value?.difficulty
  return difficultyMap.value?.[key] || key || t('admin.questions.preview.unknownDifficulty', 'Unknown difficulty')
})
const typeLabel = computed(() => {
  const key = question.value?.type
  return typeMap.value?.[key] || key || t('admin.questions.preview.unknownType', 'Unknown type')
})

async function loadQuestion() {
  loading.value = true
  error.value = ''
  try {
    const data = await api.adminGetQuestion(route.params.id)
    question.value = data
  } catch (err) {
    console.error('Failed to load question', err)
    error.value = err?.response?.data?.message || t('admin.questions.preview.loadFailed', 'Unable to load this question right now.')
  } finally {
    loading.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-questions' })
}

function openEdit() {
  if (!question.value) {
    return
  }
  router.push({ name: 'admin-questions-edit', params: { id: question.value.id } })
}

onMounted(loadQuestion)
</script>
