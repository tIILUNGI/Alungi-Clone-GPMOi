<template>
  <button
    type="button"
    class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-slate-200/70 bg-white/80 text-slate-700 shadow-sm transition-colors hover:border-gpmo-purple/70 hover:text-gpmo-purple focus-visible:outline focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-gpmo-green dark:border-slate-700 dark:bg-gpmo-midnight/70 dark:text-slate-200 dark:hover:border-gpmo-green/70 dark:hover:text-gpmo-green"
    @click="toggleTheme"
    :aria-pressed="isDark"
    aria-label="Toggle colour theme"
  >
    <svg
      v-if="isDark"
      xmlns="http://www.w3.org/2000/svg"
      class="h-5 w-5"
      viewBox="0 0 24 24"
      fill="currentColor"
    >
      <path d="M12 1.75a.75.75 0 0 1 .75.75v1.5a.75.75 0 0 1-1.5 0v-1.5A.75.75 0 0 1 12 1.75ZM6.22 4.22a.75.75 0 0 1 1.06 0l1.06 1.06a.75.75 0 0 1-1.06 1.06L6.22 5.28a.75.75 0 0 1 0-1.06ZM17.72 4.22a.75.75 0 0 1 0 1.06l-1.06 1.06a.75.75 0 0 1-1.06-1.06l1.06-1.06a.75.75 0 0 1 1.06 0ZM12 6.5a5.5 5.5 0 1 1 0 11 5.5 5.5 0 0 1 0-11Zm0 1.5a4 4 0 1 0 0 8 4 4 0 0 0 0-8Zm10.5 3.25a.75.75 0 0 1-.75.75h-1.5a.75.75 0 0 1 0-1.5h1.5a.75.75 0 0 1 .75.75ZM5.75 12a.75.75 0 0 1-.75.75H3.5a.75.75 0 0 1 0-1.5h1.5a.75.75 0 0 1 .75.75Zm14.47 6.72a.75.75 0 0 1-1.06 0l-1.06-1.06a.75.75 0 0 1 1.06-1.06l1.06 1.06a.75.75 0 0 1 0 1.06ZM7.28 17.72a.75.75 0 0 1 0 1.06l-1.06 1.06a.75.75 0 0 1-1.06-1.06l1.06-1.06a.75.75 0 0 1 1.06 0ZM12 19.25a.75.75 0 0 1 .75.75v1.5a.75.75 0 0 1-1.5 0V20a.75.75 0 0 1 .75-.75Z" />
    </svg>
    <svg
      v-else
      xmlns="http://www.w3.org/2000/svg"
      class="h-5 w-5"
      viewBox="0 0 24 24"
      fill="currentColor"
    >
      <path d="M21.53 14.27a.75.75 0 0 0-.82-.17 7 7 0 0 1-9.81-7.59.75.75 0 0 0-.95-.86 9.5 9.5 0 1 0 11.88 11.88.75.75 0 0 0-.3-1.26Z" />
    </svg>
  </button>
</template>

<script setup>
const { isDark, toggleTheme } = useTheme()
</script>
