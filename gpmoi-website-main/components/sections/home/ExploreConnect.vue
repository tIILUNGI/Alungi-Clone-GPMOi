<template>
  <section class="py-20">
    <BaseContainer size="wide">
      <div class="grid gap-10 lg:grid-cols-[1fr,1fr] lg:items-center">
        <div class="space-y-4">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Explore & Connect</p>
          <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white">Partners, insights, and a continuous learning ecosystem</h2>
          <p class="text-lg text-slate-600 dark:text-slate-300">
            Collaborate with Academia Ilungi as an Accredited Training & Exam Partner, academic institution, or corporate adopter of the Academia Ilungi Framework™.
            Stay ahead with research, blog articles, and global benchmarking reports.
          </p>
          <div class="flex flex-wrap gap-4">
            <BaseButton
              to="/explore#partners"
              variant="secondary"
            >
              Explore Partners
            </BaseButton>
            <BaseButton
              to="/explore#insights"
              variant="ghost"
            >
              Read Insights
            </BaseButton>
          </div>
        </div>
        <div class="grid gap-4 sm:grid-cols-2">
          <div class="rounded-2xl border border-slate-200 bg-white p-5 dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Accredited Partners</h3>
            <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
              Deliver official training, exams, and transformation programs with direct access to the Academia Ilungi partner playbook.
            </p>
          </div>
          <div class="rounded-2xl border border-slate-200 bg-white p-5 dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Academic Alliances</h3>
            <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
              Integrate the framework into postgraduate curricula with faculty support and shared research.
            </p>
          </div>
          <div class="rounded-2xl border border-slate-200 bg-white p-5 dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Corporate Adoption</h3>
            <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
              Embed governance, agility, and value practices into enterprise PMOs with maturity assessments.
            </p>
          </div>
          <div class="rounded-2xl border border-slate-200 bg-white p-5 dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-lg font-semibold text-gpmo-dark dark:text-white">Insights Hub</h3>
            <p class="mt-2 text-sm text-slate-600 dark:text-slate-300">
              Latest research, whitepapers, case studies, and benchmarking reports sourced from global PMO leaders.
            </p>
          </div>
        </div>
      </div>
    </BaseContainer>
  </section>
</template>
