import { ref } from 'vue'

/**
 * Newsletter subscription composable.
 * Calls POST /api/newsletter/subscribe on the backend.
 */
export const useNewsletter = () => {
  const config = useRuntimeConfig().public
  const apiBase = config.insightsApiBase || 'https://app.ailungi.org'

  const email = ref('')
  const loading = ref(false)
  const success = ref(false)
  const error = ref(null)

  const subscribe = async () => {
    if (!email.value) return

    loading.value = true
    success.value = false
    error.value = null

    try {
      await $fetch(`${apiBase}/api/newsletter/subscribe`, {
        method: 'POST',
        body: { email: email.value }
      })

      success.value = true
      email.value = ''
    } catch (err) {
      const status = err?.response?.status
      if (status === 409) {
        error.value = 'This email is already subscribed.'
      } else {
        error.value = 'Something went wrong. Please try again later.'
      }
    } finally {
      loading.value = false
    }
  }

  const reset = () => {
    email.value = ''
    success.value = false
    error.value = null
  }

  return {
    email,
    loading,
    success,
    error,
    subscribe,
    reset
  }
}
