<template>
  <div class="min-h-screen bg-gray-50 py-12">
    <div class="max-w-7xl mx-auto px-4">
      <!-- Header -->
      <div class="mb-8 space-y-4">
        <div>
          <h1 class="text-3xl font-bold text-gray-900">{{ t('elearning.courses.title') }}</h1>
          <p class="text-gray-600 mt-2">
            {{ t('elearning.courses.subtitle.part1') }}
            <strong>{{ t('elearning.courses.subtitle.highlight') }}</strong>
            {{ t('elearning.courses.subtitle.part2') }}
          </p>
        </div>

        <div class="flex items-start gap-3 bg-blue-50 border border-blue-100 rounded-lg p-4 text-sm text-blue-900">
          <InformationCircleIcon class="h-5 w-5 mt-0.5 text-blue-500" />
          <div class="space-y-1">
            <p>
              {{ t('elearning.courses.info.checkApplications') }}
            </p>
            <p class="text-blue-700">
              {{ t('elearning.courses.info.noCoursesYet') }}
            </p>
          </div>
        </div>
      </div>

      <!-- Loading State with Skeleton -->
      <div v-if="loading" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div v-for="i in 6" :key="i" class="bg-white rounded-lg shadow-md overflow-hidden">
          <div class="w-full h-48 bg-gray-200 animate-pulse"></div>
          <div class="p-5 space-y-3">
            <div class="h-4 bg-gray-200 rounded w-3/4 animate-pulse"></div>
            <div class="h-3 bg-gray-200 rounded w-full animate-pulse"></div>
            <div class="h-3 bg-gray-200 rounded w-2/3 animate-pulse"></div>
            <div class="pt-2 border-t border-gray-200">
              <div class="h-3 bg-gray-200 rounded w-full animate-pulse"></div>
            </div>
          </div>
        </div>
      </div>

      <!-- Empty State -->
      <div v-else-if="courses.length === 0" class="text-center py-12 max-w-2xl mx-auto">
        <BookOpenIcon class="h-16 w-16 mx-auto text-gray-400 mb-4" />
        <h3 class="text-xl font-semibold text-gray-900 mb-3">{{ t('elearning.courses.empty.title') }}</h3>
        <p class="text-gray-600">
          {{ t('elearning.courses.empty.description') }}
        </p>
        <p class="text-gray-500 mt-4">
          {{ t('elearning.courses.empty.help') }}
        </p>
      </div>

      <!-- Courses Grid -->
      <div v-else class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        <div
          v-for="course in courses"
          :key="course.id"
          @click="selectCourse(course.id)"
          class="bg-white rounded-lg shadow-md hover:shadow-xl transition-shadow cursor-pointer overflow-hidden"
        >
          <!-- Thumbnail -->
          <div class="relative w-full h-48 bg-gray-200 overflow-hidden">
            <img
              v-if="course.thumbnailUrl"
              :src="course.thumbnailUrl"
              :alt="course.title"
              class="w-full h-full object-cover hover:scale-105 transition-transform"
            />
            <div v-else class="w-full h-full flex items-center justify-center bg-gradient-to-br from-blue-500 to-blue-600">
              <BookOpenIcon class="h-12 w-12 text-white" />
            </div>

            <!-- Progress Badge (top-right) -->
            <div class="absolute top-3 right-3 bg-white rounded-full px-3 py-1 flex items-center gap-1 shadow-md">
              <span class="text-sm font-bold text-blue-600">{{ course.progressPercent || 0 }}%</span>
            </div>

            <!-- Status Badge (top-left) -->
            <div v-if="course.status" class="absolute top-3 left-3">
              <span
                :class="[
                  'px-3 py-1 rounded-full text-xs font-semibold text-white',
                  course.status === 'COMPLETED' ? 'bg-green-500' :
                  course.status === 'IN_PROGRESS' ? 'bg-blue-500' :
                  'bg-gray-500'
                ]"
              >
                {{ formatStatus(course.status) }}
              </span>
            </div>
          </div>

          <!-- Content -->
          <div class="p-5">
            <!-- Title -->
            <h3 class="text-lg font-bold text-gray-900 mb-2 line-clamp-2">{{ course.title }}</h3>

            <!-- Certification Name (if available) -->
            <div v-if="course.certificationTitle" class="mb-3">
              <p class="text-sm text-gray-600">
                <span class="font-semibold">{{ t('elearning.courses.metadata.certification') }}:</span> {{ course.certificationTitle }}
              </p>
            </div>

            <!-- Progress Bar -->
            <div class="mb-3">
              <div class="flex justify-between items-center mb-1">
                <span class="text-xs text-gray-600 font-medium">{{ t('elearning.courses.metadata.progress') }}</span>
                <span class="text-xs font-bold text-gray-900">{{ course.completedLessons || 0 }}/{{ course.totalLessons || 0 }}</span>
              </div>
              <div class="w-full bg-gray-200 rounded-full h-2 overflow-hidden">
                <div
                  :style="{ width: (course.progressPercent || 0) + '%' }"
                  :class="[
                    'h-full transition-all duration-300',
                    course.progressPercent === 100 ? 'bg-green-500' : 'bg-blue-500'
                  ]"
                ></div>
              </div>
            </div>

            <!-- Metadata -->
            <div class="flex justify-between items-center text-xs text-gray-500 pt-2 border-t border-gray-200">
              <span class="inline-flex items-center gap-1">
                <RectangleStackIcon class="h-4 w-4" />
                {{ t('elearning.courses.metadata.lessons', { count: course.totalLessons || 0 }) }}
              </span>
              <span class="inline-flex items-center gap-1">
                <CalendarDaysIcon class="h-4 w-4" />
                {{ formatLastAccessed(course.lastAccessedAt) }}
              </span>
            </div>

            <!-- CTA Button -->
            <button
              class="mt-4 w-full bg-blue-600 hover:bg-blue-700 text-white font-semibold py-2 px-4 rounded-lg transition-colors inline-flex items-center justify-center gap-2"
            >
              {{ course.progressPercent > 0 ? t('elearning.courses.actions.continue') : t('elearning.courses.actions.start') }}
              <ChevronRightIcon class="h-5 w-5" />
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { BookOpenIcon, InformationCircleIcon, RectangleStackIcon, CalendarDaysIcon, ChevronRightIcon } from '@heroicons/vue/24/outline';
import { useElearningLearnerStore } from '../../stores/elearningLearner';
import { useI18n } from 'vue-i18n';
import { toDayjs } from '@/utils/temporal';

const router = useRouter();
const elearningStore = useElearningLearnerStore();
const { t, locale } = useI18n();

const courses = ref([]);
const loading = ref(false);

onMounted(async () => {
  await fetchCourses();
});

const fetchCourses = async () => {
  loading.value = true;
  try {
    const result = await elearningStore.fetchCourses();
    courses.value = Array.isArray(result) ? result : [];
  } catch (error) {
    console.error('Erro ao carregar cursos:', error);
    courses.value = [];
  } finally {
    loading.value = false;
  }
};

const selectCourse = (courseId) => {
  router.push({
    name: 'elearning-detail',
    params: { courseId }
  });
};

const formatStatus = (status) => {
  const statusMap = {
    'COMPLETED': t('elearning.status.completed'),
    'IN_PROGRESS': t('elearning.status.inProgress'),
    'NOT_STARTED': t('elearning.status.notStarted')
  };
  return statusMap[status] || status;
};

const formatLastAccessed = (isoDate) => {
  if (!isoDate) {
    return t('elearning.courses.metadata.neverAccessed');
  }

  const parsedDate = toDayjs(isoDate);
  if (!parsedDate) {
    return t('elearning.courses.metadata.neverAccessed');
  }

  const formatter = new Intl.DateTimeFormat(locale.value || 'en', { dateStyle: 'medium' });
  return t('elearning.courses.metadata.lastAccessed', { date: formatter.format(parsedDate.toDate()) });
};
</script>
