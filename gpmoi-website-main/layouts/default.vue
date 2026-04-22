<template>
  <div class="min-h-screen bg-white text-slate-900 transition-colors duration-300 dark:bg-gpmo-night dark:text-slate-100">
    <a
      class="skip-link"
      href="#main-content"
    >Skip to content</a>
    <AppHeader />
    <main
      id="main-content"
      class="relative flex flex-col gap-24 pb-24"
    >
      <slot />
    </main>
    <AppFooter />
  </div>
</template>

<style scoped>
.skip-link {
  position: absolute;
  top: -999px;
  left: 1.5rem;
  z-index: 50;
  padding: 0.75rem 1.5rem;
  border-radius: 9999px;
  background-color: #7030A0;
  color: white;
  font-weight: 600;
  transition: top 0.2s ease;
}

.skip-link:focus {
  top: 1rem;
}
</style>
