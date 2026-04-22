<template>
  <form @submit.prevent="handleSubmit" class="space-y-8">
    <!-- Basic Info -->
    <div class="space-y-6">
      <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
        {{ t('admin.insights.form.basicInfo', 'Basic information') }}
      </h3>

      <div class="grid gap-6 md:grid-cols-2">
        <FormField :label="t('admin.insights.form.title', 'Title')" :error="errors.title" class="md:col-span-2">
          <input v-model="form.title" class="input" :placeholder="t('admin.insights.form.titlePlaceholder', 'Give your insight a compelling title')" required />
        </FormField>

        <FormField :label="t('admin.insights.form.type', 'Type')" :error="errors.type">
          <select v-model="form.type" class="input" required>
            <option value="" disabled>{{ t('admin.insights.form.selectType', 'Select type') }}</option>
            <option v-for="opt in typeOptions" :key="opt.value" :value="opt.value">{{ opt.label }}</option>
          </select>
        </FormField>

        <FormField :label="t('admin.insights.form.category', 'Category')" :error="errors.category">
          <select v-model="form.category" class="input" required>
            <option value="" disabled>{{ t('admin.insights.form.selectCategory', 'Select category') }}</option>
            <option v-for="opt in categoryOptions" :key="opt.value" :value="opt.value">{{ opt.label }}</option>
          </select>
        </FormField>

        <FormField :label="t('admin.insights.form.author', 'Author')" :error="errors.authorId">
          <select v-model="form.authorId" class="input" required :disabled="authorsLoading">
            <option value="" disabled>{{ t('admin.insights.form.selectAuthor', 'Select author') }}</option>
            <option v-for="author in authors" :key="author.id" :value="author.id">{{ author.name }}</option>
          </select>
        </FormField>

        <FormField :label="t('admin.insights.form.readTime', 'Read time (minutes)')" :hint="t('admin.insights.form.readTimeHint', 'Leave blank to auto-calculate')">
          <input v-model.number="form.readTimeMinutes" type="number" class="input" min="1" :placeholder="t('admin.insights.form.readTimePlaceholder', 'e.g. 8')" />
        </FormField>
      </div>

      <FormField :label="t('admin.insights.form.excerpt', 'Excerpt')" :error="errors.excerpt">
        <textarea v-model="form.excerpt" class="input" rows="3" :placeholder="t('admin.insights.form.excerptPlaceholder', 'Brief summary displayed on cards and lists')" required />
      </FormField>

      <!-- TinyMCE Rich Text Editor -->
      <FormField :label="t('admin.insights.form.content', 'Content')" :error="errors.content">
        <div :key="editorKey">
          <Editor
            v-model="form.content"
            license-key="gpl"
            :init="editorConfig"
          />
        </div>
      </FormField>
    </div>

    <!-- Media & Links -->
    <div class="space-y-6">
      <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
        {{ t('admin.insights.form.mediaTitle', 'Media & links') }}
      </h3>

      <!-- Featured Image Upload -->
      <FormField :label="t('admin.insights.form.featuredImage', 'Featured image')">
        <div class="space-y-3">
          <div v-if="form.featuredImage" class="relative group w-full max-w-md">
            <img :src="form.featuredImage" alt="Featured" class="w-full h-48 object-cover rounded-lg border border-gray-200 dark:border-gray-700" />
            <button
              type="button"
              class="absolute top-2 right-2 p-1.5 rounded-full bg-red-500 text-white opacity-0 group-hover:opacity-100 transition-opacity shadow-lg"
              @click="form.featuredImage = ''"
            >
              <XMarkIcon class="w-4 h-4" />
            </button>
          </div>
          <div class="flex items-center gap-3">
            <label
              class="inline-flex items-center gap-2 cursor-pointer rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 px-4 py-2.5 text-sm font-medium text-gray-700 dark:text-gray-300 shadow-sm hover:bg-gray-50 dark:hover:bg-gray-700 transition-colors"
            >
              <ArrowUpTrayIcon class="w-4 h-4" />
              {{ uploadingImage ? t('common.uploading', 'Uploading...') : t('admin.insights.form.uploadImage', 'Upload image') }}
              <input type="file" accept="image/*" class="hidden" :disabled="uploadingImage" @change="handleImageUpload" />
            </label>
            <span class="text-xs text-gray-500 dark:text-gray-400">{{ t('admin.insights.form.imageFormats', 'JPEG, PNG, GIF, WebP — Max 20 MB') }}</span>
          </div>
        </div>
      </FormField>

      <!-- Download File Upload (for whitepapers/reports) -->
      <FormField :label="t('admin.insights.form.downloadUrl', 'Download file')" :hint="t('admin.insights.form.downloadUrlHint', 'For whitepapers and reports')">
        <div class="space-y-3">
          <div v-if="form.downloadUrl" class="flex items-center gap-3 p-3 rounded-lg border border-gray-200 dark:border-gray-700 bg-gray-50 dark:bg-gray-800/50">
            <DocumentArrowDownIcon class="w-5 h-5 text-brand-primary flex-shrink-0" />
            <span class="text-sm text-gray-700 dark:text-gray-300 truncate flex-1">{{ form.downloadUrl }}</span>
            <button type="button" class="p-1 text-red-500 hover:text-red-700" @click="form.downloadUrl = ''">
              <XMarkIcon class="w-4 h-4" />
            </button>
          </div>
          <div class="flex items-center gap-3">
            <label
              class="inline-flex items-center gap-2 cursor-pointer rounded-lg border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-800 px-4 py-2.5 text-sm font-medium text-gray-700 dark:text-gray-300 shadow-sm hover:bg-gray-50 dark:hover:bg-gray-700 transition-colors"
            >
              <ArrowUpTrayIcon class="w-4 h-4" />
              {{ uploadingDoc ? t('common.uploading', 'Uploading...') : t('admin.insights.form.uploadDocument', 'Upload document') }}
              <input type="file" accept=".pdf,.doc,.docx,.xls,.xlsx,.txt" class="hidden" :disabled="uploadingDoc" @change="handleDocumentUpload" />
            </label>
            <span class="text-xs text-gray-500 dark:text-gray-400">{{ t('admin.insights.form.docFormats', 'PDF, Word, Excel, TXT — Max 50 MB') }}</span>
          </div>
        </div>
      </FormField>
    </div>

    <!-- Tags -->
    <div class="space-y-6">
      <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
        {{ t('admin.insights.form.tagsTitle', 'Tags') }}
      </h3>

      <FormField :label="t('admin.insights.form.tags', 'Tags')" :hint="t('admin.insights.form.tagsHint', 'Comma-separated list of tags')">
        <input v-model="tagsInput" class="input" :placeholder="t('admin.insights.form.tagsPlaceholder', 'governance, pmo, strategy')" />
      </FormField>

      <div v-if="parsedTags.length" class="flex flex-wrap gap-2">
        <span
          v-for="tag in parsedTags"
          :key="tag"
          class="inline-flex items-center gap-1 rounded-full bg-brand-primary/10 px-3 py-1 text-xs font-medium text-brand-primary"
        >
          {{ tag }}
          <button type="button" class="hover:text-red-600" @click="removeTag(tag)">
            <XMarkIcon class="w-3.5 h-3.5" />
          </button>
        </span>
      </div>
    </div>

    <!-- Interviewee (conditional) -->
    <div v-if="form.type === 'INTERVIEW'" class="space-y-6">
      <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
        {{ t('admin.insights.form.intervieweeTitle', 'Interviewee details') }}
      </h3>

      <div class="grid gap-6 md:grid-cols-3">
        <FormField :label="t('admin.insights.form.intervieweeName', 'Name')">
          <input v-model="form.interviewee.name" class="input" :placeholder="t('admin.insights.form.intervieweeNamePlaceholder', 'Full name')" />
        </FormField>
        <FormField :label="t('admin.insights.form.intervieweeRole', 'Role')">
          <input v-model="form.interviewee.role" class="input" :placeholder="t('admin.insights.form.intervieweeRolePlaceholder', 'Job title')" />
        </FormField>
        <FormField :label="t('admin.insights.form.intervieweeCompany', 'Company')">
          <input v-model="form.interviewee.company" class="input" :placeholder="t('admin.insights.form.intervieweeCompanyPlaceholder', 'Organization')" />
        </FormField>
      </div>
    </div>

    <!-- Metrics -->
    <div class="space-y-6">
      <h3 class="text-lg font-semibold text-gray-900 dark:text-white">
        {{ t('admin.insights.form.metricsTitle', 'Key metrics') }}
      </h3>
      <p class="text-sm text-gray-500 dark:text-gray-400">
        {{ t('admin.insights.form.metricsHint', 'Optional key-value metrics displayed on the insight page. E.g. "ROI Increase" → "45%"') }}
      </p>

      <div v-for="(metric, idx) in metricsList" :key="idx" class="flex items-end gap-3">
        <FormField :label="idx === 0 ? t('admin.insights.form.metricKey', 'Key') : ''" class="flex-1">
          <input v-model="metric.key" class="input" :placeholder="t('admin.insights.form.metricKeyPlaceholder', 'Metric name')" />
        </FormField>
        <FormField :label="idx === 0 ? t('admin.insights.form.metricValue', 'Value') : ''" class="flex-1">
          <input v-model="metric.value" class="input" :placeholder="t('admin.insights.form.metricValuePlaceholder', '45%')" />
        </FormField>
        <button type="button" class="mb-3 p-2 text-red-500 hover:text-red-700" @click="removeMetric(idx)">
          <TrashIcon class="w-5 h-5" />
        </button>
      </div>

      <ActionButton
        type="button"
        variant="ghost"
        size="sm"
        :text="t('admin.insights.form.addMetric', 'Add metric')"
        :left-icon="PlusCircleIcon"
        @click="addMetric"
      />
    </div>

    <!-- Actions -->
    <div class="flex items-center justify-end gap-3 border-t border-gray-200 dark:border-gray-700 pt-6">
      <ActionButton
        type="button"
        variant="outline"
        :text="t('common.cancel', 'Cancel')"
        @click="$emit('cancel')"
      />
      <ActionButton
        type="submit"
        variant="primary"
        :text="submitLabel"
        :loading="saving"
      />
    </div>
  </form>
</template>

<script setup>
import { reactive, ref, computed, onMounted, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import FormField from '@/components/FormField.vue'
import ActionButton from '@/components/ActionButton.vue'
import api from '@/services/api'
import { useToast } from '@/composables/useToast'
import { XMarkIcon, TrashIcon, PlusCircleIcon, ArrowUpTrayIcon, DocumentArrowDownIcon } from '@heroicons/vue/24/outline'

// TinyMCE (self-hosted GPL)
import 'tinymce/tinymce'
import 'tinymce/themes/silver'
import 'tinymce/icons/default'
import 'tinymce/models/dom'
import 'tinymce/skins/ui/oxide/skin.min.css'
import 'tinymce/plugins/advlist'
import 'tinymce/plugins/autolink'
import 'tinymce/plugins/lists'
import 'tinymce/plugins/link'
import 'tinymce/plugins/image'
import 'tinymce/plugins/charmap'
import 'tinymce/plugins/preview'
import 'tinymce/plugins/anchor'
import 'tinymce/plugins/searchreplace'
import 'tinymce/plugins/visualblocks'
import 'tinymce/plugins/code'
import 'tinymce/plugins/fullscreen'
import 'tinymce/plugins/insertdatetime'
import 'tinymce/plugins/media'
import 'tinymce/plugins/table'
import 'tinymce/plugins/help'
import 'tinymce/plugins/wordcount'
import Editor from '@tinymce/tinymce-vue'

const props = defineProps({
  insight: { type: Object, default: null },
  submitLabel: { type: String, default: 'Save' }
})

const emit = defineEmits(['saved', 'cancel'])

const { t } = useI18n()
const { showToast } = useToast()

const saving = ref(false)
const authorsLoading = ref(false)
const authors = ref([])
const errors = reactive({})
const uploadingImage = ref(false)
const uploadingDoc = ref(false)
const editorKey = ref(0)
const justSaved = ref(false)

const editorConfig = {
  height: 400,
  menubar: true,
  base_url: '/tinymce',
  suffix: '.min',
  skin: false,
  content_css: false,
  plugins: [
    'advlist', 'autolink', 'lists', 'link', 'image', 'charmap', 'preview',
    'anchor', 'searchreplace', 'visualblocks', 'code', 'fullscreen',
    'insertdatetime', 'media', 'table', 'help', 'wordcount'
  ],
  toolbar:
    'undo redo | blocks | bold italic forecolor | alignleft aligncenter alignright alignjustify | bullist numlist outdent indent | removeformat | link image table | code fullscreen | help',
  content_style: 'body { font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif; font-size: 14px; line-height: 1.6; color: #374151; }',
  branding: false,
  promotion: false,
  license_key: 'gpl'
}

const form = reactive({
  title: '',
  type: '',
  category: '',
  authorId: '',
  excerpt: '',
  content: '',
  featuredImage: '',
  downloadUrl: '',
  readTimeMinutes: null,
  tags: [],
  interviewee: { name: '', role: '', company: '' },
  metrics: {}
})

const tagsInput = ref('')
const metricsList = ref([])

const typeOptions = computed(() => [
  { value: 'ARTICLE', label: t('admin.insights.type.ARTICLE', 'Article') },
  { value: 'CASE_STUDY', label: t('admin.insights.type.CASE_STUDY', 'Case Study') },
  { value: 'WHITEPAPER', label: t('admin.insights.type.WHITEPAPER', 'Whitepaper') },
  { value: 'INTERVIEW', label: t('admin.insights.type.INTERVIEW', 'Interview') },
  { value: 'REPORT', label: t('admin.insights.type.REPORT', 'Report') }
])

const categoryOptions = computed(() => [
  { value: 'GOVERNANCE', label: t('admin.insights.category.GOVERNANCE', 'Governance') },
  { value: 'BENEFITS_REALIZATION', label: t('admin.insights.category.BENEFITS_REALIZATION', 'Benefits Realization') },
  { value: 'CULTURAL_ADAPTABILITY', label: t('admin.insights.category.CULTURAL_ADAPTABILITY', 'Cultural Adaptability') },
  { value: 'ESG', label: t('admin.insights.category.ESG', 'ESG') },
  { value: 'AI_INNOVATION', label: t('admin.insights.category.AI_INNOVATION', 'AI & Innovation') },
  { value: 'PUBLIC_SECTOR', label: t('admin.insights.category.PUBLIC_SECTOR', 'Public Sector') },
  { value: 'LEADERSHIP', label: t('admin.insights.category.LEADERSHIP', 'Leadership') },
  { value: 'TRANSFORMATION', label: t('admin.insights.category.TRANSFORMATION', 'Transformation') }
])

const parsedTags = computed(() => {
  return tagsInput.value
    .split(',')
    .map((t) => t.trim())
    .filter(Boolean)
})

const isDirty = computed(() => {
  if (justSaved.value) return false
  return !!(form.title || form.type || form.category || form.excerpt || form.content)
})

defineExpose({ isDirty })

onMounted(async () => {
  await loadAuthors()
  if (props.insight) populateForm(props.insight)
})

watch(() => props.insight, (val) => {
  if (val) populateForm(val)
})

async function loadAuthors() {
  authorsLoading.value = true
  try {
    const response = await api.adminListAllAuthors()
    authors.value = Array.isArray(response) ? response : []
  } catch (error) {
    console.error('Failed to load authors', error)
  } finally {
    authorsLoading.value = false
  }
}

function populateForm(insight) {
  form.title = insight.title || ''
  form.type = insight.type || ''
  form.category = insight.category || ''
  // Handle nested author object — API returns { author: { id, name, ... } }
  form.authorId = insight.author?.id || insight.authorId || ''
  form.excerpt = insight.excerpt || ''
  form.content = insight.content || ''
  form.featuredImage = insight.featuredImage || ''
  form.downloadUrl = insight.downloadUrl || ''
  form.readTimeMinutes = insight.readTimeMinutes || null
  form.tags = insight.tags || []
  tagsInput.value = (insight.tags || []).join(', ')

  if (insight.interviewee) {
    form.interviewee.name = insight.interviewee.name || ''
    form.interviewee.role = insight.interviewee.role || ''
    form.interviewee.company = insight.interviewee.company || ''
  }

  if (insight.metrics && typeof insight.metrics === 'object') {
    metricsList.value = Object.entries(insight.metrics).map(([key, value]) => ({ key, value }))
  }

  // Force TinyMCE to reinit with new content
  editorKey.value++
}

// ---- File uploads ----

async function handleImageUpload(event) {
  const file = event.target.files?.[0]
  if (!file) return
  event.target.value = ''

  uploadingImage.value = true
  try {
    const result = await api.adminUploadInsightImage(file)
    form.featuredImage = result.url
    showToast(t('admin.insights.toasts.imageUploaded', 'Image uploaded successfully.'), 'success')
  } catch (error) {
    console.error('Failed to upload image', error)
    showToast(error.response?.data?.message || t('admin.insights.toasts.imageUploadError', 'Failed to upload image.'), 'error')
  } finally {
    uploadingImage.value = false
  }
}

async function handleDocumentUpload(event) {
  const file = event.target.files?.[0]
  if (!file) return
  event.target.value = ''

  uploadingDoc.value = true
  try {
    const result = await api.adminUploadInsightDocument(file)
    form.downloadUrl = result.url
    showToast(t('admin.insights.toasts.documentUploaded', 'Document uploaded successfully.'), 'success')
  } catch (error) {
    console.error('Failed to upload document', error)
    showToast(error.response?.data?.message || t('admin.insights.toasts.documentUploadError', 'Failed to upload document.'), 'error')
  } finally {
    uploadingDoc.value = false
  }
}

function removeTag(tag) {
  const tags = parsedTags.value.filter((t) => t !== tag)
  tagsInput.value = tags.join(', ')
}

function addMetric() {
  metricsList.value.push({ key: '', value: '' })
}

function removeMetric(idx) {
  metricsList.value.splice(idx, 1)
}

async function handleSubmit() {
  // Clear errors
  Object.keys(errors).forEach((k) => delete errors[k])

  // Build payload
  const payload = {
    title: form.title,
    type: form.type,
    category: form.category,
    authorId: form.authorId,
    excerpt: form.excerpt,
    content: form.content,
    featuredImage: form.featuredImage || null,
    downloadUrl: form.downloadUrl || null,
    readTimeMinutes: form.readTimeMinutes || null,
    tags: parsedTags.value,
    interviewee: form.type === 'INTERVIEW' ? {
      name: form.interviewee.name || null,
      role: form.interviewee.role || null,
      company: form.interviewee.company || null
    } : null,
    metrics: {}
  }

  // Rebuild metrics from list
  metricsList.value.forEach((m) => {
    if (m.key && m.key.trim()) {
      payload.metrics[m.key.trim()] = m.value || ''
    }
  })

  saving.value = true
  try {
    let result
    if (props.insight?.id) {
      result = await api.adminUpdateInsight(props.insight.id, payload)
    } else {
      result = await api.adminCreateInsight(payload)
    }
    justSaved.value = true
    emit('saved', result)
  } catch (error) {
    console.error('Failed to save insight', error)
    if (error.response?.data?.errors) {
      const serverErrors = error.response.data.errors
      Object.assign(errors, serverErrors)
    }
  } finally {
    saving.value = false
  }
}
</script>
