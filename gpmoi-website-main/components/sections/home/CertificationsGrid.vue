<template>
  <section class="py-20">
    <BaseContainer size="wide">
      <div class="flex flex-col gap-12 lg:flex-row lg:items-start lg:justify-between">
        <div class="max-w-xl space-y-4">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Certifications</p>
          <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white md:text-4xl">
            Build your career with globally recognized credentials
          </h2>
          <p class="text-lg text-slate-600 dark:text-slate-300">
            Choose from foundational, practitioner, executive, and micro-certifications to match your PMO growth path.
          </p>
          <BaseButton to="/certification">
            Explore Certifications
          </BaseButton>
        </div>
        <div class="grid flex-1 gap-6 sm:grid-cols-2">
          <article
            v-for="cert in certifications"
            :key="cert.name"
            class="group flex h-full flex-col rounded-2xl border border-slate-200 bg-white p-6 shadow-sm transition-shadow hover:shadow-card dark:border-slate-700 dark:bg-gpmo-midnight/80"
          >
            <p class="text-xs font-semibold uppercase tracking-[0.3em] text-gpmo-purple/80">{{ cert.tier }}</p>
            <h3 class="mt-3 text-xl font-semibold text-gpmo-dark dark:text-white">{{ cert.name }}</h3>
            <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">{{ cert.description }}</p>
            <ul class="mt-4 flex flex-wrap gap-2">
              <li
                v-for="badge in cert.tags"
                :key="badge"
                class="rounded-full bg-gpmo-sand px-3 py-1 text-xs font-medium text-gpmo-purple dark:bg-white/10 dark:text-white"
              >
                {{ badge }}
              </li>
            </ul>
            <div class="mt-6 flex items-center justify-between text-sm text-slate-500 dark:text-slate-400">
              <span>Members: {{ cert.memberPrice }}</span>
              <span>Non-members: {{ cert.nonMemberPrice }}</span>
            </div>
          </article>
        </div>
      </div>
    </BaseContainer>
  </section>
</template>

<script setup>
const certifications = [
  {
    tier: 'Foundation',
    name: 'Certified Initiated in PMO (CI-PMO™)',
    description: 'Validates the core language of PMO practice and the structures needed to launch consistent governance.',
    tags: ['40 questions', '60 minutes', '70% to pass'],
    memberPrice: 'USD $180',
    nonMemberPrice: 'USD $250'
  },
  {
    tier: 'Practitioner',
    name: 'Qualified Professional in PMO (QP-PMO™)',
    description: 'Strengthens credibility in managing portfolios, benefits, and scalable PMOs across enterprises.',
    tags: ['100 questions', '120 minutes', 'Scenario-based'],
    memberPrice: 'USD $250',
    nonMemberPrice: 'USD $350'
  },
  {
    tier: 'Executive',
    name: 'Executive Practitioner in PMO (EP-PMO™)',
    description: 'Executive-level authority for leaders shaping enterprise and public-sector PMOs that deliver legitimacy and innovation.',
    tags: ['120 questions', '180 minutes', 'Strategic focus'],
    memberPrice: 'USD $350',
    nonMemberPrice: 'USD $450'
  },
  {
    tier: 'Micro-cert',
    name: 'Specialized Tracks',
    description: 'CR-PMO™, PS-PMO™, AI-PMO™, CPMO-A™ — tailored to culture, public sector, AI, and PMO auditing specialisations.',
    tags: ['Flexible', 'Focused', 'Future-ready'],
    memberPrice: 'From USD $120',
    nonMemberPrice: 'From USD $200'
  }
]
</script>
