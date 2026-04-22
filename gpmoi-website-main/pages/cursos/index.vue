<template>
  <div>
    <Head>
      <Title>Catálogo de Cursos | Academia Ilungi</Title>
      <Meta name="description" content="Explore o catálogo de cursos da Academia Ilungi em Compliance, ESG, Finanças, Riscos, Governança e Liderança." />
    </Head>

    <!-- ══ HERO ══════════════════════════════════════════════════════════════ -->
    <section class="relative overflow-hidden bg-gpmo-night pb-0 pt-20">
      <div class="pointer-events-none absolute inset-0 opacity-[0.04]"
           style="background-image: linear-gradient(rgba(124,58,237,.6) 1px, transparent 1px), linear-gradient(90deg, rgba(124,58,237,.6) 1px, transparent 1px); background-size: 40px 40px;" />
      <div class="absolute -left-32 -top-32 h-96 w-96 rounded-full bg-gpmo-purple/20 blur-3xl" />
      <div class="absolute -right-20 top-10 h-80 w-80 rounded-full bg-gpmo-green/10 blur-3xl" />

      <BaseContainer class="relative">
        <div class="mx-auto max-w-3xl text-center pb-16">
          <div class="mb-5 inline-flex items-center gap-2 rounded-full border border-gpmo-purple/30 bg-gpmo-purple/10 px-4 py-2 text-sm font-medium text-gpmo-purple">
            <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/>
            </svg>
            Academia Ilungi · Formação Executiva
          </div>
          <h1 class="mb-5 text-4xl font-extrabold leading-tight text-white md:text-5xl">
            Catálogo de<br/>
            <span class="bg-gradient-to-r from-gpmo-purple to-gpmo-green bg-clip-text text-transparent">
              Cursos &amp; Formações
            </span>
          </h1>
          <p class="mx-auto max-w-2xl text-lg leading-relaxed text-slate-400">
            Percursos formativos de excelência nas áreas de <strong class="text-slate-200">Compliance, ESG, Governança,
            Riscos, Finanças e Liderança</strong> — alinhados às melhores práticas internacionais.
          </p>
        </div>
      </BaseContainer>
      <svg class="relative -mb-px w-full" viewBox="0 0 1440 60" fill="none" xmlns="http://www.w3.org/2000/svg" preserveAspectRatio="none">
        <path d="M0 60V30C360 0 720 60 1080 30C1260 15 1380 5 1440 0V60H0Z" class="fill-slate-50 dark:fill-[#0b1120]"/>
      </svg>
    </section>

    <!-- ══ CATALOG BODY ══════════════════════════════════════════════════════ -->
    <section class="bg-slate-50 py-14 dark:bg-[#0b1120]">
      <BaseContainer>

        <!-- Filter & Search bar -->
        <div class="mb-8 rounded-2xl border border-slate-200 bg-white p-4 shadow-sm dark:border-slate-700/60 dark:bg-slate-800/60">
          <!-- Search row -->
          <div class="mb-4 flex items-center gap-3">
            <div class="relative flex-1">
              <svg class="absolute left-3.5 top-1/2 h-4 w-4 -translate-y-1/2 text-slate-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"/>
              </svg>
              <input
                v-model="searchQuery"
                type="text"
                placeholder="Pesquisar por título, área ou palavra-chave..."
                class="w-full rounded-xl border border-slate-200 bg-slate-50 py-2.5 pl-10 pr-4 text-sm text-slate-700 outline-none transition placeholder:text-slate-400 focus:border-gpmo-purple focus:bg-white focus:ring-2 focus:ring-gpmo-purple/20 dark:border-slate-600 dark:bg-slate-700/60 dark:text-slate-200 dark:placeholder:text-slate-500 dark:focus:border-gpmo-purple dark:focus:bg-slate-700"
              />
            </div>
            <span class="flex-shrink-0 rounded-xl border border-slate-200 bg-slate-50 px-3 py-2.5 text-sm text-slate-500 dark:border-slate-600 dark:bg-slate-700/60 dark:text-slate-400">
              <span class="font-semibold text-slate-700 dark:text-slate-200">{{ filteredCourses.length }}</span>
              curso{{ filteredCourses.length !== 1 ? 's' : '' }}
            </span>
          </div>

          <!-- Category tabs - wrapped for better visibility -->
          <div class="flex flex-wrap items-center gap-2 pb-1">
            <button
              v-for="cat in categories"
              :key="cat.id"
              @click="activeCategory = cat.id"
              :class="[
                'flex flex-shrink-0 items-center gap-1.5 rounded-lg px-3.5 py-2 text-xs font-semibold transition-all duration-200',
                activeCategory === cat.id
                  ? 'bg-gpmo-purple text-white shadow-md shadow-gpmo-purple/20'
                  : 'bg-slate-100 text-slate-600 hover:bg-slate-200 dark:bg-slate-700 dark:text-slate-300 dark:hover:bg-slate-600'
              ]"
            >
              <component :is="cat.svgIcon" class="h-3.5 w-3.5 flex-shrink-0" />
              {{ cat.label }}
              <span :class="[
                'ml-0.5 rounded-md px-1.5 py-0.5 text-xs font-bold',
                activeCategory === cat.id ? 'bg-white/20 text-white' : 'bg-white text-slate-500 dark:bg-slate-600 dark:text-slate-400'
              ]">
                {{ countByCategory(cat.id) }}
              </span>
            </button>
          </div>
        </div>

        <!-- Course Grid -->
        <TransitionGroup name="grid-fade" tag="div" class="grid gap-7 sm:grid-cols-2 xl:grid-cols-3">
          <NuxtLink
            v-for="course in filteredCourses"
            :key="course.id"
            :to="`/cursos/${course.id}`"
            class="group flex flex-col overflow-hidden rounded-2xl border border-slate-200 bg-white shadow-sm transition-all duration-300 hover:-translate-y-1.5 hover:border-gpmo-purple/40 hover:shadow-xl dark:border-slate-700 dark:bg-slate-800/80 dark:hover:border-gpmo-purple/40"
          >
            <!-- Clean card header -->
            <div class="relative flex items-start justify-between border-b border-slate-100 bg-slate-50/60 px-6 py-5 dark:border-slate-700/60 dark:bg-slate-900/40">
              <div class="flex h-10 w-10 items-center justify-center rounded-xl bg-gpmo-purple/10 dark:bg-gpmo-purple/20">
                <component :is="getCategoryIcon(course.categoryId)" class="h-5 w-5 text-gpmo-purple" />
              </div>
              <div class="flex flex-col items-end gap-1.5">
                <span :class="['rounded-full px-2.5 py-0.5 text-xs font-semibold', course.badgeClass]">
                  {{ course.category }}
                </span>
                <span class="flex items-center gap-1 text-xs text-slate-400">
                  <svg class="h-3 w-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z"/>
                  </svg>
                  {{ course.cargaHoraria }}
                </span>
              </div>
              <div class="absolute left-0 top-0 h-full w-0.5 rounded-l-2xl bg-gpmo-purple opacity-0 transition-opacity group-hover:opacity-100"></div>
            </div>

            <div class="flex flex-1 flex-col px-6 py-5">
              <span class="mb-3 w-fit rounded-md bg-slate-100 px-2 py-0.5 text-xs font-medium text-slate-500 dark:bg-slate-700 dark:text-slate-400">
                {{ course.level }}
              </span>
              <h2 class="mb-1.5 line-clamp-2 text-base font-bold leading-snug text-slate-800 transition-colors group-hover:text-gpmo-purple dark:text-white dark:group-hover:text-gpmo-green">
                {{ course.title }}
              </h2>
              <p class="mb-3 line-clamp-1 text-xs font-medium text-slate-400 dark:text-slate-500">
                {{ course.subtitle }}
              </p>
              <p class="mb-5 line-clamp-3 flex-1 text-sm leading-relaxed text-slate-500 dark:text-slate-400">
                {{ course.description }}
              </p>

              <div class="flex items-center justify-between border-t border-slate-100 pt-4 dark:border-slate-700">
                <div class="flex items-center gap-4 text-xs text-slate-400">
                  <span class="flex items-center gap-1">
                    <svg class="h-3.5 w-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/>
                    </svg>
                    {{ course.modules }} módulos
                  </span>
                  <span class="flex items-center gap-1">
                    <svg class="h-3.5 w-3.5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0z"/>
                    </svg>
                    {{ course.enrolled.toLocaleString() }}
                  </span>
                </div>
                <span class="flex items-center gap-1 text-xs font-semibold text-gpmo-purple dark:text-gpmo-green">
                  Ver Detalhes
                  <svg class="h-3.5 w-3.5 transition-transform group-hover:translate-x-1" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7"/>
                  </svg>
                </span>
              </div>
            </div>
          </NuxtLink>
        </TransitionGroup>

        <!-- Empty State -->
        <div v-if="filteredCourses.length === 0" class="py-24 text-center">
          <div class="mx-auto mb-5 flex h-20 w-20 items-center justify-center rounded-2xl bg-slate-100 dark:bg-slate-800">
            <svg class="h-10 w-10 text-slate-300 dark:text-slate-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253"/>
            </svg>
          </div>
          <h3 class="mb-2 text-lg font-semibold text-slate-700 dark:text-slate-300">Nenhum curso encontrado</h3>
          <p class="text-sm text-slate-400">Tente uma pesquisa diferente ou selecione outra categoria.</p>
          <button @click="searchQuery = ''; activeCategory = 'all'" class="mt-5 text-sm font-medium text-gpmo-purple hover:underline dark:text-gpmo-green">
            Limpar filtros
          </button>
        </div>

        <!-- Bottom CTA -->
        <div class="mt-16 overflow-hidden rounded-3xl bg-gradient-to-br from-gpmo-purple/90 to-indigo-900 p-10 text-center shadow-2xl">
          <div class="mx-auto mb-4 flex h-14 w-14 items-center justify-center rounded-2xl bg-white/10">
            <svg class="h-7 w-7 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"/>
            </svg>
          </div>
          <h2 class="mb-3 text-2xl font-extrabold text-white md:text-3xl">Pronto para avançar?</h2>
          <p class="mx-auto mb-8 max-w-lg text-slate-300">
            Aceda ao catálogo completo com datas, preços e inscrição direta na plataforma ILUNGI Academia.
          </p>
          <div class="flex flex-wrap justify-center gap-4">
            <a href="https://ilungi.ao/academia/cursos/" target="_blank" rel="noopener noreferrer"
               class="inline-flex items-center gap-2 rounded-full bg-white px-7 py-3.5 text-sm font-bold text-gpmo-purple transition hover:-translate-y-0.5 hover:shadow-lg">
              Ver Catálogo Completo
              <svg class="h-4 w-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 6H6a2 2 0 00-2 2v10a2 2 0 002 2h10a2 2 0 002-2v-4M14 4h6m0 0v6m0-6L10 14"/>
              </svg>
            </a>
            <a href="https://app.ailungi.org/auth/register" target="_blank" rel="noopener noreferrer"
               class="inline-flex items-center gap-2 rounded-full border border-white/30 bg-white/10 px-7 py-3.5 text-sm font-semibold text-white backdrop-blur transition hover:-translate-y-0.5 hover:bg-white/20">
              Criar Conta Grátis
            </a>
          </div>
        </div>
      </BaseContainer>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, defineComponent, h } from 'vue'

const { courses, categories: rawCategories } = useCourses()

const activeCategory = ref('all')
const searchQuery = ref('')

const stats = [
  { value: '15+', label: 'Cursos disponíveis' },
  { value: '6', label: 'Áreas temáticas' },
  { value: '3.8K+', label: 'Profissionais formados' },
  { value: '100%', label: 'Online e flexível' },
]

const categoryIconPaths = {
  all: 'M12 6.253v13m0-13C10.832 5.477 9.246 5 7.5 5S4.168 5.477 3 6.253v13C4.168 18.477 5.754 18 7.5 18s3.332.477 4.5 1.253m0-13C13.168 5.477 14.754 5 16.5 5c1.747 0 3.332.477 4.5 1.253v13C19.832 18.477 18.247 18 16.5 18c-1.746 0-3.332.477-4.5 1.253',
  compliance: 'M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z',
  esg: 'M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z',
  governance: 'M19 21V5a2 2 0 00-2-2H7a2 2 0 00-2 2v16m14 0h2m-2 0h-5m-9 0H3m2 0h5M9 7h1m-1 4h1m4-4h1m-1 4h1m-5 10v-5a1 1 0 011-1h2a1 1 0 011 1v5m-4 0h4',
  risks: 'M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z',
  finance: 'M9 19v-6a2 2 0 00-2-2H5a2 2 0 00-2 2v6a2 2 0 002 2h2a2 2 0 002-2zm0 0V9a2 2 0 012-2h2a2 2 0 012 2v10m-6 0a2 2 0 002 2h2a2 2 0 002-2m0 0V5a2 2 0 012-2h2a2 2 0 012 2v14a2 2 0 01-2 2h-2a2 2 0 01-2-2z',
  leadership: 'M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z',
}

const makeSvgIcon = (path) => defineComponent({
  render: () => h('svg', { fill: 'none', stroke: 'currentColor', viewBox: '0 0 24 24' }, [
    h('path', { 'stroke-linecap': 'round', 'stroke-linejoin': 'round', 'stroke-width': '2', d: path })
  ])
})

const getCategoryIcon = (catId) => makeSvgIcon(categoryIconPaths[catId] || categoryIconPaths.all)

const categories = rawCategories.map(cat => ({
  ...cat,
  svgIcon: makeSvgIcon(categoryIconPaths[cat.id] || categoryIconPaths.all)
}))

const countByCategory = (catId) => {
  if (catId === 'all') return courses.length
  return courses.filter(c => c.categoryId === catId).length
}

const filteredCourses = computed(() => {
  let list = activeCategory.value === 'all'
    ? courses
    : courses.filter(c => c.categoryId === activeCategory.value)
  if (searchQuery.value.trim()) {
    const q = searchQuery.value.toLowerCase()
    list = list.filter(c =>
      c.title.toLowerCase().includes(q) ||
      c.description.toLowerCase().includes(q) ||
      c.category.toLowerCase().includes(q)
    )
  }
  return list
})
</script>

<style scoped>
.grid-fade-enter-active, .grid-fade-leave-active { transition: all 0.3s ease; }
.grid-fade-enter-from, .grid-fade-leave-to { opacity: 0; transform: scale(0.95); }
.line-clamp-1 { overflow: hidden; display: -webkit-box; -webkit-line-clamp: 1; -webkit-box-orient: vertical; }
.line-clamp-2 { overflow: hidden; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; }
.line-clamp-3 { overflow: hidden; display: -webkit-box; -webkit-line-clamp: 3; -webkit-box-orient: vertical; }
</style>
