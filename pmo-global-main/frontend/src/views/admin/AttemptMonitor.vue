<template>
  <div class="min-h-screen bg-slate-100">
    <div class="mx-auto max-w-7xl px-6 py-10 space-y-8">
      <header class="flex flex-col gap-4 md:flex-row md:items-start md:justify-between">
        <div>
          <h1 class="text-3xl font-semibold text-slate-900">Real-time Exam Monitor</h1>
          <p class="text-sm text-slate-600">Track live telemetry for in-progress attempts, suspicious activity, and network issues.</p>
        </div>
        <div class="flex flex-col items-start gap-3 sm:flex-row sm:items-center sm:gap-4">
          <div class="flex items-center gap-1 rounded-full bg-white p-1 text-xs font-medium shadow-sm ring-1 ring-slate-200">
            <button
              type="button"
              class="rounded-full px-3 py-1 transition"
              :class="viewMode === 'active' ? 'bg-slate-900 text-white shadow-sm' : 'text-slate-600 hover:text-slate-900'"
              @click="setViewMode('active')"
            >
              Live Monitor
            </button>
            <button
              type="button"
              class="rounded-full px-3 py-1 transition"
              :class="viewMode === 'history' ? 'bg-slate-900 text-white shadow-sm' : 'text-slate-600 hover:text-slate-900'"
              @click="setViewMode('history')"
            >
              Results Archive
            </button>
          </div>
          <div
            class="flex items-center gap-2 rounded-full border px-3 py-1.5 text-xs font-medium"
            :class="connectionBadgeClass"
          >
            <span class="h-2 w-2 rounded-full" :class="connectionDotClass"></span>
            <span>{{ connectionLabel }}</span>
            <span v-if="lastEventLabel" class="hidden text-slate-500 sm:inline">• Last event {{ lastEventLabel }}</span>
          </div>
          <ActionButton
            :left-icon="ArrowPathIcon"
            variant="outline"
            size="sm"
            :loading="refreshing"
            @click="manualRefresh"
          >
            Refresh Data
          </ActionButton>
        </div>
      </header>

      <section class="grid gap-4 sm:grid-cols-2 xl:grid-cols-4">
        <StatsCard
          label="Active Sessions"
          :value="metrics.total"
          :icon-component="UsersIcon"
          :description="metrics.total === 1 ? 'Single live attempt' : 'Live attempts streaming telemetry'"
          variant="primary"
        />
        <StatsCard
          label="Suspicious Attempts"
          :value="metrics.suspiciousAttempts"
          :icon-component="ExclamationTriangleIcon"
          :suffix="metrics.suspiciousEvents ? `(${metrics.suspiciousEvents} events)` : ''"
          variant="warning"
          :description="metrics.suspiciousAttempts ? 'Requires immediate review' : 'No suspicious attempts detected'"
        />
        <StatsCard
          label="Focus Loss Events"
          :value="metrics.focusIncidents"
          :icon-component="EyeSlashIcon"
          variant="info"
          :description="metrics.focusIncidents ? 'Total window focus losses' : 'Stable focus across attempts'"
        />
        <StatsCard
          label="Avg Progress"
          :value="metrics.avgProgress"
          :decimals="0"
          suffix="%"
          :icon-component="ChartBarIcon"
          variant="secondary"
          :description="metrics.total ? 'Across all active attempts' : 'Waiting for attempts'"
        />
      </section>

      <div v-if="viewMode === 'active'" class="grid gap-6 xl:grid-cols-[360px,minmax(0,1fr)]">
        <aside class="space-y-6">
          <section class="rounded-2xl border border-slate-200 bg-white p-5 shadow-sm">
            <div class="flex items-center justify-between gap-3">
              <h2 class="text-base font-semibold text-slate-900">Active Attempts</h2>
              <label class="flex items-center gap-2 text-xs text-slate-500">
                <input v-model="filters.suspiciousOnly" type="checkbox" class="h-4 w-4 rounded border-slate-300 text-purple-600 focus:ring-purple-500" />
                Suspicious only
              </label>
            </div>
            <div class="mt-4 flex items-center gap-2 rounded-xl border border-slate-200 bg-slate-50 px-3 py-2">
              <MagnifyingGlassIcon class="h-4 w-4 text-slate-400" />
              <input
                v-model.trim="filters.search"
                type="text"
                placeholder="Search user, email, or certification"
                class="w-full bg-transparent text-sm text-slate-700 placeholder:text-slate-400 focus:outline-none"
              />
            </div>
            <div class="mt-4 max-h-[32rem] space-y-3 overflow-y-auto pr-1">
              <div v-if="initialLoading" class="space-y-3">
                <div
                  v-for="placeholder in 3"
                  :key="`active-skeleton-${placeholder}`"
                  class="rounded-xl border border-slate-200 bg-white p-4 shadow-sm animate-pulse"
                >
                  <div class="flex items-center justify-between">
                    <div class="h-3 w-32 rounded bg-slate-200"></div>
                    <div class="h-3 w-16 rounded bg-slate-200"></div>
                  </div>
                  <div class="mt-3 h-2 w-full rounded bg-slate-200"></div>
                  <div class="mt-3 flex flex-wrap gap-2">
                    <span class="h-4 w-20 rounded-full bg-slate-200"></span>
                    <span class="h-4 w-14 rounded-full bg-slate-200"></span>
                    <span class="h-4 w-14 rounded-full bg-slate-200"></span>
                  </div>
                </div>
              </div>
              <template v-else>
                <div v-if="!filteredAttempts.length" class="rounded-xl border border-dashed border-slate-200 bg-slate-50 px-2 py-6">
                  <EmptyState
                    :icon-component="UsersIcon"
                    title="No live attempts right now"
                    description="We will surface candidates here as soon as telemetry starts streaming."
                    variant="minimal"
                    size="sm"
                    :centered="false"
                    primary-action="Refresh"
                    primary-icon="arrow-path"
                    @primary-action="manualRefresh"
                  />
                </div>
                <button
                  v-for="attempt in filteredAttempts"
                  :key="attempt.attemptId"
                  :class="[
                    'w-full rounded-xl border px-4 py-3 text-left transition hover:border-purple-300 hover:bg-purple-50',
                    attempt.attemptId === selectedAttemptId ? 'border-purple-400 bg-purple-50/60 shadow-sm' : 'border-slate-200 bg-white'
                  ]"
                  @click="selectAttempt(attempt.attemptId)"
                >
                  <div class="flex items-start justify-between gap-2">
                    <div>
                      <p class="text-sm font-semibold text-slate-900">{{ attempt.userName || attempt.userEmail || attempt.attemptId }}</p>
                      <p class="text-xs text-slate-500">{{ attempt.certificationTitle || attempt.certificationCode }}</p>
                    </div>
                    <span class="rounded-full px-2 py-0.5 text-[10px] font-semibold uppercase" :class="statusBadgeClass(attempt.status)">
                      {{ attempt.status?.replace(/_/g, ' ') || 'UNKNOWN' }}
                    </span>
                  </div>
                  <div class="mt-3 flex items-center justify-between text-[11px] uppercase tracking-wide text-slate-400">
                    <span>Progress</span>
                    <span>{{ formatPercent(attempt.progressPercent) }}</span>
                  </div>
                  <div class="mt-1 h-1.5 overflow-hidden rounded-full bg-slate-200">
                    <div
                      class="h-full rounded-full bg-gradient-to-r from-purple-500 to-blue-500 transition-all"
                      :style="{ width: `${Math.min(Math.max(attempt.progressPercent ?? 0, 0), 100)}%` }"
                    ></div>
                  </div>
                  <div class="mt-3 flex flex-wrap gap-2 text-[11px] text-slate-500">
                    <span class="inline-flex items-center gap-1 rounded-full bg-slate-100 px-2 py-0.5">
                      <EyeSlashIcon class="h-3.5 w-3.5" />
                      {{ attempt.focusLostCount || 0 }} focus
                    </span>
                    <span class="inline-flex items-center gap-1 rounded-full bg-slate-100 px-2 py-0.5" v-if="attempt.flaggedCount">
                      <FlagIcon class="h-3.5 w-3.5" />
                      {{ attempt.flaggedCount }} flagged
                    </span>
                    <span class="inline-flex items-center gap-1 rounded-full bg-amber-100 px-2 py-0.5 text-amber-700" v-if="attempt.multipleTabCount">
                      <Squares2X2Icon class="h-3.5 w-3.5" />
                      {{ attempt.multipleTabCount }} tabs
                    </span>
                    <span class="inline-flex items-center gap-1 rounded-full bg-red-100 px-2 py-0.5 text-red-600" v-if="attempt.suspiciousCount">
                      <ExclamationTriangleIcon class="h-3.5 w-3.5" />
                      {{ attempt.suspiciousCount }} alerts
                    </span>
                    <span class="inline-flex items-center gap-1 rounded-full bg-slate-100 px-2 py-0.5">
                      <ClockIcon class="h-3.5 w-3.5" />
                      {{ formatShortTime(attempt.lastEventAt) }}
                    </span>
                  </div>
                </button>
              </template>
            </div>
          </section>

          <section class="rounded-2xl border border-slate-200 bg-white p-5 shadow-sm">
            <div class="flex items-center justify-between">
              <h2 class="text-base font-semibold text-slate-900">Live Event Feed</h2>
              <span class="text-xs text-slate-400">Last {{ recentEvents.length }} events</span>
            </div>
            <div class="mt-4 max-h-72 space-y-3 overflow-y-auto pr-1">
              <template v-if="!recentEvents.length">
                <div class="rounded-xl border border-dashed border-slate-200 bg-slate-50 px-2 py-6">
                  <EmptyState
                    :icon-component="InboxIcon"
                    title="No telemetry events yet"
                    description="As soon as new telemetry arrives it will appear in this live activity feed."
                    variant="minimal"
                    size="sm"
                    :centered="false"
                  />
                </div>
              </template>
              <template v-else>
                <article
                  v-for="item in recentEvents"
                  :key="item.id"
                  class="rounded-xl border border-slate-200 bg-slate-50 px-3 py-2 text-xs"
                >
                  <div class="flex items-start justify-between gap-2">
                    <div>
                      <p class="font-semibold text-slate-800">{{ item.userName || item.userEmail || item.attemptId }}</p>
                      <p class="text-[11px] uppercase tracking-wide text-slate-400">{{ item.certificationTitle }}</p>
                    </div>
                    <span class="whitespace-nowrap text-[10px] text-slate-400">{{ formatShortTime(item.createdAt) }}</span>
                  </div>
                  <div class="mt-2 flex items-start gap-2">
                    <span class="rounded-full border px-2 py-0.5 text-[10px] font-semibold" :class="severityBadgeClass(item.severity)">
                      {{ severityLabel(item.severity) }}
                    </span>
                    <div class="flex flex-col gap-1 text-[11px] text-slate-600">
                      <span class="font-medium text-slate-800">{{ eventTypeLabel(item.eventType) }}</span>
                      <span v-if="item.message" class="text-slate-500">{{ item.message }}</span>
                    </div>
                  </div>
                </article>
              </template>
            </div>
          </section>
        </aside>

        <main class="space-y-6">
          <section class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm">
            <div v-if="!selectedAttempt" class="py-16">
              <EmptyState
                :icon-component="CursorArrowRaysIcon"
                title="Select an attempt"
                description="Choose a live session from the list to inspect its telemetry stream and timeline."
                variant="minimal"
              />
            </div>
            <div v-else class="space-y-6">
              <div class="flex flex-col gap-4 md:flex-row md:items-start md:justify-between">
                <div>
                  <h2 class="text-2xl font-semibold text-slate-900">{{ selectedAttempt.userName || selectedAttempt.userEmail }}</h2>
                  <p class="text-sm text-slate-500">{{ selectedAttempt.certificationTitle || selectedAttempt.certificationCode }}</p>
                </div>
                <div class="flex items-center gap-3">
                  <span class="rounded-full px-3 py-1 text-xs font-semibold uppercase" :class="statusBadgeClass(selectedAttempt.status)">
                    {{ selectedAttempt.status?.replace(/_/g, ' ') || 'UNKNOWN' }}
                  </span>
                  <ActionButton
                    :left-icon="ArrowPathIcon"
                    variant="ghost"
                    size="sm"
                    :loading="detailLoading.snapshot"
                    @click="hydrateAttempt(selectedAttempt.attemptId, true)"
                  >
                    Refresh snapshot
                  </ActionButton>
                </div>
              </div>

              <div class="grid gap-4 md:grid-cols-2">
                <div class="rounded-xl border border-slate-200 bg-slate-50 px-4 py-3">
                  <p class="text-xs uppercase tracking-wide text-slate-400">Progress</p>
                  <div class="mt-1 flex items-end justify-between">
                    <span class="text-2xl font-semibold text-slate-900">{{ formatPercent(selectedAttempt.progressPercent) }}</span>
                    <span class="text-xs text-slate-500">Answered {{ selectedAttempt.answeredCount || 0 }} / {{ selectedAttempt.questionCount || 0 }}</span>
                  </div>
                  <div class="mt-3 h-2 rounded-full bg-slate-200">
                    <div class="h-full rounded-full bg-gradient-to-r from-purple-500 to-blue-500" :style="{ width: `${Math.min(Math.max(selectedAttempt.progressPercent ?? 0, 0), 100)}%` }"></div>
                  </div>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50 px-4 py-3">
                  <p class="text-xs uppercase tracking-wide text-slate-400">Environment</p>
                  <div class="mt-1 flex flex-wrap gap-3 text-sm text-slate-600">
                    <span class="inline-flex items-center gap-2">
                      <EyeSlashIcon class="h-4 w-4 text-slate-400" />
                      {{ selectedAttempt.focusLostCount || 0 }} focus losses
                    </span>
                    <span class="inline-flex items-center gap-2">
                      <Squares2X2Icon class="h-4 w-4 text-slate-400" />
                      {{ selectedAttempt.multipleTabCount || 0 }} tab overlaps
                    </span>
                    <span class="inline-flex items-center gap-2" v-if="selectedAttempt.networkQuality">
                      <WifiIcon class="h-4 w-4 text-slate-400" />
                      {{ selectedAttempt.networkQuality }} network
                    </span>
                  </div>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50 px-4 py-3">
                  <p class="text-xs uppercase tracking-wide text-slate-400">Flags</p>
                  <div class="mt-1 flex flex-wrap gap-3 text-sm text-slate-600">
                    <span class="inline-flex items-center gap-2">
                      <FlagIcon class="h-4 w-4 text-slate-400" />
                      {{ selectedAttempt.flaggedCount || 0 }} flagged questions
                    </span>
                    <span class="inline-flex items-center gap-2">
                      <ExclamationTriangleIcon class="h-4 w-4 text-red-500" />
                      {{ selectedAttempt.suspiciousCount || 0 }} suspicious events
                    </span>
                  </div>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50 px-4 py-3">
                  <p class="text-xs uppercase tracking-wide text-slate-400">Session window</p>
                  <div class="mt-1 space-y-1 text-sm text-slate-600">
                    <div class="flex justify-between"><span>Started</span><span>{{ formatLongTime(selectedAttempt.startedAt) }}</span></div>
                    <div class="flex justify-between"><span>Expires</span><span>{{ formatLongTime(selectedAttempt.expiresAt) }}</span></div>
                    <div class="flex justify-between"><span>Remaining</span><span>{{ formatRemaining(selectedAttempt.remainingSeconds) }}</span></div>
                  </div>
                </div>
              </div>

              <div>
                <div class="flex items-center justify-between">
                  <h3 class="text-lg font-semibold text-slate-900">Timeline</h3>
                  <span class="text-xs text-slate-400">{{ timelineEntries.length }} / {{ timelinePagination.total }} events</span>
                </div>
                <div class="mt-3 rounded-2xl border border-slate-200">
                  <template v-if="!timelineEntries.length">
                    <div v-if="timelinePagination.loading" class="space-y-4 px-6 py-8">
                      <div v-for="placeholder in 3" :key="`timeline-skeleton-${placeholder}`" class="flex flex-col gap-3 animate-pulse">
                        <div class="flex items-center gap-3">
                          <span class="h-5 w-16 rounded-full bg-slate-200"></span>
                          <span class="h-3 flex-1 rounded bg-slate-200"></span>
                        </div>
                        <span class="h-3 w-24 rounded bg-slate-200 self-end"></span>
                      </div>
                    </div>
                    <div v-else class="px-6 py-12">
                      <EmptyState
                        icon="chart"
                        title="No telemetry events yet"
                        description="The attempt has not generated any telemetry events so far."
                        variant="minimal"
                        size="sm"
                      />
                    </div>
                  </template>
                  <template v-else>
                    <ul class="divide-y divide-slate-100">
                      <li v-for="event in timelineEntries" :key="event.id" class="flex flex-col gap-2 px-6 py-4 md:flex-row md:items-center md:justify-between">
                        <div class="flex flex-col gap-2 md:flex-row md:items-center md:gap-4">
                          <span class="rounded-full border px-2 py-0.5 text-[10px] font-semibold" :class="severityBadgeClass(event.severity)">
                            {{ severityLabel(event.severity) }}
                          </span>
                          <div class="space-y-1">
                            <p class="text-sm font-medium text-slate-900">{{ event.message || eventTypeLabel(event.eventType) }}</p>
                            <p v-if="event.stage" class="text-xs uppercase tracking-wide text-slate-400">{{ stageLabel(event.stage) }}</p>
                          </div>
                        </div>
                        <div class="text-right">
                          <p class="text-xs font-medium text-slate-500">{{ formatLongTime(event.createdAt) }}</p>
                          <p class="text-[11px] text-slate-400">{{ eventTypeLabel(event.eventType) }}</p>
                        </div>
                      </li>
                    </ul>
                    <div v-if="timelinePagination.loading" class="border-t border-slate-100 px-6 py-4">
                      <div class="space-y-3">
                        <div v-for="placeholder in 2" :key="`timeline-more-skeleton-${placeholder}`" class="flex items-center justify-between animate-pulse">
                          <span class="h-3 w-28 rounded bg-slate-200"></span>
                          <span class="h-3 w-20 rounded bg-slate-200"></span>
                        </div>
                      </div>
                    </div>
                  </template>
                </div>
                <div class="mt-3 flex justify-end">
                  <ActionButton
                    variant="outline"
                    size="sm"
                    :disabled="!timelineHasMore || timelinePagination.loading"
                    :loading="timelinePagination.loading"
                    @click="loadTimeline(false)"
                  >
                    Load more events
                  </ActionButton>
                </div>
              </div>
            </div>
          </section>
        </main>
      </div>

      <div v-else class="grid gap-6 xl:grid-cols-[420px,minmax(0,1fr)]">
        <aside class="space-y-6">
          <section class="rounded-2xl border border-slate-200 bg-white p-5 shadow-sm">
            <div class="flex flex-col gap-3">
              <div class="flex items-center justify-between">
                <h2 class="text-base font-semibold text-slate-900">Completed Attempts</h2>
              </div>
              <div class="flex items-center gap-2 rounded-xl border border-slate-200 bg-slate-50 px-3 py-2">
                <MagnifyingGlassIcon class="h-4 w-4 text-slate-400" />
                <input
                  v-model="historyFilters.search"
                  type="text"
                  placeholder="Search candidate, email, certification"
                  class="w-full bg-transparent text-sm text-slate-700 placeholder:text-slate-400 focus:outline-none"
                />
              </div>
              <div class="flex flex-wrap gap-2">
                <button
                  v-for="option in historyStatusOptions"
                  :key="option.value"
                  type="button"
                  class="rounded-full px-3 py-1 text-xs font-medium transition"
                  :class="historyFilters.statuses.includes(option.value)
                    ? 'bg-slate-900 text-white shadow-sm'
                    : 'bg-slate-100 text-slate-600 hover:bg-slate-200'
                  "
                  @click="toggleHistoryStatus(option.value)"
                >
                  {{ option.label }}
                </button>
              </div>
            </div>

            <div class="mt-4 max-h-[32rem] space-y-3 overflow-y-auto pr-1">
              <div v-if="historyPagination.loading && !historicalAttempts.length" class="space-y-3">
                <div
                  v-for="placeholder in 3"
                  :key="`history-skeleton-${placeholder}`"
                  class="rounded-xl border border-slate-200 bg-white p-4 shadow-sm animate-pulse"
                >
                  <div class="flex items-center justify-between">
                    <div class="h-3 w-40 rounded bg-slate-200"></div>
                    <div class="h-3 w-16 rounded bg-slate-200"></div>
                  </div>
                  <div class="mt-3 grid grid-cols-2 gap-2">
                    <div class="h-3 rounded bg-slate-200"></div>
                    <div class="h-3 rounded bg-slate-200"></div>
                    <div class="h-3 rounded bg-slate-200"></div>
                    <div class="h-3 rounded bg-slate-200"></div>
                  </div>
                </div>
              </div>
              <template v-else>
                <div v-if="!historicalAttempts.length" class="rounded-xl border border-dashed border-slate-200 bg-slate-50 px-2 py-6">
                  <EmptyState
                    icon="document"
                    title="No completed attempts found"
                    description="Adjust the filters or try another search to locate past attempts."
                    variant="minimal"
                    size="sm"
                    :centered="false"
                  />
                </div>
                <button
                  v-for="attempt in historicalAttempts"
                  :key="attempt.attemptId"
                  :class="[
                    'w-full rounded-xl border px-4 py-3 text-left transition hover:border-slate-300 hover:bg-slate-50',
                    attempt.attemptId === selectedHistoricalId ? 'border-slate-400 bg-slate-50 shadow-sm' : 'border-slate-200 bg-white'
                  ]"
                  @click="selectHistoricalAttempt(attempt.attemptId)"
                >
                  <div class="flex items-start justify-between gap-2">
                    <div>
                      <p class="text-sm font-semibold text-slate-900">{{ attempt.userName || attempt.userEmail || attempt.attemptId }}</p>
                      <p class="text-xs text-slate-500">{{ attempt.certificationTitle || attempt.certificationCode }}</p>
                    </div>
                    <span class="rounded-full px-2 py-0.5 text-[10px] font-semibold uppercase" :class="statusBadgeClass(attempt.status)">
                      {{ attempt.status?.replace(/_/g, ' ') || 'UNKNOWN' }}
                    </span>
                  </div>
                  <div class="mt-3 grid grid-cols-2 gap-2 text-[11px] text-slate-500">
                    <span class="inline-flex items-center gap-1 font-medium text-slate-700">
                      <ChartPieIcon class="h-3.5 w-3.5" />
                      {{ formatScore(attempt.score) }}
                    </span>
                    <span class="inline-flex items-center gap-1" v-if="attempt.passingScore !== null && attempt.passingScore !== undefined">
                      <ClipboardDocumentCheckIcon class="h-3.5 w-3.5" />
                      Pass ≥ {{ formatScore(attempt.passingScore) }}
                    </span>
                    <span class="inline-flex items-center gap-1" v-if="attempt.completedAt">
                      <ClockIcon class="h-3.5 w-3.5" />
                      {{ formatLongTime(attempt.completedAt) }}
                    </span>
                    <span class="inline-flex items-center gap-1" v-if="attempt.durationSeconds">
                      <ArrowTrendingUpIcon class="h-3.5 w-3.5" />
                      Duration {{ formatDurationSeconds(attempt.durationSeconds) }}
                    </span>
                  </div>
                </button>
                <div v-if="historyHasMore" class="pt-2">
                  <ActionButton
                    variant="outline"
                    size="sm"
                    :loading="historyPagination.loading"
                    @click="loadHistoricalAttempts(false)"
                  >
                    Load more attempts
                  </ActionButton>
                </div>
              </template>
            </div>
          </section>
        </aside>

        <main class="space-y-6">
          <section class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm">
            <div v-if="historyLoading.detail" class="space-y-8">
              <div class="animate-pulse">
                <div class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm">
                  <div class="flex flex-col gap-4 md:flex-row md:items-start md:justify-between">
                    <div class="space-y-3">
                      <div class="h-6 w-40 rounded bg-slate-200"></div>
                      <div class="h-4 w-64 rounded bg-slate-200"></div>
                    </div>
                    <div class="flex gap-3">
                      <span class="h-6 w-24 rounded-full bg-slate-200"></span>
                      <span class="h-6 w-24 rounded-full bg-slate-200"></span>
                    </div>
                  </div>
                </div>
              </div>
              <div class="grid gap-4 md:grid-cols-3 animate-pulse">
                <div v-for="placeholder in 3" :key="`summary-skeleton-${placeholder}`" class="rounded-xl border border-slate-200 bg-white p-4">
                  <div class="h-3 w-24 rounded bg-slate-200"></div>
                  <div class="mt-3 h-5 w-32 rounded bg-slate-200"></div>
                  <div class="mt-2 h-3 w-20 rounded bg-slate-200"></div>
                </div>
              </div>
              <div class="rounded-2xl border border-slate-200 bg-white px-6 py-6 animate-pulse">
                <div class="h-5 w-44 rounded bg-slate-200"></div>
                <div class="mt-4 space-y-3">
                  <div v-for="placeholder in 3" :key="`domain-skeleton-${placeholder}`" class="space-y-2">
                    <div class="h-3 w-1/3 rounded bg-slate-200"></div>
                    <div class="h-2 w-full rounded bg-slate-200"></div>
                  </div>
                </div>
              </div>
              <div class="rounded-2xl border border-slate-200 bg-white px-6 py-6 animate-pulse">
                <div class="h-5 w-56 rounded bg-slate-200"></div>
                <div class="mt-4 grid gap-3 md:grid-cols-2">
                  <div class="space-y-2">
                    <div v-for="placeholder in 4" :key="`timing-skeleton-${placeholder}`" class="h-3 w-32 rounded bg-slate-200"></div>
                  </div>
                  <div class="space-y-2">
                    <div v-for="placeholder in 4" :key="`severity-skeleton-${placeholder}`" class="h-3 w-28 rounded bg-slate-200"></div>
                  </div>
                </div>
              </div>
            </div>
            <div v-else-if="!historyDetail" class="py-16">
              <EmptyState
                :icon-component="ClipboardDocumentCheckIcon"
                title="Select a completed attempt"
                description="Choose a past attempt to review its analytics, timeline summary, and final result."
                variant="minimal"
              />
            </div>
            <div v-else class="space-y-8">
              <div class="flex flex-col gap-4 md:flex-row md:items-start md:justify-between">
                <div>
                  <h2 class="text-2xl font-semibold text-slate-900">{{ historySnapshot?.userName || historySnapshot?.userEmail }}</h2>
                  <p class="text-sm text-slate-500">{{ historySnapshot?.certificationTitle || historySnapshot?.certificationCode }}</p>
                </div>
                <div class="flex flex-wrap items-center gap-3">
                  <span class="rounded-full px-3 py-1 text-xs font-semibold uppercase" :class="statusBadgeClass(historySnapshot?.status)">
                    {{ (historySnapshot?.status || 'UNKNOWN').replace(/_/g, ' ') }}
                  </span>
                  <span
                    class="inline-flex items-center gap-1 rounded-full px-3 py-1 text-xs font-semibold"
                    :class="historyResult?.passed ? 'bg-emerald-100 text-emerald-700' : 'bg-red-100 text-red-600'"
                  >
                    <CheckCircleIcon v-if="historyResult?.passed" class="h-4 w-4" />
                    <XCircleIcon v-else class="h-4 w-4" />
                    {{ historyResult?.passed ? 'Passed' : 'Failed' }}
                  </span>
                </div>
              </div>

              <div class="grid gap-4 md:grid-cols-3">
                <div class="rounded-xl border border-slate-200 bg-slate-50 p-4">
                  <p class="text-xs uppercase tracking-wide text-slate-400">Score</p>
                  <div class="mt-2 flex items-end justify-between">
                    <span class="text-3xl font-semibold text-slate-900">{{ formatScore(historyResult?.score) }}</span>
                    <span class="text-xs text-slate-500">Passing {{ formatScore(historyResult?.passingScore) }}</span>
                  </div>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50 p-4">
                  <p class="text-xs uppercase tracking-wide text-slate-400">Questions</p>
                  <div class="mt-2 space-y-1 text-sm text-slate-600">
                    <div class="flex justify-between"><span>Correct</span><span>{{ historyResult?.correctQuestions ?? 0 }}</span></div>
                    <div class="flex justify-between"><span>Incorrect</span><span>{{ historyResult?.incorrectQuestions ?? 0 }}</span></div>
                    <div class="flex justify-between"><span>Unanswered</span><span>{{ historyResult?.unansweredQuestions ?? 0 }}</span></div>
                  </div>
                </div>
                <div class="rounded-xl border border-slate-200 bg-slate-50 p-4">
                  <p class="text-xs uppercase tracking-wide text-slate-400">Session summary</p>
                  <div class="mt-2 space-y-1 text-sm text-slate-600">
                    <div class="flex justify-between"><span>Started</span><span>{{ formatLongTime(historySnapshot?.startedAt) }}</span></div>
                    <div class="flex justify-between"><span>Completed</span><span>{{ formatLongTime(historySnapshot?.completedAt) }}</span></div>
                    <div class="flex justify-between"><span>Duration</span><span>{{ formatDurationSeconds(historySnapshot?.durationSeconds) }}</span></div>
                  </div>
                </div>
              </div>

              <div class="rounded-2xl border border-slate-200">
                <div class="border-b border-slate-200 px-6 py-4">
                  <h3 class="text-lg font-semibold text-slate-900">Domain performance</h3>
                  <p class="text-sm text-slate-500">Breakdown of correct answers by domain.</p>
                </div>
                <div v-if="!historyDomainScores.length" class="px-6 py-8">
                  <EmptyState
                    icon="chart"
                    title="No domain breakdown available"
                    description="This attempt did not record per-domain scoring data."
                    variant="minimal"
                    size="sm"
                  />
                </div>
                <div v-else class="px-6 py-4">
                  <div class="space-y-3">
                    <div v-for="domain in historyDomainScores" :key="domain.domainName" class="rounded-xl border border-slate-200 bg-slate-50 p-4">
                      <div class="flex items-center justify-between text-sm font-semibold text-slate-800">
                        <span>{{ domain.domainName }}</span>
                        <span>{{ domain.correctCount }} / {{ domain.totalCount }} ({{ domain.percentage?.toFixed(1) ?? '0.0' }}%)</span>
                      </div>
                      <div class="mt-3 h-2 rounded-full bg-white">
                        <div class="h-full rounded-full bg-gradient-to-r from-emerald-500 to-blue-500" :style="{ width: `${Math.min(Math.max(domain.percentage ?? 0, 0), 100)}%` }"></div>
                      </div>
                    </div>
                  </div>
                </div>
              </div>

              <div class="rounded-2xl border border-slate-200">
                <div class="border-b border-slate-200 px-6 py-4">
                  <h3 class="text-lg font-semibold text-slate-900">Telemetry analytics</h3>
                  <p class="text-sm text-slate-500">Timing insights and event breakdown captured during the attempt.</p>
                </div>
                <div class="grid gap-4 px-6 py-4 md:grid-cols-2">
                  <div class="space-y-2 text-sm text-slate-600">
                    <div class="flex justify-between"><span>Average time/question</span><span>{{ formatDurationSeconds(historyAnalytics?.averageTimeSeconds) }}</span></div>
                    <div class="flex justify-between"><span>Median time/question</span><span>{{ formatDurationSeconds(historyAnalytics?.medianTimeSeconds) }}</span></div>
                    <div class="flex justify-between"><span>90th percentile</span><span>{{ formatDurationSeconds(historyAnalytics?.percentile90TimeSeconds) }}</span></div>
                    <div class="flex justify-between"><span>Fastest</span><span>{{ formatDurationSeconds(historyAnalytics?.fastestTimeSeconds) }}</span></div>
                    <div class="flex justify-between"><span>Slowest</span><span>{{ formatDurationSeconds(historyAnalytics?.slowestTimeSeconds) }}</span></div>
                  </div>
                  <div class="space-y-2 text-sm text-slate-600">
                    <div class="flex justify-between"><span>Total telemetry events</span><span>{{ historyAnalytics?.totalEvents ?? 0 }}</span></div>
                    <div class="flex justify-between"><span>Suspicious events</span><span>{{ historyAnalytics?.suspiciousEvents ?? 0 }}</span></div>
                    <div v-for="entry in historySeverityBreakdown" :key="entry.severity" class="flex justify-between">
                      <span class="text-slate-500">{{ entry.label }}</span>
                      <span>{{ entry.count }}</span>
                    </div>
                  </div>
                </div>
              </div>

              <div class="rounded-2xl border border-slate-200">
                <div class="border-b border-slate-200 px-6 py-4">
                  <h3 class="text-lg font-semibold text-slate-900">Event timeline</h3>
                  <p class="text-sm text-slate-500">Detailed log of telemetry events recorded during this attempt.</p>
                </div>
                <div v-if="historyTimelineEntries.length" class="px-6 py-4">
                  <ul class="divide-y divide-slate-100">
                    <li
                      v-for="event in historyTimelineEntries"
                      :key="event.id"
                      class="flex flex-col gap-2 px-0 py-3 md:flex-row md:items-center md:justify-between"
                    >
                      <div class="flex flex-col gap-2 md:flex-row md:items-center md:gap-4">
                        <span class="rounded-full border px-2 py-0.5 text-[10px] font-semibold" :class="severityBadgeClass(event.severity)">
                          {{ severityLabel(event.severity) }}
                        </span>
                        <div class="space-y-1">
                          <p class="text-sm font-medium text-slate-900">{{ event.message || eventTypeLabel(event.eventType) }}</p>
                          <p v-if="event.stage" class="text-xs tracking-wide text-slate-400">
                            {{ stageLabel(event.stage) }}
                          </p>
                        </div>
                      </div>
                      <div class="text-right">
                        <p class="text-xs font-medium text-slate-500">{{ formatLongTime(event.createdAt) }}</p>
                        <p class="text-[11px] text-slate-400">{{ eventTypeLabel(event.eventType) }}</p>
                      </div>
                    </li>
                  </ul>
                  <div v-if="historyTimelinePagination.loading" class="border-t border-slate-100 pt-4">
                    <div class="space-y-3">
                      <div v-for="placeholder in 2" :key="`history-timeline-skeleton-${placeholder}`" class="flex items-center justify-between animate-pulse">
                        <span class="h-3 w-28 rounded bg-slate-200"></span>
                        <span class="h-3 w-20 rounded bg-slate-200"></span>
                      </div>
                    </div>
                  </div>
                </div>
                <div v-else-if="historyTimelinePagination.loading" class="space-y-4 px-6 py-8">
                  <div v-for="placeholder in 3" :key="`history-timeline-empty-${placeholder}`" class="flex flex-col gap-3 animate-pulse">
                    <div class="flex items-center gap-3">
                      <span class="h-4 w-20 rounded bg-slate-200"></span>
                      <span class="h-3 flex-1 rounded bg-slate-200"></span>
                    </div>
                    <span class="h-3 w-24 rounded bg-slate-200 self-end"></span>
                  </div>
                </div>
                <div v-else class="px-6 py-8">
                  <EmptyState
                    icon="inbox"
                    title="Sem eventos registados"
                    description="Não encontrámos eventos de telemetria para esta tentativa."
                    variant="minimal"
                    size="sm"
                  />
                </div>
                <div v-if="historyTimelineHasMore || historyTimelinePagination.loading" class="border-t border-slate-200 px-6 py-4 flex justify-end">
                  <ActionButton
                    variant="outline"
                    size="sm"
                    :disabled="!historyTimelineHasMore && !historyTimelinePagination.loading"
                    :loading="historyTimelinePagination.loading"
                    @click="loadHistoryTimeline(false)"
                  >
                    {{ t('attemptMonitor.timeline.loadMore', 'Carregar mais eventos') }}
                  </ActionButton>
                </div>
              </div>
            </div>
          </section>
        </main>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onBeforeUnmount, onMounted, reactive, ref, watch } from 'vue'
import { onBeforeRouteLeave } from 'vue-router'
import { useI18n } from 'vue-i18n'
import dayjs from 'dayjs'
import { toDayjs } from '@/utils/temporal'
import { EventSourcePolyfill } from 'event-source-polyfill'
import { useAuthStore } from '@/stores/auth'
import { useToast } from '@/composables/useToast'
import api from '@/services/api'
import ActionButton from '@/components/ActionButton.vue'
import StatsCard from '@/components/StatsCard.vue'
import EmptyState from '@/components/EmptyState.vue'
import {
  ArrowPathIcon,
  ArrowTrendingUpIcon,
  ChartBarIcon,
  ChartPieIcon,
  CheckCircleIcon,
  ClipboardDocumentCheckIcon,
  ClockIcon,
  CursorArrowRaysIcon,
  ExclamationTriangleIcon,
  EyeSlashIcon,
  FlagIcon,
  InboxIcon,
  MagnifyingGlassIcon,
  Squares2X2Icon,
  UsersIcon,
  WifiIcon,
  XCircleIcon
} from '@heroicons/vue/24/outline'

const authStore = useAuthStore()
const { t } = useI18n()
const { showToast } = useToast()

const viewMode = ref('active')

const activeAttempts = ref([])
const recentEvents = ref([])
const connectionStatus = ref('connecting')
const lastEventTimestamp = ref('')
const streamError = ref('')
const refreshing = ref(false)
const initialLoading = ref(true)
const filters = reactive({ search: '', suspiciousOnly: false })
const selectedAttemptId = ref(null)
const detailLoading = reactive({ snapshot: false })
const timelineEntries = ref([])
const timelinePagination = reactive({ page: 0, size: 25, total: 0, loading: false })

const historicalAttempts = ref([])
const selectedHistoricalId = ref(null)
const historyFilters = reactive({ search: '', statuses: ['GRADED', 'SUBMITTED', 'EXPIRED'] })
const historyStatusOptions = [
  { label: 'Graded', value: 'GRADED' },
  { label: 'Submitted', value: 'SUBMITTED' },
  { label: 'Expired', value: 'EXPIRED' },
  { label: 'Abandoned', value: 'ABANDONED' },
  { label: 'Cancelled', value: 'CANCELLED' }
]
const historyPagination = reactive({ page: 0, size: 15, total: 0, loading: false })
const historyDetail = ref(null)
const historyLoading = reactive({ detail: false })

const historyTimelineEntries = ref([])
const historyTimelinePagination = reactive({ page: 0, size: 40, total: 0, loading: false })

let historySearchTimer = null

const historyHasMore = computed(() => historicalAttempts.value.length < historyPagination.total)
const historySnapshot = computed(() => historyDetail.value?.snapshot || null)
const historyResult = computed(() => historyDetail.value?.result || null)
const historyAnalytics = computed(() => historyDetail.value?.analytics || null)
const historyDomainScores = computed(() => {
  const rawDomains = historyDetail.value?.result?.domainScores
  let domains = []
  if (Array.isArray(rawDomains)) {
    domains = rawDomains
  } else if (rawDomains && typeof rawDomains === 'object') {
    domains = Object.values(rawDomains)
  }
  if (!domains.length) return []
  return domains.map(domain => {
    const total = domain.totalCount ?? domain.total ?? 0
    const correct = domain.correctCount ?? domain.correct ?? 0
    const percentage = domain.percentage ?? (total ? (correct / total) * 100 : 0)
    return {
      domainName: domain.domainName || domain.name || 'Unnamed domain',
      totalCount: total,
      correctCount: correct,
      percentage
    }
  })
})

const historySeverityBreakdown = computed(() => {
  const breakdown = historyAnalytics.value?.severityBreakdown
  if (!breakdown || typeof breakdown !== 'object') return []
  return Object.entries(breakdown).map(([severity, count]) => ({
    severity,
    label: severityLabel(severity),
    count
  }))
})

const historyTimelineHasMore = computed(() => historyTimelineEntries.value.length < historyTimelinePagination.total)

let eventSource = null
let reconnectTimer = null
let shouldReconnect = false

const baseApi = (import.meta.env.VITE_API_URL || '').replace(/\/$/, '')

const severityDictionary = computed(() => ({
  TRACE: t('attemptMonitor.severity.trace', 'Diagnóstico'),
  INFO: t('attemptMonitor.severity.info', 'Informação'),
  NOTICE: t('attemptMonitor.severity.notice', 'Aviso'),
  WARNING: t('attemptMonitor.severity.warning', 'Alerta'),
  ALERT: t('attemptMonitor.severity.alert', 'Alerta crítico'),
  CRITICAL: t('attemptMonitor.severity.critical', 'Crítico'),
  UNKNOWN: t('attemptMonitor.severity.unknown', 'Desconhecido')
}))

const EVENT_TYPE_LABEL_KEYS = {
  'attempt.started': 'attemptMonitor.timeline.events.attemptStarted',
  'attempt.submitted': 'attemptMonitor.timeline.events.attemptSubmitted',
  'attempt.cancelled': 'attemptMonitor.timeline.events.attemptCancelled',
  'attempt.expired.client': 'attemptMonitor.timeline.events.attemptExpiredClient',
  'attempt.expired.auto': 'attemptMonitor.timeline.events.attemptExpiredAuto',
  'attempt.expired.ungraded': 'attemptMonitor.timeline.events.attemptExpiredUngraded',
  'attempt.graded.passed': 'attemptMonitor.timeline.events.attemptGradedPassed',
  'attempt.graded.failed': 'attemptMonitor.timeline.events.attemptGradedFailed',
  'environment.multiple_tab_detected': 'attemptMonitor.timeline.events.environmentMultipleTabDetected',
  'environment.multiple_tab_count': 'attemptMonitor.timeline.events.environmentMultipleTabCount',
  'focus.hidden': 'attemptMonitor.timeline.events.focusHidden',
  'focus.visible': 'attemptMonitor.timeline.events.focusVisible',
  'focus.blur': 'attemptMonitor.timeline.events.focusBlur',
  'focus.restored': 'attemptMonitor.timeline.events.focusRestored',
  'focus.lost.once': 'attemptMonitor.timeline.events.focusLostOnce',
  'focus.lost.threshold': 'attemptMonitor.timeline.events.focusLostThreshold',
  'exam.focus_warning.displayed': 'attemptMonitor.timeline.events.focusWarningDisplayed',
  'network.online': 'attemptMonitor.timeline.events.networkOnline',
  'network.offline': 'attemptMonitor.timeline.events.networkOffline',
  'network.change': 'attemptMonitor.timeline.events.networkChange',
  'attempt.session.ready': 'attemptMonitor.timeline.events.attemptSessionReady',
  'attempt.entered': 'attemptMonitor.timeline.events.attemptEntered',
  'attempt.resumed': 'attemptMonitor.timeline.events.attemptResumed',
  'attempt.heartbeat': 'attemptMonitor.timeline.events.attemptHeartbeat'
}

const eventTypeDictionary = computed(() => {
  const entries = {}
  Object.entries(EVENT_TYPE_LABEL_KEYS).forEach(([eventType, translationKey]) => {
    entries[eventType] = t(translationKey)
  })
  return entries
})

function toTitleCase(value) {
  if (!value) return ''
  return value
    .split(/\s+/)
    .filter(Boolean)
    .map(part => part.charAt(0).toUpperCase() + part.slice(1).toLowerCase())
    .join(' ')
}

function severityLabel(severity) {
  if (!severity) {
    return severityDictionary.value.UNKNOWN
  }
  const key = severity.toString().toUpperCase()
  return severityDictionary.value[key] || toTitleCase(key.replace(/_/g, ' '))
}

function eventTypeLabel(eventType) {
  if (!eventType) return t('attemptMonitor.timeline.events.unknown', 'Telemetry event')
  const knownLabel = eventTypeDictionary.value[eventType]
  if (knownLabel && knownLabel !== EVENT_TYPE_LABEL_KEYS[eventType]) {
    return knownLabel
  }
  const readable = eventType
    .replace(/^attempt\./, '')
    .replace(/[._-]+/g, ' ')
    .trim()
  if (!readable) {
    return t('attemptMonitor.timeline.events.unknown', 'Telemetry event')
  }
  return toTitleCase(readable)
}

function stageLabel(stage) {
  if (!stage) return ''
  const readable = toTitleCase(stage.toString().replace(/[._-]+/g, ' '))
  return `${t('attemptMonitor.timeline.stage', 'Stage')}: ${readable}`
}

const metrics = computed(() => {
  const attempts = activeAttempts.value
  const total = attempts.length
  const suspiciousAttempts = attempts.filter(a => (a.suspiciousCount || 0) > 0).length
  const suspiciousEvents = attempts.reduce((acc, item) => acc + (item.suspiciousCount || 0), 0)
  const focusIncidents = attempts.reduce((acc, item) => acc + (item.focusLostCount || 0), 0)
  const avgProgress = total ? attempts.reduce((acc, item) => acc + (item.progressPercent || 0), 0) / total : 0
  return { total, suspiciousAttempts, suspiciousEvents, focusIncidents, avgProgress }
})

const toMillis = (value) => {
  const parsed = toDayjs(value)
  if (!parsed) return 0
  return parsed.valueOf()
}

const sortedAttempts = computed(() => {
  return [...activeAttempts.value].sort((a, b) => {
    const aRisk = (a.suspiciousCount || 0) + (a.multipleTabCount || 0)
    const bRisk = (b.suspiciousCount || 0) + (b.multipleTabCount || 0)
    if (aRisk !== bRisk) return bRisk - aRisk
    const aStatus = a.status === 'IN_PROGRESS' ? 1 : 0
    const bStatus = b.status === 'IN_PROGRESS' ? 1 : 0
    if (aStatus !== bStatus) return bStatus - aStatus
    const aTime = toMillis(a.lastEventAt)
    const bTime = toMillis(b.lastEventAt)
    return bTime - aTime
  })
})

const filteredAttempts = computed(() => {
  let items = sortedAttempts.value
  if (filters.suspiciousOnly) {
    items = items.filter(item => (item.suspiciousCount || 0) > 0)
  }
  if (filters.search) {
    const token = filters.search.toLowerCase()
    items = items.filter(item => {
      return (
        item.userName?.toLowerCase().includes(token) ||
        item.userEmail?.toLowerCase().includes(token) ||
        item.certificationCode?.toLowerCase().includes(token) ||
        item.certificationTitle?.toLowerCase().includes(token)
      )
    })
  }
  return items
})

const selectedAttempt = computed(() => activeAttempts.value.find(item => item.attemptId === selectedAttemptId.value) || null)

const timelineHasMore = computed(() => timelineEntries.value.length < timelinePagination.total)

const connectionBadgeClass = computed(() => {
  switch (connectionStatus.value) {
    case 'connected':
      return 'border-emerald-200 bg-emerald-50 text-emerald-700'
    case 'connecting':
      return 'border-amber-200 bg-amber-50 text-amber-700'
    case 'error':
      return 'border-red-200 bg-red-50 text-red-600'
    default:
      return 'border-slate-200 bg-slate-50 text-slate-500'
  }
})

const connectionDotClass = computed(() => {
  switch (connectionStatus.value) {
    case 'connected':
      return 'bg-emerald-500'
    case 'connecting':
      return 'bg-amber-500 animate-pulse'
    case 'error':
      return 'bg-red-500 animate-pulse'
    default:
      return 'bg-slate-400'
  }
})

const connectionLabel = computed(() => {
  if (connectionStatus.value === 'error') return streamError.value || 'Stream error'
  return {
    connected: 'Live stream connected',
    connecting: 'Connecting to telemetry stream…'
  }[connectionStatus.value] || 'Stream idle'
})

const lastEventLabel = computed(() => (lastEventTimestamp.value ? formatRelative(lastEventTimestamp.value) : ''))

async function loadActiveAttempts() {
  initialLoading.value = true
  try {
    const response = await api.adminTelemetryActiveAttempts()
    const list = Array.isArray(response) ? response : response?.data || []
    activeAttempts.value = list.map(normalizeSnapshot)
  } catch (error) {
    console.error('Failed to load active attempts', error)
    showToast('Unable to load telemetry attempts.', 'error')
  } finally {
    initialLoading.value = false
  }
}

async function hydrateAttempt(attemptId, showSpinner = false) {
  if (!attemptId) return
  if (showSpinner) detailLoading.snapshot = true
  try {
    const snapshot = await api.adminTelemetrySnapshot(attemptId)
    if (snapshot) upsertActiveAttempt(normalizeSnapshot(snapshot))
  } catch (error) {
    console.error('Failed to load attempt snapshot', error)
    showToast('Failed to refresh attempt snapshot.', 'error')
  } finally {
    detailLoading.snapshot = false
  }
}

async function loadHistoricalAttempts(reset = true) {
  if (historyPagination.loading) return
  historyPagination.loading = true
  try {
    const nextPage = reset ? 0 : historyPagination.page + 1
    const params = {
      page: nextPage,
      size: historyPagination.size,
      search: historyFilters.search || undefined,
      status: historyFilters.statuses.length ? historyFilters.statuses.join(',') : undefined
    }
    const response = await api.adminTelemetryHistory(params)
    const rawAttempts = Array.isArray(response?.attempts)
      ? response.attempts
      : Array.isArray(response?.content)
        ? response.content
        : []
    const attempts = rawAttempts.map(normalizeHistoricalSnapshot)
    historicalAttempts.value = reset ? attempts : [...historicalAttempts.value, ...attempts]
    historyPagination.page = response?.page ?? nextPage
    historyPagination.total = response?.totalElements ?? response?.total ?? historicalAttempts.value.length
    historyPagination.size = response?.size ?? historyPagination.size

    const existingSelected = selectedHistoricalId.value
    if (reset) {
      selectedHistoricalId.value = historicalAttempts.value[0]?.attemptId || null
    } else if (existingSelected && !historicalAttempts.value.some(item => item.attemptId === existingSelected)) {
      selectedHistoricalId.value = historicalAttempts.value[0]?.attemptId || null
    }
  } catch (error) {
    console.error('Failed to load historical attempts', error)
    showToast('Unable to load completed attempts.', 'error')
  } finally {
    historyPagination.loading = false
  }
}

async function loadHistoryDetail(attemptId) {
  if (!attemptId) {
    historyDetail.value = null
    return
  }
  historyLoading.detail = true
  try {
    const detail = await api.adminTelemetryDetail(attemptId)
    historyDetail.value = detail
  } catch (error) {
    console.error('Failed to load attempt result detail', error)
    showToast('Unable to load attempt result detail.', 'error')
  } finally {
    historyLoading.detail = false
  }
}

async function manualRefresh() {
  refreshing.value = true
  try {
    if (viewMode.value === 'history') {
      await loadHistoricalAttempts(true)
      if (selectedHistoricalId.value) {
        await loadHistoryDetail(selectedHistoricalId.value)
        await loadHistoryTimeline(true)
      }
    } else {
      await loadActiveAttempts()
      if (selectedAttemptId.value) {
        await hydrateAttempt(selectedAttemptId.value)
        await loadTimeline(true)
      }
    }
  } finally {
    refreshing.value = false
  }
}

function upsertActiveAttempt(snapshot) {
  const index = activeAttempts.value.findIndex(item => item.attemptId === snapshot.attemptId)
  if (index === -1) {
    activeAttempts.value = [...activeAttempts.value, snapshot]
  } else {
    const next = activeAttempts.value.slice()
    next[index] = { ...next[index], ...snapshot }
    activeAttempts.value = next
  }
}

function normalizeSnapshot(snapshot) {
  if (!snapshot) return snapshot
  return {
    ...snapshot,
    progressPercent: typeof snapshot.progressPercent === 'number' ? snapshot.progressPercent : 0,
    lastEventAt: snapshot.lastEventAt || snapshot.startedAt || ''
  }
}

function normalizeHistoricalSnapshot(snapshot) {
  if (!snapshot) return snapshot
  return {
    ...snapshot,
    score: snapshot.score ?? snapshot.finalScore ?? null,
    passingScore: snapshot.passingScore ?? snapshot.requiredScore ?? null,
    durationSeconds: snapshot.durationSeconds ?? snapshot.totalDurationSeconds ?? null,
    completedAt: snapshot.completedAt || snapshot.submittedAt || snapshot.endedAt || snapshot.finishedAt || null
  }
}

function connectStream() {
  if (!authStore.token) {
    connectionStatus.value = 'error'
    streamError.value = 'Authentication required'
    return
  }
  shouldReconnect = true
  disconnectStream()
  if (streamError.value === '') {
    connectionStatus.value = 'connecting'
  }
  const streamUrl = `${baseApi}/api/attempts/telemetry/stream`
  eventSource = new EventSourcePolyfill(streamUrl, {
    headers: { Authorization: `Bearer ${authStore.token}` },
    withCredentials: false,
    heartbeatTimeout: 120000
  })
  eventSource.onopen = () => {
    connectionStatus.value = 'connected'
    streamError.value = ''
  }
  eventSource.onerror = () => {
    connectionStatus.value = 'error'
    streamError.value = 'Connection lost. Retrying…'
    scheduleReconnect()
  }
  eventSource.addEventListener('telemetry-heartbeat', () => {
    connectionStatus.value = 'connected'
    streamError.value = ''
  })
  eventSource.addEventListener('attempt-telemetry', event => {
    try {
      const payload = JSON.parse(event.data)
      handleTelemetryEvent(payload)
    } catch (error) {
      console.error('Failed to parse telemetry event', error)
    }
  })
}

function disconnectStream(permanent = false) {
  if (permanent) {
    shouldReconnect = false
  }
  if (eventSource) {
    eventSource.close()
    eventSource = null
  }
  if (reconnectTimer) {
    clearTimeout(reconnectTimer)
    reconnectTimer = null
  }
}

const handlePageHide = () => {
  disconnectStream(true)
}

function scheduleReconnect() {
  if (!shouldReconnect || reconnectTimer) return
  reconnectTimer = setTimeout(() => {
    reconnectTimer = null
    connectStream()
  }, 5000)
}

function handleTelemetryEvent(event) {
  lastEventTimestamp.value = event.createdAt
  if (event.snapshot) {
    upsertActiveAttempt(normalizeSnapshot(event.snapshot))
  }
  const attempt = activeAttempts.value.find(item => item.attemptId === event.attemptId) || event.snapshot
  const entryId = `live-${event.attemptId}-${event.createdAt}`
  const feedEntry = {
    id: entryId,
    attemptId: event.attemptId,
    severity: event.severity,
    eventType: event.eventType,
    message: event.message,
    createdAt: event.createdAt,
    userName: attempt?.userName,
    userEmail: attempt?.userEmail,
    certificationTitle: attempt?.certificationTitle || attempt?.certificationCode,
    stage: event.snapshot?.status,
    suspicious: ['ALERT', 'CRITICAL'].includes(event.severity)
  }
  recentEvents.value = [feedEntry, ...recentEvents.value].slice(0, 40)

  if (viewMode.value === 'active' && selectedAttemptId.value === event.attemptId) {
    const exists = timelineEntries.value.some(item => item.createdAt === feedEntry.createdAt && item.eventType === feedEntry.eventType)
    if (!exists) {
      const timelineEvent = {
        id: entryId,
        severity: event.severity,
        eventType: event.eventType,
        stage: event.snapshot?.status,
        message: event.message,
        payload: null,
        suspicious: feedEntry.suspicious,
        createdAt: event.createdAt
      }
      timelineEntries.value = [timelineEvent, ...timelineEntries.value].slice(0, 200)
      timelinePagination.total += 1
    }
  }
}

async function loadTimeline(reset = true) {
  if (!selectedAttemptId.value || viewMode.value !== 'active') return
  if (timelinePagination.loading) return
  timelinePagination.loading = true
  try {
    const nextPage = reset ? 0 : timelinePagination.page + 1
    const response = await api.adminTelemetryTimeline(selectedAttemptId.value, nextPage, timelinePagination.size)
    const events = Array.isArray(response?.events) ? response.events : []
    if (reset) {
      timelineEntries.value = []
    }
    const merged = reset ? events : [...timelineEntries.value, ...events]
    timelineEntries.value = merged
    timelinePagination.page = response?.page ?? nextPage
    timelinePagination.total = response?.total ?? response?.totalElements ?? merged.length
  } catch (error) {
    console.error('Failed to load timeline', error)
    showToast('Unable to load telemetry timeline.', 'error')
  } finally {
    timelinePagination.loading = false
  }
}

async function loadHistoryTimeline(reset = true) {
  const attemptId = selectedHistoricalId.value
  if (!attemptId || viewMode.value !== 'history') {
    if (reset) {
      historyTimelineEntries.value = []
      historyTimelinePagination.page = 0
      historyTimelinePagination.total = 0
    }
    return
  }
  if (historyTimelinePagination.loading) return
  historyTimelinePagination.loading = true
  try {
    const nextPage = reset ? 0 : historyTimelinePagination.page + 1
    const response = await api.adminTelemetryTimeline(attemptId, nextPage, historyTimelinePagination.size)
    const events = Array.isArray(response?.events) ? response.events : []
    if (selectedHistoricalId.value !== attemptId || viewMode.value !== 'history') {
      return
    }
    const normalized = events.map(event => ({
      ...event,
      id: event.id || `${attemptId}-${event.eventType}-${event.createdAt}`
    }))
    historyTimelineEntries.value = reset
      ? normalized
      : [
          ...historyTimelineEntries.value,
          ...normalized.filter(event => !historyTimelineEntries.value.some(existing => existing.id === event.id))
        ]
    historyTimelinePagination.page = response?.page ?? nextPage
    historyTimelinePagination.total = response?.total ?? response?.totalElements ?? historyTimelineEntries.value.length
  } catch (error) {
    console.error('Failed to load historical timeline', error)
    showToast('Unable to load telemetry timeline for this attempt.', 'error')
  } finally {
    historyTimelinePagination.loading = false
  }
}

function selectAttempt(attemptId) {
  if (selectedAttemptId.value === attemptId) return
  selectedAttemptId.value = attemptId
}

function selectHistoricalAttempt(attemptId) {
  if (selectedHistoricalId.value === attemptId) return
  selectedHistoricalId.value = attemptId
}

function toggleHistoryStatus(status) {
  if (!status) return
  if (historyFilters.statuses.includes(status)) {
    historyFilters.statuses = historyFilters.statuses.filter(item => item !== status)
  } else {
    historyFilters.statuses = [...historyFilters.statuses, status]
  }
}

function statusBadgeClass(status) {
  switch (status) {
    case 'IN_PROGRESS':
      return 'bg-emerald-100 text-emerald-700'
    case 'SUBMITTED':
      return 'bg-blue-100 text-blue-600'
    case 'EXPIRED':
      return 'bg-red-100 text-red-600'
    case 'GRADED':
      return 'bg-emerald-100 text-emerald-700'
    case 'CANCELLED':
      return 'bg-slate-200 text-slate-600'
    case 'ABANDONED':
      return 'bg-amber-100 text-amber-700'
    default:
      return 'bg-slate-200 text-slate-600'
  }
}

function severityBadgeClass(severity) {
  switch (severity) {
    case 'TRACE':
      return 'border-slate-200 bg-slate-50 text-slate-600'
    case 'INFO':
      return 'border-sky-200 bg-sky-50 text-sky-700'
    case 'NOTICE':
      return 'border-indigo-200 bg-indigo-50 text-indigo-700'
    case 'WARNING':
      return 'border-amber-200 bg-amber-50 text-amber-700'
    case 'ALERT':
      return 'border-red-200 bg-red-50 text-red-600'
    case 'CRITICAL':
      return 'border-red-300 bg-red-100 text-red-700'
    default:
      return 'border-slate-200 bg-slate-50 text-slate-600'
  }
}

function setViewMode(mode) {
  if (viewMode.value === mode) return
  viewMode.value = mode
  if (mode === 'history') {
    if (!historicalAttempts.value.length) {
      loadHistoricalAttempts(true)
    } else if (!selectedHistoricalId.value && historicalAttempts.value.length) {
      selectedHistoricalId.value = historicalAttempts.value[0].attemptId
    } else if (selectedHistoricalId.value) {
      loadHistoryDetail(selectedHistoricalId.value)
    }
  } else if (mode === 'active') {
    if (!activeAttempts.value.length) {
      loadActiveAttempts()
    }
    if (!selectedAttemptId.value && sortedAttempts.value.length) {
      selectedAttemptId.value = sortedAttempts.value[0].attemptId
    }
  }
}

function formatPercent(value) {
  return `${Math.round(value ?? 0)}%`
}

function formatScore(value) {
  if (value === null || value === undefined || Number.isNaN(Number(value))) return '—'
  return `${Math.round(Number(value))}%`
}

function formatDurationSeconds(seconds) {
  if (seconds === null || seconds === undefined || Number.isNaN(Number(seconds))) return '—'
  const total = Math.max(Number(seconds), 0)
  const minutes = Math.floor(total / 60)
  const secs = Math.floor(total % 60)
  if (minutes >= 60) {
    const hours = Math.floor(minutes / 60)
    const remainingMinutes = minutes % 60
    return `${hours}h ${remainingMinutes}m`
  }
  if (minutes > 0) {
    return `${minutes}m ${secs.toString().padStart(2, '0')}s`
  }
  return `${secs}s`
}

function formatRelative(timestamp) {
  if (!timestamp) return ''
  const parsed = toDayjs(timestamp)
  if (!parsed) return ''
  const diffSeconds = Math.floor(dayjs().diff(parsed, 'second'))
  if (diffSeconds < 5) return 'just now'
  if (diffSeconds < 60) return `${diffSeconds}s ago`
  const diffMinutes = Math.floor(diffSeconds / 60)
  if (diffMinutes < 60) return `${diffMinutes}m ago`
  const diffHours = Math.floor(diffMinutes / 60)
  if (diffHours < 24) return `${diffHours}h ago`
  return dayjs(timestamp).format('MMM D, HH:mm')
}

function formatShortTime(timestamp) {
  const parsed = toDayjs(timestamp)
  if (!parsed) return '—'
  return parsed.format('HH:mm:ss')
}

function formatLongTime(timestamp) {
  const parsed = toDayjs(timestamp)
  if (!parsed) return '—'
  return parsed.format('MMM D • HH:mm:ss')
}

function formatRemaining(seconds) {
  if (seconds === null || seconds === undefined) return '—'
  if (seconds <= 0) return 'Expired'
  const mins = Math.floor(seconds / 60)
  const secs = seconds % 60
  return `${mins}m ${secs.toString().padStart(2, '0')}s`
}

watch(() => authStore.token, token => {
  if (!token) {
    disconnectStream(true)
  } else {
    connectStream()
  }
})

watch(
  () => sortedAttempts.value,
  attempts => {
    if (!attempts.length) {
      if (viewMode.value === 'active') {
        selectedAttemptId.value = null
        timelineEntries.value = []
        timelinePagination.total = 0
      }
      return
    }
    if (!selectedAttemptId.value || !attempts.some(item => item.attemptId === selectedAttemptId.value)) {
      selectedAttemptId.value = attempts[0].attemptId
    }
  },
  { immediate: true }
)

watch(selectedAttemptId, async attemptId => {
  if (!attemptId || viewMode.value !== 'active') return
  await hydrateAttempt(attemptId)
  await loadTimeline(true)
})

watch(selectedHistoricalId, async attemptId => {
  if (viewMode.value !== 'history') return
  historyTimelineEntries.value = []
  historyTimelinePagination.page = 0
  historyTimelinePagination.total = 0
  historyTimelinePagination.loading = false
  if (!attemptId) {
    historyDetail.value = null
    return
  }
  await loadHistoryDetail(attemptId)
  await loadHistoryTimeline(true)
})

watch(
  () => historyFilters.search,
  () => {
    if (historySearchTimer) clearTimeout(historySearchTimer)
    historySearchTimer = setTimeout(async () => {
      if (viewMode.value === 'history') {
        historyTimelineEntries.value = []
        historyTimelinePagination.page = 0
        historyTimelinePagination.total = 0
        historyTimelinePagination.loading = false
        await loadHistoricalAttempts(true)
        if (selectedHistoricalId.value) {
          await loadHistoryDetail(selectedHistoricalId.value)
          await loadHistoryTimeline(true)
        }
      }
    }, 300)
  }
)

watch(
  () => historyFilters.statuses.slice(),
  async () => {
    if (viewMode.value === 'history') {
      historyTimelineEntries.value = []
      historyTimelinePagination.page = 0
      historyTimelinePagination.total = 0
      historyTimelinePagination.loading = false
      await loadHistoricalAttempts(true)
      if (selectedHistoricalId.value) {
        await loadHistoryDetail(selectedHistoricalId.value)
        await loadHistoryTimeline(true)
      }
    }
  }
)

watch(viewMode, async mode => {
  if (mode === 'history') {
    if (!historicalAttempts.value.length) {
      await loadHistoricalAttempts(true)
      return
    }
    if (selectedHistoricalId.value) {
      await loadHistoryDetail(selectedHistoricalId.value)
      await loadHistoryTimeline(true)
    }
  } else if (mode === 'active') {
    if (!activeAttempts.value.length) {
      loadActiveAttempts()
    }
    historyTimelineEntries.value = []
    historyTimelinePagination.page = 0
    historyTimelinePagination.total = 0
    historyTimelinePagination.loading = false
  }
})

onMounted(async () => {
  window.addEventListener('pagehide', handlePageHide)
  window.addEventListener('beforeunload', handlePageHide)
  await loadActiveAttempts()
  connectStream()
})

onBeforeUnmount(() => {
  window.removeEventListener('pagehide', handlePageHide)
  window.removeEventListener('beforeunload', handlePageHide)
  disconnectStream(true)
  if (historySearchTimer) {
    clearTimeout(historySearchTimer)
    historySearchTimer = null
  }
})

onBeforeRouteLeave(() => {
  disconnectStream(true)
})
</script>
