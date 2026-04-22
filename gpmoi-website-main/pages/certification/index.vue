<template>
  <div class="flex flex-col gap-24 py-20">
    <section>
      <BaseContainer size="wide">
        <div class="space-y-6 text-center">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Certification</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
            Certifications that scale with your PMO journey
          </h1>
          <p class="mx-auto max-w-3xl text-lg text-slate-600 dark:text-slate-300">
            From foundation to executive and micro-specializations, Academia Ilungi certifications validate PMO capability, cultural adaptability, and innovation readiness.
          </p>
        </div>
      </BaseContainer>
    </section>

    <section>
      <BaseContainer size="wide">
        <div class="space-y-10">
          <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Leading certifications</h2>
          <div class="grid gap-8 lg:grid-cols-3">
            <article
              v-for="cert in leadingCertifications"
              :key="cert.name"
              class="flex h-full flex-col rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80"
            >
              <p class="text-xs font-semibold uppercase tracking-[0.3em] text-gpmo-purple/80">{{ cert.level }}</p>
              <h3 class="mt-3 text-xl font-semibold text-gpmo-dark dark:text-white">{{ cert.name }}</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">{{ cert.overview }}</p>
              <div class="mt-4 space-y-2 text-sm text-slate-600 dark:text-slate-300">
                <p><strong>Who it's for:</strong> {{ cert.target }}</p>
                <p><strong>Why it matters:</strong> {{ cert.value }}</p>
              </div>
              <ul class="mt-4 space-y-1 text-sm text-slate-600 dark:text-slate-300">
                <li>Format: {{ cert.exam.format }}</li>
                <li>Questions: {{ cert.exam.questions }}</li>
                <li>Duration: {{ cert.exam.duration }}</li>
                <li>Passing score: {{ cert.exam.passing }}</li>
              </ul>
              <div class="mt-6 text-sm text-slate-500 dark:text-slate-400">
                <p>Member fee: {{ cert.pricing.member }}</p>
                <p>Non-member fee: {{ cert.pricing.nonMember }}</p>
              </div>
            </article>
          </div>
        </div>
      </BaseContainer>
    </section>

    <section>
      <BaseContainer size="wide">
        <div class="space-y-10">
          <div class="flex flex-col gap-4 lg:flex-row lg:items-center lg:justify-between">
            <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Micro-certifications</h2>
            <p class="max-w-2xl text-sm text-slate-600 dark:text-slate-300">
              Deepen expertise across culture, public sector, AI, and auditing with focused credentials that build on the Academia Ilungi Framework™.
            </p>
          </div>
          <div class="grid gap-6 md:grid-cols-2">
            <article
              v-for="cert in microCertifications"
              :key="cert.name"
              class="rounded-2xl border border-gpmo-purple/30 bg-white p-6 shadow-sm dark:border-gpmo-purple/50 dark:bg-gpmo-midnight/80"
            >
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">{{ cert.name }}</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">{{ cert.overview }}</p>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300"><strong>Who it's for:</strong> {{ cert.target }}</p>
              <ul class="mt-4 space-y-1 text-sm text-slate-600 dark:text-slate-300">
                <li>Format: {{ cert.exam.format }}</li>
                <li>Questions: {{ cert.exam.questions }}</li>
                <li>Duration: {{ cert.exam.duration }}</li>
                <li>Passing score: {{ cert.exam.passing }}</li>
              </ul>
              <div class="mt-4 text-sm text-slate-500 dark:text-slate-400">
                <p>Member fee: {{ cert.pricing.member }}</p>
                <p>Non-member fee: {{ cert.pricing.nonMember }}</p>
              </div>
            </article>
          </div>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const leadingCertifications = [
  {
    level: 'Foundation',
    name: 'Certified Initiated in PMO (CI-PMO™)',
    overview:
      'Validates knowledge of governance, delivery, culture, and innovation within the Academia Ilungi Framework™ for professionals starting their PMO journey.',
    target: 'Early-career PMO professionals, students, team members, and consultants needing baseline PMO knowledge.',
    value:
      'Provides a shared language for PMO structures and introduces charter, stakeholder, and benefits tools as a gateway to advanced certifications.',
    exam: {
      format: 'Online, proctored, multiple-choice',
      questions: '40',
      duration: '60 minutes',
      passing: '70%'
    },
    pricing: {
      member: 'USD $180',
      nonMember: 'USD $250'
    }
  },
  {
    level: 'Practitioner',
    name: 'Qualified Professional in PMO (QP-PMO™)',
    overview:
      'Confirms the ability to manage and scale PMOs, driving benefits realization and strategic alignment across portfolios.',
    target: 'PMO officers, coordinators, mid-level managers, and consultants guiding PMO transformations.',
    value:
      'Demonstrates portfolio management, benefits delivery, and enterprise scaling capabilities for stakeholder credibility.',
    exam: {
      format: 'Online, proctored, scenario-based multiple-choice',
      questions: '100',
      duration: '120 minutes',
      passing: '70%'
    },
    pricing: {
      member: 'USD $250',
      nonMember: 'USD $350'
    }
  },
  {
    level: 'Executive',
    name: 'Executive Practitioner in PMO (EP-PMO™)',
    overview:
      'Recognizes senior leaders shaping enterprise and government PMOs that drive transformation, cultural legitimacy, and innovation.',
    target: 'Executives, directors, government officials, and advisors leading enterprise PMO strategy.',
    value:
      'Positions PMOs as strategic governance engines embedding ESG, resilience, and innovation across programmes.',
    exam: {
      format: 'Online, proctored, scenario-based multiple-choice',
      questions: '120',
      duration: '180 minutes',
      passing: '70%'
    },
    pricing: {
      member: 'USD $350',
      nonMember: 'USD $450'
    }
  }
]

const microCertifications = [
  {
    name: 'Cultural & Regional PMO (CR-PMO™)',
    overview:
      'Equips professionals to adapt PMOs to cultural, regional, and community contexts considering traditions, authority structures, and conflict resolution.',
    target: 'PMO practitioners in diverse regions, government and NGO staff, consultants tailoring PMOs to local requirements.',
    exam: {
      format: 'Online, proctored, multiple-choice',
      questions: '40',
      duration: '60 minutes',
      passing: '70%'
    },
    pricing: {
      member: 'USD $120',
      nonMember: 'USD $200'
    }
  },
  {
    name: 'Public Sector PMO (PS-PMO™)',
    overview:
      'Focuses on accountability, transparency, and legitimacy for PMOs within ministries, government programmes, and public institutions.',
    target: 'Public-sector PMO staff, consultants, and policy advisors overseeing state programmes.',
    exam: {
      format: 'Online, proctored, scenario-based multiple-choice',
      questions: '50',
      duration: '75 minutes',
      passing: '70%'
    },
    pricing: {
      member: 'USD $125',
      nonMember: 'USD $225'
    }
  },
  {
    name: 'Artificial Intelligence in PMO (AI-PMO™)',
    overview:
      'Demonstrates responsible integration of AI, automation, and digital tools to enhance PMO governance, reporting, and forecasting.',
    target: 'PMO officers, managers, and consultants leading digital transformation and advanced analytics initiatives.',
    exam: {
      format: 'Online, proctored, scenario-based multiple-choice',
      questions: '40',
      duration: '60 minutes',
      passing: '70%'
    },
    pricing: {
      member: 'USD $150',
      nonMember: 'USD $250'
    }
  },
  {
    name: 'Certified PMO Auditor (CPMO-A™)',
    overview:
      'Validates expertise in auditing PMO governance, delivery, value, and cultural alignment for independent maturity assessments.',
    target: 'Auditors, assurance professionals, senior PMO officers, and consultants performing PMO maturity reviews.',
    exam: {
      format: 'Online, proctored, scenario-based multiple-choice',
      questions: '60',
      duration: '90 minutes',
      passing: '70%'
    },
    pricing: {
      member: 'USD $175',
      nonMember: 'USD $275'
    }
  }
]

const runtimeConfig = useRuntimeConfig().public

const certificationSchema = computed(() => ({
  '@context': 'https://schema.org',
  '@type': 'CourseCatalog',
  name: 'Academia Ilungi Certification Catalog',
  url: `${runtimeConfig.siteUrl}/certification`,
  description:
    'Explore Academia Ilungi certifications covering foundational, practitioner, executive, and micro-credentials for PMO professionals worldwide.',
  provider: {
    '@type': 'Organization',
    name: runtimeConfig.organizationName,
    url: runtimeConfig.siteUrl
  }
}))

usePageSeo({
  title: 'Certification · Academia Ilungi',
  description:
    'Discover Academia Ilungi certifications spanning foundation (CI-PMO™), practitioner (QP-PMO™), executive (EP-PMO™), and specialized micro-credentials.',
  path: '/certification',
  schemaOrg: certificationSchema
})
</script>
