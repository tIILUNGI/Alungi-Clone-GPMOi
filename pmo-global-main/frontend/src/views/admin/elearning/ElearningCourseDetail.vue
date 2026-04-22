<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <section class="card border-none bg-gradient-to-r from-brand-primary/10 via-brand-primary/5 to-transparent shadow-md">
      <div class="flex flex-col gap-4 px-6 py-8 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-3 flex-1">
          <div class="flex items-center gap-2">
            <span :class="statusChipClass(course?.status)">
              {{ statusLabel(course?.status) }}
            </span>
          </div>
          <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
            <AcademicCapIcon class="h-9 w-9 text-brand-primary" />
            {{ course?.title || 'Loading...' }}
          </h1>
          <p class="max-w-2xl text-sm text-gray-600 dark:text-gray-300">
            {{ course?.description || t('admin.elearning.detail.noDescription', 'No description provided') }}
          </p>
        </div>
        <div class="flex items-center gap-2 flex-wrap">
          <ActionButton
            v-if="course?.status === 'DRAFT'"
            variant="primary"
            size="sm"
            :text="t('admin.elearning.actions.publish', 'Publish')"
            :loading="publishLoading"
            @click="publishCourse"
          />
          <ActionButton
            v-else-if="course?.status === 'PUBLISHED'"
            variant="secondary"
            size="sm"
            :text="t('admin.elearning.actions.unpublish', 'Unpublish')"
            :loading="unpublishLoading"
            @click="unpublishCourse"
          />
          <ActionButton
            variant="ghost"
            size="sm"
            :text="t('common.edit', 'Edit info')"
            @click="openEditModal"
          />
          <ActionButton
            variant="ghost"
            size="sm"
            :left-icon="ArrowLeftIcon"
            :text="t('common.back', 'Back')"
            @click="goBack"
          />
        </div>
      </div>
    </section>

    <!-- Modules & Lessons Section -->
    <section class="card space-y-6 p-6">
      <div class="flex items-center justify-between">
        <div>
          <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
            {{ t('admin.elearning.detail.modulesTitle', 'Learning structure') }}
          </h2>
          <p class="text-sm text-gray-600 dark:text-gray-400">
            {{ t('admin.elearning.detail.modulesSubtitle', 'Organize your course content into modules and lessons') }}
          </p>
        </div>
        <ActionButton
          variant="primary"
          size="sm"
          :left-icon="PlusCircleIcon"
          :text="t('admin.elearning.detail.addModule', 'Add module')"
          @click="openAddModuleModal"
        />
      </div>

      <!-- Modules List -->
      <div v-if="loading" class="flex justify-center py-12">
        <LoadingSpinner />
      </div>

      <div v-else-if="!course?.modules?.length" class="text-center py-12 rounded-2xl border border-dashed border-gray-200 dark:border-gray-700">
        <BookOpenIcon class="h-12 w-12 mx-auto mb-3 text-gray-400" />
        <p class="text-gray-600 dark:text-gray-400">
          {{ t('admin.elearning.detail.noModules', 'No modules yet. Start by adding your first module.') }}
        </p>
      </div>

      <draggable
        v-else
        v-model="course.modules"
        tag="div"
        class="space-y-4"
        item-key="id"
        @change="onModulesReorder"
      >
        <template #item="{element: module, index}">
          <div
            class="rounded-2xl border border-gray-200 bg-white dark:border-gray-700 dark:bg-gray-900 overflow-hidden"
          >
          <!-- Module Header -->
          <button
            @click="toggleModule(module.id)"
            class="w-full flex items-center gap-4 px-6 py-4 bg-gray-50 dark:bg-gray-800 border-b border-gray-100 dark:border-gray-700 hover:bg-gray-100 dark:hover:bg-gray-700 transition-colors"
            type="button"
          >
            <!-- Chevron Icon -->
            <ChevronDownIcon
              :class="[
                'h-5 w-5 text-gray-500 flex-shrink-0 transition-transform duration-200',
                isModuleExpanded(module.id) ? 'rotate-180' : ''
              ]"
            />
            
            <!-- Drag Handle -->
            <div class="cursor-grab active:cursor-grabbing touch-none" @click.stop>
              <Bars3Icon class="h-5 w-5 text-gray-400" />
            </div>
            
            <div class="flex-1 text-left">
              <h3 class="font-semibold text-gray-900 dark:text-white flex items-center gap-2">
                {{ t('admin.elearning.detail.module', 'Module {n}', { n: index + 1 }) }}: {{ module.title }}
                <span class="inline-flex items-center justify-center h-6 w-6 rounded-full bg-brand-primary/10 text-brand-primary text-xs font-bold">
                  {{ module.lessons?.length || 0 }}
                </span>
              </h3>
              <p class="text-sm text-gray-600 dark:text-gray-400">
                {{ module.description }}
              </p>
            </div>
            
            <div class="flex items-center gap-2 flex-shrink-0" @click.stop>
              <ActionButton
                type="button"
                variant="ghost"
                size="xs"
                :text="t('common.edit', 'Edit')"
                @click="openEditModuleModal(module)"
              />
              <ActionButton
                type="button"
                variant="danger"
                size="xs"
                :text="t('common.delete', 'Delete')"
                :loading="deleteModuleLoading !== null && deleteModuleLoading === module.id"
                @click="deleteModule(module)"
              />
            </div>
          </button>

          <!-- Lessons (Collapsible) -->
          <Transition
            enter-active-class="transition-all duration-300 ease-out"
            leave-active-class="transition-all duration-200 ease-in"
            enter-from-class="opacity-0 -translate-y-2"
            leave-to-class="opacity-0 -translate-y-2"
          >
            <div v-if="isModuleExpanded(module.id)" class="p-6 space-y-4 border-t border-gray-100 dark:border-gray-700">
            <div class="flex items-center justify-between">
              <h4 class="font-medium text-gray-900 dark:text-white">
                {{ t('admin.elearning.detail.lessonsLabel', 'Lessons') }} ({{ module.lessons?.length || 0 }})
              </h4>
              <ActionButton
                type="button"
                variant="ghost"
                size="xs"
                :left-icon="PlusCircleIcon"
                :text="t('admin.elearning.detail.addLesson', 'Add lesson')"
                @click="openAddLessonModal(module)"
              />
            </div>

            <div v-if="!module.lessons?.length" class="text-center py-6 rounded-lg border border-dashed border-gray-200 dark:border-gray-700">
              <p class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.elearning.detail.noLessons', 'No lessons in this module yet') }}
              </p>
            </div>

            <draggable
              v-else
              v-model="module.lessons"
              tag="div"
              class="space-y-3"
              item-key="id"
              @change="() => onLessonsReorder(module)"
            >
              <template #item="{element: lesson, index: idx}">
                <div class="space-y-3">
                  <!-- Upload Progress Card -->
                  <LessonUploadProgress
                    v-if="uploadingLessonId === lesson.id"
                    :lesson="lesson"
                    :file="pendingUploadFiles[lesson.id]"
                    @upload-success="handleUploadSuccess"
                    @close="cancelLessonUpload(module, lesson)"
                  />

                  <!-- Normal Lesson Card -->
                  <div
                    v-else
                    class="flex items-start gap-3 p-4 rounded-lg border border-gray-200 bg-gray-50 dark:border-gray-700 dark:bg-gray-800 hover:border-brand-primary/50 transition"
                  >
                <!-- Drag Handle -->
                <div class="cursor-grab active:cursor-grabbing touch-none pt-1 flex-shrink-0">
                  <Bars3Icon class="h-5 w-5 text-gray-400" />
                </div>

                <!-- Lesson Thumbnail or Type Icon -->
                <div class="pt-1 flex-shrink-0">
                  <!-- Thumbnail for VIDEO lessons -->
                  <img
                    v-if="lesson.lessonType === 'VIDEO' && lesson.thumbnailUrl"
                    :src="lesson.thumbnailUrl"
                    :alt="lesson.title"
                    class="h-12 w-12 rounded-lg object-cover"
                  />
                  <!-- Fallback to icon if no thumbnail -->
                  <span
                    v-else
                    class="flex items-center justify-center h-12 w-12 rounded-lg text-white font-semibold text-sm"
                    :class="{
                      'bg-blue-500': lesson.lessonType === 'VIDEO',
                      'bg-purple-500': lesson.lessonType === 'DOCUMENT',
                      'bg-green-500': lesson.lessonType === 'IMAGE'
                    }"
                    :title="getLessonTypeLabel(lesson.lessonType)"
                  >
                    <component :is="getLessonIcon(lesson.lessonType)" class="h-6 w-6" />
                  </span>
                </div>

                <!-- Lesson Info -->
                <div class="flex-1 min-w-0">
                  <div class="flex items-start justify-between gap-2">
                    <div class="flex-1">
                      <p class="font-medium text-gray-900 dark:text-white">
                        <span class="text-gray-400 dark:text-gray-600 mr-2">{{ idx + 1 }}.</span>{{ lesson.title }}
                      </p>
                      <p class="text-xs text-gray-600 dark:text-gray-400 mt-1">
                        {{ lesson.description ? lesson.description.substring(0, 60) + (lesson.description.length > 60 ? '...' : '') : 'Sem descrição' }}
                      </p>

                      <!-- Metadata -->
                      <div class="flex items-center gap-3 mt-2 text-xs text-gray-500 dark:text-gray-400">
                        <span v-if="lesson.durationSeconds" class="flex items-center gap-1">
                          <ClockIcon class="h-4 w-4" /> {{ formatSeconds(lesson.durationSeconds) }}
                        </span>
                        <span v-if="lesson.estimatedMinutes" class="flex items-center gap-1">
                          <ChartBarIcon class="h-4 w-4" /> {{ lesson.estimatedMinutes }}m estimado
                        </span>
                        <span v-if="lesson.required" class="flex items-center gap-1 font-medium text-amber-600 dark:text-amber-400">
                          <StarIcon class="h-4 w-4" /> Obrigatório
                        </span>
                      </div>
                    </div>
                  </div>
                </div>

                <!-- Actions -->
                <div class="flex items-center gap-2 flex-shrink-0">
                  <ActionButton
                    type="button"
                    variant="ghost"
                    size="xs"
                    :text="t('common.edit', 'Edit')"
                    @click="openEditLessonModal(lesson, module)"
                  />
                  <ActionButton
                    type="button"
                    variant="danger"
                    size="xs"
                    :text="t('common.delete', 'Delete')"
                    :loading="deleteLessonLoading === lesson.id"
                    @click="deleteLesson(lesson, module)"
                  />
                </div>
                </div>
                </div>
              </template>
            </draggable>
            </div>
          </Transition>
        </div>
        </template>
      </draggable>
    </section>

    <!-- Modals -->
    <Modal :open="editInfoModal.open" :title="t('admin.elearning.detail.editCourseInfo', 'Edit course information')" @close="editInfoModal.open = false" :close-on-overlay="false">
      <form class="space-y-4" @submit.prevent="saveEditInfo">
        <div class="rounded-lg bg-blue-50 border border-blue-200 dark:bg-blue-900/20 dark:border-blue-800 p-3">
          <p class="text-xs font-medium text-blue-600 dark:text-blue-400">
            {{ t('admin.elearning.detail.certificationAssigned', 'Certification assigned') }}:
            <span class="font-bold">{{ course?.certificationTitle }}</span>
          </p>
          <p class="text-xs text-blue-500 dark:text-blue-300 mt-1">
            {{ t('admin.elearning.detail.certificationCannotChange', 'This cannot be changed after course creation.') }}
          </p>
        </div>
        <FormField :label="t('admin.elearning.form.title', 'Title')">
          <input v-model="editInfoForm.title" class="input" />
        </FormField>
        <FormField :label="t('admin.elearning.form.descriptionField', 'Description')">
          <textarea v-model="editInfoForm.description" class="input resize-y" rows="4" />
        </FormField>
        <FormField>
          <label class="flex items-center gap-2 cursor-pointer">
            <input v-model="editInfoForm.sequential" type="checkbox" class="rounded" />
            <span class="text-sm font-medium text-gray-700 dark:text-gray-300">
              {{ t('admin.elearning.form.sequential', 'Sequential learning (users must complete lessons in order)') }}
            </span>
          </label>
        </FormField>
        <div class="flex justify-end gap-2 pt-4 border-t dark:border-gray-700">
          <ActionButton
            type="button"
            variant="ghost"
            :text="t('common.cancel', 'Cancel')"
            @click="editInfoModal.open = false"
          />
          <ActionButton
            type="submit"
            variant="primary"
            :text="t('common.save', 'Save')"
            :loading="editInfoModal.saving"
          />
        </div>
      </form>
    </Modal>

    <Modal :open="moduleModal.open" :title="moduleModal.mode === 'add' ? t('admin.elearning.detail.addModule', 'Add module') : t('common.edit', 'Edit module')" @close="moduleModal.open = false" :close-on-overlay="false">
      <form class="space-y-4" @submit.prevent="saveModule">
        <FormField :label="t('admin.elearning.form.moduleTitle', 'Module title')" required>
          <input v-model="moduleForm.title" class="input" :placeholder="t('admin.elearning.form.moduleTitlePlaceholder', 'Module title')" />
        </FormField>
        <FormField :label="t('admin.elearning.form.moduleDescription', 'Description')">
          <textarea v-model="moduleForm.description" class="input resize-y" rows="3" />
        </FormField>
        <div class="flex justify-end gap-2 pt-4 border-t dark:border-gray-700">
          <ActionButton
            type="button"
            variant="ghost"
            :text="t('common.cancel', 'Cancel')"
            @click="moduleModal.open = false"
          />
          <ActionButton
            type="submit"
            variant="primary"
            :text="moduleModal.mode === 'add' ? t('common.create', 'Create') : t('common.save', 'Save')"
            :loading="moduleModal.saving"
          />
        </div>
      </form>
    </Modal>

    <Modal :open="lessonModal.open" :title="lessonModal.mode === 'add' ? t('admin.elearning.detail.addLesson', 'Add lesson') : t('common.edit', 'Edit lesson')" @close="lessonModal.open = false" :close-on-overlay="false">
      <form class="space-y-4" @submit.prevent="saveLesson">
        <FormField :label="t('admin.elearning.form.lessonTitle', 'Lesson title')" required>
          <input v-model="lessonForm.title" class="input" :placeholder="t('admin.elearning.form.lessonTitlePlaceholder', 'Lesson title')" />
        </FormField>
        <FormField :label="t('admin.elearning.form.lessonDescription', 'Description')">
          <textarea v-model="lessonForm.description" class="input resize-y" rows="3" />
        </FormField>
        <FormField v-if="lessonModal.mode === 'add'" :label="t('admin.elearning.form.lessonType', 'Content type')" required>
          <select v-model="lessonForm.lessonType" class="input">
            <option value="VIDEO">{{ t('admin.elearning.lessonType.video', 'Video') }}</option>
            <option value="IMAGE">{{ t('admin.elearning.lessonType.image', 'Image') }}</option>
            <option value="DOCUMENT">{{ t('admin.elearning.lessonType.document', 'Document') }}</option>
          </select>
        </FormField>

        <!-- Upload Components - Select Only Mode -->
        <VideoUpload v-if="lessonForm.lessonType === 'VIDEO' && lessonModal.mode === 'add'" @file-selected="(file) => { console.log('📹 VideoUpload selected:', file.name); lessonForm.selectedFile = file }" />
        <ImageUpload v-else-if="lessonForm.lessonType === 'IMAGE' && lessonModal.mode === 'add'" @file-selected="(file) => { console.log('📸 ImageUpload selected:', file.name); lessonForm.selectedFile = file }" />
        <DocumentUpload v-else-if="lessonForm.lessonType === 'DOCUMENT' && lessonModal.mode === 'add'" @file-selected="(file) => { console.log('📄 DocumentUpload selected:', file.name); lessonForm.selectedFile = file }" />

        <label class="inline-flex items-center gap-2 text-sm text-gray-700 dark:text-gray-300">
          <input type="checkbox" v-model="lessonForm.required" class="rounded text-brand-primary focus:ring-brand-primary" />
          {{ t('admin.elearning.form.lessonRequired', 'Required for completion') }}
        </label>

        <div class="flex justify-end gap-2 pt-4 border-t dark:border-gray-700">
          <ActionButton
            type="button"
            variant="ghost"
            :text="t('common.cancel', 'Cancel')"
            @click="lessonModal.open = false"
          />
          <ActionButton
            type="submit"
            variant="primary"
            :text="lessonModal.mode === 'add' ? t('common.create', 'Create') : t('common.save', 'Save')"
            :loading="lessonModal.saving"
          />
        </div>
      </form>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch, Transition } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useI18n } from 'vue-i18n'
import {
  AcademicCapIcon,
  ArrowLeftIcon,
  PlusCircleIcon,
  Bars3Icon,
  BookOpenIcon,
  DocumentIcon,
  PhotoIcon,
  PlayIcon,
  ClockIcon,
  ChartBarIcon,
  StarIcon,
  ChevronDownIcon
} from '@heroicons/vue/24/outline'
import ActionButton from '@/components/ActionButton.vue'
import FormField from '@/components/FormField.vue'
import Modal from '@/components/Modal.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import VideoUpload from '@/components/elearning/VideoUpload.vue'
import ImageUpload from '@/components/elearning/ImageUpload.vue'
import DocumentUpload from '@/components/elearning/DocumentUpload.vue'
import LessonUploadProgress from '@/components/elearning/LessonUploadProgress.vue'
import { useToast } from '@/composables/useToast'
import { useUiStore } from '@/stores/ui'
import api from '@/services/api'
import { formatSeconds } from '@/utils/time'

const router = useRouter()
const route = useRoute()
const { t } = useI18n()
const { showToast } = useToast()
const uiStore = useUiStore()

const loading = ref(false)
const course = ref(null)
const expandedModules = ref([])
const modulesForDrag = computed({
  get: () => course.value?.modules || [],
  set: (val) => {
    if (course.value) course.value.modules = val
  }
})

// Modals
const editInfoModal = ref({ open: false, saving: false })
const moduleModal = ref({ open: false, mode: 'add', saving: false })
const lessonModal = ref({ open: false, mode: 'add', saving: false })

// Form data
const editInfoForm = ref({ title: '', description: '', sequential: true })
const moduleForm = ref({ id: null, title: '', description: '' })
const lessonForm = ref({ 
  id: null, 
  title: '', 
  description: '', 
  lessonType: 'VIDEO', 
  contentUrl: '', 
  required: true,
  selectedFile: null
})
const pendingUploadFiles = ref({})
const lessonModuleId = ref(null)
const uploadingLessonId = ref(null) // ID da lição em upload
const lessonUploadResult = ref(null) // Resultado do upload

function setPendingUploadFile(lessonId, file) {
  if (!lessonId || !file) {
    return
  }

  pendingUploadFiles.value = {
    ...pendingUploadFiles.value,
    [lessonId]: file
  }
}

function removePendingUploadFile(lessonId) {
  if (!lessonId || !pendingUploadFiles.value?.[lessonId]) {
    return
  }

  const { [lessonId]: _discard, ...rest } = pendingUploadFiles.value
  pendingUploadFiles.value = rest
}

// Loading states
const publishLoading = ref(false)
const unpublishLoading = ref(false)
const deleteModuleLoading = ref(null)
const deleteLessonLoading = ref(null)

const dragOptions = {
  animation: 200,
  group: 'content',
  disabled: false,
  ghostClass: 'ghost'
}

onMounted(() => {
  fetchCourse()
})

watch(course, (newCourse) => {
  if (newCourse?.modules && expandedModules.value.length === 0) {
    // Expand all modules by default on first load
    expandedModules.value = newCourse.modules.map(m => m.id)
  }
}, { deep: true })

watch(uploadingLessonId, (newVal, oldVal) => {
  console.log('👁️ uploadingLessonId changed:', oldVal, '→', newVal)
  const fileName = newVal ? pendingUploadFiles.value?.[newVal]?.name : null
  console.log('👁️ pendingFile:', fileName)
})

// Accordion functions
function toggleModule(moduleId) {
  const index = expandedModules.value.indexOf(moduleId)
  if (index > -1) {
    expandedModules.value.splice(index, 1)
  } else {
    expandedModules.value.push(moduleId)
  }
}

function isModuleExpanded(moduleId) {
  return expandedModules.value.includes(moduleId)
}

async function fetchCourse() {
  try {
    loading.value = true
    const courseId = route.params.courseId
    course.value = await api.adminGetElearningCourse(courseId)
  } catch (error) {
    console.error('Failed to load course', error)
    showToast(t('admin.elearning.toasts.loadError', 'Unable to load course'), 'error')
    router.push({ name: 'admin-elearning' })
  } finally {
    loading.value = false
  }
}

function statusChipClass(status) {
  const baseClasses = 'inline-block rounded-full px-3 py-1 text-xs font-semibold'
  switch (status) {
    case 'DRAFT':
      return `${baseClasses} bg-gray-100 text-gray-800 dark:bg-gray-700 dark:text-gray-200`
    case 'PUBLISHED':
      return `${baseClasses} bg-green-100 text-green-800 dark:bg-green-900 dark:text-green-200`
    case 'ARCHIVED':
      return `${baseClasses} bg-yellow-100 text-yellow-800 dark:bg-yellow-900 dark:text-yellow-200`
    default:
      return baseClasses
  }
}

function statusLabel(status) {
  switch (status) {
    case 'DRAFT': return t('admin.elearning.status.draft', 'Draft')
    case 'PUBLISHED': return t('admin.elearning.status.published', 'Published')
    case 'ARCHIVED': return t('admin.elearning.status.archived', 'Archived')
    default: return status
  }
}

function getLessonTypeLabel(type) {
  switch (type) {
    case 'VIDEO': return t('admin.elearning.lessonType.video', 'Video')
    case 'DOCUMENT': return t('admin.elearning.lessonType.document', 'Document')
    case 'INTERACTIVE': return t('admin.elearning.lessonType.interactive', 'Interactive')
    case 'TEXT': return t('admin.elearning.lessonType.text', 'Text')
    default: return type
  }
}

function getLessonIcon(type) {
  switch (type) {
    case 'VIDEO': return PlayIcon
    case 'DOCUMENT': return DocumentIcon
    case 'IMAGE': return PhotoIcon
    default: return BookOpenIcon
  }
}

async function publishCourse() {
  try {
    publishLoading.value = true
    await api.adminPublishElearningCourse(course.value.id)
    showToast(t('admin.elearning.toasts.published', 'Course published!'), 'success')
    
    // Atualizar manualmente o status do curso (sem refetch)
    course.value.status = 'PUBLISHED'
    console.log('✅ Updated course status to PUBLISHED')
  } catch (error) {
    console.error('Failed to publish course', error)
    showToast(error.response?.data?.message || t('admin.elearning.toasts.publishError', 'Unable to publish'), 'error')
  } finally {
    publishLoading.value = false
  }
}

async function unpublishCourse() {
  try {
    unpublishLoading.value = true
    await api.adminUnpublishElearningCourse(course.value.id)
    showToast(t('admin.elearning.toasts.unpublished', 'Course unpublished'), 'success')
    
    // Atualizar manualmente o status do curso (sem refetch)
    course.value.status = 'DRAFT'
    console.log('✅ Updated course status to DRAFT')
  } catch (error) {
    console.error('Failed to unpublish course', error)
    showToast(error.response?.data?.message || t('admin.elearning.toasts.unpublishError', 'Unable to unpublish'), 'error')
  } finally {
    unpublishLoading.value = false
  }
}

function openEditModal() {
  editInfoForm.value = {
    title: course.value.title,
    description: course.value.description,
    sequential: course.value.sequential ?? true
  }
  editInfoModal.value.open = true
}

async function saveEditInfo() {
  try {
    editInfoModal.value.saving = true
    const updatedCourse = await api.adminUpdateElearningCourse(course.value.id, {
      title: editInfoForm.value.title,
      description: editInfoForm.value.description,
      sequential: editInfoForm.value.sequential
    })
    // Atualizar manualmente as propriedades do curso (sem fazer refetch)
    course.value.title = updatedCourse.title
    course.value.description = updatedCourse.description
    course.value.sequential = updatedCourse.sequential
    console.log('✅ Updated course info in state')
    showToast(t('common.saved', 'Saved!'), 'success')
    editInfoModal.value.open = false
  } catch (error) {
    console.error('Failed to save', error)
    showToast(error.response?.data?.message || t('common.saveFailed', 'Failed to save'), 'error')
  } finally {
    editInfoModal.value.saving = false
  }
}

function openAddModuleModal() {
  moduleForm.value = { id: null, title: '', description: '' }
  moduleModal.value.mode = 'add'
  moduleModal.value.open = true
}

function openEditModuleModal(module) {
  moduleForm.value = {
    id: module.id,
    title: module.title,
    description: module.description
  }
  moduleModal.value.mode = 'edit'
  moduleModal.value.open = true
}

async function saveModule() {
  try {
    moduleModal.value.saving = true
    if (moduleModal.value.mode === 'add') {
      const newModule = await api.adminCreateElearningModule(course.value.id, {
        title: moduleForm.value.title,
        description: moduleForm.value.description
      })
      // Adicionar manualmente ao array (sem fazer refetch)
      course.value.modules.push(newModule)
      console.log('✅ Added module to array:', newModule.id)
      showToast(t('admin.elearning.toasts.moduleCreated', 'Module created!'), 'success')
    } else {
      const updatedModule = await api.adminUpdateElearningModule(course.value.id, moduleForm.value.id, {
        title: moduleForm.value.title,
        description: moduleForm.value.description
      })
      // Atualizar manualmente no array (sem fazer refetch)
      const moduleIndex = course.value.modules.findIndex(m => m.id === moduleForm.value.id)
      if (moduleIndex !== -1) {
        course.value.modules[moduleIndex] = { ...course.value.modules[moduleIndex], ...updatedModule }
        console.log('✅ Updated module in array:', moduleForm.value.id)
      }
      showToast(t('common.saved', 'Saved!'), 'success')
    }
    moduleModal.value.open = false
  } catch (error) {
    console.error('Failed to save module', error)
    showToast(error.response?.data?.message || t('common.saveFailed', 'Failed to save'), 'error')
  } finally {
    moduleModal.value.saving = false
  }
}

async function deleteModule(module) {
  const confirmed = await uiStore.confirm({
    title: t('common.confirmDelete', 'Delete module?'),
    message: t('admin.elearning.detail.deleteModuleConfirm', 'This action cannot be undone.'),
    okText: t('common.delete', 'Delete'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) return

  try {
    deleteModuleLoading.value = module.id
    await api.adminDeleteElearningModule(course.value.id, module.id)
    // Remover manualmente do array (sem fazer refetch)
    const moduleIndex = course.value.modules.findIndex(m => m.id === module.id)
    if (moduleIndex !== -1) {
      course.value.modules.splice(moduleIndex, 1)
      console.log('✅ Removed module from array:', module.id)
    }
    showToast(t('common.deleted', 'Deleted!'), 'success')
  } catch (error) {
    console.error('Failed to delete module', error)
    showToast(error.response?.data?.message || t('common.deleteFailed', 'Failed to delete'), 'error')
  } finally {
    deleteModuleLoading.value = null
  }
}

function openAddLessonModal(module) {
  lessonForm.value = { 
    id: null, 
    title: '', 
    description: '', 
    lessonType: 'VIDEO', 
    contentUrl: '', 
    required: true,
    selectedFile: null
  }
  lessonUploadResult.value = null
  lessonModuleId.value = module.id
  lessonModal.value.mode = 'add'
  lessonModal.value.open = true
}

function openEditLessonModal(lesson, module) {
  lessonForm.value = {
    id: lesson.id,
    title: lesson.title,
    description: lesson.description,
    lessonType: lesson.lessonType,
    contentUrl: lesson.contentUrl,
    required: lesson.required
  }
  lessonUploadResult.value = null
  lessonModuleId.value = module.id
  lessonModal.value.mode = 'edit'
  lessonModal.value.open = true
}

async function saveLesson() {
  if (lessonModal.value.saving) {
    console.warn('🚫 Duplicate saveLesson call prevented')
    return
  }

  lessonModal.value.saving = true

  try {
    // Validar campos obrigatórios
    if (!lessonForm.value.title) {
      showToast(t('admin.elearning.validation.titleRequired', 'Lesson title is required'), 'error')
      return
    }

    // Para criação, validar que tem ficheiro selecionado
    if (lessonModal.value.mode === 'add' && !lessonForm.value.selectedFile) {
      showToast(t('admin.elearning.validation.fileRequired', 'Please select a file to upload'), 'error')
      return
    }
    
    // Preparar payload - SEM conteúdo (será feito upload depois)
    const payload = {
      title: lessonForm.value.title,
      description: lessonForm.value.description,
      lessonType: lessonForm.value.lessonType,
      contentUrl: '', // Vazio - será preenchido após upload
      required: lessonForm.value.required
    }
    
    let newLesson
    if (lessonModal.value.mode === 'add') {
      newLesson = await api.adminCreateElearningLesson(course.value.id, lessonModuleId.value, payload)
      showToast(t('admin.elearning.toasts.lessonCreated', 'Lesson created!'), 'success')
    } else {
      // Para edit, criar payload específico para UPDATE (sem lessonType)
      const updatePayload = {
        title: lessonForm.value.title,
        description: lessonForm.value.description,
        required: lessonForm.value.required
      }
      newLesson = await api.adminUpdateElearningLesson(course.value.id, lessonModuleId.value, lessonForm.value.id, updatePayload)
      showToast(t('common.saved', 'Saved!'), 'success')
      
      // Atualizar manualmente a lição no array (sem fazer refetch)
      const module = course.value.modules.find(m => m.id === lessonModuleId.value)
      if (module) {
        const lessonIndex = module.lessons.findIndex(l => l.id === lessonForm.value.id)
        if (lessonIndex !== -1) {
          module.lessons[lessonIndex] = { ...module.lessons[lessonIndex], ...newLesson }
          console.log('✅ Updated lesson in module.lessons array')
        }
      }
    }
    
    lessonModal.value.open = false
    
    // Se for criação, iniciar upload da lição com ficheiro
    if (lessonModal.value.mode === 'add' && lessonForm.value.selectedFile) {
      // Adicionar lição ao array manualmente (sem fazer fetch)
      const module = course.value.modules.find(m => m.id === lessonModuleId.value)
      if (module) {
        module.lessons.push(newLesson)
        console.log('✅ Added lesson to module.lessons array')
      }
      
      // Guardar ficheiro e ID para upload
      setPendingUploadFile(newLesson.id, lessonForm.value.selectedFile)
      uploadingLessonId.value = newLesson.id
      console.log('🚀 Set uploadingLessonId:', uploadingLessonId.value)
      console.log('📁 Pending file stored for lesson:', newLesson.id)
      lessonForm.value.selectedFile = null
    } else if (lessonModal.value.mode === 'add') {
      // Se não tem ficheiro, fazer fetch normal
      await fetchCourse()
    }
  } catch (error) {
    console.error('Failed to save lesson', error)
    showToast(error.response?.data?.message || t('common.saveFailed', 'Failed to save'), 'error')
  } finally {
    lessonModal.value.saving = false
  }
}

function findLessonInCourse(lessonId) {
  for (const module of course.value.modules) {
    const lesson = module.lessons.find(l => l.id === lessonId)
    if (lesson) return lesson
  }
  return null
}

async function handleUploadSuccess(uploadResult) {
  try {
    console.log('🎉 Upload success, updating lesson with metadata')
    
    const currentLessonId = uploadingLessonId.value

    // Encontrar a lição e atualizar com os metadados do upload
    const lesson = findLessonInCourse(currentLessonId)
    if (lesson && uploadResult) {
      lesson.contentUrl = uploadResult.contentUrl
      if (uploadResult.thumbnailUrl) {
        lesson.thumbnailUrl = uploadResult.thumbnailUrl
      }
      if (uploadResult.durationSeconds) {
        lesson.durationSeconds = uploadResult.durationSeconds
      }
      console.log('✅ Lesson updated with metadata:', lesson)
    }
    
    removePendingUploadFile(currentLessonId)
    showToast(t('admin.elearning.toasts.contentUploaded', 'Content uploaded successfully!'), 'success')
    uploadingLessonId.value = null
  } catch (error) {
    console.error('Failed to update lesson after upload', error)
    showToast(t('admin.elearning.toasts.uploadError', 'Upload completed but failed to update metadata'), 'error')
  }
}

async function cancelLessonUpload(module, lesson) {
  const lessonId = lesson?.id || null

  uploadingLessonId.value = null
  removePendingUploadFile(lessonId)

  if (!lessonId || !module) {
    return
  }

  const courseId = course.value?.id

  try {
    if (courseId && !lesson.contentUrl) {
      await api.adminDeleteElearningLesson(courseId, module.id, lessonId)
    }
  } catch (error) {
    console.error('Failed to cancel lesson upload', error)
    showToast(error.response?.data?.message || t('admin.elearning.toasts.cancelUploadFailed', 'Failed to cancel upload'), 'error')
  } finally {
    const index = module.lessons.findIndex(l => l.id === lessonId)
    if (index !== -1) {
      module.lessons.splice(index, 1)
      console.log('🗑️ Removed pending lesson after cancel:', lessonId)
    }
  }
}

async function deleteLesson(lesson, module) {
  const confirmed = await uiStore.confirm({
    title: t('common.confirmDelete', 'Delete lesson?'),
    message: t('admin.elearning.detail.deleteLessonConfirm', 'This action cannot be undone.'),
    okText: t('common.delete', 'Delete'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) return

  try {
    deleteLessonLoading.value = lesson.id
    await api.adminDeleteElearningLesson(course.value.id, module.id, lesson.id)
    // Remover manualmente do array (sem fazer refetch)
    const lessonIndex = module.lessons.findIndex(l => l.id === lesson.id)
    if (lessonIndex !== -1) {
      module.lessons.splice(lessonIndex, 1)
      console.log('✅ Removed lesson from array:', lesson.id)
    }
    showToast(t('common.deleted', 'Deleted!'), 'success')
  } catch (error) {
    console.error('Failed to delete lesson', error)
    showToast(error.response?.data?.message || t('common.deleteFailed', 'Failed to delete'), 'error')
  } finally {
    deleteLessonLoading.value = null
  }
}

async function onModulesReorder() {
  const moduleIds = course.value.modules.map(m => m.id)
  try {
    await api.adminReorderElearningModules(course.value.id, moduleIds)
  } catch (error) {
    console.error('Failed to reorder modules', error)
    await fetchCourse()
  }
}

async function onLessonsReorder(module) {
  const lessonIds = module.lessons.map(l => l.id)
  try {
    await api.adminReorderElearningLessons(course.value.id, module.id, lessonIds)
  } catch (error) {
    console.error('Failed to reorder lessons', error)
    await fetchCourse()
  }
}

function goBack() {
  router.push({ name: 'admin-elearning' })
}
</script>

