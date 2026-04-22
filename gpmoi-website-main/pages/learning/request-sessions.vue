<template>
  <div class="flex flex-col gap-16 py-20">
    <section>
      <BaseContainer size="wide">
        <div class="space-y-4">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Training Sessions</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
            Request Training Session Updates
          </h1>
          <p class="max-w-3xl text-lg text-slate-600 dark:text-slate-300">
            Share your details and certification of interest to receive personalized alerts about upcoming training sessions and cohort availability.
          </p>
        </div>
      </BaseContainer>
    </section>

    <section>
      <BaseContainer size="wide">
        <div class="space-y-10 rounded-3xl border border-slate-200 bg-white p-8 shadow-card dark:border-slate-700 dark:bg-gpmo-midnight/80">
          <form class="space-y-8" @submit.prevent="handleSubmit">
            <div class="grid gap-6 md:grid-cols-2">
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Full Name *</span>
                <input
                  v-model="form.fullName"
                  type="text"
                  maxlength="150"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Email *</span>
                <input
                  v-model="form.email"
                  type="email"
                  maxlength="180"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Phone *</span>
                <input
                  v-model="form.phone"
                  type="tel"
                  maxlength="40"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Country *</span>
                <input
                  v-model="form.country"
                  type="text"
                  maxlength="80"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Residence *</span>
                <input
                  v-model="form.residence"
                  type="text"
                  maxlength="120"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Years of Experience *</span>
                <input
                  v-model="form.yearsExperience"
                  type="text"
                  maxlength="80"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Company *</span>
                <input
                  v-model="form.company"
                  type="text"
                  maxlength="120"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Industry *</span>
                <input
                  v-model="form.industry"
                  type="text"
                  maxlength="120"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
              </label>
            </div>

            <label class="block space-y-2">
              <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Seniority Level *</span>
              <input
                v-model="form.seniority"
                type="text"
                maxlength="80"
                required
                class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
              />
            </label>

            <label class="block space-y-2">
              <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Certification of Interest *</span>
              <select
                v-model="form.certificationInterest"
                required
                class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
              >
                <option value="" disabled>Select a certification</option>
                <option
                  v-for="option in certifications"
                  :key="option.code"
                  :value="option.name"
                >
                  {{ option.name }}
                </option>
              </select>
            </label>

            <div class="space-y-4">
              <BaseButton
                type="submit"
                :disabled="!canSubmit"
                class="w-full sm:w-auto"
              >
                <template v-if="formStatus.submitting">Sending...</template>
                <template v-else-if="formStatus.success">Request Sent</template>
                <template v-else>Request Updates</template>
              </BaseButton>
              <p
                v-if="formStatus.error"
                class="text-sm text-red-600 dark:text-red-400"
              >
                {{ formStatus.error }}
              </p>
              <p
                v-if="formStatus.success"
                class="text-sm text-gpmo-green"
              >
                Thank you! We will notify you as soon as new sessions are available.
              </p>
            </div>
          </form>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { computed, reactive } from 'vue'

const runtimeConfig = useRuntimeConfig().public
const submissionEndpoint = runtimeConfig.trainingSessionsRequestEndpoint || ''

const certifications = [
  { code: 'CI-PMO', name: 'Certified Initiated in PMO (CI-PMO™)' },
  { code: 'QP-PMO', name: 'Qualified Professional in PMO (QP-PMO™)' },
  { code: 'EP-PMO', name: 'Executive Practitioner in PMO (EP-PMO™)' },
  { code: 'CR-PMO', name: 'Cultural & Regional PMO (CR-PMO™)' },
  { code: 'PS-PMO', name: 'Public Sector PMO (PS-PMO™)' },
  { code: 'AI-PMO', name: 'Artificial Intelligence in PMO (AI-PMO™)' },
  { code: 'CPMO-A', name: 'Certified PMO Auditor (CPMO-A™)' }
]

const defaultFormState = () => ({
  fullName: '',
  email: '',
  phone: '',
  country: '',
  residence: '',
  yearsExperience: '',
  company: '',
  industry: '',
  seniority: '',
  certificationInterest: ''
})

const form = reactive(defaultFormState())

const formStatus = reactive({ submitting: false, success: false, error: '' })

const requiredFields = [
  'fullName',
  'email',
  'phone',
  'country',
  'residence',
  'yearsExperience',
  'company',
  'industry',
  'seniority',
  'certificationInterest'
]

const isFormValid = computed(() =>
  requiredFields.every((field) => form[field]?.toString().trim().length > 0)
)

const canSubmit = computed(() => isFormValid.value && !formStatus.submitting)

const createPayload = () => ({
  fullName: form.fullName,
  email: form.email,
  phone: form.phone,
  country: form.country,
  residence: form.residence,
  yearsOfExperience: form.yearsExperience,
  company: form.company,
  industry: form.industry,
  seniorityLevel: form.seniority,
  certificationOfInterest: form.certificationInterest
})

const resetStatus = () => {
  formStatus.error = ''
  formStatus.success = false
}

const resetForm = () => {
  Object.assign(form, defaultFormState())
}

const handleSubmit = async () => {
  resetStatus()

  if (!submissionEndpoint) {
    formStatus.error = 'Submission endpoint is not configured. Please contact the Academia Ilungi team.'
    return
  }

  if (!isFormValid.value) {
    formStatus.error = 'Please complete all required fields before submitting.'
    return
  }

  formStatus.submitting = true

  try {
    const response = await $fetch(submissionEndpoint, {
      method: 'POST',
      body: createPayload()
    })

    if (response?.accepted === true) {
      formStatus.success = true
      resetForm()
    }

    if (!formStatus.success) {
      formStatus.error = 'We could not confirm receipt of your request. Please try again later.'
    }
  } catch (error) {
    formStatus.error = 'An error occurred while submitting your request. Please try again or contact support.'
    console.error('Training session request submission failed:', error)
  } finally {
    formStatus.submitting = false
  }
}

usePageSeo({
  title: 'Request Session Updates · Academia Ilungi',
  description:
    'Request alerts about new Academia Ilungi training sessions and secure priority access to upcoming cohorts.',
  path: '/learning/request-sessions'
})
</script>
