<template>
  <section class="relative overflow-hidden bg-gpmo-night text-white">
    <div class="absolute inset-0 bg-radial-glow" aria-hidden="true" />
    <BaseContainer size="wide">
      <div class="flex flex-col items-center text-center py-24">
        <Motion
          tag="div"
          :initial="{ opacity: 0, y: 30 }"
          :enter="{ opacity: 1, y: 0, transition: { duration: 0.7, ease: 'easeOut' } }"
          class="flex flex-col items-center space-y-8 max-w-4xl"
        >
          <span class="inline-flex items-center gap-2 rounded-full bg-white/10 px-4 py-1 text-xs font-semibold uppercase tracking-[0.3em]">
            ILUNGI Academia Corporativa
          </span>
          <h1 class="text-4xl font-semibold leading-tight tracking-tight text-white md:text-5xl">
            Formação executiva em Governança, Gestão e Compliance
          </h1>
          <p class="text-lg text-slate-100 md:text-xl">
            Capacite líderes e equipas com programas estruturados em governança, risco e compliance, alinhados às melhores práticas internacionais.
          </p>
          <div class="flex flex-wrap gap-4">
            <BaseButton
              href="https://app.ailungi.org/auth/register"
              size="lg"
            >
              Get Certified
            </BaseButton>
            <BaseButton
              href="https://app.ailungi.org/auth/register"
              variant="secondary"
              size="lg"
            >
              Join as a Member
            </BaseButton>
          </div>
          <div class="mt-6 flex flex-wrap items-center gap-6 text-sm text-slate-300">
            <div class="flex items-center gap-2">
              <span class="inline-flex h-2.5 w-2.5 rounded-full bg-gpmo-green" />
              Global reach across 40+ regions
            </div>
            <div class="flex items-center gap-2">
              <span class="inline-flex h-2.5 w-2.5 rounded-full bg-gpmo-green" />
              Trusted by governments & enterprises
            </div>
          </div>
        </Motion>

        <!-- Framework section removed -->
      </div>
    </BaseContainer>
  </section>
</template>

<script setup>
// Motion component provided globally by @vueuse/motion plugin
</script>
