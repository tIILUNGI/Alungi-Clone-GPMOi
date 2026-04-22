<template>
  <div class="flex flex-col gap-24">
    <HomeHero />
    <ValueProposition />
    <CertificationsGrid />
    <!-- FrameworkSpotlight removed -->
    <MembershipInvite />
    <LearningOpportunities />
    <ExploreConnect />
  </div>
</template>

<script setup>
import { computed } from 'vue'
const runtimeConfig = useRuntimeConfig().public

const schemaOrg = computed(() => ({
  '@context': 'https://schema.org',
  '@type': 'Organization',
  name: runtimeConfig.organizationName,
  url: runtimeConfig.siteUrl,
  email: runtimeConfig.organizationEmail,
  logo: `${runtimeConfig.siteUrl}/images/gpmo.png`,
  contactPoint: [
    {
      '@type': 'ContactPoint',
      contactType: 'Customer Support',
      email: runtimeConfig.organizationEmail
    }
  ],
  sameAs: ['https://www.linkedin.com/company/global-pmo-institute', 'https://ailungi.org'],
  address: {
    '@type': 'PostalAddress',
    addressLocality: runtimeConfig.headquarters,
    addressCountry: 'Switzerland'
  }
}))

usePageSeo({
  title: 'Academia Ilungi · Future-ready PMOs',
  description:
    'Academia Ilungi equips professionals, organizations, and governments with future-ready PMO certifications, frameworks, and research.',
  schemaOrg
})
</script>
