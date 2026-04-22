import { ref, computed } from 'vue'
import { useI18n } from 'vue-i18n'

export function usePasswordValidation() {
  const { t } = useI18n()
  
  const validationResults = ref({
    length: false,
    uppercase: false,
    lowercase: false,
    number: false,
    special: false,
    noCommon: true,
    noSequential: true,
    noRepeated: true,
    _currentPassword: ''
  })

  const commonPasswords = [
    'password', '123456', '12345678', 'qwerty', 'abc123', 'password123',
    'admin', 'letmein', 'welcome', 'monkey', '1234567890', 'password1',
    '123456789', 'welcome123', 'admin123', 'qwerty123', '111111', '000000',
    'senha', 'senha123', 'administrador'
  ]

  const validatePassword = (password) => {
    if (!password) {
      validationResults.value = {
        length: false,
        uppercase: false,
        lowercase: false,
        number: false,
        special: false,
        noCommon: true,
        noSequential: true,
        noRepeated: true,
        _currentPassword: ''
      }
      return
    }

    // Store current password for computed properties
    validationResults.value._currentPassword = password

    // Length check
    validationResults.value.length = password.length >= 6

    // Character type checks
    validationResults.value.uppercase = /[A-Z]/.test(password)
    validationResults.value.lowercase = /[a-z]/.test(password)
    validationResults.value.number = /[0-9]/.test(password)
    validationResults.value.special = /[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]/.test(password)

    // Common password check
    const lowerPassword = password.toLowerCase()
    validationResults.value.noCommon = !commonPasswords.some(weak => 
      lowerPassword.includes(weak)
    )

    // Sequential pattern check
    validationResults.value.noSequential = !hasSequentialPattern(password)

    // Repeated characters check
    validationResults.value.noRepeated = !hasRepeatedChars(password)
  }

  const hasSequentialPattern = (password) => {
    const lower = password.toLowerCase()
    
    // Check for ascending sequences (abc, 123, etc)
    for (let i = 0; i < lower.length - 2; i++) {
      const c1 = lower.charCodeAt(i)
      const c2 = lower.charCodeAt(i + 1)
      const c3 = lower.charCodeAt(i + 2)
      
      if (c2 === c1 + 1 && c3 === c2 + 1) {
        return true
      }
    }
    
    // Check for descending sequences (cba, 321, etc)
    for (let i = 0; i < lower.length - 2; i++) {
      const c1 = lower.charCodeAt(i)
      const c2 = lower.charCodeAt(i + 1)
      const c3 = lower.charCodeAt(i + 2)
      
      if (c2 === c1 - 1 && c3 === c2 - 1) {
        return true
      }
    }
    
    return false
  }

  const hasRepeatedChars = (password) => {
    for (let i = 0; i < password.length - 3; i++) {
      const c = password.charAt(i)
      if (password.charAt(i + 1) === c && 
          password.charAt(i + 2) === c && 
          password.charAt(i + 3) === c) {
        return true
      }
    }
    return false
  }

  const isPasswordStrong = computed(() => {
    const results = validationResults.value
    
    if (!results.length) return false
    if (!results.noCommon || !results.noSequential || !results.noRepeated) return false

    // Count character types
    const characterTypes = [
      results.uppercase,
      results.lowercase,
      results.number,
      results.special
    ].filter(Boolean).length

    // For passwords 6-7 characters, require at least 3 character types
    // We need to check current password length - use a ref for this
    const currentPassword = validationResults.value._currentPassword || ''
    if (results.length && currentPassword.length <= 7) {
      return characterTypes >= 3
    }

    // For passwords 8+ characters, require at least 2 character types
    return characterTypes >= 2
  })

  const passwordStrength = computed(() => {
    if (!validationResults.value.length) return 0
    
    const results = validationResults.value
    let score = 0
    
    // Basic requirements
    if (results.length) score += 20
    if (results.uppercase) score += 15
    if (results.lowercase) score += 15
    if (results.number) score += 15
    if (results.special) score += 20
    
    // Security requirements
    if (results.noCommon) score += 5
    if (results.noSequential) score += 5
    if (results.noRepeated) score += 5
    
    return Math.min(score, 100)
  })

  const strengthLabel = computed(() => {
    const strength = passwordStrength.value
    if (strength < 40) return { text: t('auth.passwordStrength.weak'), color: 'text-red-600' }
    if (strength < 70) return { text: t('auth.passwordStrength.medium'), color: 'text-yellow-600' }
    return { text: t('auth.passwordStrength.strong'), color: 'text-green-600' }
  })

  const getValidationErrors = (password) => {
    if (!password) return []
    
    const errors = []
    const results = validationResults.value
    
    if (!results.length) {
      errors.push(t('auth.passwordValidation.minLength'))
    }
    
    if (!results.noCommon) {
      errors.push(t('auth.passwordValidation.tooCommon'))
    }
    
    if (!results.noSequential) {
      errors.push(t('auth.passwordValidation.sequential'))
    }
    
    if (!results.noRepeated) {
      errors.push(t('auth.passwordValidation.repeated'))
    }

    // Character type requirements
    const characterTypes = [
      results.uppercase,
      results.lowercase,
      results.number,
      results.special
    ].filter(Boolean).length

    if (password.length <= 7 && characterTypes < 3) {
      errors.push(t('auth.passwordValidation.complexityShort'))
    } else if (password.length >= 8 && characterTypes < 2) {
      errors.push(t('auth.passwordValidation.complexityLong'))
    }
    
    return errors
  }

  return {
    validationResults,
    validatePassword,
    isPasswordStrong,
    passwordStrength,
    strengthLabel,
    getValidationErrors
  }
}