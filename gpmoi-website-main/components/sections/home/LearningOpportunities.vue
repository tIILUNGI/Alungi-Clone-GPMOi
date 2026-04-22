<template>
  <section class="py-20">
    <BaseContainer size="wide">
      <div class="space-y-12">
        <div class="max-w-3xl space-y-4">
          <p class="text-sm font-semibold uppercase tracking-[0.4em] text-gpmo-purple">Learning</p>
          <h2 class="text-3xl font-semibold text-gpmo-dark dark:text-white md:text-4xl">
            Learning paths from certification prep to postgraduate leadership
          </h2>
          <p class="text-lg text-slate-600 dark:text-slate-300">
            Training delivered by Accredited Training & Exam Partners worldwide, aligned with the exam blueprint and enriched with local context.
          </p>
        </div>
        <div class="grid gap-8 lg:grid-cols-3">
          <article class="flex h-full flex-col rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Certification Training</h3>
            <p class="mt-3 text-sm text-slate-600 dark:text-slate-300">
              Prep courses for CI-PMO™, QP-PMO™, EP-PMO™, and micro-certifications with practice exams and case simulations.
            </p>
            <ul class="mt-4 space-y-2 text-sm text-slate-600 dark:text-slate-300">
              <li>• Online, in-person, hybrid formats</li>
              <li>• Delivered by certified instructors</li>
              <li>• Incorporates cultural adaptation modules</li>
            </ul>
            <div class="mt-auto pt-5">
              <BaseButton
                to="/learning#training"
                variant="ghost"
                class="self-start"
              >
                Find Training
              </BaseButton>
            </div>
          </article>
          <article class="flex h-full flex-col rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Masterclasses</h3>
            <p class="mt-3 text-sm text-slate-600 dark:text-slate-300">
              Aprofundamento em realização de benefícios, auditoria de maturidade, IA em Governança e legitimidade de stakeholders.
            </p>
            <ul class="mt-4 space-y-2 text-sm text-slate-600 dark:text-slate-300">
              <li>• 3 to 6 hour live virtual sprints</li>
              <li>• Facilitated by practitioners and researchers</li>
              <li>• Includes templates and toolkits</li>
            </ul>
            <div class="mt-auto pt-5">
              <BaseButton
                to="/learning#masterclasses"
                variant="ghost"
                class="self-start"
              >
                View Calendar
              </BaseButton>
            </div>
          </article>
          <article class="flex h-full flex-col rounded-2xl border border-slate-200 bg-white p-6 shadow-sm dark:border-slate-700 dark:bg-gpmo-midnight/80">
            <h3 class="text-xl font-semibold text-gpmo-dark dark:text-white">Pós-graduação</h3>
            <p class="mt-3 text-sm text-slate-600 dark:text-slate-300">
              Diplomas e programas executivos com universidades focados em liderança estratégica e governação pública.
            </p>
            <ul class="mt-4 space-y-2 text-sm text-slate-600 dark:text-slate-300">
              <li>• 6–12 month blended formats</li>
              <li>• Credits towards advanced degrees</li>
              <li>• Cohorts with global executives</li>
            </ul>
            <div class="mt-auto pt-5">
              <BaseButton
                to="/learning#postgraduate"
                variant="ghost"
                class="self-start"
              >
                Explore Programs
              </BaseButton>
            </div>
          </article>
        </div>
      </div>
    </BaseContainer>
  </section>
</template>
