<template>
  <div class="flex flex-col gap-24 py-20">
    <section>
      <BaseContainer size="wide">
        <div class="grid gap-10 lg:grid-cols-[1.1fr,0.9fr] lg:items-center">
          <div class="space-y-6">
            <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Membership</p>
            <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
              Join a global community advancing PMO excellence
            </h1>
            <p class="text-lg text-slate-600 dark:text-slate-300">
              Membership connects you to research, events, and discounts that accelerate professional growth while aligning your PMO with a global standard.
            </p>
            <BaseButton
              href="https://app.ailungi.org/auth/register"
              size="lg"
            >
              Become a Member
            </BaseButton>
          </div>
          <div class="rounded-3xl border border-gpmo-green/40 bg-white p-8 shadow-card dark:border-gpmo-green/60 dark:bg-gpmo-midnight/80">
            <h2 class="text-xl font-semibold text-gpmo-dark dark:text-white">Top Benefits</h2>
            <ul class="mt-4 space-y-3 text-sm text-slate-600 dark:text-slate-300">
              <li>• Access whitepapers, case studies, and global benchmark surveys.</li>
              <li>• Unlock reduced pricing for all Academia Ilungi certifications.</li>
              <li>• Join regional chapters, global conferences, and online forums.</li>
              <li>• Earn a verifiable digital badge showcasing your membership.</li>
            </ul>
          </div>
        </div>
      </BaseContainer>
    </section>

    <section>
      <BaseContainer size="wide">
        <div class="grid gap-6 lg:grid-cols-2">
          <article class="rounded-2xl border border-slate-200 bg-white p-8 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h2 class="text-2xl font-semibold text-gpmo-dark dark:text-white">Individual Membership</h2>
            <p class="mt-3 text-sm text-slate-600 dark:text-slate-300">
              Designed for professionals seeking certifications, ongoing learning, and a global professional identity.
            </p>
            <ul class="mt-4 space-y-2 text-sm text-slate-600 dark:text-slate-300">
              <li>• All member benefits included</li>
              <li>• Digital badge highlighting member status</li>
              <li>• Access to mentoring and job boards</li>
            </ul>
            <div class="mt-6 flex items-baseline gap-2 text-3xl font-semibold text-gpmo-purple">
              <span>USD $120</span>
              <span class="text-base font-medium text-slate-500">/ year</span>
            </div>
          </article>
          <article class="rounded-2xl border border-gpmo-purple/30 bg-gpmo-sand/50 p-8 shadow-card dark:border-gpmo-purple/50 dark:bg-gpmo-night/80">
            <h2 class="text-2xl font-semibold text-gpmo-dark dark:text-white">Corporate Membership</h2>
            <p class="mt-3 text-sm text-slate-600 dark:text-slate-300">
              Tailored for organizations aiming to certify and develop PMO teams with a scalable governance model.
            </p>
            <ul class="mt-4 space-y-2 text-sm text-slate-600 dark:text-slate-300">
              <li>• 10 transferable individual memberships</li>
              <li>• Corporate logo featured as a partner member</li>
              <li>• Access to group training rates and maturity tools</li>
            </ul>
            <div class="mt-6 flex items-baseline gap-2 text-3xl font-semibold text-gpmo-purple">
              <span>USD $950</span>
              <span class="text-base font-medium text-slate-500">/ year</span>
            </div>
          </article>
        </div>
      </BaseContainer>
    </section>

    <section>
      <BaseContainer size="wide">
        <div class="space-y-6">
          <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Why become a member?</h2>
          <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-3">
            <div
              v-for="benefit in benefits"
              :key="benefit.title"
              class="rounded-2xl border border-slate-200 bg-white p-6 dark:border-slate-700 dark:bg-gpmo-midnight/80"
            >
              <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">{{ benefit.title }}</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">{{ benefit.description }}</p>
            </div>
          </div>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const runtimeConfig = useRuntimeConfig().public

const benefits = [
  {
    title: 'Exclusive Research & Insights',
    description: 'Access whitepapers, case studies, and global benchmark surveys produced by Academia Ilungi researchers.'
  },
  {
    title: 'Certification Discounts',
    description: 'Reduce exam fees across all certifications and micro-certifications for individuals and teams.'
  },
  {
    title: 'Community & Networking',
    description: 'Join regional chapters, online forums, and global events that connect PMO peers and leaders.'
  },
  {
    title: 'Learning Opportunities',
    description: 'Members receive early access to webinars, masterclasses, and specialized training series.'
  },
  {
    title: 'Digital Badge & Recognition',
    description: 'Showcase a verifiable badge demonstrating affiliation with the global PMO standard.'
  },
  {
    title: 'Career Growth',
    description: 'Unlock mentoring programmes, PMO maturity assessment tools, and curated job opportunities.'
  }
]

const membershipSchema = computed(() => ({
  '@context': 'https://schema.org',
  '@type': 'MembershipOrganization',
  name: 'Academia Ilungi Membership',
  url: `${runtimeConfig.siteUrl}/membership`,
  description:
    'Membership at Academia Ilungi connects PMO professionals to research, discounts, events, and career opportunities worldwide.',
  member: {
    '@type': 'Organization',
    name: 'Academia Ilungi'
  },
  offers: [
    {
      '@type': 'Offer',
      name: 'Individual Membership',
      price: 120,
      priceCurrency: 'USD',
      category: 'Individual'
    },
    {
      '@type': 'Offer',
      name: 'Corporate Membership',
      price: 950,
      priceCurrency: 'USD',
      category: 'Corporate'
    }
  ]
}))

usePageSeo({
  title: 'Membership · Academia Ilungi',
  description:
    'Join the Academia Ilungi to access research, discounts, events, and a worldwide network of PMO professionals.',
  path: '/membership',
  schemaOrg: membershipSchema
})
</script>
