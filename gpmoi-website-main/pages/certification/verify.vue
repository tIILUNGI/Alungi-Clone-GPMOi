<template>
  <div class="py-20">
    <BaseContainer size="wide">
      <div class="mx-auto flex max-w-3xl flex-col gap-12">
        <header class="space-y-4 text-center">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Certificate Verification</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white">Verify a Academia Ilungi certificate</h1>
          <p class="text-lg text-slate-600 dark:text-slate-300">
            Enter the verification code or serial number printed on the certificate to confirm its authenticity and status.
          </p>
        </header>

        <form @submit.prevent="onSubmit" class="rounded-2xl border border-slate-200 bg-white p-8 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
          <div class="flex flex-col gap-1">
            <label for="certificate-code" class="text-sm font-medium text-slate-700 dark:text-slate-200">Code or serial number</label>
            <input
              id="certificate-code"
              v-model="code"
              name="certificate-code"
              type="text"
              inputmode="text"
              autocomplete="off"
              maxlength="64"
              class="w-full rounded-lg border border-slate-300 bg-white px-4 py-3 text-base text-slate-900 shadow-sm transition focus:border-gpmo-purple focus:outline-none focus:ring-2 focus:ring-gpmo-purple/20 dark:border-slate-600 dark:bg-gpmo-midnight/60 dark:text-white"
              placeholder="e.g. Academia Ilungi-2024-EP-000123"
              :disabled="isLoading"
            />
          </div>
          <p class="mt-2 text-sm text-slate-500 dark:text-slate-400">
            Verification codes are case sensitive. Remove leading or trailing spaces before submitting.
          </p>
          <div class="mt-6 flex flex-col gap-3 sm:flex-row sm:items-center sm:justify-between">
            <p v-if="feedback.message" :class="feedbackClass" class="text-sm">
              {{ feedback.message }}
            </p>
            <BaseButton type="submit" variant="primary" :disabled="isLoading">
              <span v-if="isLoading">Checking certificate...</span>
              <span v-else>Verify certificate</span>
            </BaseButton>
          </div>
        </form>

        <section v-if="hasDetails" class="space-y-8">
          <div class="rounded-2xl border border-slate-200 bg-white p-8 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <div class="flex flex-col gap-4 sm:flex-row sm:items-start sm:justify-between">
              <div class="space-y-2">
                <h2 class="text-2xl font-semibold text-gpmo-dark dark:text-white">{{ verificationResult.certificationTitle }}</h2>
                <p class="text-sm uppercase tracking-[0.3em] text-gpmo-purple/80">
                  {{ statusMeta[verificationResult.status]?.label || verificationResult.status }} ·
                  {{ verificationResult.certificationLevel || 'Certification' }}
                </p>
                <p v-if="verificationResult.message" class="text-sm text-slate-600 dark:text-slate-300">
                  {{ verificationResult.message }}
                </p>
              </div>
              <span :class="statusPillClass" class="inline-flex items-center rounded-full px-4 py-1 text-sm font-medium">
                {{ statusMeta[verificationResult.status]?.label || verificationResult.status }}
              </span>
            </div>

            <dl class="mt-6 grid gap-6 md:grid-cols-2">
              <div class="space-y-1">
                <dt class="text-sm font-medium text-slate-700 dark:text-slate-300">Holder name</dt>
                <dd class="text-base text-slate-600 dark:text-slate-200">{{ verificationResult.holderName || 'Unavailable' }}</dd>
              </div>
              <div class="space-y-1">
                <dt class="text-sm font-medium text-slate-700 dark:text-slate-300">Holder email</dt>
                <dd class="text-base text-slate-600 dark:text-slate-200">{{ verificationResult.holderEmail || 'Unavailable' }}</dd>
              </div>
              <div class="space-y-1">
                <dt class="text-sm font-medium text-slate-700 dark:text-slate-300">Verification code</dt>
                <dd class="text-base text-slate-600 dark:text-slate-200">{{ verificationResult.verificationCode || 'Unavailable' }}</dd>
              </div>
              <div class="space-y-1">
                <dt class="text-sm font-medium text-slate-700 dark:text-slate-300">Serial number</dt>
                <dd class="text-base text-slate-600 dark:text-slate-200">{{ verificationResult.serialNumber || 'Unavailable' }}</dd>
              </div>
              <div class="space-y-1">
                <dt class="text-sm font-medium text-slate-700 dark:text-slate-300">Issued on</dt>
                <dd class="text-base text-slate-600 dark:text-slate-200">{{ formattedIssueDate }}</dd>
              </div>
              <div class="space-y-1">
                <dt class="text-sm font-medium text-slate-700 dark:text-slate-300">Expires on</dt>
                <dd class="text-base text-slate-600 dark:text-slate-200">{{ formattedExpiryDate }}</dd>
              </div>
            </dl>

            <div v-if="showRevocationDetails" class="mt-6 rounded-xl border border-amber-300 bg-amber-50 p-4 text-sm text-amber-900 dark:border-amber-500/60 dark:bg-amber-500/10 dark:text-amber-200">
              <p class="font-medium">Revocation details</p>
              <p v-if="verificationResult.revocationReason" class="mt-1">Reason: {{ verificationResult.revocationReason }}</p>
              <p v-if="formattedRevokedAt" class="mt-1">Revoked on: {{ formattedRevokedAt }}</p>
            </div>
          </div>

          <div class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Need help?</h3>
            <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
              If the certificate was recently issued, it can take a few minutes before it becomes publicly available. For assistance, contact
              <a :href="`mailto:${runtimeConfig.organizationEmail}`" class="font-medium text-gpmo-purple hover:text-gpmo-purple/80">{{ runtimeConfig.organizationEmail }}</a>
              and include the certificate code and holder name.
            </p>
          </div>
        </section>
      </div>
    </BaseContainer>
  </div>
</template>

<script setup>
import { computed, ref, watch } from 'vue'

const runtimeConfig = useRuntimeConfig().public
const route = useRoute()
const router = useRouter()

const code = ref(typeof route.query.code === 'string' ? route.query.code : '')
const isLoading = ref(false)
const verificationResult = ref(null)
const feedback = ref({ type: 'neutral', message: '' })
const isSyncingQuery = ref(false)

const statusMeta = {
  ACTIVE: {
    label: 'Active',
    pill: 'bg-emerald-50 text-emerald-700 dark:bg-emerald-900/30 dark:text-emerald-200'
  },
  EXPIRED: {
    label: 'Expired',
    pill: 'bg-amber-50 text-amber-700 dark:bg-amber-900/30 dark:text-amber-200'
  },
  REVOKED: {
    label: 'Revoked',
    pill: 'bg-rose-50 text-rose-700 dark:bg-rose-900/30 dark:text-rose-200'
  },
  SUSPENDED: {
    label: 'Suspended',
    pill: 'bg-sky-50 text-sky-700 dark:bg-sky-900/30 dark:text-sky-200'
  }
}

const feedbackClass = computed(() => {
  if (feedback.value.type === 'success') return 'text-emerald-600 dark:text-emerald-300'
  if (feedback.value.type === 'error') return 'text-rose-600 dark:text-rose-300'
  return 'text-slate-600 dark:text-slate-300'
})

const statusPillClass = computed(() => {
  const status = verificationResult.value?.status
  if (!status || !statusMeta[status]) {
    return 'bg-slate-100 text-slate-600 dark:bg-slate-800 dark:text-slate-300'
  }
  return statusMeta[status].pill
})

const formattedIssueDate = computed(() => formatDate(verificationResult.value?.issueDate))
const formattedExpiryDate = computed(() => formatDate(verificationResult.value?.expireDate))
const formattedRevokedAt = computed(() => formatDate(verificationResult.value?.revokedAt, true))
const showRevocationDetails = computed(() => ['REVOKED', 'SUSPENDED'].includes(verificationResult.value?.status || ''))
const hasDetails = computed(() => {
  const result = verificationResult.value
  if (!result) return false
  return ['holderName', 'holderEmail', 'certificationTitle', 'certificationLevel', 'verificationCode', 'serialNumber', 'issueDate', 'expireDate', 'status'].some(
    key => Boolean(result[key])
  )
})

function formatDate(dateString, includeTime = false) {
  if (!dateString) return 'Unavailable'
  const date = new Date(dateString)
  if (Number.isNaN(date.getTime())) return dateString
  return date.toLocaleString('en-US', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    ...(includeTime ? { hour: '2-digit', minute: '2-digit' } : {})
  })
}

function resetFeedback(type = 'neutral', message = '') {
  feedback.value = { type, message }
}

async function verifyCertificate({ syncQuery = true } = {}) {
  const trimmedCode = code.value.trim()

  if (!trimmedCode) {
    verificationResult.value = null
    resetFeedback('error', 'Enter a verification code before submitting.')
    return
  }

  isLoading.value = true
  resetFeedback('neutral', '')

  try {
    code.value = trimmedCode
    if (syncQuery) {
      isSyncingQuery.value = true
      await router.replace({
        path: route.path,
        query: trimmedCode ? { code: trimmedCode } : {}
      })
    }

    const result = await $fetch(runtimeConfig.certificateVerificationEndpoint, {
      method: 'GET',
      query: { code: trimmedCode }
    })

    verificationResult.value = result

    if (result?.valid) {
      resetFeedback('success', result.message || 'This certificate is valid.')
    } else {
      resetFeedback('error', result?.message || 'We could not validate this certificate.')
    }
  } catch (error) {
    const errorMessage =
      (error?.data && (error.data.message || error.data.error)) ||
      error?.message ||
      'We could not verify the certificate. Check the code and try again.'

    // The API returns the same schema even on error responses; surface it if available.
    verificationResult.value = error?.data && typeof error.data === 'object' ? error.data : null
    resetFeedback('error', errorMessage)
  } finally {
    isLoading.value = false
    if (syncQuery) {
      isSyncingQuery.value = false
    }
  }
}

function onSubmit() {
  verifyCertificate()
}

watch(
  () => route.query.code,
  newCode => {
    const normalized = typeof newCode === 'string' ? newCode.trim() : ''
    code.value = normalized

    if (isSyncingQuery.value) {
      return
    }

    if (normalized) {
      verifyCertificate({ syncQuery: false })
    } else {
      verificationResult.value = null
      resetFeedback('neutral', '')
    }
  },
  { immediate: true }
)

usePageSeo({
  title: 'Certificate Verification · Academia Ilungi',
  description: 'Verify the authenticity and current status of Academia Ilungi certificates using their public verification code.',
  path: '/certification/verify'
})
</script>
