import { computed, unref, isRef } from 'vue'

export const usePageSeo = (options = {}) => {
  const runtimeConfig = useRuntimeConfig().public
  const route = useRoute()

  const siteName = runtimeConfig.organizationName || 'Academia Ilungi'
  const title = options.title || 'Academia Ilungi'
  const description = options.description ||
    'Academia Ilungi equips PMO professionals with globally recognized certifications, frameworks, and research.'
  const currentPath = options.path || route.path || '/'
  const canonicalUrl = computed(() => {
    const trimmed = runtimeConfig.siteUrl.replace(/\/$/, '')
    return `${trimmed}${currentPath}`
  })
  const image = options.image || runtimeConfig.defaultOgImage

  useSeoMeta({
    title,
    description,
    ogTitle: title,
    ogDescription: description,
    ogUrl: canonicalUrl,
    ogImage: image,
    twitterCard: 'summary_large_image'
  })

  useHead({
    titleTemplate: (titleChunk) => {
      if (!titleChunk) {
        return siteName
      }

      const normalizedChunk = titleChunk.toLowerCase()
      const normalizedSite = siteName.toLowerCase()

      if (normalizedChunk.includes(normalizedSite)) {
        return titleChunk
      }

      return `${titleChunk} · ${siteName}`
    },
    link: [
      {
        rel: 'canonical',
        href: canonicalUrl
      }
    ],
    meta: options.meta || []
  })

  if (options.schemaOrg) {
    // Support both static objects and reactive computed refs
    if (isRef(options.schemaOrg)) {
      useHead({
        script: computed(() => {
          const schema = unref(options.schemaOrg)
          if (!schema) return []
          return [
            {
              type: 'application/ld+json',
              children: JSON.stringify(schema)
            }
          ]
        })
      })
    } else {
      useHead({
        script: [
          {
            type: 'application/ld+json',
            children: JSON.stringify(options.schemaOrg)
          }
        ]
      })
    }
  }
}
