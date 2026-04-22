<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <section class="card border-none bg-gradient-to-r from-brand-primary/10 via-brand-primary/5 to-transparent shadow-md">
      <div class="flex flex-col gap-4 px-6 py-8 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-3">
          <span class="inline-flex items-center gap-2 rounded-full bg-white/90 px-3 py-1.5 text-sm font-medium text-brand-primary shadow-sm">
            <SparklesIcon class="h-4 w-4" />
            {{ t('admin.elearning.create.badge', 'Create new course') }}
          </span>
          <h1 class="flex items-center gap-3 text-3xl font-bold text-gray-900 dark:text-white">
            <AcademicCapIcon class="h-9 w-9 text-brand-primary" />
            {{ t('admin.elearning.create.title', 'Create e-learning course') }}
          </h1>
          <p class="max-w-2xl text-sm text-gray-600 dark:text-gray-300">
            {{ t('admin.elearning.create.subtitle', 'Create a new course with basic information. After creation, you can add modules, lessons and manage the structure.') }}
          </p>
        </div>
        <ActionButton
          variant="ghost"
          size="sm"
          :left-icon="ArrowLeftIcon"
          :text="t('common.back', 'Back')"
          @click="goBack"
        />
      </div>
    </section>

    <section class="card space-y-6 p-6">
      <form class="space-y-6" @submit.prevent="handleSubmit">
        <div class="grid gap-6">
          <FormField 
            :label="t('admin.elearning.form.title', 'Course title')" 
            :error="fieldErrors.title"
            required
          >
            <input
              v-model="form.title"
              class="input"
              :placeholder="t('admin.elearning.form.titlePlaceholder', 'Enter the course title')"
              :aria-invalid="Boolean(fieldErrors.title)"
            />
          </FormField>

          <FormField 
            :label="t('admin.elearning.form.descriptionField', 'Description')"
          >
            <textarea
              v-model="form.description"
              class="input resize-y"
              rows="4"
              :placeholder="t('admin.elearning.form.descriptionPlaceholder', 'Describe the course content and learning outcomes')"
            />
            <template #hint>
              <p class="text-xs text-gray-500 dark:text-gray-400">
                {{ t('admin.elearning.form.descriptionHint', 'This will appear in the course listing.') }}
              </p>
            </template>
          </FormField>

          <FormField 
            :label="t('admin.elearning.form.certification', 'Certification')"
            :error="fieldErrors.certificationId"
            required
          >
            <select
              v-model="form.certificationId"
              class="input"
              :disabled="certificationsLoading || saving"
              :aria-invalid="Boolean(fieldErrors.certificationId)"
            >
              <option value="">
                {{ t('admin.elearning.form.selectCertification', 'Select a certification') }}
              </option>
              <option v-for="option in certificationOptions" :key="option.value" :value="option.value">
                {{ option.label }}
              </option>
            </select>
            <template #hint>
              <p class="text-xs text-gray-500 dark:text-gray-400">
                {{ t('admin.elearning.form.certificationHint', 'The certification this course will be associated with.') }}
              </p>
            </template>
          </FormField>

          <FormField 
            :label="t('admin.elearning.form.sequential', 'Sequential course')"
          >
            <label class="flex items-center gap-3 cursor-pointer">
              <input
                v-model="form.sequential"
                type="checkbox"
                class="h-4 w-4 rounded border-gray-300 text-brand-primary focus:ring-brand-primary"
                :disabled="saving"
              />
              <span class="text-sm text-gray-700 dark:text-gray-300">
                {{ t('admin.elearning.form.sequentialDescription', 'Require students to complete lessons in order') }}
              </span>
            </label>
            <template #hint>
              <p class="text-xs text-gray-500 dark:text-gray-400">
                {{ t('admin.elearning.form.sequentialHint', 'When enabled, students must complete each lesson before accessing the next one. When disabled, students can access any lesson anytime.') }}
              </p>
            </template>
          </FormField>
        </div>

        <div class="flex items-center justify-end gap-3 border-t border-gray-100 pt-6 dark:border-gray-800">
          <ActionButton
            type="button"
            variant="ghost"
            :text="t('common.cancel', 'Cancel')"
            :disabled="saving"
            @click="goBack"
          />
          <ActionButton
            type="submit"
            variant="primary"
            :text="t('common.create', 'Create')"
            :loading="saving"
          />
        </div>
      </form>
    </section>
  </div>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { AcademicCapIcon, SparklesIcon, ArrowLeftIcon } from '@heroicons/vue/24/outline'
import ActionButton from '@/components/ActionButton.vue'
import FormField from '@/components/FormField.vue'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'

const router = useRouter()
const { t } = useI18n()
const { showToast } = useToast()

const certificationsLoading = ref(false)
const certificationOptionsRaw = ref([])
const saving = ref(false)
const fieldErrors = ref({})

const form = ref({
  title: '',
  description: '',
  certificationId: '',
  sequential: true
})

const certificationOptions = computed(() => certificationOptionsRaw.value)

onMounted(() => {
  fetchCertifications()
})

async function fetchCertifications() {
  try {
    certificationsLoading.value = true
    const response = await api.adminListCertifications({ page: 0, size: 200, sort: 'title,asc' })
    const items = Array.isArray(response?.content) ? response.content : Array.isArray(response) ? response : response?.items ?? []
    certificationOptionsRaw.value = items.map((cert) => ({
      value: cert.id,
      label: [cert.code, cert.title].filter(Boolean).join(' — ') || cert.title || cert.code
    }))
  } catch (error) {
    console.error('Failed to load certifications', error)
  } finally {
    certificationsLoading.value = false
  }
}

async function handleSubmit() {
  fieldErrors.value = {}
  
  // Validação básica
  if (!form.value.title?.trim()) {
    fieldErrors.value.title = t('common.required', 'Required')
    return
  }

  if (!form.value.certificationId?.trim()) {
    fieldErrors.value.certificationId = t('common.required', 'Required')
    return
  }

  if (saving.value) return
  saving.value = true
  
  try {
    const payload = {
      title: form.value.title,
      description: form.value.description,
      certificationId: form.value.certificationId,
      sequential: form.value.sequential
    }
    
    const created = await api.adminCreateElearningCourse(payload)
    const courseId = created?.id
    
    showToast(t('admin.elearning.toasts.created', 'Course created successfully!'), 'success')
    
    if (courseId) {
      router.push({ name: 'admin-elearning-course', params: { courseId } })
    } else {
      router.push({ name: 'admin-elearning' })
    }
  } catch (error) {
    console.error('Failed to create course', error)
    const backendMessage = error.response?.data?.message
    showToast(backendMessage || t('admin.elearning.toasts.createError', 'Unable to create the course'), 'error')
  } finally {
    saving.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-elearning' })
}
</script>
