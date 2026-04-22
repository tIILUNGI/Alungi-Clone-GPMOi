<template>
  <div class="flex flex-col gap-24 py-20">
    <section>
      <BaseContainer size="wide">
        <div class="space-y-6 text-center">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Explore</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
            Partner with Academia Ilungi and stay ahead with research-driven insights
          </h1>
          <p class="mx-auto max-w-3xl text-lg text-slate-600 dark:text-slate-300">
            Whether you are a training provider, university, corporation, or government institution, Academia Ilungi partnerships extend the reach of the Academia Ilungi Framework™ and elevate PMO maturity worldwide.
          </p>
        </div>
      </BaseContainer>
    </section>

    <section id="partners">
      <BaseContainer size="wide">
        <div class="grid gap-10 lg:grid-cols-[1fr,1fr] lg:items-start">
          <div class="space-y-5">
            <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Partner categories</h2>
            <p class="text-lg text-slate-600 dark:text-slate-300">
              Collaborate with Academia Ilungi to deliver certifications, integrate curricula, or adopt the Academia Ilungi Framework™ inside your organisation.
            </p>
            <BaseButton
              to="/partners/apply"
              variant="secondary"
            >
              Become a Partner
            </BaseButton>
          </div>
          <div class="grid gap-6">
            <article class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Accredited Training & Exam Partners (ATEPs)</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Deliver official certification preparation and exams with guidance from the Academia Ilungi partner playbook and global faculty network.
              </p>
            </article>
            <article class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Academic Partners</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Integrate the Academia Ilungi Framework™ into post-graduate diplomas and modules with faculty development and research collaboration.
              </p>
            </article>
            <article class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Corporate Partners</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Adopt a governance model that scales PMO value across portfolios with maturity assessments and transformation toolkits.
              </p>
            </article>
            <article class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Government Partners</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Implement public-sector PMOs that prioritise accountability, transparency, and legitimacy aligned to national agendas.
              </p>
            </article>
          </div>
        </div>
      </BaseContainer>
    </section>

    <section id="insights">
      <BaseContainer size="wide">
        <div class="space-y-6">
          <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Insights hub</h2>
          <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
            <article
              v-for="item in insights"
              :key="item.title"
              class="rounded-2xl border border-gpmo-purple/30 bg-white p-6 shadow-sm dark:border-gpmo-purple/50 dark:bg-gpmo-midnight/80"
            >
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">{{ item.title }}</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">{{ item.description }}</p>
            </article>
          </div>
          <div class="flex flex-wrap gap-4">
            <BaseButton variant="ghost" to="/insights">Read the Blog</BaseButton>
            <BaseButton
              variant="ghost"
              href="/The%20Academia Ilungi%20Whitepaper.pdf"
              download="The Academia Ilungi Whitepaper.pdf"
            >
              Download Whitepapers
            </BaseButton>
          </div>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const runtimeConfig = useRuntimeConfig().public

const insights = [
  {
    title: 'Blog Articles',
    description: 'Stay ahead of trends in governance, benefits realization, and cultural adaptability in PMOs.'
  },
  {
    title: 'Case Studies',
    description: 'Learn from corporate, government, and NGO PMO transformations across continents.'
  },
  {
    title: 'Whitepapers',
    description: 'Explore original research on ESG integration, AI adoption, and cultural frameworks in PMOs.'
  },
  {
    title: 'Global Benchmarking Reports',
    description: 'Track annual PMO maturity and impact indicators across sectors worldwide.'
  },
  {
    title: 'Interviews & Thought Leadership',
    description: 'Hear directly from executives and practitioners shaping the future of PMOs.'
  },
  {
    title: 'Partner Spotlights',
  description: 'Discover how partners implement the Academia Ilungi Framework™ to deliver measurable outcomes.'
  }
]

const exploreSchema = computed(() => ({
  '@context': 'https://schema.org',
  '@type': 'WebPage',
  name: 'Academia Ilungi Partnerships and Insights',
  url: `${runtimeConfig.siteUrl}/explore`,
  description:
    'Explore Academia Ilungi partnerships, Accredited Training & Exam Partners, academic collaborations, and access blog, whitepapers, and benchmarking reports.',
  publisher: {
    '@type': 'Organization',
    name: runtimeConfig.organizationName,
    url: runtimeConfig.siteUrl
  }
}))

usePageSeo({
  title: 'Explore · Academia Ilungi',
  description:
    'Partner with the Academia Ilungi and access insights including articles, whitepapers, case studies, and benchmarking reports.',
  path: '/explore',
  schemaOrg: exploreSchema
})
</script>
