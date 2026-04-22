<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <header class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
      <div class="space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <AcademicCapIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.elearning.list.title', 'E-learning catalog') }}
        </h1>
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ t('admin.elearning.list.subtitle', 'Manage courses, update their content, and publish learning paths for your teams.') }}
        </p>
      </div>
      <div class="flex items-center gap-3">
        <ActionButton
          variant="ghost"
          size="sm"
          :text="t('common.refresh', 'Refresh')"
          :left-icon="ArrowPathIcon"
          :loading="listLoading || statsLoading"
          @click="refreshAll"
        />
        <ActionButton
          variant="primary"
          size="sm"
          :text="t('admin.elearning.list.newCourse', 'New course')"
          :left-icon="PlusCircleIcon"
          @click="router.push({ name: 'admin-elearning-new' })"
        />
      </div>
    </header>

    <section class="grid gap-6 md:grid-cols-2 xl:grid-cols-4">
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.totalCourses ?? 0"
        :label="t('admin.elearning.stats.totalCourses', 'Total courses')"
        :description="t('admin.elearning.stats.totalCoursesDesc', 'All courses available across the catalog.')"
        variant="primary"
        :icon-component="BookOpenIcon"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.publishedCourses ?? 0"
        :label="t('admin.elearning.stats.publishedCourses', 'Published')"
        :description="t('admin.elearning.stats.publishedCoursesDesc', 'Currently visible to learners.')"
        variant="success"
        :icon-component="GlobeAltIcon"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.archivedCourses ?? 0"
        :label="t('admin.elearning.stats.archivedCourses', 'Archived')"
        :description="t('admin.elearning.stats.archivedCoursesDesc', 'Retained for governance only.')"
        variant="warning"
        :icon-component="ArchiveBoxIcon"
      />
      <component
        :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.totalLearners ?? 0"
        :label="t('admin.elearning.stats.learners', 'Learners enrolled')"
        :description="t('admin.elearning.stats.learnersDesc', 'Unique learners with active enrolments.')"
        variant="info"
        :icon-component="UserGroupIcon"
      />
    </section>

    <section class="card space-y-4 p-6">
      <div class="flex items-center justify-between">
        <h2 class="text-lg font-semibold text-gray-900 flex items-center gap-2 dark:text-white">
          {{ t('admin.elearning.list.filtersTitle', 'Filters') }}
        </h2>
        <div class="flex items-center gap-2">
          <ActionButton :text="t('common.clear', 'Clear')" variant="ghost" size="sm" :disabled="listLoading" @click="resetFilters" />
          <ActionButton :text="t('common.apply', 'Apply')" variant="primary" size="sm" :loading="listLoading" @click="applyFilters" />
        </div>
      </div>

      <div class="grid gap-4 md:grid-cols-3">
        <FormField :label="t('common.search', 'Search')">
          <input
            v-model="filters.search"
            class="input"
            :placeholder="t('admin.elearning.list.searchPlaceholder', 'Search course title')"
            @keyup.enter="applyFilters"
          />
        </FormField>
        <FormField :label="t('admin.elearning.list.certificationFilter', 'Certification')">
          <select v-model="filters.certificationId" class="input" :disabled="certificationsLoading">
            <option value="">{{ t('common.all', 'All') }}</option>
            <option v-for="option in certificationOptions" :key="option.value" :value="option.value">
              {{ option.label }}
            </option>
          </select>
        </FormField>
        <FormField :label="t('admin.elearning.list.statusFilter', 'Status')">
          <select v-model="filters.status" class="input">
            <option value="">{{ t('common.all', 'All') }}</option>
            <option value="DRAFT">{{ t('admin.elearning.status.draft', 'Draft') }}</option>
            <option value="PUBLISHED">{{ t('admin.elearning.status.published', 'Published') }}</option>
            <option value="ARCHIVED">{{ t('admin.elearning.status.archived', 'Archived') }}</option>
          </select>
        </FormField>
      </div>
    </section>

    <section class="card overflow-hidden">
      <DataTable
        :data="courses"
        :columns="tableColumns"
        :loading="listLoading"
        :pagination="true"
        :server-pagination="true"
        :page-size="page.size"
        :current-page="page.number + 1"
        :total-items="page.totalElements"
        :sortable="false"
        :empty-title="t('admin.elearning.list.emptyTitle', 'No courses found')"
        :empty-text="t('admin.elearning.list.emptyDescription', 'Adjust the filters or create a new course to populate the catalog.')"
        @update:currentPage="onPageChange"
      >
        <template #cell-title="{ row }">
          <div class="font-medium text-gray-900 dark:text-white">{{ row.title }}</div>
        </template>

        <template #cell-certification="{ row }">
          <div class="text-gray-700 dark:text-gray-300">
            {{ row.certificationTitle || t('admin.elearning.list.uncategorised', 'Unassigned') }}
          </div>
        </template>

        <template #cell-modules="{ row }">
          <div class="text-center text-gray-700 dark:text-gray-300">{{ row.totalModules ?? '—' }}</div>
        </template>

        <template #cell-lessons="{ row }">
          <div class="text-center text-gray-700 dark:text-gray-300">{{ row.totalLessons ?? '—' }}</div>
        </template>

        <template #cell-status="{ row }">
          <span :class="statusChipClass(row.status)">
            {{ statusLabel(row.status) }}
          </span>
        </template>

        <template #cell-updated="{ row }">
          <div class="text-gray-600 dark:text-gray-400">{{ formatDate(row.updatedAt || row.createdAt) }}</div>
        </template>

        <template #cell-actions="{ row }">
          <div class="flex justify-end">
            <button
              type="button"
              class="inline-flex h-9 w-9 items-center justify-center rounded-lg border border-gray-200 bg-white text-gray-600 shadow-sm hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-brand-primary/50 dark:border-gray-700 dark:bg-gray-800 dark:text-gray-300 dark:hover:bg-gray-700"
              :aria-label="t('common.actions', 'Actions')"
              @click.stop="toggleMenu(row, $event)"
            >
              <EllipsisVerticalIcon class="w-5 h-5" />
            </button>
          </div>

          <Teleport to="body">
            <transition
              enter-active-class="transition ease-out duration-100"
              enter-from-class="transform opacity-0 scale-95"
              enter-to-class="transform opacity-100 scale-100"
              leave-active-class="transition ease-in duration-75"
              leave-from-class="transform opacity-100 scale-100"
              leave-to-class="transform opacity-0 scale-95"
            >
              <div
                v-if="openMenuId === row.id"
                :ref="setMenuRef"
                class="z-[60] w-56 rounded-xl border border-gray-200 bg-white p-2 shadow-2xl ring-1 ring-black/5 dark:border-gray-700 dark:bg-gray-800 origin-top-right"
                :style="menuInlineStyle"
                @click.stop
              >
                <div class="flex flex-col gap-1">
                  <button
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-gray-600 transition-colors hover:bg-gray-100 dark:text-gray-300 dark:hover:bg-gray-700"
                    @click="manageCourse(row)"
                  >
                    <CheckCircleIcon class="w-4 h-4" />
                    Manage
                  </button>

                  <div class="my-1 h-px bg-gray-200 dark:bg-gray-700"></div>

                  <button
                    v-if="row.status === 'DRAFT'"
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-green-600 transition-colors hover:bg-green-50 dark:text-green-400 dark:hover:bg-green-900/20"
                    :disabled="actionLoadingId === row.id"
                    @click="publishCourse(row)"
                  >
                    <GlobeAltIcon class="w-4 h-4" />
                    Publish
                  </button>

                  <button
                    v-else-if="row.status === 'PUBLISHED'"
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-yellow-600 transition-colors hover:bg-yellow-50 dark:text-yellow-400 dark:hover:bg-yellow-900/20"
                    :disabled="actionLoadingId === row.id"
                    @click="unpublishCourse(row)"
                  >
                    <PauseCircleIcon class="w-4 h-4" />
                    Unpublish
                  </button>

                  <button
                    v-if="row.status !== 'ARCHIVED'"
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-gray-600 transition-colors hover:bg-gray-100 dark:text-gray-300 dark:hover:bg-gray-700"
                    :disabled="actionLoadingId === `${row.id}:archive`"
                    @click="archiveCourse(row)"
                  >
                    <ArchiveBoxIcon class="w-4 h-4" />
                    Archive
                  </button>

                  <div class="my-1 h-px bg-gray-200 dark:bg-gray-700"></div>

                  <button
                    type="button"
                    class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-red-600 transition-colors hover:bg-red-50 dark:text-red-400 dark:hover:bg-red-900/20"
                    :disabled="actionLoadingId === `${row.id}:delete`"
                    @click="deleteCourse(row)"
                  >
                    <TrashIcon class="w-4 h-4" />
                    {{ t('common.delete', 'Delete') }}
                  </button>
                </div>
              </div>
            </transition>
          </Teleport>
        </template>
      </DataTable>
    </section>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref, computed, nextTick, onBeforeUnmount } from 'vue'
import { useI18n } from 'vue-i18n'
import { useRouter } from 'vue-router'
import { useUiStore } from '@/stores/ui'
import ActionButton from '@/components/ActionButton.vue'
import StatsCard from '@/components/StatsCard.vue'
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue'
import FormField from '@/components/FormField.vue'
import DataTable from '@/components/DataTable.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { toDayjs } from '@/utils/temporal'
import {
  AcademicCapIcon,
  PlusCircleIcon,
  ArrowPathIcon,
  BookOpenIcon,
  GlobeAltIcon,
  ArchiveBoxIcon,
  UserGroupIcon,
  EllipsisVerticalIcon,
  CheckCircleIcon,
  PauseCircleIcon,
  ArchiveBoxXMarkIcon,
  TrashIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()
const router = useRouter()
const uiStore = useUiStore()
const { showToast } = useToast()

const statsLoading = ref(false)
const stats = ref(null)
const listLoading = ref(false)
const certificationsLoading = ref(false)
const certificationOptions = ref([])
const courses = ref([])
const actionLoadingId = ref('')
const openMenuId = ref(null)
const menuRef = ref(null)
const sortColumn = ref('updatedAt')
const sortOrder = ref('desc')

const filters = reactive({
  search: '',
  certificationId: '',
  status: ''
})

const page = reactive({
  number: 0,
  size: 20,
  totalPages: 0,
  totalElements: 0
})

const tableColumns = computed(() => [
  { key: 'title', label: t('admin.elearning.list.table.course', 'Course'), sortable: true },
  { key: 'certification', label: t('admin.elearning.list.table.certification', 'Certification'), sortable: false },
  { key: 'modules', label: t('admin.elearning.list.table.modules', 'Modules'), align: 'center', sortable: false },
  { key: 'lessons', label: t('admin.elearning.list.table.lessons', 'Lessons'), align: 'center', sortable: false },
  { key: 'status', label: t('admin.elearning.list.table.status', 'Status'), sortable: true },
  { key: 'updated', label: t('admin.elearning.list.table.updated', 'Updated'), sortable: true },
  { key: 'actions', label: t('admin.elearning.list.table.actions', 'Actions'), align: 'right', sortable: false }
])

onMounted(async () => {
  await Promise.all([fetchCertifications(), loadStats()])
  await loadCourses()
  
  document.addEventListener('mousedown', handleGlobalClick)
  document.addEventListener('keydown', handleKeydown)
})

onBeforeUnmount(() => {
  document.removeEventListener('mousedown', handleGlobalClick)
  document.removeEventListener('keydown', handleKeydown)
})

async function fetchCertifications() {
  try {
    certificationsLoading.value = true
    const response = await api.adminListCertifications({ page: 0, size: 200 })
    const items = Array.isArray(response?.content) ? response.content : Array.isArray(response) ? response : []
    certificationOptions.value = items.map((cert) => ({ value: cert.id, label: cert.title }))
  } catch (error) {
    console.error('Failed to load certifications', error)
  } finally {
    certificationsLoading.value = false
  }
}

async function loadStats() {
  try {
    statsLoading.value = true
    stats.value = await api.adminGetElearningCourseStats()
  } catch (error) {
    console.error('Failed to load e-learning stats', error)
    showToast(t('admin.elearning.toasts.statsError', 'Unable to load course stats right now.'), 'error')
  } finally {
    statsLoading.value = false
  }
}

async function loadCourses(requestedPage = page.number) {
  try {
    listLoading.value = true
    const params = {
      page: requestedPage,
      size: page.size,
      search: filters.search || undefined,
      certificationId: filters.certificationId || undefined,
      status: filters.status || undefined,
      sort: 'updatedAt,desc'
    }
    const response = await api.adminListElearningCourses(params)
    courses.value = Array.isArray(response?.content) ? response.content : []
    page.number = response?.number ?? requestedPage
    page.size = response?.size ?? page.size
    page.totalPages = response?.totalPages ?? 0
    page.totalElements = response?.totalElements ?? courses.value.length
  } catch (error) {
    console.error('Failed to load courses', error)
    showToast(t('admin.elearning.toasts.loadError', 'Unable to load courses right now.'), 'error')
  } finally {
    listLoading.value = false
  }
}

function resetFilters() {
  filters.search = ''
  filters.certificationId = ''
  filters.status = ''
  applyFilters()
}

async function applyFilters() {
  page.number = 0
  await loadCourses(0)
}

async function changePage(target) {
  if (target < 0 || target >= page.totalPages) {
    return
  }
  page.number = target
  await loadCourses(target)
}

function onPageChange(newPage) {
  changePage(newPage - 1)
}

function statusLabel(status) {
  switch (status) {
    case 'PUBLISHED':
      return t('admin.elearning.status.published', 'Published')
    case 'ARCHIVED':
      return t('admin.elearning.status.archived', 'Archived')
    case 'DRAFT':
    default:
      return t('admin.elearning.status.draft', 'Draft')
  }
}

function statusChipClass(status) {
  const base = 'inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold '
  switch (status) {
    case 'PUBLISHED':
      return base + 'bg-emerald-100 text-emerald-700 dark:bg-emerald-500/20 dark:text-emerald-200'
    case 'ARCHIVED':
      return base + 'bg-gray-200 text-gray-600 dark:bg-gray-700/50 dark:text-gray-300'
    case 'DRAFT':
    default:
      return base + 'bg-blue-100 text-blue-700 dark:bg-blue-500/20 dark:text-blue-200'
  }
}

function formatDate(value) {
  if (!value) {
    return '—'
  }
  const parsed = toDayjs(value)
  if (!parsed) {
    return '—'
  }
  return new Intl.DateTimeFormat(undefined, { dateStyle: 'medium', timeStyle: 'short' }).format(parsed.toDate())
}

async function refreshAll() {
  await Promise.all([loadStats(), loadCourses()])
}

// ========== Menu Dropdown Functions ==========
const menuPosition = reactive({ top: 0, left: 0 })
const openMenuPlacement = ref('bottom')
const activeButtonEl = ref(null)
let lastButtonRect = null

const menuInlineStyle = computed(() => {
  if (!openMenuId.value) return {}
  return {
    position: 'fixed',
    top: `${menuPosition.top}px`,
    left: `${menuPosition.left}px`,
    transformOrigin: openMenuPlacement.value === 'top' ? 'bottom right' : 'top right'
  }
})

function setMenuRef(el) {
  menuRef.value = el
  if (el && lastButtonRect) {
    adjustMenuPosition(lastButtonRect)
  }
}

function toggleMenu(row, event) {
  if (openMenuId.value === row.id) {
    closeMenu()
    return
  }

  event.stopPropagation()
  const buttonRect = event.currentTarget.getBoundingClientRect()
  activeButtonEl.value = event.currentTarget
  lastButtonRect = buttonRect

  // Initial guess before measurement
  const estimatedWidth = 224
  const margin = 16
  let left = Math.min(buttonRect.right - estimatedWidth, window.innerWidth - estimatedWidth - margin)
  if (left < margin) left = margin
  let top = buttonRect.bottom + 8

  menuPosition.top = top
  menuPosition.left = left
  openMenuPlacement.value = 'bottom'
  openMenuId.value = row.id

  nextTick(() => {
    adjustMenuPosition(buttonRect)
  })
}

function adjustMenuPosition(buttonRect) {
  const menuEl = menuRef.value
  if (!menuEl || !buttonRect) return

  const menuRect = menuEl.getBoundingClientRect()
  const margin = 16

  let left = buttonRect.right - menuRect.width
  if (left < margin) left = margin
  if (left + menuRect.width + margin > window.innerWidth) {
    left = Math.max(margin, window.innerWidth - menuRect.width - margin)
  }

  let top = buttonRect.bottom + 8
  let placement = 'bottom'
  const spaceBelow = window.innerHeight - buttonRect.bottom

  if (spaceBelow < menuRect.height + margin && buttonRect.top > menuRect.height + margin) {
    top = buttonRect.top - menuRect.height - 8
    placement = 'top'
  } else if (top + menuRect.height + margin > window.innerHeight) {
    top = Math.max(margin, window.innerHeight - menuRect.height - margin)
  }

  menuPosition.top = top
  menuPosition.left = left
  openMenuPlacement.value = placement
}

function closeMenu() {
  openMenuId.value = null
  menuRef.value = null
  activeButtonEl.value = null
  lastButtonRect = null
}

function handleGlobalClick(event) {
  if (!openMenuId.value) return
  const target = event.target
  if (menuRef.value && menuRef.value.contains(target)) return
  if (activeButtonEl.value && activeButtonEl.value.contains(target)) return
  closeMenu()
}

function handleKeydown(event) {
  if (event.key === 'Escape' && openMenuId.value) {
    closeMenu()
  }
}

function manageCourse(course) {
  openMenuId.value = null
  router.push({ name: 'admin-elearning-course', params: { courseId: course.id } })
}

// ========== End Menu Functions ==========

async function publishCourse(course) {
  if (!course?.id) return
  actionLoadingId.value = course.id
  try {
    await api.adminPublishElearningCourse(course.id)
    showToast(t('admin.elearning.toasts.published', 'Course published successfully.'), 'success')
    await loadCourses()
    await loadStats()
  } catch (error) {
    console.error('Failed to publish course', error)
    showToast(t('admin.elearning.toasts.publishError', 'Unable to publish the course.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}

async function unpublishCourse(course) {
  if (!course?.id) return
  actionLoadingId.value = course.id
  try {
    await api.adminUnpublishElearningCourse(course.id)
    showToast(t('admin.elearning.toasts.unpublished', 'Course unpublished.'), 'success')
    await loadCourses()
    await loadStats()
  } catch (error) {
    console.error('Failed to unpublish course', error)
    showToast(t('admin.elearning.toasts.unpublishError', 'Unable to unpublish the course.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}

async function archiveCourse(course) {
  if (!course?.id) return
  
  const confirmed = await uiStore.confirm({
    title: t('admin.elearning.confirm.archiveTitle', 'Archive course?'),
    message: t('admin.elearning.confirm.archiveMessage', 'Learners will keep their history, but this course will be removed from the catalog. Proceed?'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  
  if (!confirmed) return
  
  actionLoadingId.value = `${course.id}:archive`
  try {
    await api.adminArchiveElearningCourse(course.id)
    showToast(t('admin.elearning.toasts.archived', 'Course archived.'), 'success')
    await loadCourses()
    await loadStats()
  } catch (error) {
    console.error('Failed to archive course', error)
    showToast(t('admin.elearning.toasts.archiveError', 'Unable to archive the course.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}

async function deleteCourse(course) {
  if (!course?.id) return
  
  const confirmed = await uiStore.confirm({
    title: t('admin.elearning.confirm.deleteTitle', 'Delete course?'),
    message: t('admin.elearning.confirm.deleteMessage', 'This action is irreversible. All course content and learner history will be permanently deleted. Proceed?'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  
  if (!confirmed) return
  
  actionLoadingId.value = `${course.id}:delete`
  try {
    await api.adminDeleteElearningCourse(course.id)
    showToast(t('admin.elearning.toasts.deleted', 'Course deleted.'), 'success')
    await loadCourses()
    await loadStats()
  } catch (error) {
    console.error('Failed to delete course', error)
    showToast(t('admin.elearning.toasts.deleteError', 'Unable to delete the course.'), 'error')
  } finally {
    actionLoadingId.value = ''
  }
}
</script>

<style scoped>
/* DataTable styling handled by component */
</style>
