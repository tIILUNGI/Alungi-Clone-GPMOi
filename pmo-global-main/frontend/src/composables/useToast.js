import { useUiStore } from '@/stores/ui'

export function useToast() {
  const uiStore = useUiStore()

  const showToast = (message, type = 'info') => {
    if (uiStore && uiStore.pushToast) {
      uiStore.pushToast(message, type)
    } else {
      // Fallback to console
      console.log(`[${type.toUpperCase()}] ${message}`)
    }
  }

  return {
    showToast
  }
}