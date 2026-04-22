<template>
  <div v-if="course">
    <Head>
      <Title>{{ course.title }} | Academia Ilungi</Title>
      <Meta name="description" :content="course.description" />
    </Head>

    <!-- Breadcrumb -->
    <div class="border-b border-slate-200 bg-white dark:border-slate-800 dark:bg-gpmo-night">
      <BaseContainer>
        <nav class="flex items-center gap-2 py-3 text-sm text-slate-500 dark:text-slate-400">
          <NuxtLink to="/" class="transition-colors hover:text-gpmo-purple dark:hover:text-gpmo-green">Início</NuxtLink>
          <svg class="h-4 w-4 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/>
          </svg>
          <NuxtLink to="/cursos" class="transition-colors hover:text-gpmo-purple dark:hover:text-gpmo-green">Catálogo de Cursos</NuxtLink>
          <svg class="h-4 w-4 flex-shrink-0" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/>
          </svg>
          <span class="truncate font-medium text-slate-700 dark:text-slate-200">{{ course.title }}</span>
        </nav>
      </BaseContainer>
    </div>

    <!-- Hero -->
    <section class="bg-gpmo-night py-16 text-white">
      <div class="pointer-events-none absolute inset-0 opacity-[0.03]"
           style="background-image: linear-gradient(rgba(124,58,237,.5) 1px, transparent 1px), linear-gradient(90deg, rgba(124,58,237,.5) 1px, transparent 1px); background-size: 32px 32px;" />
      <BaseContainer class="relative">
        <div class="max-w-4xl">
          <!-- badges -->
          <div class="mb-5 flex flex-wrap items-center gap-3">
            <span class="rounded-full border border-gpmo-purple/30 bg-gpmo-purple/10 px-4 py-1.5 text-sm font-semibold text-gpmo-purple">
              {{ course.category }}
            </span>
            <span class="rounded-full bg-white/10 px-4 py-1.5 text-sm font-medium text-white/80">
              {{ course.level }}
            </span>
            <span class="rounded-full bg-white/10 px-4 py-1.5 font-mono text-xs text-white/60">
              {{ course.code }}
            </span>
          </div>

          <h1 class="mb-3 text-3xl font-extrabold leading-tight text-white md:text-4xl lg:text-5xl">
            {{ course.title }}
          </h1>
          <p class="mb-8 max-w-2xl text-lg leading-relaxed text-slate-400">
            {{ course.subtitle }}
          </p>

          <!-- Quick stats bar -->
          <div class="flex flex-wrap items-center gap-x-8 gap-y-3">
            <div class="flex items-center gap-2 text-sm text-slate-300">
              <svg class="h-4 w-4 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/>
              </svg>
              {{ course.cargaHoraria }}
            </div>
            <div class="flex items-center gap-2 text-sm text-slate-300">
              <svg class="h-4 w-4 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/>
              </svg>
              {{ course.modules }} módulos
            </div>
            <div class="flex items-center gap-2 text-sm text-slate-300">
              <svg class="h-4 w-4 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/>
              </svg>
              {{ course.modalidade }}
            </div>
            <div class="flex items-center gap-2 text-sm text-slate-300">
              <svg class="h-4 w-4 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0z"/>
              </svg>
              {{ course.enrolled.toLocaleString() }} inscritos
            </div>
          </div>
        </div>
      </BaseContainer>
    </section>

    <!-- Body -->
    <section class="bg-slate-50 py-14 dark:bg-[#0b1120]">
      <BaseContainer>
        <div class="grid gap-10 lg:grid-cols-[1fr,360px]">

          <!-- ── Left column ──────────────────────────────────────────────── -->
          <div class="space-y-8">

            <!-- Sobre o Curso -->
            <div class="rounded-2xl bg-white p-8 shadow-sm dark:bg-slate-800/70">
              <h2 class="mb-4 text-xl font-bold text-gpmo-dark dark:text-white">Sobre o Curso</h2>
              <p class="leading-relaxed text-slate-600 dark:text-slate-300">{{ course.description }}</p>
            </div>

            <!-- O que vai aprender -->
            <div class="rounded-2xl bg-white p-8 shadow-sm dark:bg-slate-800/70">
              <h2 class="mb-5 text-xl font-bold text-gpmo-dark dark:text-white">O que vai aprender</h2>
              <div class="grid gap-3 sm:grid-cols-2">
                <div v-for="(obj, i) in course.objectives" :key="i" class="flex items-start gap-3">
                  <div class="mt-0.5 flex h-5 w-5 flex-shrink-0 items-center justify-center rounded-full bg-gpmo-purple/10">
                    <svg class="h-3 w-3 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="3" d="M5 13l4 4L19 7"/>
                    </svg>
                  </div>
                  <p class="text-sm leading-relaxed text-slate-600 dark:text-slate-300">{{ obj }}</p>
                </div>
              </div>
            </div>

            <!-- Resultados -->
            <div class="rounded-2xl bg-white p-8 shadow-sm dark:bg-slate-800/70">
              <h2 class="mb-5 text-xl font-bold text-gpmo-dark dark:text-white">Resultados e Competências</h2>
              <ul class="space-y-3">
                <li v-for="(outcome, i) in course.outcomes" :key="i" class="flex items-start gap-3">
                  <div class="mt-0.5 flex h-5 w-5 flex-shrink-0 items-center justify-center rounded-full bg-gpmo-green/10">
                    <svg class="h-3 w-3 text-gpmo-green" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2.5" d="M5 13l4 4L19 7"/>
                    </svg>
                  </div>
                  <p class="text-sm leading-relaxed text-slate-600 dark:text-slate-300">{{ outcome }}</p>
                </li>
              </ul>
            </div>

            <!-- Programa do Curso -->
            <div class="rounded-2xl bg-white p-8 shadow-sm dark:bg-slate-800/70">
              <div class="mb-6 flex items-center justify-between">
                <h2 class="text-xl font-bold text-gpmo-dark dark:text-white">Programa do Curso</h2>
                <span class="text-sm text-slate-400">{{ course.modules }} módulos · {{ course.cargaHoraria }}</span>
              </div>
              <div class="space-y-3">
                <div
                  v-for="(mod, i) in course.curriculum" :key="i"
                  class="overflow-hidden rounded-xl border border-slate-100 dark:border-slate-700"
                >
                  <button
                    @click="toggleModule(i)"
                    class="flex w-full items-center justify-between px-5 py-4 text-left transition hover:bg-slate-50 dark:hover:bg-slate-700/50"
                  >
                    <div class="flex items-center gap-4">
                      <span class="flex h-8 w-8 flex-shrink-0 items-center justify-center rounded-lg bg-gpmo-purple/10 font-mono text-xs font-bold text-gpmo-purple dark:bg-gpmo-purple/20">
                        {{ String(mod.module).padStart(2, '0') }}
                      </span>
                      <span class="font-semibold text-slate-700 dark:text-slate-200">{{ mod.title }}</span>
                    </div>
                    <svg :class="['h-5 w-5 flex-shrink-0 text-slate-400 transition-transform', openModules.includes(i) ? 'rotate-180' : '']"
                         fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/>
                    </svg>
                  </button>
                  <Transition name="accordion">
                    <div v-if="openModules.includes(i)"
                         class="border-t border-slate-100 bg-slate-50/50 px-5 py-4 dark:border-slate-700 dark:bg-slate-700/20">
                      <ul class="space-y-2">
                        <li v-for="(topic, j) in mod.topics" :key="j"
                            class="flex items-center gap-3 text-sm text-slate-500 dark:text-slate-400">
                          <svg class="h-3.5 w-3.5 flex-shrink-0 text-gpmo-purple/50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/>
                          </svg>
                          {{ topic }}
                        </li>
                      </ul>
                    </div>
                  </Transition>
                </div>
              </div>
            </div>
          </div>

          <!-- ── Right sticky column ──────────────────────────────────────── -->
          <div class="lg:sticky lg:top-24 lg:self-start space-y-5">

            <!-- Ficha Técnica do Curso -->
            <div class="overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-lg dark:border-slate-700 dark:bg-slate-800">
              <!-- Purple accent bar -->
              <div class="h-1.5 w-full bg-gradient-to-r from-gpmo-purple to-gpmo-green"></div>

              <div class="p-6">
                <h3 class="mb-5 text-sm font-bold uppercase tracking-wider text-slate-400 dark:text-slate-500">Ficha do Curso</h3>

                <div class="space-y-0 divide-y divide-slate-100 dark:divide-slate-700">
                  <div class="flex items-start gap-3 py-3.5">
                    <svg class="mt-0.5 h-4 w-4 flex-shrink-0 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 20l4-16m2 16l4-16M6 9h14M4 15h14"/>
                    </svg>
                    <div>
                      <p class="text-xs text-slate-400 dark:text-slate-500">Código</p>
                      <p class="font-mono text-sm font-semibold text-slate-700 dark:text-slate-200">{{ course.code }}</p>
                    </div>
                  </div>

                  <div class="flex items-start gap-3 py-3.5">
                    <svg class="mt-0.5 h-4 w-4 flex-shrink-0 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/>
                    </svg>
                    <div>
                      <p class="text-xs text-slate-400 dark:text-slate-500">Carga Horária</p>
                      <p class="text-sm font-semibold text-slate-700 dark:text-slate-200">{{ course.cargaHoraria }}</p>
                    </div>
                  </div>

                  <div class="flex items-start gap-3 py-3.5">
                    <svg class="mt-0.5 h-4 w-4 flex-shrink-0 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.75 17L9 20l-1 1h8l-1-1-.75-3M3 13h18M5 17h14a2 2 0 002-2V5a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/>
                    </svg>
                    <div>
                      <p class="text-xs text-slate-400 dark:text-slate-500">Modalidade</p>
                      <p class="text-sm font-semibold text-slate-700 dark:text-slate-200">{{ course.modalidade }}</p>
                    </div>
                  </div>

                  <div class="flex items-start gap-3 py-3.5">
                    <svg class="mt-0.5 h-4 w-4 flex-shrink-0 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/>
                    </svg>
                    <div>
                      <p class="text-xs text-slate-400 dark:text-slate-500">Agenda</p>
                      <p class="text-sm font-semibold text-slate-700 dark:text-slate-200">{{ course.agenda }}</p>
                    </div>
                  </div>

                  <div class="flex items-start gap-3 py-3.5">
                    <svg class="mt-0.5 h-4 w-4 flex-shrink-0 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 11H5m14 0a2 2 0 012 2v6a2 2 0 01-2 2H5a2 2 0 01-2-2v-6a2 2 0 012-2m14 0V9a2 2 0 00-2-2M5 11V9a2 2 0 012-2m0 0V5a2 2 0 012-2h6a2 2 0 012 2v2M7 7h10"/>
                    </svg>
                    <div>
                      <p class="text-xs text-slate-400 dark:text-slate-500">Área</p>
                      <p class="text-sm font-semibold text-slate-700 dark:text-slate-200">{{ course.area }}</p>
                    </div>
                  </div>

                  <div class="flex items-start gap-3 py-3.5">
                    <svg class="mt-0.5 h-4 w-4 flex-shrink-0 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/>
                    </svg>
                    <div>
                      <p class="text-xs text-slate-400 dark:text-slate-500">Módulos</p>
                      <p class="text-sm font-semibold text-slate-700 dark:text-slate-200">{{ course.modules }} módulos</p>
                    </div>
                  </div>

                  <div class="flex items-start gap-3 py-3.5">
                    <svg class="mt-0.5 h-4 w-4 flex-shrink-0 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 6l3 1m0 0l-3 9a5.002 5.002 0 006.001 0M6 7l3 9M6 7l6-2m6 2l3-1m-3 1l-3 9a5.002 5.002 0 006.001 0M18 7l3 9m-3-9l-6-2m0-2v2m0 16V5m0 16H9m3 0h3"/>
                    </svg>
                    <div>
                      <p class="text-xs text-slate-400 dark:text-slate-500">Nível</p>
                      <p class="text-sm font-semibold text-slate-700 dark:text-slate-200">{{ course.level }}</p>
                    </div>
                  </div>
                </div>

                <!-- CTA Buttons -->
                <div class="mt-6 space-y-3">
                  <a
                    href="https://ilungi.ao/academia/cursos/"
                    target="_blank"
                    rel="noopener noreferrer"
                    class="flex w-full items-center justify-center gap-2 rounded-xl bg-gpmo-purple px-5 py-3.5 text-sm font-bold text-white transition hover:-translate-y-0.5 hover:bg-gpmo-purple/90 hover:shadow-lg"
                  >
                    Inscrever-me neste Curso
                    <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 6H6a2 2 0 00-2 2v10a2 2 0 002 2h10a2 2 0 002-2v-4M14 4h6m0 0v6m0-6L10 14"/>
                    </svg>
                  </a>
                  <NuxtLink
                    to="/cursos"
                    class="flex w-full items-center justify-center gap-2 rounded-xl border border-slate-200 bg-slate-50 px-5 py-3 text-sm font-medium text-slate-600 transition hover:border-gpmo-purple/30 hover:text-gpmo-purple dark:border-slate-700 dark:bg-slate-700/50 dark:text-slate-300 dark:hover:text-gpmo-green"
                  >
                    <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7"/>
                    </svg>
                    Ver todos os cursos
                  </NuxtLink>
                </div>
              </div>
            </div>

            <!-- Related courses -->
            <div v-if="relatedCourses.length" class="rounded-2xl border border-slate-200 bg-white p-5 shadow-sm dark:border-slate-700 dark:bg-slate-800">
              <h3 class="mb-4 text-xs font-bold uppercase tracking-wider text-slate-400 dark:text-slate-500">Cursos Relacionados</h3>
              <div class="space-y-3">
                <NuxtLink
                  v-for="related in relatedCourses"
                  :key="related.id"
                  :to="`/cursos/${related.id}`"
                  class="group flex items-start gap-3 rounded-xl p-2 transition hover:bg-slate-50 dark:hover:bg-slate-700/40"
                >
                  <div class="mt-0.5 flex h-9 w-9 flex-shrink-0 items-center justify-center rounded-lg bg-gpmo-purple/10 dark:bg-gpmo-purple/20">
                    <svg class="h-4 w-4 text-gpmo-purple" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/>
                    </svg>
                  </div>
                  <div>
                    <p class="line-clamp-2 text-xs font-semibold leading-snug text-slate-700 transition-colors group-hover:text-gpmo-purple dark:text-slate-200 dark:group-hover:text-gpmo-green">
                      {{ related.title }}
                    </p>
                    <p class="mt-0.5 text-xs text-slate-400">{{ related.cargaHoraria }}</p>
                  </div>
                </NuxtLink>
              </div>
            </div>
          </div>
        </div>
      </BaseContainer>
    </section>
  </div>

  <div v-else class="py-32 text-center">
    <p class="text-2xl font-bold text-slate-400">Curso não encontrado.</p>
    <NuxtLink to="/cursos" class="mt-4 inline-block text-sm font-medium text-gpmo-purple hover:underline">
      Voltar ao catálogo
    </NuxtLink>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const route = useRoute()
const { courses, getCourseById } = useCourses()

const course = computed(() => getCourseById(route.params.id))
const openModules = ref([0])

const toggleModule = (index) => {
  if (openModules.value.includes(index)) {
    openModules.value = openModules.value.filter(i => i !== index)
  } else {
    openModules.value = [...openModules.value, index]
  }
}

const relatedCourses = computed(() => {
  if (!course.value) return []
  return courses
    .filter(c => c.categoryId === course.value.categoryId && c.id !== course.value.id)
    .slice(0, 3)
})
</script>

<style scoped>
.accordion-enter-active, .accordion-leave-active { transition: all 0.25s ease; overflow: hidden; }
.accordion-enter-from, .accordion-leave-to { opacity: 0; max-height: 0; }
.accordion-enter-to, .accordion-leave-from { opacity: 1; max-height: 500px; }
.line-clamp-2 { overflow: hidden; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; }
</style>
