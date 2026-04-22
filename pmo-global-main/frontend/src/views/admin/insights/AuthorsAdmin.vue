<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header -->
    <header class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
      <div class="space-y-2">
        <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
          <UserGroupIcon class="h-9 w-9 text-brand-primary" />
          {{ t('admin.authors.list.title', 'Authors') }}
        </h1>
        <p class="text-sm text-gray-600 dark:text-gray-400">
          {{ t('admin.authors.list.subtitle', 'Manage the authors who write content for the Insights Hub.') }}
        </p>
      </div>
      <div class="flex items-center gap-3">
        <ActionButton
          variant="ghost"
          size="sm"
          :text="t('common.refresh', 'Refresh')"
          :left-icon="ArrowPathIcon"
          :loading="loading"
          @click="loadAuthors()"
        />
        <ActionButton
          variant="primary"
          size="sm"
          :text="t('admin.authors.list.newAuthor', 'New author')"
          :left-icon="PlusCircleIcon"
          @click="openCreateModal"
        />
      </div>
    </header>

    <!-- Authors Card Grid -->
    <section>
      <!-- Loading skeleton -->
      <div v-if="loading" class="grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
        <div v-for="i in 6" :key="i" class="card p-6 animate-pulse">
          <div class="flex items-center gap-4 mb-4">
            <div class="h-14 w-14 rounded-full bg-gray-200 dark:bg-gray-700"></div>
            <div class="flex-1 space-y-2">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-3/4"></div>
              <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-1/2"></div>
            </div>
          </div>
          <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-full mb-2"></div>
          <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-2/3"></div>
        </div>
      </div>

      <!-- Empty state -->
      <div v-else-if="!authors.length" class="card p-12 text-center">
        <UserGroupIcon class="mx-auto h-12 w-12 text-gray-400 dark:text-gray-600" />
        <h3 class="mt-3 text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.authors.list.emptyTitle', 'No authors found') }}
        </h3>
        <p class="mt-1 text-sm text-gray-500 dark:text-gray-400">
          {{ t('admin.authors.list.emptyDescription', 'Create your first author to start publishing insights.') }}
        </p>
        <div class="mt-6">
          <ActionButton
            variant="primary"
            size="sm"
            :text="t('admin.authors.list.newAuthor', 'New author')"
            :left-icon="PlusCircleIcon"
            @click="openCreateModal"
          />
        </div>
      </div>

      <!-- Cards grid -->
      <div v-else class="grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
        <div
          v-for="author in authors"
          :key="author.id"
          class="card p-6 hover:shadow-lg transition-shadow duration-200"
        >
          <div class="flex items-start justify-between mb-4">
            <div class="flex items-center gap-4">
              <img
                v-if="author.avatar"
                :src="author.avatar"
                :alt="author.name"
                class="h-14 w-14 rounded-full object-cover ring-2 ring-white dark:ring-gray-800 shadow-sm"
              />
              <div v-else class="flex h-14 w-14 items-center justify-center rounded-full bg-brand-primary/10 ring-2 ring-white dark:ring-gray-800 shadow-sm">
                <UserIcon class="h-7 w-7 text-brand-primary" />
              </div>
              <div class="min-w-0">
                <h3 class="font-semibold text-gray-900 dark:text-white truncate">{{ author.name }}</h3>
                <p v-if="author.role" class="text-sm text-gray-500 dark:text-gray-400 truncate">{{ author.role }}</p>
              </div>
            </div>
          </div>

          <p v-if="author.bio" class="text-sm text-gray-600 dark:text-gray-400 line-clamp-2 mb-4">{{ author.bio }}</p>

          <div class="flex items-center justify-between pt-4 border-t border-gray-100 dark:border-gray-700/50">
            <div class="flex items-center gap-4 text-xs text-gray-500 dark:text-gray-400">
              <span class="inline-flex items-center gap-1">
                <DocumentTextIcon class="w-3.5 h-3.5" />
                {{ author.insightCount ?? 0 }} {{ t('admin.authors.list.insights', 'insights') }}
              </span>
              <span v-if="author.createdAt">{{ formatDate(author.createdAt) }}</span>
            </div>
            <div class="flex items-center gap-1">
              <button
                type="button"
                class="inline-flex h-8 w-8 items-center justify-center rounded-lg text-gray-500 hover:bg-gray-100 hover:text-gray-700 dark:hover:bg-gray-700 dark:hover:text-gray-300 transition-colors"
                :title="t('common.edit', 'Edit')"
                @click="openEditModal(author)"
              >
                <PencilSquareIcon class="w-4 h-4" />
              </button>
              <button
                type="button"
                class="inline-flex h-8 w-8 items-center justify-center rounded-lg text-red-500 hover:bg-red-50 hover:text-red-700 dark:hover:bg-red-900/20 dark:hover:text-red-400 transition-colors"
                :title="t('common.delete', 'Delete')"
                :disabled="actionLoadingId === author.id"
                @click="deleteAuthor(author)"
              >
                <TrashIcon class="w-4 h-4" />
              </button>
            </div>
          </div>
        </div>
      </div>

      <!-- Pagination -->
      <div v-if="page.totalPages > 1" class="flex items-center justify-center gap-2 mt-8">
        <button
          type="button"
          class="px-3 py-1.5 text-sm rounded-lg border border-gray-300 dark:border-gray-600 text-gray-700 dark:text-gray-300 hover:bg-gray-50 dark:hover:bg-gray-700 disabled:opacity-50 disabled:cursor-not-allowed"
          :disabled="page.number === 0"
          @click="loadAuthors(page.number - 1)"
        >
          {{ t('common.previous', 'Previous') }}
        </button>
        <span class="text-sm text-gray-500 dark:text-gray-400">
          {{ page.number + 1 }} / {{ page.totalPages }}
        </span>
        <button
          type="button"
          class="px-3 py-1.5 text-sm rounded-lg border border-gray-300 dark:border-gray-600 text-gray-700 dark:text-gray-300 hover:bg-gray-50 dark:hover:bg-gray-700 disabled:opacity-50 disabled:cursor-not-allowed"
          :disabled="page.number >= page.totalPages - 1"
          @click="loadAuthors(page.number + 1)"
        >
          {{ t('common.next', 'Next') }}
        </button>
      </div>
    </section>

    <!-- Create / Edit modal -->
    <Modal
      :open="modalOpen"
      :title="editingAuthor ? t('admin.authors.modal.editTitle', 'Edit author') : t('admin.authors.modal.createTitle', 'New author')"
      size="md"
      @close="closeModal"
    >
      <form @submit.prevent="handleSaveAuthor" class="space-y-4 p-1">
        <FormField :label="t('admin.authors.form.name', 'Name')" :error="formErrors.name" required>
          <input v-model="authorForm.name" class="input" :class="{ '!border-red-500': formErrors.name }" :placeholder="t('admin.authors.form.namePlaceholder', 'Full name')" />
        </FormField>
        <FormField :label="t('admin.authors.form.role', 'Role')" :error="formErrors.role" required>
          <input v-model="authorForm.role" class="input" :class="{ '!border-red-500': formErrors.role }" :placeholder="t('admin.authors.form.rolePlaceholder', 'e.g. Senior Research Analyst')" />
        </FormField>

        <!-- Avatar Upload -->
        <FormField :label="t('admin.authors.form.avatar', 'Photo')">
          <div class="space-y-3">
            <div class="flex items-center gap-4">
              <img
                v-if="authorForm.avatar"
                :src="authorForm.avatar"
                :alt="authorForm.name"
                class="h-16 w-16 rounded-full object-cover ring-2 ring-gray-200 dark:ring-gray-700"
              />
              <div v-else class="flex h-16 w-16 items-center justify-center rounded-full bg-brand-primary/10 ring-2 ring-gray-200 dark:ring-gray-700">
                <UserIcon class="h-8 w-8 text-brand-primary" />
              </div>
              <div class="flex flex-col gap-2">
                <label
                  class="inline-flex items-center gap-2 cursor-pointer rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 px-3 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 shadow-sm hover:bg-gray-50 dark:hover:bg-gray-700 transition-colors"
                >
                  <ArrowUpTrayIcon class="w-4 h-4" />
                  {{ uploadingAvatar ? t('common.uploading', 'Uploading...') : t('admin.authors.form.uploadPhoto', 'Upload photo') }}
                  <input type="file" accept="image/*" class="hidden" :disabled="uploadingAvatar" @change="handleAvatarUpload" />
                </label>
                <button v-if="authorForm.avatar" type="button" class="text-xs text-red-500 hover:text-red-700 text-left" @click="authorForm.avatar = ''">
                  {{ t('admin.authors.form.removePhoto', 'Remove photo') }}
                </button>
              </div>
            </div>
            <p class="text-xs text-gray-500 dark:text-gray-400">{{ t('admin.authors.form.photoHint', 'Optional. JPEG, PNG, WebP — Max 20 MB') }}</p>
          </div>
        </FormField>

        <FormField :label="t('admin.authors.form.bio', 'Bio')">
          <textarea v-model="authorForm.bio" class="input" rows="3" :placeholder="t('admin.authors.form.bioPlaceholder', 'Short biography')" />
        </FormField>
      </form>

      <template #footer="{ close }">
        <div class="flex justify-end gap-3">
          <ActionButton :text="t('common.cancel', 'Cancel')" variant="outline" size="sm" @click="close" />
          <ActionButton
            :text="editingAuthor ? t('common.save', 'Save') : t('admin.authors.modal.create', 'Create')"
            variant="primary"
            size="sm"
            :loading="saving"
            @click="handleSaveAuthor"
          />
        </div>
      </template>
    </Modal>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import { useUiStore } from '@/stores/ui'
import ActionButton from '@/components/ActionButton.vue'
import FormField from '@/components/FormField.vue'
import Modal from '@/components/Modal.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import { toDayjs } from '@/utils/temporal'
import {
  UserGroupIcon,
  ArrowPathIcon,
  PlusCircleIcon,
  PencilSquareIcon,
  TrashIcon,
  UserIcon,
  DocumentTextIcon,
  ArrowUpTrayIcon
} from '@heroicons/vue/24/outline'

const { t } = useI18n()
const uiStore = useUiStore()
const { showToast } = useToast()

const loading = ref(false)
const authors = ref([])
const actionLoadingId = ref('')
const saving = ref(false)
const modalOpen = ref(false)
const editingAuthor = ref(null)
const formErrors = reactive({})
const uploadingAvatar = ref(false)

const page = reactive({
  number: 0,
  size: 12,
  totalPages: 0,
  totalElements: 0
})

const authorForm = reactive({
  name: '',
  role: '',
  avatar: '',
  bio: ''
})

onMounted(() => loadAuthors())

async function loadAuthors(requestedPage = page.number) {
  loading.value = true
  try {
    const params = { page: requestedPage, size: page.size, sort: 'name,asc' }
    const response = await api.adminListAuthors(params)
    authors.value = Array.isArray(response?.content) ? response.content : []
    page.number = response?.number ?? requestedPage
    page.totalPages = response?.totalPages ?? 0
    page.totalElements = response?.totalElements ?? authors.value.length
  } catch (error) {
    console.error('Failed to load authors', error)
    showToast(t('admin.authors.toasts.loadError', 'Unable to load authors.'), 'error')
  } finally {
    loading.value = false
  }
}

function openCreateModal() {
  editingAuthor.value = null
  resetForm()
  modalOpen.value = true
}

function openEditModal(author) {
  editingAuthor.value = author
  authorForm.name = author.name || ''
  authorForm.role = author.role || ''
  authorForm.avatar = author.avatar || ''
  authorForm.bio = author.bio || ''
  modalOpen.value = true
}

function closeModal() {
  modalOpen.value = false
  editingAuthor.value = null
  resetForm()
}

function resetForm() {
  authorForm.name = ''
  authorForm.role = ''
  authorForm.avatar = ''
  authorForm.bio = ''
  Object.keys(formErrors).forEach((k) => delete formErrors[k])
}

function validateForm() {
  Object.keys(formErrors).forEach((k) => delete formErrors[k])
  let valid = true

  if (!authorForm.name || authorForm.name.trim().length < 2) {
    formErrors.name = t('admin.authors.validation.nameRequired', 'Name is required (min 2 characters)')
    valid = false
  }

  if (!authorForm.role || authorForm.role.trim().length < 2) {
    formErrors.role = t('admin.authors.validation.roleRequired', 'Role is required (min 2 characters)')
    valid = false
  }

  return valid
}

async function handleAvatarUpload(event) {
  const file = event.target.files?.[0]
  if (!file) return
  event.target.value = ''

  uploadingAvatar.value = true
  try {
    const result = await api.adminUploadAuthorAvatar(file)
    authorForm.avatar = result.url
    showToast(t('admin.authors.toasts.avatarUploaded', 'Photo uploaded successfully.'), 'success')
  } catch (error) {
    console.error('Failed to upload avatar', error)
    showToast(error.response?.data?.message || t('admin.authors.toasts.avatarUploadError', 'Failed to upload photo.'), 'error')
  } finally {
    uploadingAvatar.value = false
  }
}

async function handleSaveAuthor() {
  if (!validateForm()) return

  saving.value = true
  try {
    const payload = {
      name: authorForm.name.trim(),
      role: authorForm.role.trim(),
      avatar: authorForm.avatar || null,
      bio: authorForm.bio?.trim() || null
    }

    if (editingAuthor.value) {
      await api.adminUpdateAuthor(editingAuthor.value.id, payload)
      showToast(t('admin.authors.toasts.updated', 'Author updated.'), 'success')
    } else {
      await api.adminCreateAuthor(payload)
      showToast(t('admin.authors.toasts.created', 'Author created.'), 'success')
    }

    closeModal()
    await loadAuthors()
  } catch (error) {
    console.error('Failed to save author', error)
    if (error.response?.data?.errors) {
      Object.assign(formErrors, error.response.data.errors)
    }
    showToast(t('admin.authors.toasts.saveError', 'Unable to save author.'), 'error')
  } finally {
    saving.value = false
  }
}

async function deleteAuthor(row) {
  const confirmed = await uiStore.confirm({
    title: t('admin.authors.confirm.deleteTitle', 'Delete author?'),
    message: t('admin.authors.confirm.deleteMessage', 'This will permanently remove the author. Authors with published insights cannot be deleted.'),
    confirmText: t('common.confirm', 'Confirm'),
    cancelText: t('common.cancel', 'Cancel')
  })
  if (!confirmed) return

  actionLoadingId.value = row.id
  try {
    await api.adminDeleteAuthor(row.id)
    showToast(t('admin.authors.toasts.deleted', 'Author deleted.'), 'success')
    await loadAuthors()
  } catch (error) {
    console.error('Failed to delete author', error)
    showToast(
      error.response?.data?.message || t('admin.authors.toasts.deleteError', 'Unable to delete author. They may have published insights.'),
      'error'
    )
  } finally {
    actionLoadingId.value = ''
  }
}

function formatDate(value) {
  if (!value) return ''
  const parsed = toDayjs(value)
  if (!parsed) return ''
  return new Intl.DateTimeFormat(undefined, { dateStyle: 'medium' }).format(parsed.toDate())
}
</script>
