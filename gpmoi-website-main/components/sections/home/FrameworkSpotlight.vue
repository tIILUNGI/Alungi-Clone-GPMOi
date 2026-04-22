<template>
  <section
    id="framework"
    class="relative py-20"
  >
    <BaseContainer size="wide">
      <div class="overflow-hidden rounded-3xl border border-gpmo-purple/20 bg-gradient-to-br from-white via-gpmo-sand to-white dark:border-gpmo-purple/40 dark:from-gpmo-midnight dark:via-gpmo-night dark:to-gpmo-midnight">
        <div class="grid gap-12 p-10 lg:grid-cols-[1fr,1.1fr] lg:items-center">
          <div class="space-y-6">
            <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">
              Framework Spotlight
            </p>
            <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white md:text-4xl">
              The Academia Ilungi Framework™: easy, robust, scalable, future-ready
            </h2>
            <p class="text-lg text-slate-600 dark:text-slate-300">
              A single, adaptable playbook guiding PMOs from awareness to sustained maturity, built on five foundational pillars.
            </p>
            <BaseButton
              to="/explore"
              variant="ghost"
            >
              Learn the Framework
            </BaseButton>
          </div>
          <div class="grid gap-6">
            <div class="rounded-2xl border border-gpmo-purple/20 bg-white p-6 shadow-card dark:border-gpmo-purple/30 dark:bg-gpmo-midnight/80">
              <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Five Pillars</h3>
              <ul class="mt-4 grid gap-2 text-sm text-slate-600 dark:text-slate-300 sm:grid-cols-2">
                <li>Governance & Alignment</li>
                <li>Delivery & Agility</li>
                <li>Value & Benefits Realization</li>
                <li>People & Culture</li>
                <li>Innovation & Future-readiness</li>
              </ul>
            </div>
            <div class="rounded-2xl border border-gpmo-purple/20 bg-white p-6 shadow-card dark:border-gpmo-purple/30 dark:bg-gpmo-midnight/80">
              <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Lifecycle</h3>
              <ol class="mt-4 flex flex-wrap items-center gap-3 text-sm text-slate-600 dark:text-slate-300">
                <li class="rounded-full bg-gpmo-sand px-4 py-1 font-medium text-gpmo-purple dark:bg-white/10 dark:text-white">Scan</li>
                <span class="text-gpmo-purple dark:text-gpmo-green">→</span>
                <li class="rounded-full bg-gpmo-sand px-4 py-1 font-medium text-gpmo-purple dark:bg-white/10 dark:text-white">Structure</li>
                <span class="text-gpmo-purple dark:text-gpmo-green">→</span>
                <li class="rounded-full bg-gpmo-sand px-4 py-1 font-medium text-gpmo-purple dark:bg-white/10 dark:text-white">Scale</li>
                <span class="text-gpmo-purple dark:text-gpmo-green">→</span>
                <li class="rounded-full bg-gpmo-sand px-4 py-1 font-medium text-gpmo-purple dark:bg-white/10 dark:text-white">Sustain</li>
              </ol>
              <p class="mt-4 text-sm text-slate-600 dark:text-slate-300">
                Each phase embeds ESG, AI, resilience, and cultural adaptability to keep PMOs relevant.
              </p>
            </div>
          </div>
        </div>
      </div>
    </BaseContainer>
  </section>
</template>
