<template>
  <div class="min-h-screen bg-slate-50">
    <div v-if="loading" class="min-h-screen px-4 sm:px-6 lg:px-8 py-10">
      <div class="max-w-7xl mx-auto grid grid-cols-1 lg:grid-cols-[minmax(0,1.6fr)_minmax(280px,0.9fr)] gap-8">
        <div class="space-y-6">
          <div class="h-72 sm:h-80 rounded-2xl bg-slate-200 animate-pulse"></div>
          <div class="space-y-4">
            <div class="h-6 w-2/3 bg-slate-200 rounded animate-pulse"></div>
            <div class="h-4 w-3/4 bg-slate-200 rounded animate-pulse"></div>
            <div class="h-32 rounded-2xl bg-slate-200 animate-pulse"></div>
            <div class="h-48 rounded-2xl bg-slate-200 animate-pulse"></div>
          </div>
        </div>
        <div class="space-y-4">
          <div class="h-44 rounded-2xl bg-slate-200 animate-pulse"></div>
          <div class="h-36 rounded-2xl bg-slate-200 animate-pulse"></div>
          <div class="space-y-3">
            <div class="h-5 w-1/3 bg-slate-200 rounded animate-pulse"></div>
            <div class="space-y-2">
              <div class="h-16 rounded-xl bg-slate-200 animate-pulse"></div>
              <div class="h-16 rounded-xl bg-slate-200 animate-pulse"></div>
              <div class="h-16 rounded-xl bg-slate-200 animate-pulse"></div>
              <div class="h-16 rounded-xl bg-slate-200 animate-pulse"></div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div v-else-if="!course" class="min-h-screen flex items-center justify-center px-6">
      <div class="bg-white shadow-lg rounded-2xl p-10 text-center space-y-4 max-w-md">
        <ExclamationCircleIcon class="h-14 w-14 mx-auto text-red-500" />
        <h2 class="text-2xl font-semibold text-gray-900">
          {{ t('elearning.courseDetail.notFound.title', 'Curso indisponível') }}
        </h2>
        <p class="text-gray-600 text-sm">
          {{ t('elearning.courseDetail.notFound.description', 'Não encontrámos os detalhes deste curso ou já não está disponível para si.') }}
        </p>
        <ActionButton
          variant="primary"
          size="md"
          :left-icon="ArrowLeftIcon"
          :text="t('elearning.courseDetail.actions.backToCourses', 'Ver outros cursos')"
          @click="goBack"
        />
      </div>
    </div>

    <div v-else class="py-12">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="grid grid-cols-1 lg:grid-cols-[minmax(0,1.6fr)_minmax(280px,0.9fr)] gap-8">
          <section class="space-y-6">
            <!-- Current Lesson Content -->
            <div ref="lessonContentRef" class="bg-white rounded-2xl shadow-sm border border-slate-100 overflow-hidden">
              <div v-if="!currentLesson" class="p-10 text-center space-y-3">
                <DocumentIcon class="h-10 w-10 mx-auto text-slate-400" />
                <h3 class="text-lg font-semibold text-slate-900">
                  {{ t('elearning.courseDetail.noLessonSelected.title', 'Selecione uma lição para começar') }}
                </h3>
                <p class="text-sm text-slate-600">
                  {{ t('elearning.courseDetail.noLessonSelected.description', 'Escolha uma lição da lista ao lado para ver o conteúdo e acompanhar o progresso.') }}
                </p>
              </div>

              <template v-else>
                <header class="px-6 py-5 border-b border-slate-100 bg-slate-50/60">
                  <div class="flex flex-wrap items-start gap-4 justify-between">
                    <div class="space-y-1">
                      <p class="text-xs uppercase tracking-wide text-slate-500">{{ currentModule?.title }}</p>
                      <h2 class="text-xl font-semibold text-slate-900 flex items-center gap-2">
                        <component :is="lessonTypeIcon(currentLesson.lessonType)" class="h-5 w-5 text-blue-500" />
                        <span>{{ currentLesson.title }}</span>
                      </h2>
                      <p v-if="currentLesson.description" class="text-sm text-slate-600 max-w-3xl">
                        {{ currentLesson.description }}
                      </p>
                    </div>
                    <div class="flex flex-col items-end gap-2">
                      <span
                        v-if="currentLesson.required"
                        class="inline-flex items-center gap-1 rounded-full bg-amber-100 text-amber-700 text-xs font-medium px-3 py-1"
                      >
                        <StarIcon class="h-4 w-4" />
                        {{ t('elearning.courseDetail.lesson.required', 'Obrigatória') }}
                      </span>
                      <span
                        v-if="isVideoLesson"
                        class="inline-flex items-center gap-1 text-xs text-slate-500"
                      >
                        <ClockIcon class="h-4 w-4" />
                        {{ currentLessonDuration }}
                      </span>
                    </div>
                  </div>
                </header>

                <div class="p-6 space-y-6">
                  <div v-if="isVideoLesson" class="rounded-xl overflow-hidden border border-slate-200">
                    <VideoPlayer
                      v-if="currentLesson.contentUrl"
                      :key="currentLesson.id"
                      :video-url="currentLesson.contentUrl"
                      :lesson-id="currentLesson.id"
                      :video-duration-seconds="currentLesson.durationSeconds || null"
                      :mime-type="currentLesson.videoMimeType || 'video/mp4'"
                      :auto-report="true"
                      :autoplay="true"
                      @progress-updated="handleVideoProgress"
                      @completed="handleVideoCompleted"
                      @error="handleVideoError"
                    />
                    <div v-else class="p-6 text-center text-sm text-slate-600">
                      {{ t('elearning.courseDetail.lesson.noVideoUrl', 'Não foi possível carregar o vídeo desta lição.') }}
                    </div>
                  </div>

                  <ElearningLessonContent
                    v-else
                    :lesson="currentLesson"
                  />

                  <section class="space-y-6">
                    <div
                      v-if="isVideoLesson"
                      class="mt-6 rounded-xl border border-slate-200 bg-slate-50/60 px-6 py-5 space-y-4"
                    >
                      <h3 class="text-sm font-semibold text-slate-800 mb-2 flex items-center gap-2">
                        <InformationCircleIcon class="h-5 w-5 text-blue-500" />
                        {{ t('elearning.courseDetail.lesson.details', 'Detalhes da lição') }}
                      </h3>
                      <div class="grid grid-cols-1 md:grid-cols-3 gap-3 text-xs text-slate-600">
                        <div class="rounded-lg bg-white px-3 py-2 border border-slate-200">
                          <p class="font-semibold text-slate-700">{{ t('elearning.courseDetail.lesson.progress', 'Progresso') }}</p>
                          <p class="text-sm text-slate-900 font-medium">{{ currentLesson.progress?.progressPercent ?? 0 }}%</p>
                        </div>
                        <div class="rounded-lg bg-white px-3 py-2 border border-slate-200">
                          <p class="font-semibold text-slate-700">{{ t('elearning.courseDetail.lesson.timeSpent', 'Tempo gasto') }}</p>
                          <p class="text-sm text-slate-900 font-medium">{{ currentLesson.progress?.timeSpentSeconds ? formatSeconds(currentLesson.progress.timeSpentSeconds) : t('elearning.courseDetail.lesson.noDuration', 'Sem duração') }}</p>
                        </div>
                        <div class="rounded-lg bg-white px-3 py-2 border border-slate-200">
                          <p class="font-semibold text-slate-700">{{ t('elearning.courseDetail.lesson.status', 'Estado') }}</p>
                          <p class="text-sm flex items-center gap-2" :class="isLessonCompleted(currentLesson) ? 'text-emerald-600' : 'text-slate-600'">
                            <CheckCircleIcon v-if="isLessonCompleted(currentLesson)" class="h-4 w-4" />
                            {{ isLessonCompleted(currentLesson) ? t('elearning.courseDetail.lesson.completed', 'Concluída') : t('elearning.courseDetail.lesson.inProgress', 'Em progresso') }}
                          </p>
                        </div>
                      </div>
                    </div>

                    <div
                      v-if="isVideoLesson"
                      class="rounded-xl border border-slate-200 p-5 bg-white"
                    >
                      <h3 class="text-sm font-semibold text-slate-800 mb-2 flex items-center gap-2">
                        <PencilSquareIcon class="h-5 w-5 text-blue-500" />
                        {{ t('elearning.courseDetail.lesson.notes', 'As minhas notas') }}
                      </h3>
                      <ElearningLessonNotes
                        :lesson="currentLesson"
                        :is-saving="isSavingNotes"
                        @save-note="handleSaveNote"
                        @delete-note="handleDeleteNote"
                      />
                    </div>

                    <div class="rounded-xl border border-slate-200 p-5 bg-slate-50/60 text-xs text-slate-600 space-y-2">
                      <p class="font-semibold text-slate-700 uppercase tracking-wide">{{ t('elearning.courseDetail.lesson.tips', 'Dicas') }}</p>
                      <ul class="space-y-1 list-disc list-inside">
                        <li>{{ t('elearning.courseDetail.lesson.tipReview', 'Pode rever lições já concluídas sempre que precisar.') }}</li>
                        <li>{{ t('elearning.courseDetail.lesson.tipProgress', 'O progresso é guardado automaticamente enquanto vê os conteúdos.') }}</li>
                        <li v-if="course?.sequential">
                          {{ t('elearning.courseDetail.lesson.tipSequential', 'Complete cada lição para desbloquear a seguinte.') }}
                        </li>
                      </ul>
                    </div>
                  </section>
                </div>
              </template>
            </div>
          </section>

          <!-- Sidebar -->
          <aside class="space-y-6 lg:sticky lg:top-28 h-fit">
            <div class="rounded-2xl overflow-hidden shadow-sm text-white">
              <div class="bg-gradient-to-br from-blue-600 via-blue-500 to-indigo-500 p-6 space-y-4">
                <div class="space-y-2">
                  <p v-if="course.certificationTitle" class="text-xs uppercase tracking-[0.3em] text-white/80">
                    {{ course.certificationTitle }}
                  </p>
                  <h2 class="text-2xl font-bold leading-tight flex items-center gap-2">
                    <BookOpenIcon class="h-7 w-7 text-white/80" />
                    <span>{{ course.title }}</span>
                  </h2>
                  <p v-if="course.description" class="text-sm text-white/80">
                    {{ course.description }}
                  </p>
                </div>

                <div class="flex flex-wrap gap-2 text-xs font-semibold uppercase tracking-wide">
                  <span class="inline-flex items-center gap-1 rounded-full bg-white/15 px-3 py-1">
                    <AcademicCapIcon class="h-4 w-4" />
                    {{ t('elearning.courseDetail.summary.overallCompletion', 'Concluído') }} {{ courseProgress }}%
                  </span>
                  <span
                    v-if="course?.sequential"
                    class="inline-flex items-center gap-1 rounded-full bg-white/20 px-3 py-1"
                  >
                    <ArrowPathIcon class="h-4 w-4" />
                    {{ t('elearning.courseDetail.badges.sequential', 'Aprendizagem sequencial') }}
                  </span>
                </div>
              </div>
            </div>

            <div class="bg-white rounded-2xl shadow-sm border border-slate-100 p-5 space-y-4">
              <h3 class="text-sm font-semibold text-slate-900">
                {{ t('elearning.courseDetail.summary.title', 'Resumo do curso') }}
              </h3>
              <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
                <div class="rounded-xl border border-slate-200 bg-slate-50/70 px-4 py-3 space-y-1">
                  <p class="text-xs uppercase tracking-wide text-slate-500">
                    {{ t('elearning.courseDetail.summary.completedLessons', 'Lições concluídas') }}
                  </p>
                  <p class="text-xl font-semibold text-slate-900">{{ completedLessons }} / {{ totalLessons }}</p>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50/70 px-4 py-3 space-y-1">
                  <p class="text-xs uppercase tracking-wide text-slate-500">
                    {{ t('elearning.courseDetail.summary.totalDuration', 'Duração total estimada') }}
                  </p>
                  <p class="text-xl font-semibold text-slate-900">{{ formattedTotalDuration }}</p>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50/70 px-4 py-3 space-y-1">
                  <p class="text-xs uppercase tracking-wide text-slate-500">
                    {{ t('elearning.courseDetail.summary.lastAccess', 'Último acesso') }}
                  </p>
                  <p class="text-sm font-medium text-slate-900">{{ formattedLastAccess }}</p>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50/70 px-4 py-3 space-y-1">
                  <p class="text-xs uppercase tracking-wide text-slate-500">
                    {{ t('elearning.courseDetail.summary.requiredLessons', 'Obrigatórias concluídas') }}
                  </p>
                  <p class="text-xl font-semibold text-slate-900">{{ completedRequiredLessons }} / {{ totalRequiredLessons }}</p>
                </div>
              </div>
            </div>

            <div class="bg-white rounded-2xl shadow-sm border border-slate-100">
              <header class="px-5 py-4 border-b border-slate-100 flex items-center justify-between">
                <div>
                  <h3 class="text-sm font-semibold text-slate-900">{{ t('elearning.courseDetail.structure.title', 'Estrutura do curso') }}</h3>
                  <p class="text-xs text-slate-500">
                    {{ t('elearning.courseDetail.structure.subtitle', 'Acompanhe o seu progresso em cada lição') }}
                  </p>
                </div>
                <span class="text-xs font-semibold text-blue-600">
                  {{ courseProgress }}%
                </span>
              </header>

              <div class="max-h-[70vh] overflow-y-auto px-4 py-4 space-y-5">
                <div
                  v-for="module in modules"
                  :key="module.id"
                  class="space-y-3"
                >
                  <div class="flex items-start justify-between gap-3">
                    <div>
                      <p class="text-xs uppercase tracking-wide text-slate-500">{{ module.title }}</p>
                      <p v-if="module.description" class="text-xs text-slate-400">
                        {{ module.description }}
                      </p>
                    </div>
                    <span class="text-xs font-medium text-slate-400">{{ module.lessons?.length || 0 }} {{ t('elearning.courseDetail.structure.lessons', 'lições') }}</span>
                  </div>

                  <ul class="space-y-2">
                    <li
                      v-for="lesson in module.lessons"
                      :key="lesson.id"
                    >
                      <button
                        type="button"
                        class="w-full text-left rounded-xl border transition flex items-start gap-3 px-3 py-3"
                        :class="lessonButtonClass(lesson)"
                        @click="selectLesson(lesson)"
                      >
                        <span class="mt-0.5">
                          <template v-if="lesson.lessonType === 'VIDEO' && lesson.thumbnailUrl">
                            <img :src="lesson.thumbnailUrl" :alt="lesson.title" class="h-10 w-10 rounded-lg object-cover border border-slate-200" />
                          </template>
                          <span
                            v-else
                            class="flex items-center justify-center h-10 w-10 rounded-lg"
                            :class="lessonThumbnailClass(lesson)"
                          >
                            <component :is="lessonTypeIcon(lesson.lessonType)" class="h-5 w-5" />
                          </span>
                        </span>
                        <span class="flex-1 min-w-0 space-y-1">
                          <span class="flex items-center gap-2">
                            <span class="font-medium text-sm truncate" :class="lessonTitleClass(lesson)">
                              {{ lesson.title }}
                            </span>
                            <CheckCircleIcon
                              v-if="isLessonCompleted(lesson)"
                              class="h-4 w-4 text-emerald-500 flex-shrink-0"
                            />
                            <LockClosedIcon
                              v-else-if="isLessonLocked(lesson.id)"
                              class="h-4 w-4 text-slate-400 flex-shrink-0"
                            />
                          </span>
                          <div class="flex flex-wrap items-center gap-3 text-xs text-slate-500">
                            <span
                              v-if="lesson.lessonType === 'VIDEO'"
                              class="inline-flex items-center gap-1"
                            >
                              <ClockIcon class="h-4 w-4" />
                              {{ lessonDuration(lesson) }}
                            </span>
                            <span
                              v-else-if="isLessonCompleted(lesson)"
                              class="inline-flex items-center gap-1 text-emerald-600"
                            >
                              <CheckCircleIcon class="h-4 w-4" />
                              {{ t('elearning.courseDetail.lesson.completed', 'Concluída') }}
                            </span>
                            <span v-if="lesson.progress?.progressPercent" class="inline-flex items-center gap-1">
                              <SparklesIcon class="h-4 w-4 text-blue-400" />
                              {{ lesson.progress.progressPercent }}%
                            </span>
                            <span v-if="lesson.required" class="inline-flex items-center gap-1 text-amber-600">
                              <StarIcon class="h-4 w-4" />
                              {{ t('elearning.courseDetail.lesson.requiredShort', 'Obrigatória') }}
                            </span>
                          </div>
                        </span>
                      </button>
                    </li>
                  </ul>
                </div>
              </div>
            </div>

            <div class="bg-blue-50 border border-blue-100 rounded-2xl p-5 text-sm text-blue-900 space-y-3">
              <div class="flex items-start gap-3">
                <ChatBubbleLeftRightIcon class="h-6 w-6 text-blue-500 mt-0.5" />
                <div class="space-y-1">
                  <p class="font-semibold">
                    {{ t('elearning.courseDetail.support.title', 'Precisa de ajuda?') }}
                  </p>
                  <p>
                    {{ t('elearning.courseDetail.support.description', 'Entre em contacto com a equipa de suporte ou consulte o manual do curso para esclarecer dúvidas.') }}
                  </p>
                </div>
              </div>
            </div>
          </aside>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, ref, watch, onMounted, nextTick } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { storeToRefs } from 'pinia'
import dayjs from 'dayjs'
import {
  AcademicCapIcon,
  ArrowLeftIcon,
  ArrowPathIcon,
  BookOpenIcon,
  ChatBubbleLeftRightIcon,
  CheckCircleIcon,
  ClockIcon,
  DocumentIcon,
  ExclamationCircleIcon,
  InformationCircleIcon,
  LockClosedIcon,
  PencilSquareIcon,
  PhotoIcon,
  PlayIcon,
  SparklesIcon,
  StarIcon
} from '@heroicons/vue/24/outline'
import ActionButton from '@/components/ActionButton.vue'
import VideoPlayer from '@/components/elearning/VideoPlayer.vue'
import ElearningLessonContent from '@/components/elearning/ElearningLessonContent.vue'
import ElearningLessonNotes from '@/components/elearning/ElearningLessonNotes.vue'
import { useElearningLearnerStore } from '@/stores/elearningLearner'
import { formatSeconds } from '@/utils/time'
import { useToast } from '@/composables/useToast'
import { toDayjs } from '@/utils/temporal'

const route = useRoute()
const router = useRouter()
const { t, locale } = useI18n()
const { showToast } = useToast()

const learnerStore = useElearningLearnerStore()
const { courseDetail, loadingCourseDetail, savingLessonNotes } = storeToRefs(learnerStore)

const activeLessonId = ref(null)
const isSyncingRoute = ref(false)
const lessonContentRef = ref(null)
const autoCompletingLessons = new Set()

const loading = computed(() => loadingCourseDetail.value)
const course = computed(() => courseDetail.value)
const modules = computed(() => course.value?.modules ?? [])

const flattenedLessons = computed(() => {
  return modules.value.flatMap((module, moduleIndex) =>
    (module.lessons ?? []).map((lesson, lessonIndex) => ({ module, lesson, moduleIndex, lessonIndex }))
  )
})

function isLessonCompleted(lesson) {
  if (!lesson?.progress) return false
  const progress = lesson.progress
  if (progress.completed === true) return true
  if (progress.status === 'COMPLETED') return true
  if (progress.completedAt) return true
  return (progress.progressPercent ?? 0) >= 100
}

const unlockedLessonIds = computed(() => {
  const unlocked = new Set()
  if (!course.value?.sequential) {
    flattenedLessons.value.forEach(({ lesson }) => unlocked.add(lesson.id))
    return unlocked
  }

  let firstPendingFound = false
  flattenedLessons.value.forEach(({ lesson }) => {
    const completed = isLessonCompleted(lesson)
    if (completed) {
      unlocked.add(lesson.id)
      return
    }
    if (!firstPendingFound) {
      unlocked.add(lesson.id)
      firstPendingFound = true
    }
  })
  return unlocked
})

const firstAccessibleLessonId = computed(() => {
  for (const { lesson } of flattenedLessons.value) {
    if (unlockedLessonIds.value.has(lesson.id)) {
      return lesson.id
    }
  }
  return null
})

const currentLesson = computed(() => {
  const id = activeLessonId.value
  if (!id) return null
  return flattenedLessons.value.find(({ lesson }) => lesson.id === id)?.lesson ?? null
})

const currentModule = computed(() => {
  const id = activeLessonId.value
  if (!id) return null
  return flattenedLessons.value.find(({ lesson }) => lesson.id === id)?.module ?? null
})

const aggregatedLessonProgress = computed(() => {
  if (!flattenedLessons.value.length) return 0
  const totalPercent = flattenedLessons.value.reduce((sum, { lesson }) => {
    return sum + (lesson.progress?.progressPercent ?? 0)
  }, 0)
  return Math.round(totalPercent / flattenedLessons.value.length)
})

const courseProgress = computed(() => {
  const backend = course.value?.progressPercent
  const normalizedBackend = backend == null ? 0 : Math.round(backend)
  return Math.max(normalizedBackend, aggregatedLessonProgress.value)
})
const totalLessons = computed(() => course.value?.totalLessons ?? flattenedLessons.value.length)
const completedLessons = computed(() => {
  if (course.value?.completedLessons != null) return course.value.completedLessons
  return flattenedLessons.value.filter(({ lesson }) => isLessonCompleted(lesson)).length
})

const totalRequiredLessons = computed(() => flattenedLessons.value.filter(({ lesson }) => lesson.required).length)
const completedRequiredLessons = computed(() => {
  return flattenedLessons.value.filter(({ lesson }) => lesson.required && isLessonCompleted(lesson)).length
})

const totalDurationSeconds = computed(() => {
  return flattenedLessons.value.reduce((total, { lesson }) => {
    if (lesson.durationSeconds) return total + lesson.durationSeconds
    if (lesson.estimatedMinutes) return total + lesson.estimatedMinutes * 60
    return total
  }, 0)
})

const formattedTotalDuration = computed(() => {
  if (!totalDurationSeconds.value) return t('elearning.courseDetail.summary.durationUnknown', 'N/D')
  return formatSeconds(totalDurationSeconds.value)
})

const formattedLastAccess = computed(() => {
  const isoDate = course.value?.lastAccessedAt
  if (!isoDate) {
    return t('elearning.courseDetail.summary.noAccess', 'Novo')
  }
  const parsed = toDayjs(isoDate)
  if (!parsed) {
    return t('elearning.courseDetail.summary.noAccess', 'Novo')
  }
  const formatter = new Intl.DateTimeFormat(locale.value || 'pt-PT', { dateStyle: 'medium', timeStyle: 'short' })
  return formatter.format(parsed.toDate())
})

const isVideoLesson = computed(() => currentLesson.value?.lessonType === 'VIDEO')
const currentLessonDuration = computed(() => currentLesson.value ? lessonDuration(currentLesson.value) : t('elearning.courseDetail.lesson.noDuration', 'Sem duração'))

const isSavingNotes = computed(() => !!(currentLesson.value && savingLessonNotes.value?.[currentLesson.value.id]))

function lessonDuration(lesson) {
  if (lesson.durationSeconds) return formatSeconds(lesson.durationSeconds)
  if (lesson.estimatedMinutes) return t('elearning.courseDetail.lesson.minutes', '{minutes} min', { minutes: lesson.estimatedMinutes })
  return t('elearning.courseDetail.lesson.noDuration', 'Sem duração')
}

function lessonTypeIcon(type) {
  const map = {
    VIDEO: PlayIcon,
    DOCUMENT: DocumentIcon,
    IMAGE: PhotoIcon
  }
  return map[type] ?? DocumentIcon
}

function lessonIconClass(lesson) {
  return 'text-white'
}

function lessonTitleClass(lesson) {
  if (activeLessonId.value === lesson.id) return 'text-blue-600'
  if (isLessonCompleted(lesson)) return 'text-emerald-600'
  if (isLessonLocked(lesson.id)) return 'text-slate-400'
  return 'text-slate-800'
}

function lessonButtonClass(lesson) {
  const base = ['border-slate-200', 'bg-white', 'hover:border-blue-300', 'hover:bg-blue-50']
  if (activeLessonId.value === lesson.id) {
    return ['border-blue-400', 'bg-blue-50/70', 'ring-2', 'ring-blue-100']
  }
  if (isLessonLocked(lesson.id)) {
    return ['border-slate-200', 'bg-slate-50', 'cursor-not-allowed', 'opacity-75']
  }
  return base
}

function lessonThumbnailClass(lesson) {
  if (lesson.lessonType === 'VIDEO') return 'bg-blue-500 text-white'
  if (lesson.lessonType === 'DOCUMENT') return 'bg-purple-500/90 text-white'
  if (lesson.lessonType === 'IMAGE') return 'bg-emerald-500 text-white'
  return 'bg-slate-400 text-white'
}

function isLessonLocked(lessonId) {
  return !unlockedLessonIds.value.has(lessonId)
}

function ensureActiveLesson(preferRoute = true) {
  if (!flattenedLessons.value.length) {
    activeLessonId.value = null
    return
  }

  const queryLessonId = typeof route.query.lessonId === 'string' ? route.query.lessonId : null
  if (preferRoute && queryLessonId) {
    if (unlockedLessonIds.value.has(queryLessonId)) {
      activeLessonId.value = queryLessonId
      return
    }
    const existsInCourse = flattenedLessons.value.some(({ lesson }) => lesson.id === queryLessonId)
    if (existsInCourse) {
      showToast(t('elearning.courseDetail.messages.lockedLesson', 'Conclua as lições anteriores para desbloquear esta.'), 'warning')
    }
  }

  if (activeLessonId.value && unlockedLessonIds.value.has(activeLessonId.value)) {
    return
  }

  const fallback = firstAccessibleLessonId.value
  activeLessonId.value = fallback
}

function syncRouteWithLesson(lessonId) {
  const currentQueryLesson = typeof route.query.lessonId === 'string' ? route.query.lessonId : null
  if (lessonId === currentQueryLesson) return

  const nextQuery = { ...route.query }
  if (lessonId) {
    nextQuery.lessonId = lessonId
  } else {
    delete nextQuery.lessonId
  }

  isSyncingRoute.value = true
  router.replace({
    name: route.name,
    params: route.params,
    query: nextQuery
  }).finally(() => {
    isSyncingRoute.value = false
  })
}

async function loadCourseDetail(courseId) {
  if (!courseId) return
  try {
    await learnerStore.fetchCourseDetail(courseId)
  } catch (error) {
    console.error('Erro ao carregar curso:', error)
    showToast(t('elearning.courseDetail.messages.loadError', 'Não foi possível carregar o curso. Tente novamente mais tarde.'), 'error')
  }
}

function selectLesson(lesson) {
  if (isLessonLocked(lesson.id)) {
    showToast(t('elearning.courseDetail.messages.lockedLesson', 'Conclua as lições anteriores para desbloquear esta.'), 'warning')
    return
  }
  activeLessonId.value = lesson.id
}

function scrollLessonIntoView() {
  if (typeof window === 'undefined') return

  const target = lessonContentRef.value
  if (!target) return

  const rect = target.getBoundingClientRect()
  const stickyHeaderAllowance = 96 // offsets the pinned header so the player stays visible
  const offset = window.scrollY + rect.top - stickyHeaderAllowance

  window.scrollTo({
    top: offset < 0 ? 0 : offset,
    behavior: 'smooth'
  })
}

function updateLocalLessonProgress(lessonId, { progressPercent, timeSpentSeconds, markCompleted = false }) {
  const entry = flattenedLessons.value.find(({ lesson }) => lesson.id === lessonId)
  if (!entry) return
  const existing = entry.lesson.progress ?? {}
  const currentPercent = existing.progressPercent ?? 0
  const incomingPercent = progressPercent ?? currentPercent
  const nextPercent = Math.max(currentPercent, incomingPercent)

  const currentTime = existing.timeSpentSeconds ?? 0
  const incomingTime = timeSpentSeconds ?? currentTime
  const nextTime = Math.max(currentTime, incomingTime)

  const existingStatus = existing.status ?? null
  const existingCompletedAt = existing.completedAt ?? null
  const completionTriggered = markCompleted || existing.completed === true || existingStatus === 'COMPLETED' || !!existingCompletedAt || nextPercent >= 100

  let nextStatus = existingStatus
  if (nextStatus === 'COMPLETED') {
    nextStatus = 'COMPLETED'
  } else if (completionTriggered) {
    nextStatus = 'COMPLETED'
  } else if (nextPercent > 0) {
    nextStatus = 'IN_PROGRESS'
  }

  const nextCompletedAt = completionTriggered
    ? existingCompletedAt || dayjs().toISOString()
    : existingCompletedAt

  entry.lesson.progress = {
    ...existing,
    progressPercent: nextPercent,
    timeSpentSeconds: nextTime,
    status: nextStatus,
    completedAt: nextCompletedAt,
    completed: markCompleted || existing.completed || nextPercent >= 100
  }
}

function handleVideoProgress({ progressPercent, timeSpentSeconds }) {
  if (!currentLesson.value) return
  updateLocalLessonProgress(currentLesson.value.id, { progressPercent, timeSpentSeconds })
}

async function handleVideoCompleted({ timeSpentSeconds }) {
  if (!currentLesson.value || !course.value) return
  updateLocalLessonProgress(currentLesson.value.id, { progressPercent: 100, timeSpentSeconds, markCompleted: true })
  try {
    await learnerStore.refreshCourseProgress(course.value.id)
  } catch (error) {
    console.error('Erro ao atualizar progresso do curso:', error)
  }
}

function handleVideoError(message) {
  showToast(message || t('elearning.courseDetail.messages.videoError', 'Não foi possível reproduzir o vídeo desta lição.'), 'error')
}

async function handleSaveNote(content) {
  if (!currentLesson.value || !course.value) return
  try {
    const note = await learnerStore.upsertLessonNote(course.value.id, currentLesson.value.id, content)
    currentLesson.value.note = note
    showToast(t('elearning.courseDetail.messages.noteSaved', 'Nota guardada com sucesso!'), 'success')
  } catch (error) {
    console.error('Erro ao guardar nota:', error)
    showToast(t('elearning.courseDetail.messages.noteError', 'Não foi possível guardar a sua nota.'), 'error')
  }
}

async function handleDeleteNote() {
  if (!currentLesson.value || !course.value || !currentLesson.value.note?.id) return
  try {
    await learnerStore.deleteLessonNote(course.value.id, currentLesson.value.id, currentLesson.value.note.id)
    currentLesson.value.note = null
    showToast(t('elearning.courseDetail.messages.noteDeleted', 'Nota removida.'), 'success')
  } catch (error) {
    console.error('Erro ao remover nota:', error)
    showToast(t('elearning.courseDetail.messages.noteError', 'Não foi possível remover a sua nota.'), 'error')
  }
}

function goBack() {
  if (window.history.length > 1) {
    router.back()
  } else {
    router.push({ name: 'elearning' })
  }
}

async function completeLessonInstantly(lesson) {
  if (!lesson || !course.value) return
  const instantCompletionTypes = ['DOCUMENT', 'IMAGE']
  if (!instantCompletionTypes.includes(lesson.lessonType)) return
  if (isLessonCompleted(lesson)) return
  if (autoCompletingLessons.has(lesson.id)) return

  autoCompletingLessons.add(lesson.id)
  updateLocalLessonProgress(lesson.id, {
    progressPercent: 100,
    timeSpentSeconds: lesson.progress?.timeSpentSeconds ?? 0,
    markCompleted: true
  })

  try {
    await learnerStore.updateLessonProgress(course.value.id, lesson.id, {
      progressPercent: 100,
      timeSpentSeconds: lesson.progress?.timeSpentSeconds ?? 0,
      markCompleted: true
    })
    await learnerStore.refreshCourseProgress(course.value.id)
  } catch (error) {
    console.error('Erro ao concluir lição automaticamente:', error)
  } finally {
    autoCompletingLessons.delete(lesson.id)
  }
}

watch(
  () => route.params.courseId,
  (newCourseId, oldCourseId) => {
    if (newCourseId && newCourseId !== oldCourseId) {
      loadCourseDetail(newCourseId)
    }
  },
  { immediate: true }
)

watch(
  () => course.value?.id,
  () => {
    if (!course.value) return
    ensureActiveLesson(true)
  }
)

watch(
  () => route.query.lessonId,
  (lessonId, prev) => {
    if (isSyncingRoute.value) return
    if (!course.value) return
    if (lessonId === prev) return
    ensureActiveLesson(true)
  }
)

watch(
  () => activeLessonId.value,
  async (lessonId) => {
    if (!lessonId) return
    syncRouteWithLesson(lessonId)
    await nextTick()
    const lesson = currentLesson.value
    if (lesson) {
      completeLessonInstantly(lesson)
    }
    scrollLessonIntoView()
  }
)

watch(
  () => unlockedLessonIds.value,
  () => {
    ensureActiveLesson(false)
  },
  { deep: true }
)

onMounted(() => {
  if (!route.params.courseId && course.value?.id) {
    ensureActiveLesson(true)
  }
})
</script>
