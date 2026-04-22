import { ref, computed, watch } from 'vue'

/**
 * Insight content types — mirrors backend enum values (UPPER_CASE)
 */
export const INSIGHT_TYPES = {
  ARTICLE: 'ARTICLE',
  CASE_STUDY: 'CASE_STUDY',
  WHITEPAPER: 'WHITEPAPER',
  INTERVIEW: 'INTERVIEW',
  REPORT: 'REPORT'
}

/**
 * Insight categories — mirrors backend enum values (UPPER_CASE)
 */
export const INSIGHT_CATEGORIES = {
  GOVERNANCE: 'GOVERNANCE',
  BENEFITS_REALIZATION: 'BENEFITS_REALIZATION',
  CULTURAL_ADAPTABILITY: 'CULTURAL_ADAPTABILITY',
  ESG: 'ESG',
  AI_INNOVATION: 'AI_INNOVATION',
  PUBLIC_SECTOR: 'PUBLIC_SECTOR',
  LEADERSHIP: 'LEADERSHIP',
  TRANSFORMATION: 'TRANSFORMATION'
}

/**
 * Type display labels
 */
const TYPE_LABELS = {
  [INSIGHT_TYPES.ARTICLE]: 'Article',
  [INSIGHT_TYPES.CASE_STUDY]: 'Case Study',
  [INSIGHT_TYPES.WHITEPAPER]: 'Whitepaper',
  [INSIGHT_TYPES.INTERVIEW]: 'Interview',
  [INSIGHT_TYPES.REPORT]: 'Report'
}

/**
 * Category display labels
 */
const CATEGORY_LABELS = {
  [INSIGHT_CATEGORIES.GOVERNANCE]: 'Governance',
  [INSIGHT_CATEGORIES.BENEFITS_REALIZATION]: 'Benefits Realization',
  [INSIGHT_CATEGORIES.CULTURAL_ADAPTABILITY]: 'Cultural Adaptability',
  [INSIGHT_CATEGORIES.ESG]: 'ESG',
  [INSIGHT_CATEGORIES.AI_INNOVATION]: 'AI & Innovation',
  [INSIGHT_CATEGORIES.PUBLIC_SECTOR]: 'Public Sector',
  [INSIGHT_CATEGORIES.LEADERSHIP]: 'Leadership',
  [INSIGHT_CATEGORIES.TRANSFORMATION]: 'Transformation'
}

/**
 * Type → badge class mapping used by card components
 */
export const TYPE_BADGE_CLASSES = {
  [INSIGHT_TYPES.ARTICLE]: 'bg-gpmo-purple text-white',
  [INSIGHT_TYPES.CASE_STUDY]: 'bg-gpmo-green text-white',
  [INSIGHT_TYPES.WHITEPAPER]: 'bg-amber-500 text-white',
  [INSIGHT_TYPES.INTERVIEW]: 'bg-sky-500 text-white',
  [INSIGHT_TYPES.REPORT]: 'bg-rose-500 text-white'
}

export const TYPE_BADGE_CLASSES_ALPHA = {
  [INSIGHT_TYPES.ARTICLE]: 'bg-gpmo-purple/90 text-white',
  [INSIGHT_TYPES.CASE_STUDY]: 'bg-gpmo-green/90 text-white',
  [INSIGHT_TYPES.WHITEPAPER]: 'bg-amber-500/90 text-white',
  [INSIGHT_TYPES.INTERVIEW]: 'bg-sky-500/90 text-white',
  [INSIGHT_TYPES.REPORT]: 'bg-rose-500/90 text-white'
}

/* ------------------------------------------------------------------ */
/* Helpers                                                             */
/* ------------------------------------------------------------------ */

const apiBase = () => {
  const config = useRuntimeConfig().public
  return config.insightsApiBase || 'https://app.ailungi.org'
}

/**
 * Get insight type display label
 */
export const getTypeLabel = (type) => TYPE_LABELS[type] || type

/**
 * Get badge CSS class for a type
 */
export const getTypeBadgeClass = (type, alpha = false) => {
  const map = alpha ? TYPE_BADGE_CLASSES_ALPHA : TYPE_BADGE_CLASSES
  return map[type] || 'bg-slate-500 text-white'
}

/**
 * Format ISO date string for display
 */
export const formatDate = (dateString) => {
  if (!dateString) return ''
  const date = new Date(dateString)
  return date.toLocaleDateString('en-US', {
    year: 'numeric',
    month: 'long',
    day: 'numeric'
  })
}

/**
 * Get author initials from full name
 */
export const getAuthorInitials = (name) => {
  if (!name) return ''
  return name.split(' ').map(n => n[0]).join('').substring(0, 2).toUpperCase()
}

/**
 * Get category display label from backend enum value
 */
export const getCategoryLabel = (category) => {
  if (!category) return ''
  return CATEGORY_LABELS[category] || category.replace(/_/g, ' ').replace(/\b\w/g, c => c.toUpperCase())
}

/**
 * Format camelCase metric keys for display
 */
export const formatMetricKey = (key) => {
  return key.replace(/([A-Z])/g, ' $1').replace(/^./, str => str.toUpperCase())
}

/* ------------------------------------------------------------------ */
/* Composable: list page data                                          */
/* ------------------------------------------------------------------ */

/**
 * Fetches paginated, filtered list of published insights.
 * Used by the /insights index page.
 */
export const useInsightsList = () => {
  const page = ref(1)
  const limit = ref(12)
  const selectedType = ref(null)
  const selectedCategory = ref(null)
  const searchQuery = ref('')
  const sort = ref('publishedAt:desc')

  const queryParams = computed(() => {
    const params = {
      page: page.value,
      limit: limit.value,
      sort: sort.value
    }
    if (selectedType.value) params.type = selectedType.value
    if (selectedCategory.value) params.category = selectedCategory.value
    if (searchQuery.value) params.search = searchQuery.value
    return params
  })

  const { data: response, status, error, refresh } = useFetch(
    () => `${apiBase()}/api/insights`,
    {
      query: queryParams,
      key: 'insights-list',
      watch: [queryParams]
    }
  )

  const insights = computed(() => response.value?.data || [])
  const meta = computed(() => response.value?.meta || { currentPage: 1, totalPages: 1, totalItems: 0, itemsPerPage: 12 })
  const filters = computed(() => response.value?.filters || { types: [], categories: [] })
  const loading = computed(() => status.value === 'pending')

  // Build filter options with "All" prepended
  const typeFilters = computed(() => {
    const all = [{ label: 'All Types', value: null }]
    const items = (filters.value.types || []).map(f => ({
      label: f.label,
      value: f.value,
      count: f.count
    }))
    return [...all, ...items]
  })

  const categoryFilters = computed(() => {
    const all = [{ label: 'All Topics', value: null }]
    const items = (filters.value.categories || []).map(f => ({
      label: f.label,
      value: f.value,
      count: f.count
    }))
    return [...all, ...items]
  })

  const clearFilters = () => {
    searchQuery.value = ''
    selectedType.value = null
    selectedCategory.value = null
    page.value = 1
  }

  // Reset to page 1 when filters change
  watch([selectedType, selectedCategory, searchQuery], () => {
    page.value = 1
  })

  return {
    insights,
    meta,
    filters,
    typeFilters,
    categoryFilters,
    loading,
    error,
    page,
    limit,
    selectedType,
    selectedCategory,
    searchQuery,
    sort,
    clearFilters,
    refresh
  }
}

/* ------------------------------------------------------------------ */
/* Composable: featured insights                                       */
/* ------------------------------------------------------------------ */

/**
 * Fetches featured insights for the hero/spotlight section.
 */
export const useFeaturedInsights = () => {
  const { data: response, status, error } = useFetch(
    () => `${apiBase()}/api/insights`,
    {
      query: { featured: true, limit: 3 },
      key: 'insights-featured'
    }
  )

  const insights = computed(() => response.value?.data || [])
  const loading = computed(() => status.value === 'pending')

  return { insights, loading, error }
}

/* ------------------------------------------------------------------ */
/* Composable: single insight detail                                   */
/* ------------------------------------------------------------------ */

/**
 * Fetches a single insight by slug, including related insights.
 * Used by the /insights/[slug] page.
 */
export const useInsightDetail = (slug) => {
  const { data: response, status, error } = useFetch(
    () => `${apiBase()}/api/insights/${slug}`,
    {
      key: `insight-${slug}`
    }
  )

  const insight = computed(() => response.value?.data || null)
  const related = computed(() => response.value?.related || [])
  const loading = computed(() => status.value === 'pending')

  return { insight, related, loading, error }
}
