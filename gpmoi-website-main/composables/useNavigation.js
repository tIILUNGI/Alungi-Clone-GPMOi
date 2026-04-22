import { computed } from 'vue'

export const useNavigation = () => {
  const items = [
    { label: 'Início', to: '/' },
    { label: 'Certificação', to: '/certification' },
    { label: 'Catálogo de Cursos', to: '/cursos' },
    { label: 'Verificar Certificado', to: '/certification/verify' },
    { label: 'Explore', to: '/explore' },
    { label: 'Percepções', to: '/insights' }
  ]

  return computed(() => items)
}
