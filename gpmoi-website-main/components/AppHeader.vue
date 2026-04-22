<template>
  <header class="sticky top-0 z-40 border-b border-slate-200/60 bg-white/80 shadow-sm backdrop-blur dark:border-slate-800/80 dark:bg-gpmo-night/80">
    <BaseContainer size="wide">
      <div class="flex items-center justify-between gap-6 py-4">
        <NuxtLink
          to="/"
          class="relative flex items-center"
          aria-label="Academia Ilungi home"
        >
          <img
            src="/Logo.png"
            alt="Academia Ilungi logo"
            class="h-16 w-auto object-contain"
            style="object-position: center"
            width="180"
            height="180"
            loading="eager"
            decoding="async"
          />
        </NuxtLink>

        <nav class="hidden items-center gap-8 lg:flex">
          <NuxtLink
            v-for="item in navigation"
            :key="item.to"
            :to="item.to"
            class="text-sm font-medium tracking-tight transition-colors hover:text-gpmo-purple dark:hover:text-gpmo-green"
            :class="isActiveRoute(item.to) ? 'text-gpmo-purple dark:text-gpmo-green' : 'text-slate-600 dark:text-slate-200'"
          >
            {{ item.label }}
          </NuxtLink>
        </nav>

        <div class="hidden items-center gap-3 lg:flex">
          <ThemeToggle />
          <BaseButton
            href="https://app.ailungi.org/auth/register"
            variant="ghost"
            size="sm"
          >
            Obter Certificação
          </BaseButton>
          <BaseButton
            href="https://app.ailungi.org/auth/sign-in"
            size="sm"
          >
            Login
          </BaseButton>
        </div>

        <div class="flex items-center gap-3 lg:hidden">
          <ThemeToggle />
          <button
            class="inline-flex items-center justify-center rounded-full border border-slate-200 p-2 text-slate-600 transition-colors hover:border-gpmo-purple/70 hover:text-gpmo-purple dark:border-slate-700 dark:text-slate-200 dark:hover:text-gpmo-green"
            type="button"
            @click="toggleMenu"
            :aria-expanded="isMenuOpen"
            aria-controls="mobile-navigation"
          >
            <span class="sr-only">Toggle navigation</span>
            <svg
              v-if="!isMenuOpen"
              xmlns="http://www.w3.org/2000/svg"
              class="h-6 w-6"
              fill="none"
              viewBox="0 0 24 24"
              stroke="currentColor"
              stroke-width="1.5"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                d="M4 6h16M4 12h16M4 18h16"
              />
            </svg>
            <svg
              v-else
              xmlns="http://www.w3.org/2000/svg"
              class="h-6 w-6"
              fill="none"
              viewBox="0 0 24 24"
              stroke="currentColor"
              stroke-width="1.5"
            >
              <path
                stroke-linecap="round"
                stroke-linejoin="round"
                d="M6 18L18 6M6 6l12 12"
              />
            </svg>
          </button>
        </div>
      </div>
    </BaseContainer>

    <Transition name="fade-slide">
      <div
        v-if="isMenuOpen"
        id="mobile-navigation"
        class="border-t border-slate-200 bg-white dark:border-slate-700 dark:bg-gpmo-night lg:hidden"
      >
        <BaseContainer>
          <div class="flex flex-col gap-6 py-6">
            <NuxtLink
              v-for="item in navigation"
              :key="item.to"
              :to="item.to"
              class="text-base font-medium"
              :class="isActiveRoute(item.to) ? 'text-gpmo-purple dark:text-gpmo-green' : 'text-slate-700 dark:text-slate-200'"
              @click="closeMenu"
            >
              {{ item.label }}
            </NuxtLink>
            <div class="flex flex-col gap-3 pt-2">
              <BaseButton
                href="https://app.ailungi.org/auth/register"
                variant="ghost"
              >
                Obter Certificação
              </BaseButton>
              <BaseButton href="https://app.ailungi.org/auth/sign-in">
                Login
              </BaseButton>
            </div>
          </div>
        </BaseContainer>
      </div>
    </Transition>
  </header>
</template>

<script setup>
import { ref, watch, computed } from 'vue'

const navigation = useNavigation()
const isMenuOpen = ref(false)
const route = useRoute()

const toggleMenu = () => {
  isMenuOpen.value = !isMenuOpen.value
}

const closeMenu = () => {
  isMenuOpen.value = false
}

// Check if route is active (exact or starts with path)
const isActiveRoute = (path) => {
  if (path === '/') {
    return route.path === '/'
  }
  return route.path === path || route.path.startsWith(`${path}/`)
}

watch(
  () => route.fullPath,
  () => {
    closeMenu()
  }
)
</script>

<style scoped>
.fade-slide-enter-active,
.fade-slide-leave-active {
  transition: all 0.2s ease;
}

.fade-slide-enter-from,
.fade-slide-leave-to {
  opacity: 0;
  transform: translateY(-10px);
}
</style>
