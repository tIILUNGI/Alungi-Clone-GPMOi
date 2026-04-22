<template>
  <div class="flex flex-col gap-24 py-20">
    <section>
      <BaseContainer size="wide">
        <div class="space-y-6 text-center">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Learning</p>
          <h1 class="text-4xl font-semibold text-gpmo-dark dark:text-white md:text-5xl">
            A continuous learning journey for PMO professionals
          </h1>
          <p class="mx-auto max-w-3xl text-lg text-slate-600 dark:text-slate-300">
            Academia Ilungi learning programmes connect accredited training, masterclasses, and postgraduate partnerships that translate the Academia Ilungi Framework™ into practical outcomes.
          </p>
        </div>
      </BaseContainer>
    </section>

    <section id="training">
      <BaseContainer size="wide">
        <div class="grid gap-10 lg:grid-cols-[1fr,1fr] lg:items-center">
          <div class="space-y-5">
            <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Accredited training for every certification</h2>
            <p class="text-lg text-slate-600 dark:text-slate-300">
              Delivered by Accredited Training & Exam Partners (ATEPs) worldwide, ensuring cultural adaptability and exam readiness.
            </p>
            <ul class="space-y-3 text-sm text-slate-600 dark:text-slate-300">
              <li>• Formats: Online self-paced, virtual live, and in-person workshops</li>
              <li>• Focus: Exam preparation, real-world cases, cultural adaptation</li>
              <li>• Trainers: Certified instructors recognized globally</li>
              <li>• Resources: Practice exams, templates, and scenario labs</li>
            </ul>
            <BaseButton
              to="/learning/request-sessions"
              variant="ghost"
            >
              Request New Sessions Updates
            </BaseButton>
          </div>
          <div class="rounded-3xl border border-slate-200 bg-white p-8 shadow-card dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Training programmes</h3>
            <ul class="mt-4 space-y-3 text-sm text-slate-600 dark:text-slate-300">
              <li>• Certification preparation for CI-PMO™, QP-PMO™, EP-PMO™, and micro-certifications</li>
              <li>• Specialized masterclasses on benefits, auditing, and AI in PMOs</li>
              <li>• Corporate training packages tailored to enterprise and government PMO needs</li>
            </ul>
          </div>
        </div>
      </BaseContainer>
    </section>

    <section id="masterclasses">
      <BaseContainer size="wide">
        <div class="space-y-6">
          <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Masterclasses</h2>
          <div class="grid gap-6 md:grid-cols-2">
            <div class="rounded-2xl border border-slate-200 bg-white p-6 dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Benefits Realisation & Value</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Build convincing value cases and benefits registers, aligning PMOs to enterprise outcomes.
              </p>
            </div>
            <div class="rounded-2xl border border-slate-200 bg-white p-6 dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">PMO Maturity Auditing</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Apply auditing techniques, maturity models, and assurance frameworks recognised by CPMO-A™.
              </p>
            </div>
            <div class="rounded-2xl border border-slate-200 bg-white p-6 dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">AI in PMOs</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Integrate responsible automation, predictive forecasting, and AI governance into PMO operations.
              </p>
            </div>
            <div class="rounded-2xl border border-slate-200 bg-white p-6 dark:border-slate-700 dark:bg-gpmo-midnight/80">
              <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Stakeholder Legitimacy</h3>
              <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
                Strengthen cultural alignment and stakeholder trust across regions and public institutions.
              </p>
            </div>
          </div>
        </div>
      </BaseContainer>
    </section>

    <section id="postgraduate">
      <BaseContainer size="wide">
        <div class="grid gap-10 lg:grid-cols-[1fr,1fr] lg:items-center">
          <div class="space-y-4">
            <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Post-graduate partnerships</h2>
            <p class="text-lg text-slate-600 dark:text-slate-300">
              Collaborations with leading universities and business schools extend PMO expertise into executive leadership and governance studies.
            </p>
            <ul class="space-y-3 text-sm text-slate-600 dark:text-slate-300">
              <li>• Postgraduate Diploma in PMO Management (6–12 months, hybrid)</li>
              <li>• Executive Diploma in Strategic PMO Leadership (executive formats)</li>
              <li>• Elective modules in cultural, public sector, and AI-focused PMO practices</li>
              <li>• Credits transferrable toward advanced degrees</li>
            </ul>
            <BaseButton
              to="/learning/request-programmes"
              variant="secondary"
            >
              Request Programmes
            </BaseButton>
          </div>
          <div class="rounded-3xl border border-gpmo-purple/30 bg-white p-8 shadow-card dark:border-gpmo-purple/50 dark:bg-gpmo-midnight/80">
            <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Why choose Academia Ilungi Learning?</h3>
            <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
              Programmes balance academic rigour with practical application, delivered through accredited partners and global faculty.
            </p>
            <ul class="mt-4 space-y-2 text-sm text-slate-600 dark:text-slate-300">
              <li>• Globally standardised curriculum enriched with local adaptability</li>
              <li>• Continuous journey from foundation to executive leadership</li>
              <li>• Access to alumni networks and applied research groups</li>
            </ul>
          </div>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const runtimeConfig = useRuntimeConfig().public

const learningSchema = computed(() => ({
  '@context': 'https://schema.org',
  '@type': 'EducationalOrganization',
  name: 'Academia Ilungi Learning',
  url: `${runtimeConfig.siteUrl}/learning`,
  description:
    'Training, masterclasses, and post-graduate programmes that prepare PMO professionals for certification and executive leadership.',
  provider: {
    '@type': 'Organization',
    name: runtimeConfig.organizationName,
    url: runtimeConfig.siteUrl
  }
}))

usePageSeo({
  title: 'Learning · Academia Ilungi',
  description:
    'Discover Academia Ilungi accredited training, masterclasses, and post-graduate programmes aligned to the Academia Ilungi Framework™ and global PMO maturity.',
  path: '/learning',
  schemaOrg: learningSchema
})
</script>
