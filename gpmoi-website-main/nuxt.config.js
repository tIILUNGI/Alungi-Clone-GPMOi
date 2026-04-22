import { defineNuxtConfig } from 'nuxt/config'

const siteUrl = 'https://ailungi.org'

export default defineNuxtConfig({
  compatibilityDate: '2025-10-28',
  site: {
    url: siteUrl
  },
  routeRules: {
    '/login': { redirect: 'https://app.ailungi.org/auth/sign-in' },
    '/register': { redirect: 'https://app.ailungi.org/auth/register' }
  },
  app: {
    head: {
      titleTemplate: '%s · Academia Ilungi',
      htmlAttrs: { lang: 'pt-AO' },
      meta: [
        { charset: 'utf-8' },
        { name: 'viewport', content: 'width=device-width, initial-scale=1' },
        { name: 'format-detection', content: 'telephone=no' },
        {
          name: 'description',
          content:
            'A Academia Ilungi (AILUNGI) define o padrão global para Governança, Gestão e Compliance através de formação executiva de excelência.'
        },
        { property: 'og:site_name', content: 'Academia Ilungi' },
        { property: 'og:type', content: 'website' },
        { property: 'og:image', content: '/Logo.png' },
        { name: 'theme-color', content: '#3F51B5' }
      ],
      link: [
        { rel: 'icon', type: 'image/x-icon', href: '/favicon.ico?v=2' },
        { rel: 'manifest', href: '/site.webmanifest' }
      ]
    }
  },
  css: ['@/assets/css/tailwind.css'],
  components: {
    dirs: [{ path: '@/components', pathPrefix: false }],
    transform: {
      exclude: [/modulepreload-polyfill\.js$/, /plugin-vue:export-helper/]
    }
  },
  modules: ['@nuxtjs/tailwindcss', '@nuxt/image', '@vueuse/nuxt', 'nuxt-simple-sitemap'],
  runtimeConfig: {
    public: {
      siteUrl,
      defaultOgImage: '/Logo.jpg',
      organizationName: 'Academia Ilungi',
      organizationEmail: 'general@ailungi.org',
      headquarters: 'Geneva, Switzerland',
      gaId: process.env.NUXT_PUBLIC_GA_ID || '',
      partnerApplicationEndpoint: 'https://app.ailungi.org/api/partners/applications',
      postgraduateRequestEndpoint: 'https://app.ailungi.org/api/learning/request-programmes',
      trainingSessionsRequestEndpoint: 'https://app.ailungi.org/api/learning/request-sessions',
      certificateVerificationEndpoint: 'https://app.ailungi.org/api/public/certificates/verification',
      insightsApiBase: 'https://app.ailungi.org'
    }
  },
  sitemap: {
    siteUrl,
    autoLastmod: true,
    defaults: {
      changefreq: 'weekly',
      priority: 0.7
    },
    xsl: false,
    inferStaticPagesAsRoutes: true,
    routes: [
      '/',
      '/membership',
      '/certification',
      '/certification/verify',
      '/learning',
      '/explore',
      '/partners/apply',
      '/partners/terms',
      '/learning/request-programmes',
      '/learning/request-sessions',
      '/insights',
      '/legal/code-of-conduct',
      '/legal/disciplinary-policy',
      '/legal/exam-policy',
      '/legal/privacy-policy',
      '/legal/refund-policy',
      '/legal/terms-and-conditions'
    ]
  },
  nitro: {
    prerender: {
      routes: [
        '/',
        '/membership',
        '/certification',
        '/certification/verify',
        '/learning',
        '/explore',
        '/partners/apply',
        '/partners/terms',
        '/learning/request-programmes',
        '/learning/request-sessions',
        '/insights',
        '/legal/code-of-conduct',
        '/legal/disciplinary-policy',
        '/legal/exam-policy',
        '/legal/privacy-policy',
        '/legal/refund-policy',
        '/legal/terms-and-conditions',
        '/robots.txt'
      ]
    }
  },
  postcss: {
    plugins: {
      tailwindcss: {},
      autoprefixer: {}
    }
  },
  tailwindcss: {
    viewer: false,
    cssPath: '@/assets/css/tailwind.css'
  },
  image: {
    format: ['webp', 'avif', 'png'],
    quality: 80,
    inject: true
  },
  future: {
    compatibilityVersion: 4
  }
})
