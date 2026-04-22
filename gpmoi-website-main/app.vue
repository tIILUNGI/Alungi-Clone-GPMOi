<template>
  <NuxtLayout>
    <NuxtPage />
  </NuxtLayout>
</template>

<script setup>
const runtimeConfig = useRuntimeConfig().public

useHead({
  link: [
    { rel: 'preconnect', href: 'https://fonts.googleapis.com' },
    { rel: 'preconnect', href: 'https://fonts.gstatic.com', crossorigin: '' },
    {
      rel: 'stylesheet',
      href: 'https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap'
    }
  ]
})

useSeoMeta({
  title: 'Academia Ilungi',
  description:
    'Setting the global standard for the next generation of PMOs with future-ready frameworks, certifications, and research.',
  ogTitle: 'Academia Ilungi',
  ogDescription:
    'Setting the global standard for the next generation of PMOs with future-ready frameworks, certifications, and research.',
  ogUrl: runtimeConfig.siteUrl,
  ogImage: runtimeConfig.defaultOgImage,
  twitterCard: 'summary_large_image'
})
</script>

<style>
html {
  scroll-behavior: smooth;
}

body {
  font-family: 'Plus Jakarta Sans', 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
}
</style>
