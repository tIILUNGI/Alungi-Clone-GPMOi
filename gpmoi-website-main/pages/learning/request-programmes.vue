<template>
  <div class="flex flex-col gap-16 py-20">
    <section>
      <BaseContainer size="wide">
        <div class="space-y-4">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Post-graduate</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
            Request Postgraduate Programmes
          </h1>
          <p class="max-w-3xl text-lg text-slate-600 dark:text-slate-300">
            Share your details to receive information about postgraduate partnerships, timetables, admission requirements, and hybrid formats offered by our academic collaborators.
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

            <div class="space-y-4">
              <BaseButton
                type="submit"
                :disabled="!canSubmit"
                class="w-full sm:w-auto"
              >
                <template v-if="formStatus.submitting">Sending...</template>
                <template v-else-if="formStatus.success">Request Sent</template>
                <template v-else>Submit Request</template>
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
                Thank you! We will contact you with more information about the available programmes.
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
const submissionEndpoint = runtimeConfig.postgraduateRequestEndpoint || ''

const defaultFormState = () => ({
  fullName: '',
  email: '',
  phone: '',
  country: '',
  residence: '',
  yearsExperience: '',
  company: '',
  industry: '',
  seniority: ''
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
  'seniority'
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
  seniorityLevel: form.seniority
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
    console.error('Postgraduate request submission failed:', error)
  } finally {
    formStatus.submitting = false
  }
}

usePageSeo({
  title: 'Request Postgraduate Programmes · Academia Ilungi',
  description:
    'Request detailed information about postgraduate programmes and academic partnerships available through the Academia Ilungi.',
  path: '/learning/request-programmes'
})
</script>
