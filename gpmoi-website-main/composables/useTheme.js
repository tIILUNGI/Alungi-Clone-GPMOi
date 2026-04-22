import { computed } from 'vue'
import { useColorMode } from '@vueuse/core'

export const useTheme = () => {
  const colorMode = useColorMode({
    storageKey: 'gpmo-theme',
    selector: 'html',
    attribute: 'class',
    modes: {
      light: 'light',
      dark: 'dark'
    },
    initialValue: 'light'
  })

  const isDark = computed(() => colorMode.value === 'dark')

  const toggleTheme = () => {
    colorMode.value = isDark.value ? 'light' : 'dark'
  }

  return {
    colorMode,
    isDark,
    toggleTheme
  }
}
