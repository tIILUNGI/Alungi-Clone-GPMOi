<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8 animate-pulse">
    <!-- Hero Header Skeleton -->
    <div class="card !p-0 overflow-hidden">
      <!-- Gradient banner placeholder -->
      <div class="h-40 bg-gradient-to-r from-gray-200 via-gray-300 to-gray-200 dark:from-gray-700 dark:via-gray-600 dark:to-gray-700 relative"></div>
      <div class="px-8 pb-6">
        <div class="flex flex-col sm:flex-row sm:items-end gap-5 -mt-16 relative z-10">
          <!-- Avatar skeleton -->
          <div class="w-32 h-32 rounded-full bg-gray-200 dark:bg-gray-700 border-[5px] border-white dark:border-gray-800 shadow-xl flex-shrink-0"></div>
          <!-- Name skeleton -->
          <div class="flex-1 min-w-0 pt-2 pb-1 space-y-2.5">
            <div class="h-7 bg-gray-200 dark:bg-gray-700 rounded-lg w-56"></div>
            <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-40"></div>
          </div>
          <!-- Button skeleton -->
          <div class="sm:pb-1">
            <div class="h-10 bg-gray-200 dark:bg-gray-700 rounded-xl w-36"></div>
          </div>
        </div>
        <!-- Progress bar skeleton -->
        <div class="mt-5 flex items-center gap-4">
          <div class="w-6 h-6 rounded-full bg-gray-200 dark:bg-gray-700 flex-shrink-0"></div>
          <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-32 hidden sm:block"></div>
          <div class="flex-1 bg-gray-100 dark:bg-gray-700/50 rounded-full h-2"></div>
          <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-10"></div>
        </div>
      </div>
    </div>

    <!-- Profile Content Grid -->
    <div class="grid grid-cols-1 lg:grid-cols-3 gap-8">
      <!-- Left Column -->
      <div class="space-y-6">
        <!-- About Me Card -->
        <div class="card p-5 space-y-4">
          <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24"></div>
          <div class="space-y-3">
            <div v-for="i in 4" :key="i" class="flex items-center gap-3">
              <div class="w-4 h-4 bg-gray-200 dark:bg-gray-700 rounded flex-shrink-0"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-full"></div>
            </div>
          </div>
        </div>
        <!-- Avatar management -->
        <div class="card p-5 space-y-4">
          <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-28"></div>
          <div class="h-10 bg-gray-200 dark:bg-gray-700 rounded-xl w-full"></div>
          <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-40 mx-auto"></div>
        </div>
      </div>

      <!-- Right Column -->
      <div class="lg:col-span-2 space-y-6">
        <!-- Membership card -->
        <div class="card p-5">
          <div class="flex items-center gap-4">
            <div class="w-12 h-12 bg-gray-200 dark:bg-gray-700 rounded-2xl flex-shrink-0"></div>
            <div class="flex-1 space-y-2">
              <div class="h-5 bg-gray-200 dark:bg-gray-700 rounded w-48"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-72"></div>
            </div>
            <div class="h-10 bg-gray-200 dark:bg-gray-700 rounded-xl w-32"></div>
          </div>
        </div>

        <!-- Info cards -->
        <div v-for="section in 3" :key="section" class="card p-5 space-y-4">
          <div class="flex items-center gap-2 mb-4">
            <div class="w-4 h-4 bg-gray-200 dark:bg-gray-700 rounded"></div>
            <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-40"></div>
          </div>
          <div class="grid grid-cols-1 sm:grid-cols-2 gap-x-8 gap-y-4">
            <div v-for="field in (section === 1 ? 5 : section === 2 ? 3 : 2)" :key="field" class="space-y-1.5">
              <div class="h-3 bg-gray-200 dark:bg-gray-700 rounded w-20"></div>
              <div class="h-5 bg-gray-200 dark:bg-gray-700 rounded w-full"></div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// No props needed for this static skeleton
</script>