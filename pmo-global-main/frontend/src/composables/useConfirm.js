import { ref } from 'vue'

const showConfirm = ref(false)
const confirmConfig = ref({})
const resolveConfirm = ref(null)

export function useConfirm() {
  const confirm = (config) => {
    return new Promise((resolve) => {
      confirmConfig.value = {
        title: config.title || 'Confirm Action',
        message: config.message || 'Are you sure?',
        confirmText: config.confirmText || 'Confirm',
        cancelText: config.cancelText || 'Cancel',
        variant: config.variant || 'primary', // primary, danger, warning
        ...config
      }
      
      resolveConfirm.value = resolve
      showConfirm.value = true
    })
  }

  const handleConfirm = () => {
    showConfirm.value = false
    if (resolveConfirm.value) {
      resolveConfirm.value(true)
      resolveConfirm.value = null
    }
  }

  const handleCancel = () => {
    showConfirm.value = false
    if (resolveConfirm.value) {
      resolveConfirm.value(false)
      resolveConfirm.value = null
    }
  }

  return {
    confirm,
    showConfirm,
    confirmConfig,
    handleConfirm,
    handleCancel
  }
}