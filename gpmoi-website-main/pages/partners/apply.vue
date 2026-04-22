<template>
  <div class="flex flex-col gap-16 py-20">
    <section>
      <BaseContainer size="wide">
        <div class="space-y-4">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Partner Application</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
            Apply to Become a Academia Ilungi Partner
          </h1>
          <p class="max-w-3xl text-lg text-slate-600 dark:text-slate-300">
            Complete the application form to begin your partnership journey. Our team reviews submissions and will reach out with next steps within five business days.
          </p>
        </div>
      </BaseContainer>
    </section>

    <section>
      <BaseContainer size="wide">
        <div class="space-y-10 rounded-3xl border border-slate-200 bg-white p-8 shadow-card dark:border-slate-700 dark:bg-gpmo-midnight/80">
          <form
            class="space-y-12"
            @submit.prevent="handleSubmit"
          >
            <fieldset class="space-y-6">
              <legend class="text-2xl font-semibold text-gpmo-dark dark:text-white">1. Organization Information</legend>
              <div class="grid gap-6 md:grid-cols-2">
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Legal Organization Name *</span>
                  <input
                    v-model="form.legalOrganizationName"
                    type="text"
                    maxlength="200"
                    required
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Trading/Brand Name (if different)</span>
                  <input
                    v-model="form.tradingName"
                    type="text"
                    maxlength="200"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Country of Registration *</span>
                  <input
                    v-model="form.countryOfRegistration"
                    type="text"
                    maxlength="120"
                    required
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Year Established</span>
                  <input
                    v-model="form.yearEstablished"
                    type="number"
                    min="0"
                    max="9999"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
              </div>
              <div class="space-y-3">
                <span class="text-sm font-semibold text-gpmo-dark dark:text-white">Organization Type</span>
                <div class="grid gap-3 sm:grid-cols-2 lg:grid-cols-4">
                  <label
                    v-for="option in organizationTypes"
                    :key="option.value"
                    class="flex items-center gap-3 rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors hover:border-gpmo-purple focus-within:border-gpmo-purple dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:hover:border-gpmo-green"
                  >
                    <input
                      v-model="form.organizationType"
                      type="radio"
                      :value="option.value"
                      name="organizationType"
                      class="h-4 w-4 text-gpmo-purple focus:ring-gpmo-purple dark:checked:text-gpmo-green"
                    />
                    <span>{{ option.label }}</span>
                  </label>
                </div>
              </div>
              <div class="grid gap-6 md:grid-cols-2">
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Website</span>
                  <input
                    v-model="form.website"
                    type="url"
                    maxlength="255"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Headquarters Address</span>
                  <input
                    v-model="form.headquartersAddress"
                    type="text"
                    maxlength="500"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Phone Number</span>
                  <input
                    v-model="form.phoneNumber"
                    type="tel"
                    maxlength="60"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">General Email Contact</span>
                  <input
                    v-model="form.generalEmailContact"
                    type="email"
                    maxlength="180"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
              </div>
            </fieldset>

            <fieldset class="space-y-6">
              <legend class="text-2xl font-semibold text-gpmo-dark dark:text-white">2. Primary Contact Person</legend>
              <div class="grid gap-6 md:grid-cols-2">
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Full Name *</span>
                  <input
                    v-model="form.primaryContactName"
                    type="text"
                    maxlength="150"
                    required
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Title / Position (optional)</span>
                  <input
                    v-model="form.primaryContactTitle"
                    type="text"
                    maxlength="120"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Direct Phone Number</span>
                  <input
                    v-model="form.primaryContactPhone"
                    type="tel"
                    maxlength="60"
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Email Address *</span>
                  <input
                    v-model="form.primaryContactEmail"
                    type="email"
                    maxlength="180"
                    required
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
              </div>
            </fieldset>

            <fieldset class="space-y-6">
              <legend class="text-2xl font-semibold text-gpmo-dark dark:text-white">3. Partnership Category</legend>
              <div class="grid gap-3 md:grid-cols-2 lg:grid-cols-4">
                <label
                  v-for="option in partnershipCategories"
                  :key="option.value"
                  class="flex items-center gap-3 rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors hover:border-gpmo-purple focus-within:border-gpmo-purple dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:hover:border-gpmo-green"
                >
                  <input
                    v-model="form.partnershipCategory"
                    type="radio"
                    :value="option.value"
                    name="partnershipCategory"
                    class="h-4 w-4 text-gpmo-purple focus:ring-gpmo-purple dark:checked:text-gpmo-green"
                  />
                  <span>{{ option.label }}</span>
                </label>
              </div>
            </fieldset>

            <fieldset class="space-y-6">
              <legend class="text-2xl font-semibold text-gpmo-dark dark:text-white">4. Rationale for Partnership</legend>
              <p class="text-sm text-slate-600 dark:text-slate-300">
                Share a short statement outlining your motivations, how you intend to use the Academia Ilungi Framework™, and the value the partnership creates for your stakeholders.
              </p>
              <label class="block space-y-2">
                <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Partnership Rationale *</span>
                <textarea
                  v-model="form.partnershipRationale"
                  rows="6"
                  minlength="50"
                  maxlength="4000"
                  required
                  class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                />
                <p class="text-xs text-slate-500 dark:text-slate-400">Minimum 50 characters.</p>
              </label>
            </fieldset>

            <fieldset class="space-y-6">
              <legend class="text-2xl font-semibold text-gpmo-dark dark:text-white">5. Partnership Benefits</legend>
              <p class="text-sm text-slate-600 dark:text-slate-300">Select the benefits that align with your goals.</p>
              <p class="text-xs text-slate-500 dark:text-slate-400">At least one benefit must be selected.</p>
              <div class="grid gap-3 md:grid-cols-2">
                <label
                  v-for="option in benefitOptions"
                  :key="option.value"
                  class="flex items-center gap-3 rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors hover:border-gpmo-purple focus-within:border-gpmo-purple dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:hover:border-gpmo-green"
                >
                  <input
                    v-model="form.benefits"
                    type="checkbox"
                    :value="option.value"
                    name="benefits"
                    class="h-4 w-4 text-gpmo-purple focus:ring-gpmo-purple dark:checked:text-gpmo-green"
                  />
                  <span>{{ option.label }}</span>
                </label>
              </div>
            </fieldset>

            <fieldset class="space-y-6">
              <legend class="text-2xl font-semibold text-gpmo-dark dark:text-white">6. Acknowledgement</legend>
              <ul class="list-disc space-y-2 pl-5 text-sm text-slate-600 dark:text-slate-300">
                <li>All information provided is accurate to the best of your knowledge.</li>
                <li>You agree to abide by the <NuxtLink
                  to="/partners/terms"
                  class="text-gpmo-purple hover:underline"
                >Academia Ilungi Partner Terms and Conditions</NuxtLink>.</li>
                <li>Final approval is subject to review by the Academia Ilungi Partner Committee.</li>
              </ul>
              <div class="grid gap-6 md:grid-cols-2">
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Authorized Representative Name *</span>
                  <input
                    v-model="form.authorizedRepresentativeName"
                    type="text"
                    maxlength="150"
                    required
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
                <label class="block space-y-2">
                  <span class="text-sm font-medium text-gpmo-dark dark:text-slate-100">Title / Position *</span>
                  <input
                    v-model="form.authorizedRepresentativeTitle"
                    type="text"
                    maxlength="120"
                    required
                    class="w-full rounded-2xl border border-slate-200 bg-white px-4 py-3 text-sm text-slate-700 shadow-sm transition-colors focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/30 dark:border-slate-700 dark:bg-gpmo-night dark:text-slate-100 dark:focus:border-gpmo-green"
                  />
                </label>
              </div>
            </fieldset>

            <div class="space-y-4">
              <label class="flex items-center gap-3 text-sm text-slate-700 dark:text-slate-200">
                <input
                  v-model="hasAcceptedTerms"
                  type="checkbox"
                  class="h-4 w-4 text-gpmo-purple focus:ring-gpmo-purple dark:checked:text-gpmo-green"
                />
                <span>
                  I have read and agree to the
                  <NuxtLink
                    to="/partners/terms"
                    class="text-gpmo-purple hover:underline"
                  >
                    Academia Ilungi Partner Terms and Conditions
                  </NuxtLink>
                </span>
              </label>
              <BaseButton
                type="submit"
                :variant="formStatus.success ? 'secondary' : 'primary'"
                :disabled="!canSubmit"
                class="w-full sm:w-auto"
              >
                <template v-if="formStatus.submitting">Submitting...</template>
                <template v-else-if="formStatus.success">Application Submitted</template>
                <template v-else>Submit Application</template>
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
                Thank you! We received your application and will respond shortly.
                <span
                  v-if="formStatus.referenceId"
                  class="block text-xs text-gpmo-green/80"
                >
                  Application reference: {{ formStatus.referenceId }}
                </span>
              </p>
            </div>
          </form>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { computed, reactive, ref } from 'vue'

const runtimeConfig = useRuntimeConfig().public
const submissionEndpoint = runtimeConfig.partnerApplicationEndpoint || ''

const organizationTypes = [
  { label: 'Training Provider', value: 'TRAINING_PROVIDER' },
  { label: 'University / Academic Institution', value: 'UNIVERSITY_ACADEMIC_INSTITUTION' },
  { label: 'Corporate Enterprise', value: 'CORPORATE_ENTERPRISE' },
  { label: 'Government Agency', value: 'GOVERNMENT_AGENCY' }
]

const partnershipCategories = [
  { label: 'Accredited Training & Exam Partner (ATEP)', value: 'ACCREDITED_TRAINING_AND_EXAM_PARTNER' },
  { label: 'Academic Partner', value: 'ACADEMIC_PARTNER' },
  { label: 'Corporate Partner', value: 'CORPORATE_PARTNER' },
  { label: 'Government Partner', value: 'GOVERNMENT_PARTNER' }
]

const benefitOptions = [
  { label: 'Certification discounts for staff/students', value: 'CERTIFICATION_DISCOUNTS' },
  { label: 'Joint research/publications', value: 'JOINT_RESEARCH_PUBLICATIONS' },
  { label: 'Access to maturity assessment tools', value: 'ACCESS_TO_MATURITY_ASSESSMENT_TOOLS' },
  { label: 'Participation in benchmarking surveys', value: 'PARTICIPATION_IN_BENCHMARKING_SURVEYS' },
  { label: 'Joint events, webinars, or conferences', value: 'JOINT_EVENTS_WEBINARS_CONFERENCES' }
]

const defaultFormState = () => ({
  legalOrganizationName: '',
  tradingName: '',
  countryOfRegistration: '',
  yearEstablished: '',
  organizationType: organizationTypes[0]?.value ?? '',
  website: '',
  headquartersAddress: '',
  phoneNumber: '',
  generalEmailContact: '',
  primaryContactName: '',
  primaryContactTitle: '',
  primaryContactPhone: '',
  primaryContactEmail: '',
  partnershipCategory: partnershipCategories[0]?.value ?? '',
  partnershipRationale: '',
  benefits: [],
  authorizedRepresentativeName: '',
  authorizedRepresentativeTitle: ''
})

const form = reactive(defaultFormState())

const hasAcceptedTerms = ref(false)
const formStatus = reactive({ submitting: false, success: false, error: '', referenceId: '' })

const MIN_RATIONALE_LENGTH = 50

const requiredFields = [
  'legalOrganizationName',
  'countryOfRegistration',
  'primaryContactName',
  'primaryContactEmail',
  'partnershipRationale',
  'authorizedRepresentativeName',
  'authorizedRepresentativeTitle'
]

const meetsRationaleRequirement = computed(
  () => form.partnershipRationale.trim().length >= MIN_RATIONALE_LENGTH
)

const hasSelectedBenefits = computed(() => form.benefits.length > 0)

const isFormValid = computed(() =>
  requiredFields.every((field) => form[field]?.toString().trim().length > 0) &&
  !!form.organizationType &&
  !!form.partnershipCategory &&
  hasSelectedBenefits.value &&
  meetsRationaleRequirement.value &&
  hasAcceptedTerms.value
)

const canSubmit = computed(() => isFormValid.value && !formStatus.submitting)

const sanitizeOptional = (value) => {
  if (value === null || value === undefined) {
    return null
  }

  const trimmed = value.toString().trim()
  return trimmed.length > 0 ? trimmed : null
}

const parseOptionalYear = (value) => {
  const year = Number.parseInt(value, 10)
  return Number.isNaN(year) ? null : year
}

const createPayload = () => ({
  legalOrganizationName: form.legalOrganizationName.trim(),
  tradingName: sanitizeOptional(form.tradingName),
  countryOfRegistration: form.countryOfRegistration.trim(),
  yearEstablished: parseOptionalYear(form.yearEstablished),
  organizationType: form.organizationType,
  website: sanitizeOptional(form.website),
  headquartersAddress: sanitizeOptional(form.headquartersAddress),
  phoneNumber: sanitizeOptional(form.phoneNumber),
  generalEmailContact: sanitizeOptional(form.generalEmailContact),
  primaryContactName: form.primaryContactName.trim(),
  primaryContactTitle: sanitizeOptional(form.primaryContactTitle),
  primaryContactPhone: sanitizeOptional(form.primaryContactPhone),
  primaryContactEmail: form.primaryContactEmail.trim(),
  partnershipCategory: form.partnershipCategory,
  partnershipRationale: form.partnershipRationale.trim(),
  benefits: [...form.benefits],
  authorizedRepresentativeName: form.authorizedRepresentativeName.trim(),
  authorizedRepresentativeTitle: form.authorizedRepresentativeTitle.trim(),
  acknowledgedTerms: hasAcceptedTerms.value
})

const resetStatus = () => {
  formStatus.error = ''
  formStatus.success = false
  formStatus.referenceId = ''
}

const resetForm = () => {
  Object.assign(form, defaultFormState())
  hasAcceptedTerms.value = false
}

const handleSubmit = async () => {
  resetStatus()

  if (!hasAcceptedTerms.value) {
    formStatus.error = 'Please agree to the Academia Ilungi Partner Terms and Conditions before submitting.'
    return
  }

  if (!submissionEndpoint) {
    formStatus.error = 'Submission endpoint is not configured. Please contact the Academia Ilungi web team.'
    return
  }

  if (!isFormValid.value) {
    formStatus.error = 'Please complete all required fields highlighted in the form.'
    return
  }

  if (!hasSelectedBenefits.value) {
    formStatus.error = 'Select at least one partnership benefit before submitting.'
    return
  }

  if (!meetsRationaleRequirement.value) {
    formStatus.error = `Partnership rationale must include at least ${MIN_RATIONALE_LENGTH} characters.`
    return
  }

  formStatus.submitting = true

  try {
    const response = await $fetch(submissionEndpoint, {
      method: 'POST',
      body: createPayload()
    })

    if (response?.id) {
      formStatus.success = true
      formStatus.referenceId = response.id
      resetForm()
    }

    if (!formStatus.success) {
      formStatus.error = 'We could not confirm receipt of the application. Please try again later.'
    }
  } catch (error) {
    if (error?.status === 400 && error?.data) {
      const validationSummary = Array.isArray(error.data.errors)
        ? error.data.errors
            .map((item) => `${item.field ?? 'field'}: ${item.message ?? 'is invalid'}`)
            .join(' ')
        : ''
      formStatus.error = error.data.message || validationSummary || 'Validation failed. Please review the form entries.'
    } else {
      formStatus.error = 'There was an error submitting the application. Please try again or contact support.'
    }
    console.error('Partner application submission failed:', error)
  } finally {
    formStatus.submitting = false
  }
}

usePageSeo({
  title: 'Partner Application · Academia Ilungi',
  description:
    'Submit your application to become an accredited Academia Ilungi partner and collaborate on certifications, training, and research.',
  path: '/partners/apply'
})
</script>
