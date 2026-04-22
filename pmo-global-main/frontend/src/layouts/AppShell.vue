<template>
  <div class="min-h-screen flex flex-col bg-gray-50 dark:bg-gray-900">
    <!-- Header -->
    <header class="glassmorphism sticky top-0 z-50 border-b border-gray-200/70 dark:border-gray-700/50">
      <div class="max-w-7xl mx-auto px-6">
        <div class="flex items-center justify-between h-16">
          <!-- Logo & Brand -->
          <div class="flex items-center space-x-8">
            <RouterLink to="/" class="flex items-center space-x-3 group">
              <img src="/Logo.png" alt="Academia Ilungi" class="h-10 transition-transform group-hover:scale-105" />
              <div class="hidden sm:block">
                <div class="text-lg font-bold text-gray-900 dark:text-white">ILUNGI Academia Corporativa</div>
                <div class="text-xs text-muted -mt-1">Certification Platform</div>
              </div>
            </RouterLink>

            <!-- Primary Navigation -->
            <nav class="hidden md:flex items-center space-x-8">
              <!-- Public catalog for unauthenticated users -->
              <template v-if="!auth.user">
                <RouterLink to="/certifications"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.includes('/certifications') }">
                  {{ t('nav.catalog') }}
                </RouterLink>
              </template>

              <!-- Admin nav -->
              <template v-else-if="auth.user?.role === 'ADMIN'">
                <RouterLink :to="{ name: 'admin-overview' }"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-overview' }">
                  {{ t('nav.dashboard') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-users' }"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-users' }">
                  {{ t('nav.adminUsers') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-certs' }"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-certs' }">
                  {{ t('nav.adminCertifications') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-questions' }"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-questions' }">
                  {{ t('nav.adminQuestions') }}
                </RouterLink>
                <div class="relative exam-menu-container">
                  <button
                    type="button"
                    class="flex items-center gap-1 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400"
                    :class="{ '!text-brand-primary dark:!text-purple-400': isExamRoute || showExamMenu }"
                    @click="toggleExamMenu"
                  >
                    <span>{{ t('nav.adminExams', 'Exams') }}</span>
                    <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showExamMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                    </svg>
                  </button>
                  <div
                    v-if="showExamMenu"
                    class="absolute left-0 mt-3 w-64 rounded-2xl border border-gray-200 bg-white py-3 shadow-heavy dark:border-gray-700 dark:bg-gray-800 z-50"
                  >
                    <RouterLink
                      :to="{ name: 'admin-templates' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-templates' }"
                      @click="handleExamNavigate"
                    >
                      {{ t('nav.adminExamsTemplates', 'Templates') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-sessions' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-sessions' }"
                      @click="handleExamNavigate"
                    >
                      {{ t('nav.adminExamsSessions', 'Sessions') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-applications' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-applications' }"
                      @click="handleExamNavigate"
                    >
                      {{ t('nav.adminExamsApplications', 'Applications & Assignments') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-attempts' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-attempts' }"
                      @click="handleExamNavigate"
                    >
                      {{ t('nav.adminExamsAttempts', 'Attempts & Results') }}
                    </RouterLink>
                  </div>
                </div>
                <div class="relative extras-menu-container">
                  <button
                    type="button"
                    class="flex items-center gap-1 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400"
                    :class="{ '!text-brand-primary dark:!text-purple-400': isExtrasRoute || showExtrasMenu }"
                    @click="toggleExtrasMenu"
                  >
                    <span>{{ t('nav.adminExtras', 'Extras') }}</span>
                    <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showExtrasMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                    </svg>
                  </button>
                  <div
                    v-if="showExtrasMenu"
                    class="absolute left-0 mt-3 w-64 rounded-2xl border border-gray-200 bg-white py-3 shadow-heavy dark:border-gray-700 dark:bg-gray-800 z-50"
                  >
                    <RouterLink
                      :to="{ name: 'admin-certificates' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-certificates' }"
                      @click="handleExtrasNavigate"
                    >
                      {{ t('nav.adminExtrasCertificates', 'Certificates') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-elearning' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-elearning' }"
                      @click="handleExtrasNavigate"
                    >
                      {{ t('nav.adminElearning', 'E-Learning') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-partners' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-partners' }"
                      @click="handleExtrasNavigate"
                    >
                      {{ t('nav.adminPartners', 'Partners') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-insights' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-insights' }"
                      @click="handleExtrasNavigate"
                    >
                      {{ t('nav.adminInsights', 'Insights') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-authors' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-authors' }"
                      @click="handleExtrasNavigate"
                    >
                      {{ t('nav.adminAuthors', 'Authors') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-newsletter' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-newsletter' }"
                      @click="handleExtrasNavigate"
                    >
                      {{ t('nav.adminNewsletter', 'Newsletter') }}
                    </RouterLink>
                    <RouterLink
                      :to="{ name: 'admin-memberships' }"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': currentRouteName === 'admin-memberships' }"
                      @click="handleExtrasNavigate"
                    >
                      {{ t('nav.adminMemberships', 'Memberships') }}
                    </RouterLink>
                  </div>
                </div>
              </template>

              <!-- Standard user nav -->
              <template v-else>
                <RouterLink to="/app"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.path === '/app' }">
                  {{ t('nav.dashboard') }}
                </RouterLink>
                <RouterLink to="/app/exams"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/exams') }">
                  {{ t('nav.exams', 'Exams') }}
                </RouterLink>
                
                <!-- Certifications Dropdown -->
                <div class="relative user-certifications-menu-container">
                  <button
                    type="button"
                    class="flex items-center gap-1 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400"
                    :class="{ '!text-brand-primary dark:!text-purple-400': isUserCertificationsRoute || showUserCertificationsMenu }"
                    @click="toggleUserCertificationsMenu"
                  >
                    <span>{{ t('nav.certifications', 'Certifications') }}</span>
                    <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showUserCertificationsMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                    </svg>
                  </button>
                  <div
                    v-if="showUserCertificationsMenu"
                    class="absolute left-0 mt-3 w-64 rounded-2xl border border-gray-200 bg-white py-3 shadow-heavy dark:border-gray-700 dark:bg-gray-800 z-50"
                  >
                    <RouterLink
                      to="/app/available-certifications"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/available-certifications') }"
                      @click="handleUserCertificationsNavigate"
                    >
                      {{ t('nav.availableCertifications', 'Available Certifications') }}
                    </RouterLink>
                    <RouterLink
                      to="/app/my-applications"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/my-applications') }"
                      @click="handleUserCertificationsNavigate"
                    >
                      {{ t('nav.myApplications', 'My Applications') }}
                    </RouterLink>
                  </div>
                </div>
                
                <RouterLink to="/app/simulator"
                  class="text-sm font-medium text-gray-700 dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400 transition-colors"
                  :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/simulator') }">
                  {{ t('nav.simulator', 'Simulator') }}
                </RouterLink>
                
                <!-- Extras Dropdown -->
                <div class="relative user-extras-menu-container">
                  <button
                    type="button"
                    class="flex items-center gap-1 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:text-brand-primary dark:hover:text-purple-400"
                    :class="{ '!text-brand-primary dark:!text-purple-400': isUserExtrasRoute || showUserExtrasMenu }"
                    @click="toggleUserExtrasMenu"
                  >
                    <span>{{ t('nav.extras', 'Extras') }}</span>
                    <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showUserExtrasMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                    </svg>
                  </button>
                  <div
                    v-if="showUserExtrasMenu"
                    class="absolute left-0 mt-3 w-64 rounded-2xl border border-gray-200 bg-white py-3 shadow-heavy dark:border-gray-700 dark:bg-gray-800 z-50"
                  >
                    <RouterLink
                      to="/app/certificates"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/certificates') }"
                      @click="handleUserExtrasNavigate"
                    >
                      {{ t('nav.myCertificates', 'My Certificates') }}
                    </RouterLink>
                    <RouterLink
                      to="/app/elearning"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/elearning') }"
                      @click="handleUserExtrasNavigate"
                    >
                      {{ t('nav.elearning', 'E-Learning') }}
                    </RouterLink>
                    <RouterLink
                      to="/app/membership"
                      class="flex items-center gap-2 px-4 py-2 text-sm text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700"
                      :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/membership') }"
                      @click="handleUserExtrasNavigate"
                    >
                      {{ t('nav.membership', 'Membership') }}
                    </RouterLink>
                  </div>
                </div>
              </template>
            </nav>
          </div>

          <!-- Right Side Actions -->
          <div class="flex items-center space-x-4">
            <!-- Theme Toggle -->
            <button @click="toggleTheme" class="btn btn-ghost btn-sm p-2"
              :aria-label="theme === 'dark' ? 'Switch to light mode' : 'Switch to dark mode'">
              <svg v-if="theme === 'dark'" class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                  d="M12 3v1m0 16v1m9-9h-1M4 12H3m15.364 6.364l-.707-.707M6.343 6.343l-.707-.707m12.728 0l-.707.707M6.343 17.657l-.707.707M16 12a4 4 0 11-8 0 4 4 0 018 0z" />
              </svg>
              <svg v-else class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                  d="M20.354 15.354A9 9 0 018.646 3.646 9.003 9.003 0 0012 21a9.003 9.003 0 008.354-5.646z" />
              </svg>
            </button>

            <!-- Language Selector -->
            <select v-model="locale" @change="changeLocale"
              class="btn btn-ghost btn-sm text-sm border-0 bg-transparent focus:ring-2 focus:ring-brand-primary/50 rounded-lg text-gray-700 dark:text-gray-300">
              <option value="en">🇺🇸 EN</option>
              <option value="pt-AO">🇦🇴 PT</option>
            </select>

            <!-- Notifications -->
            <NotificationsDropdown v-if="auth.user" />

            <!-- User Menu -->
            <div v-if="!auth.user" class="flex items-center space-x-3">
              <RouterLink to="/auth/sign-in" class="btn btn-ghost btn-sm">
                {{ t('auth.signIn') }}
              </RouterLink>
              <RouterLink to="/auth/register" class="btn btn-primary btn-sm">
                {{ t('auth.register') }}
              </RouterLink>
            </div>

            <div v-else class="relative" ref="userMenuRef">
              <button @click="showUserMenu = !showUserMenu" class="flex items-center space-x-2 btn btn-ghost btn-sm group">
                <div v-if="auth.user.avatarUrl" class="w-8 h-8 rounded-full overflow-hidden ring-2 ring-brand-primary/20">
                  <img :src="auth.user.avatarUrl" :alt="auth.user.name" class="w-full h-full object-cover" @error="handleAvatarError">
                </div>
                <div v-else class="w-8 h-8 bg-gradient-to-br from-brand-primary to-purple-600 rounded-full flex items-center justify-center text-white text-sm font-medium">
                  {{ getInitials(auth.user.name) }}
                </div>
                <div class="hidden sm:block text-left">
                  <div class="text-sm font-medium text-gray-900 dark:text-white">{{ getAbbreviatedName(auth.user.name) }}</div>
                  <div class="text-xs text-muted">{{ auth.user.role }}</div>
                </div>
                <svg class="w-4 h-4 transition-transform" :class="{ 'rotate-180': showUserMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                </svg>
              </button>

              <div v-if="showUserMenu" class="absolute right-0 mt-2 w-56 bg-white dark:bg-gray-800 rounded-2xl shadow-heavy border border-gray-200 dark:border-gray-700 py-2 z-50 animate-scale-in">
                <div class="px-4 py-3 border-b border-gray-200 dark:border-gray-700">
                  <div class="text-sm font-medium text-gray-900 dark:text-white">{{ auth.user.name }}</div>
                  <div class="text-xs text-muted">{{ auth.user.email }}</div>
                </div>
                <div class="py-2">
                  <template v-if="!isAdmin">
                    <RouterLink to="/app/profile" @click="closeUserMenu" class="flex items-center px-4 py-2 text-sm text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-700">
                      <svg class="w-4 h-4 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                      </svg>
                      {{ t('nav.profile') }}
                    </RouterLink>

                    <div class="border-t border-gray-200 dark:border-gray-700 my-2"></div>
                  </template>

                  <button @click="logout" class="flex items-center w-full px-4 py-2 mt-2 text-sm text-red-600 dark:text-red-400 hover:bg-red-50 dark:hover:bg-red-900/20">
                    <svg class="w-4 h-4 mr-3" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1" />
                    </svg>
                    {{ t('auth.signOut') }}
                  </button>
                </div>
              </div>
            </div>

            <!-- Mobile Menu Button -->
            <button @click="toggleMobileMenu" class="md:hidden btn btn-ghost btn-sm p-2">
              <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16" />
              </svg>
            </button>
          </div>
        </div>

        <!-- Mobile Navigation -->
        <div v-if="showMobileMenu" class="md:hidden py-4 border-t border-gray-200 dark:border-gray-700 animate-slide-up">
          <div class="space-y-2">
            <!-- Public -->
            <template v-if="!auth.user">
              <RouterLink to="/certifications" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg"
                :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.includes('/certifications') }">
                {{ t('nav.catalog') }}
              </RouterLink>
            </template>

            <!-- Admin -->
            <template v-else-if="auth.user?.role === 'ADMIN'">
              <RouterLink :to="{ name: 'admin-overview' }" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-overview' }">
                {{ t('nav.dashboard') }}
              </RouterLink>
              <RouterLink :to="{ name: 'admin-users' }" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-users' }">
                {{ t('nav.adminUsers') }}
              </RouterLink>
              <RouterLink :to="{ name: 'admin-certs' }" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-certs' }">
                {{ t('nav.adminCertifications') }}
              </RouterLink>
              <RouterLink :to="{ name: 'admin-questions' }" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-questions' }">
                {{ t('nav.adminQuestions') }}
              </RouterLink>
              <button
                type="button"
                class="flex w-full items-center justify-between rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800"
                :class="{ '!text-brand-primary dark:!text-purple-400': isExamRoute || showMobileExamMenu }"
                @click="toggleMobileExamMenu"
              >
                <span>{{ t('nav.adminExams', 'Exams') }}</span>
                <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showMobileExamMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                </svg>
              </button>
              <div v-if="showMobileExamMenu" class="ml-4 space-y-1 border-l border-gray-200 pl-4 dark:border-gray-700">
                <RouterLink :to="{ name: 'admin-templates' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-templates' }" @click="handleExamNavigate">
                  {{ t('nav.adminExamsTemplates', 'Templates') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-sessions' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-sessions' }" @click="handleExamNavigate">
                  {{ t('nav.adminExamsSessions', 'Sessions') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-applications' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-applications' }" @click="handleExamNavigate">
                  {{ t('nav.adminExamsApplications', 'Applications & Assignments') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-attempts' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-attempts' }" @click="handleExamNavigate">
                  {{ t('nav.adminExamsAttempts', 'Attempts & Results') }}
                </RouterLink>
              </div>
              <button
                type="button"
                class="flex w-full items-center justify-between rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800"
                :class="{ '!text-brand-primary dark:!text-purple-400': isExtrasRoute || showMobileExtrasMenu }"
                @click="toggleMobileExtrasMenu"
              >
                <span>{{ t('nav.adminExtras', 'Extras') }}</span>
                <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showMobileExtrasMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                </svg>
              </button>
              <div v-if="showMobileExtrasMenu" class="ml-4 space-y-1 border-l border-gray-200 pl-4 dark:border-gray-700">
                <RouterLink :to="{ name: 'admin-certificates' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-certificates' }" @click="handleExtrasNavigate">
                  {{ t('nav.adminExtrasCertificates', 'Certificates') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-elearning' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" @click="handleExtrasNavigate">
                  {{ t('nav.adminElearning', 'E-Learning') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-insights' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-insights' }" @click="handleExtrasNavigate">
                  {{ t('nav.adminInsights', 'Insights') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-authors' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-authors' }" @click="handleExtrasNavigate">
                  {{ t('nav.adminAuthors', 'Authors') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-newsletter' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-newsletter' }" @click="handleExtrasNavigate">
                  {{ t('nav.adminNewsletter', 'Newsletter') }}
                </RouterLink>
                <RouterLink :to="{ name: 'admin-memberships' }" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.name === 'admin-memberships' }" @click="handleExtrasNavigate">
                  {{ t('nav.adminMemberships', 'Memberships') }}
                </RouterLink>
              </div>
            </template>

            <!-- User -->
            <template v-else>
              <RouterLink to="/app" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path === '/app' }">
                {{ t('nav.dashboard') }}
              </RouterLink>
              <RouterLink to="/app/exams" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/exams') }">
                {{ t('nav.exams', 'Exams') }}
              </RouterLink>
              
              <!-- Certifications Dropdown Mobile -->
              <button
                class="flex w-full items-center justify-between rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800"
                :class="{ '!text-brand-primary dark:!text-purple-400': isUserCertificationsRoute || showMobileUserCertificationsMenu }"
                @click="toggleMobileUserCertificationsMenu"
              >
                <span>{{ t('nav.certifications', 'Certifications') }}</span>
                <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showMobileUserCertificationsMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                </svg>
              </button>
              <div v-if="showMobileUserCertificationsMenu" class="ml-4 space-y-1 border-l border-gray-200 pl-4 dark:border-gray-700">
                <RouterLink to="/app/available-certifications" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/available-certifications') }" @click="handleUserCertificationsNavigate">
                  {{ t('nav.availableCertifications', 'Available Certifications') }}
                </RouterLink>
                <RouterLink to="/app/my-applications" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/my-applications') }" @click="handleUserCertificationsNavigate">
                  {{ t('nav.myApplications', 'My Applications') }}
                </RouterLink>
              </div>
              
              <RouterLink to="/app/simulator" class="block px-4 py-2 text-sm font-medium text-gray-700 dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800 rounded-lg" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/simulator') }">
                {{ t('nav.simulator', 'Simulator') }}
              </RouterLink>
              
              <!-- Extras Dropdown Mobile -->
              <button
                class="flex w-full items-center justify-between rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800"
                :class="{ '!text-brand-primary dark:!text-purple-400': isUserExtrasRoute || showMobileUserExtrasMenu }"
                @click="toggleMobileUserExtrasMenu"
              >
                <span>{{ t('nav.extras', 'Extras') }}</span>
                <svg class="h-4 w-4 transition-transform" :class="{ 'rotate-180': showMobileUserExtrasMenu }" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                </svg>
              </button>
              <div v-if="showMobileUserExtrasMenu" class="ml-4 space-y-1 border-l border-gray-200 pl-4 dark:border-gray-700">
                <RouterLink to="/app/certificates" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/certificates') }" @click="handleUserExtrasNavigate">
                  {{ t('nav.myCertificates', 'My Certificates') }}
                </RouterLink>
                <RouterLink to="/app/elearning" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/elearning') }" @click="handleUserExtrasNavigate">
                  {{ t('nav.elearning', 'E-Learning') }}
                </RouterLink>
                <RouterLink to="/app/membership" class="block rounded-lg px-4 py-2 text-sm font-medium text-gray-700 transition-colors dark:text-gray-300 hover:bg-gray-100 dark:hover:bg-gray-800" :class="{ '!text-brand-primary dark:!text-purple-400': $route.path.startsWith('/app/membership') }" @click="handleUserExtrasNavigate">
                  {{ t('nav.membership', 'Membership') }}
                </RouterLink>
              </div>
            </template>
          </div>
        </div>
      </div>
    </header>

    <!-- Main Content -->
    <main class="flex-1">
      <slot />
    </main>

    <!-- Footer -->
    <footer v-if="!(auth.user?.role === 'ADMIN')" class="mt-auto border-t border-gray-200 dark:border-gray-700 bg-white dark:bg-gray-800">
      <div class="max-w-7xl mx-auto px-6 py-8">
        <div v-if="!(auth.user?.role === 'ADMIN' || auth.user?.role === 'USER')" class="grid md:grid-cols-4 gap-8">
          <div class="md:col-span-2">
            <RouterLink to="/" class="inline-flex items-center gap-3 mb-4">
              <img 
                src="/Logo.png" 
                alt="Academia Ilungi" 
                class="h-14 w-auto rounded-3xl bg-gray-100 dark:bg-white/5 p-2 object-contain" 
                style="object-position: center"
              />
            </RouterLink>
          </div>

          <div>
            <h3 class="font-medium text-gray-900 dark:text-white mb-3">{{ t('footer.certifications') }}</h3>
            <ul class="space-y-2 text-sm text-muted">
              <li><a href="#" class="hover:text-brand-primary transition-colors">CI-PMO</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">QP-PMO</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">EP-PMO</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">CPMO-A</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">CPMO-I</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">SPMO-S</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">APMO-G</a></li>
            </ul>
          </div>

          <div>
            <h3 class="font-medium text-gray-900 dark:text-white mb-3">{{ t('footer.support') }}</h3>
            <ul class="space-y-2 text-sm text-muted">
              <li><a href="#" class="hover:text-brand-primary transition-colors">{{ t('footer.helpCenter') }}</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">{{ t('footer.contactUs') }}</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">{{ t('footer.codeOfConduct') }}</a></li>
              <li><a href="#" class="hover:text-brand-primary transition-colors">{{ t('footer.policies') }}</a></li>
            </ul>
          </div>
        </div>

        <div class="mt-8 pt-6 border-t border-gray-200 dark:border-gray-700 flex flex-col sm:flex-row justify-between gap-6 items-center">
          <p class="text-xs text-muted">© {{ currentYear }} Academia Ilungi. {{ t('footer.allRightsReserved') }}</p>

          <img src="/Info.png" alt="Partnerships" class="h-10 w-auto object-contain filter grayscale opacity-60 hover:grayscale-0 hover:opacity-100 transition-all duration-300" />

          <div class="flex space-x-6 mt-4 sm:mt-0">
            <a href="https://ailungi.org/legal/privacy-policy" target="_blank" rel="noopener noreferrer" class="text-xs text-muted hover:text-brand-primary transition-colors">{{ t('footer.privacyPolicy') }}</a>
            <a href="https://ailungi.org/legal/terms-and-conditions" target="_blank" rel="noopener noreferrer" class="text-xs text-muted hover:text-brand-primary transition-colors">{{ t('footer.termsOfService') }}</a>
            <a href="/sitemap.xml" class="text-xs text-muted hover:text-brand-primary transition-colors">Sitemap</a>
          </div>
        </div>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { ref, computed, watch, onMounted, onUnmounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useUiStore } from '../stores/ui'
import { storeToRefs } from 'pinia'
import { useAuthStore } from '../stores/auth'
import { useRouter } from 'vue-router'
import NotificationsDropdown from '../components/NotificationsDropdown.vue'
import dayjs from 'dayjs'

const { t, locale: i18nLocale } = useI18n()
const ui = useUiStore()
const { theme, locale } = storeToRefs(ui)
const auth = useAuthStore()
const router = useRouter()
const currentYear = dayjs().year()

const showUserMenu = ref(false)
const showMobileMenu = ref(false)
const showExamMenu = ref(false)
const showMobileExamMenu = ref(false)
const showExtrasMenu = ref(false)
const showMobileExtrasMenu = ref(false)
const showUserCertificationsMenu = ref(false)
const showMobileUserCertificationsMenu = ref(false)
const showUserExtrasMenu = ref(false)
const showMobileUserExtrasMenu = ref(false)
const userMenuRef = ref(null)

const isAdmin = computed(() => auth.user?.role === 'ADMIN')

const examRouteNames = [
  'admin-templates',
  'admin-templates-new',
  'admin-templates-view',
  'admin-templates-edit',
  'admin-sessions',
  'admin-attempts',
  'admin-applications'
]

const extrasRouteNames = [
  'admin-certificates',
  'admin-elearning',
  'admin-partners',
  'admin-partner-detail',
  'admin-insights',
  'admin-insights-new',
  'admin-insights-view',
  'admin-insights-edit',
  'admin-authors',
  'admin-newsletter',
  'admin-memberships'
]

const userCertificationsRouteNames = [
  'available-certifications'
]

const userExtrasRouteNames = [
  'certificates',
  'elearning',
  'membership'
]

const currentRouteName = computed(() => router.currentRoute.value.name || '')
const isExamRoute = computed(() => examRouteNames.includes(currentRouteName.value))
const isExtrasRoute = computed(() => extrasRouteNames.includes(currentRouteName.value))
const isUserCertificationsRoute = computed(() => 
  userCertificationsRouteNames.includes(currentRouteName.value) || 
  router.currentRoute.value.path.startsWith('/app/available-certifications') || 
  router.currentRoute.value.path.startsWith('/app/my-applications')
)
const isUserExtrasRoute = computed(() => 
  userExtrasRouteNames.includes(currentRouteName.value) || 
  router.currentRoute.value.path.startsWith('/app/certificates') || 
  router.currentRoute.value.path.startsWith('/app/elearning')
)

const removeRouteHook = router.afterEach(() => {
  showExamMenu.value = false
  showMobileExamMenu.value = false
  showExtrasMenu.value = false
  showMobileExtrasMenu.value = false
  showUserCertificationsMenu.value = false
  showMobileUserCertificationsMenu.value = false
  showUserExtrasMenu.value = false
  showMobileUserExtrasMenu.value = false
  showMobileMenu.value = false
})

function toggleTheme() {
  ui.toggleTheme()
}

function changeLocale() {
  ui.setLocale(locale.value)
  i18nLocale.value = locale.value
}

function getInitials(name) {
  return name.split(' ').map(n => n[0]).join('').toUpperCase().slice(0, 2)
}

function getAbbreviatedName(name) {
  if (!name) return ''
  const parts = name.trim().split(' ').filter(p => p.length > 0)
  if (parts.length === 1) return parts[0]
  return `${parts[0]} ${parts[parts.length - 1]}`
}

function handleAvatarError() {
  if (auth.user) {
    auth.user.avatarUrl = null
  }
}

async function logout() {
  const confirmed = await ui.confirm({
    title: t('confirm.signOut.title'),
    message: t('confirm.signOut.message'),
    confirmText: t('auth.signOut'),
    cancelText: t('confirm.cancel'),
    intent: 'danger'
  })
  if (!confirmed) return
  await auth.logout()
  showUserMenu.value = false
  router.push('/')
}

function closeUserMenu() {
  showUserMenu.value = false
}

function toggleExamMenu() {
  showExamMenu.value = !showExamMenu.value
}

function toggleMobileExamMenu() {
  showMobileExamMenu.value = !showMobileExamMenu.value
}

function toggleMobileMenu() {
  showMobileMenu.value = !showMobileMenu.value
  if (!showMobileMenu.value) {
    showMobileExamMenu.value = false
    showMobileExtrasMenu.value = false
    showMobileUserCertificationsMenu.value = false
    showMobileUserExtrasMenu.value = false
  }
}

function handleExamNavigate() {
  showExamMenu.value = false
  showMobileExamMenu.value = false
  showMobileMenu.value = false
  showExtrasMenu.value = false
  showMobileExtrasMenu.value = false
}

function toggleExtrasMenu() {
  showExtrasMenu.value = !showExtrasMenu.value
}

function toggleMobileExtrasMenu() {
  showMobileExtrasMenu.value = !showMobileExtrasMenu.value
}

function handleExtrasNavigate() {
  showExtrasMenu.value = false
  showMobileExtrasMenu.value = false
  showMobileMenu.value = false
  showExamMenu.value = false
  showMobileExamMenu.value = false
}

function toggleUserCertificationsMenu() {
  showUserCertificationsMenu.value = !showUserCertificationsMenu.value
}

function toggleMobileUserCertificationsMenu() {
  showMobileUserCertificationsMenu.value = !showMobileUserCertificationsMenu.value
}

function toggleUserExtrasMenu() {
  showUserExtrasMenu.value = !showUserExtrasMenu.value
}

function toggleMobileUserExtrasMenu() {
  showMobileUserExtrasMenu.value = !showMobileUserExtrasMenu.value
}

function handleUserCertificationsNavigate() {
  showUserCertificationsMenu.value = false
  showMobileUserCertificationsMenu.value = false
  showMobileMenu.value = false
  showUserExtrasMenu.value = false
  showMobileUserExtrasMenu.value = false
}

function handleUserExtrasNavigate() {
  showUserExtrasMenu.value = false
  showMobileUserExtrasMenu.value = false
  showMobileMenu.value = false
  showUserCertificationsMenu.value = false
  showMobileUserCertificationsMenu.value = false
}

function handleClickOutside(event) {
  if (userMenuRef.value && !userMenuRef.value.contains(event.target)) {
    showUserMenu.value = false
  }
  if (!event.target.closest('.exam-menu-container')) {
    showExamMenu.value = false
  }
  if (!event.target.closest('.extras-menu-container')) {
    showExtrasMenu.value = false
  }
  if (!event.target.closest('.user-certifications-menu-container')) {
    showUserCertificationsMenu.value = false
  }
  if (!event.target.closest('.user-extras-menu-container')) {
    showUserExtrasMenu.value = false
  }
}

onMounted(() => {
  document.addEventListener('click', handleClickOutside)
})

onUnmounted(() => {
  document.removeEventListener('click', handleClickOutside)
  if (typeof removeRouteHook === 'function') {
    removeRouteHook()
  }
})
</script>