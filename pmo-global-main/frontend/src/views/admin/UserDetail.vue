<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <div class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
      <div class="space-y-2">
        <template v-if="loading">
          <div class="space-y-3 animate-pulse">
            <div class="h-9 w-48 rounded-md bg-gray-200 dark:bg-gray-700"></div>
            <div class="h-4 w-64 rounded-md bg-gray-200 dark:bg-gray-700"></div>
          </div>
        </template>
        <template v-else>
          <h1 class="text-3xl font-bold text-gray-900 dark:text-white">
            {{ user?.name || t('admin.userDetail.title', 'User detail') }}
          </h1>
          <p class="text-gray-600 dark:text-gray-400 break-all">
            {{ user?.email || '--' }}
          </p>
        </template>
      </div>
      <div class="flex flex-wrap items-center gap-3">
        <ActionButton
          :text="t('common.back', 'Back')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowLeftIcon"
          @click="goBack"
        />
        <ActionButton
          v-if="user"
          :text="user.locked ? t('admin.users.actions.unlock', 'Unlock') : t('admin.users.actions.lock', 'Lock')"
          :variant="user.locked ? 'secondary' : 'danger'"
          size="sm"
          :left-icon="user.locked ? LockOpenIcon : LockClosedIcon"
          :loading="locking"
          @click="toggleLock"
        />
      </div>
    </div>

    <div v-if="loading" class="space-y-6">
      <div class="grid gap-6 md:grid-cols-3">
        <div class="card p-6 space-y-5 md:col-span-2 animate-pulse">
          <div class="flex items-start justify-between gap-4">
            <div class="space-y-2 w-full">
              <div class="h-6 w-40 rounded bg-gray-200 dark:bg-gray-700"></div>
              <div class="h-4 w-32 rounded bg-gray-200 dark:bg-gray-700"></div>
            </div>
            <div class="flex flex-wrap gap-2">
              <span class="h-6 w-20 rounded-full bg-gray-200 dark:bg-gray-700"></span>
              <span class="h-6 w-28 rounded-full bg-gray-200 dark:bg-gray-700"></span>
            </div>
          </div>
          <div class="grid gap-4 sm:grid-cols-2">
            <div v-for="index in 4" :key="index" class="space-y-2">
              <div class="h-3 w-24 rounded bg-gray-200 dark:bg-gray-700"></div>
              <div class="h-5 w-36 rounded bg-gray-200 dark:bg-gray-700"></div>
            </div>
          </div>
        </div>
        <div class="card p-6 space-y-4 animate-pulse">
          <div class="h-6 w-36 rounded bg-gray-200 dark:bg-gray-700"></div>
          <div class="space-y-3">
            <div>
              <div class="flex items-center justify-between">
                <span class="h-3 w-24 rounded bg-gray-200 dark:bg-gray-700"></span>
                <span class="h-4 w-12 rounded bg-gray-200 dark:bg-gray-700"></span>
              </div>
              <div class="mt-2 h-2 w-full rounded-full bg-gray-200 dark:bg-gray-700 overflow-hidden">
                <div class="h-full w-3/4 bg-gray-300 dark:bg-gray-600"></div>
              </div>
            </div>
            <div class="space-y-2">
              <div class="h-3 w-24 rounded bg-gray-200 dark:bg-gray-700"></div>
              <div class="h-2 w-full rounded bg-gray-200 dark:bg-gray-700"></div>
            </div>
          </div>
        </div>
      </div>

      <div class="card p-6 space-y-6 animate-pulse">
        <div class="flex items-center justify-between">
          <div class="h-6 w-44 rounded bg-gray-200 dark:bg-gray-700"></div>
          <div class="h-4 w-28 rounded bg-gray-200 dark:bg-gray-700"></div>
        </div>
        <div class="space-y-6">
          <div v-for="section in 3" :key="section" class="space-y-4">
            <div class="h-3 w-32 rounded bg-gray-200 dark:bg-gray-700"></div>
            <div class="grid gap-4 sm:grid-cols-2">
              <div v-for="item in 4" :key="item" class="space-y-2">
                <div class="h-3 w-24 rounded bg-gray-200 dark:bg-gray-700"></div>
                <div class="h-5 w-full rounded bg-gray-200 dark:bg-gray-700"></div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="grid gap-6 lg:grid-cols-2">
        <div v-for="card in 2" :key="card" class="card p-6 space-y-5 animate-pulse">
          <div class="flex items-center justify-between">
            <div class="h-6 w-40 rounded bg-gray-200 dark:bg-gray-700"></div>
            <div class="h-4 w-16 rounded bg-gray-200 dark:bg-gray-700"></div>
          </div>
          <div class="space-y-4">
            <div v-for="item in 3" :key="item" class="space-y-3 rounded-lg border border-gray-200 p-4 dark:border-gray-700">
              <div class="flex items-start justify-between gap-4">
                <div class="space-y-2">
                  <div class="h-4 w-48 rounded bg-gray-200 dark:bg-gray-700"></div>
                  <div class="h-3 w-32 rounded bg-gray-200 dark:bg-gray-700"></div>
                </div>
                <div class="space-y-2">
                  <div class="h-6 w-20 rounded-full bg-gray-200 dark:bg-gray-700"></div>
                  <div class="h-6 w-24 rounded-full bg-gray-200 dark:bg-gray-700"></div>
                </div>
              </div>
              <div class="grid gap-3 md:grid-cols-2">
                <div v-for="field in 4" :key="field" class="space-y-2">
                  <div class="h-3 w-20 rounded bg-gray-200 dark:bg-gray-700"></div>
                  <div class="h-4 w-32 rounded bg-gray-200 dark:bg-gray-700"></div>
                </div>
              </div>
            </div>
          </div>
          <div class="flex items-center justify-between text-xs text-gray-500 dark:text-gray-400">
            <span class="h-3 w-24 rounded bg-gray-200 dark:bg-gray-700"></span>
            <div class="flex items-center gap-2">
              <span class="h-6 w-16 rounded bg-gray-200 dark:bg-gray-700"></span>
              <span class="h-6 w-16 rounded bg-gray-200 dark:bg-gray-700"></span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div v-else-if="error" class="card p-10 space-y-4 text-center">
      <p class="text-lg font-semibold text-red-600">
        {{ t('admin.userDetail.loadError', 'Unable to load user details') }}
      </p>
      <p class="text-sm text-gray-500 dark:text-gray-400">{{ error }}</p>
      <div class="flex justify-center">
        <ActionButton
          :text="t('common.retry', 'Try again')"
          variant="primary"
          size="sm"
          @click="retry"
        />
      </div>
    </div>

    <template v-else>
      <div class="grid gap-6 md:grid-cols-3">
        <div class="card p-6 space-y-5 md:col-span-2">
          <div class="flex items-start justify-between gap-4">
            <div>
              <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
                {{ t('admin.userDetail.basicInfo', 'Basic information') }}
              </h2>
            </div>
            <div class="flex flex-wrap gap-2">
              <span
                class="inline-flex items-center rounded-full px-3 py-1 text-xs font-medium"
                :class="userStatusBadgeClass"
              >
                {{ userStatusLabel }}
              </span>
              <span
                class="inline-flex items-center rounded-full px-3 py-1 text-xs font-medium"
                :class="emailStatusBadgeClass"
              >
                {{ emailStatusLabel }}
              </span>
            </div>
          </div>
          <div class="grid gap-4 sm:grid-cols-2">
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.userDetail.memberSince', 'Member since') }}
              </p>
              <p class="text-base font-medium text-gray-900 dark:text-white">
                {{ formatDateTime(user?.createdAt) }}
              </p>
            </div>
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.userDetail.role', 'Role') }}
              </p>
              <p class="text-base font-medium text-gray-900 dark:text-white">
                {{ formatEnum(user?.role) }}
              </p>
            </div>
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.userDetail.country', 'Country') }}
              </p>
              <p class="text-base font-medium text-gray-900 dark:text-white">
                {{ userCountryDisplay || '--' }}
              </p>
            </div>
            <div>
              <p class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.userDetail.lockReason', 'Locked?') }}
              </p>
              <p class="text-base font-medium text-gray-900 dark:text-white">
                {{ user?.locked ? t('common.yes', 'Yes') : t('common.no', 'No') }}
              </p>
            </div>
          </div>
        </div>
        <div class="card p-6 space-y-4">
          <div>
            <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
              {{ t('admin.userDetail.profileProgress', 'Profile progress') }}
            </h2>
            <div class="mt-4 space-y-3">
              <div>
                <div class="flex items-center justify-between text-sm text-gray-500 dark:text-gray-400">
                  <span>{{ t('admin.userDetail.completion', 'Completion') }}</span>
                  <span class="text-gray-900 dark:text-white font-semibold">{{ profileCompletion }}%</span>
                </div>
                <div class="mt-2 h-2 w-full overflow-hidden rounded-full bg-gray-200 dark:bg-gray-700">
                  <div
                    class="h-full rounded-full bg-brand-primary transition-all"
                    :style="{ width: Math.min(profileCompletion, 100) + '%' }"
                  ></div>
                </div>
              </div>
              <div v-if="cpdSummary" class="space-y-3">
                <div v-if="cpdSummary.hasCycle" class="space-y-2">
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">
                    {{ t('admin.userDetail.currentCycle', 'Current cycle') }}
                  </p>
                  <div class="flex items-center justify-between text-sm text-gray-600 dark:text-gray-300">
                    <span>{{ formatCpdCycleProgress }}</span>
                    <span>
                      {{ t('admin.userDetail.daysRemaining', '{count} days remaining', { count: cpdSummary.currentCycleDaysRemaining ?? 0 }) }}
                    </span>
                  </div>
                  <div class="h-2 w-full overflow-hidden rounded-full bg-gray-200 dark:bg-gray-700">
                    <div
                      class="h-full rounded-full bg-emerald-500"
                      :style="{ width: Math.min(Math.max(cycleProgress, 0), 100) + '%' }"
                    ></div>
                  </div>
                </div>
                <div v-else class="text-sm text-gray-500 dark:text-gray-400">
                  {{ t('admin.userDetail.noActiveCycle', 'No active cycle') }}
                </div>
              </div>
              <div v-else class="text-sm text-gray-500 dark:text-gray-400">
                {{ t('admin.userDetail.noCpdSummary', 'This user has not generated CPD activity yet.') }}
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="card p-6 space-y-6">
        <div class="flex flex-col gap-2 sm:flex-row sm:items-center sm:justify-between">
          <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
            {{ t('admin.userDetail.profileInfo', 'Profile information') }}
          </h2>
          <span v-if="profile?.lastUpdated" class="text-sm text-gray-500 dark:text-gray-400">
            {{ t('admin.userDetail.lastUpdated', 'Last updated') }}:
            {{ formatDateTime(profile.lastUpdated) }}
          </span>
        </div>
        <div v-if="profileSections.length" class="space-y-6">
          <div v-for="section in profileSections" :key="section.title" class="space-y-3">
            <h3 class="text-xs font-semibold uppercase tracking-wide text-gray-500 dark:text-gray-400">
              {{ section.title }}
            </h3>
            <div class="grid gap-4 sm:grid-cols-2">
              <div v-for="item in section.items" :key="item.label" class="space-y-1">
                <p class="text-xs uppercase text-gray-500 dark:text-gray-400">
                  {{ item.label }}
                </p>
                <p v-if="item.isLink" class="text-sm font-medium text-brand-primary truncate">
                  <a :href="item.href" target="_blank" rel="noopener" class="hover:underline">{{ item.display }}</a>
                </p>
                <p v-else class="text-sm font-medium text-gray-900 whitespace-pre-line dark:text-gray-100">
                  {{ item.display }}
                </p>
              </div>
            </div>
          </div>
        </div>
        <div v-else class="text-sm text-gray-500 dark:text-gray-400">
          {{ t('admin.userDetail.noProfileInfo', 'No additional profile information provided yet.') }}
        </div>
      </div>

      <div class="grid gap-6 lg:grid-cols-2">
        <div class="card p-6 space-y-5">
          <div class="flex flex-col gap-2 sm:flex-row sm:items-center sm:justify-between">
            <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
              {{ t('admin.userDetail.examApplications', 'Exam applications') }}
            </h2>
            <span class="text-sm text-gray-500 dark:text-gray-400">
              {{ formatNumber(applicationsPagination.total ?? applications.length) }} {{ t('admin.userDetail.totalLabel', 'total') }}
            </span>
          </div>
          <div v-if="applicationsLoading" class="py-8 flex justify-center">
            <LoadingSpinner class="w-8 h-8 text-brand-primary" />
          </div>
          <div
            v-else-if="!applications.length"
            class="py-12 flex flex-col items-center gap-3 text-center text-gray-500 dark:text-gray-400"
          >
            <InboxStackIcon class="w-12 h-12 text-gray-300 dark:text-gray-600" />
            <h3 class="text-lg font-semibold text-gray-700 dark:text-gray-200">
              {{ t('admin.userDetail.noApplications', 'No exam applications found for this user.') }}
            </h3>
            <p class="text-sm max-w-xs text-gray-600 dark:text-gray-400">
              {{ t('admin.userDetail.noApplicationsDescription', 'As soon as this user submits applications, they will be listed here.') }}
            </p>
          </div>
          <div v-else class="space-y-4">
            <div
              v-for="application in applications"
              :key="application.id"
              class="rounded-lg border border-gray-200 p-4 dark:border-gray-700"
            >
              <div class="flex flex-col gap-2 sm:flex-row sm:items-start sm:justify-between">
                <div>
                  <p class="text-base font-semibold text-gray-900 dark:text-white">
                    {{ application.certificationTitle || t('admin.userDetail.unknownCertification', 'Certification') }}
                  </p>
                  <p class="text-sm text-gray-500 dark:text-gray-400">
                    {{ t('admin.userDetail.applicationCode', 'Application code') }}: {{ application.applicationCode || '--' }}
                  </p>
                </div>
                <div class="flex flex-wrap gap-2">
                  <span class="inline-flex items-center rounded-full bg-blue-100 px-3 py-1 text-xs font-medium text-blue-700 dark:bg-blue-900 dark:text-blue-200">
                    {{ formatEnum(application.status) }}
                  </span>
                  <span class="inline-flex items-center rounded-full bg-gray-100 px-3 py-1 text-xs font-medium text-gray-700 dark:bg-gray-800 dark:text-gray-200">
                    {{ formatEnum(application.paymentStatus) }}
                  </span>
                </div>
              </div>
              <div class="mt-4 grid gap-3 md:grid-cols-2 text-sm text-gray-600 dark:text-gray-300">
                <div>
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">
                    {{ t('admin.userDetail.applicationType', 'Application type') }}
                  </p>
                  <p class="font-medium text-gray-900 dark:text-gray-100">
                    {{ getApplicationTypeLabel(application.applicationType) }}
                  </p>
                </div>
                <div>
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">{{ t('admin.userDetail.scheduledAt', 'Scheduled at') }}</p>
                  <p class="font-medium text-gray-900 dark:text-gray-100">
                    {{ formatDateTime(application.scheduledDate) }}
                  </p>
                </div>
                <div>
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">{{ t('admin.userDetail.price', 'Price') }}</p>
                  <p class="font-medium text-gray-900 dark:text-gray-100">
                    {{ formatNumber(application.price, 2) }}
                  </p>
                </div>
              </div>
              <div v-if="application.notes" class="mt-3 rounded-md bg-gray-50 p-3 text-sm text-gray-600 dark:bg-gray-800 dark:text-gray-300">
                <p class="font-semibold text-gray-700 dark:text-gray-200">{{ t('admin.userDetail.notes', 'Notes') }}</p>
                <p class="mt-1 whitespace-pre-line">{{ application.notes }}</p>
              </div>
              <div v-if="application.rejectionReason" class="mt-3 rounded-md bg-red-50 p-3 text-sm text-red-600 dark:bg-red-900/30 dark:text-red-300">
                <p class="font-semibold">{{ t('admin.userDetail.rejectionReason', 'Rejection reason') }}</p>
                <p class="mt-1 whitespace-pre-line">{{ application.rejectionReason }}</p>
              </div>
            </div>
          </div>
          <div v-if="applications.length" class="flex items-center justify-between text-xs text-gray-500 dark:text-gray-400">
            <span>
              {{ t('admin.userDetail.pageInfo', 'Page {current} of {total}', {
                current: applicationsPagination.page + 1,
                total: Math.max(applicationsPagination.totalPages || 0, applications.length ? 1 : 0)
              }) }}
            </span>
            <div class="flex items-center gap-2">
              <ActionButton
                :text="t('common.previous', 'Previous')"
                size="xs"
                variant="ghost"
                :disabled="!canPrevApplications"
                @click="changeApplicationsPage(-1)"
              />
              <ActionButton
                :text="t('common.next', 'Next')"
                size="xs"
                variant="ghost"
                :disabled="!canNextApplications"
                @click="changeApplicationsPage(1)"
              />
            </div>
          </div>
        </div>

        <div class="card p-6 space-y-5">
          <div class="flex flex-col gap-2 sm:flex-row sm:items-center sm:justify-between">
            <h2 class="text-xl font-semibold text-gray-900 dark:text-white">
              {{ t('admin.userDetail.attempts', 'Exam attempts') }}
            </h2>
            <span class="text-sm text-gray-500 dark:text-gray-400">
              {{ formatNumber(attemptsPagination.total ?? attempts.length) }} {{ t('admin.userDetail.totalLabel', 'total') }}
            </span>
          </div>
          <div v-if="attemptsLoading" class="py-8 flex justify-center">
            <LoadingSpinner class="w-8 h-8 text-brand-primary" />
          </div>
          <div
            v-else-if="!attempts.length"
            class="py-12 flex flex-col items-center gap-3 text-center text-gray-500 dark:text-gray-400"
          >
            <ClipboardDocumentListIcon class="w-12 h-12 text-gray-300 dark:text-gray-600" />
            <h3 class="text-lg font-semibold text-gray-700 dark:text-gray-200">
              {{ t('admin.userDetail.noAttempts', 'No attempts recorded yet.') }}
            </h3>
            <p class="text-sm max-w-xs text-gray-600 dark:text-gray-400">
              {{ t('admin.userDetail.noAttemptsDescription', 'Once the user completes an exam, the results will appear here.') }}
            </p>
          </div>
          <div v-else class="space-y-4">
            <div
              v-for="attempt in attempts"
              :key="attempt.id"
              class="rounded-lg border border-gray-200 p-4 dark:border-gray-700"
            >
              <div class="flex flex-col gap-2 sm:flex-row sm:items-start sm:justify-between">
                <div>
                  <p class="text-base font-semibold text-gray-900 dark:text-white">
                    {{ attempt.certificationTitle || t('admin.userDetail.unknownCertification', 'Certification') }}
                  </p>
                  <p class="text-sm text-gray-500 dark:text-gray-400">
                    {{ formatEnum(attempt.attemptType) }}
                  </p>
                </div>
                <div class="flex flex-wrap gap-2">
                  <span class="inline-flex items-center rounded-full bg-purple-100 px-3 py-1 text-xs font-medium text-purple-700 dark:bg-purple-900 dark:text-purple-200">
                    {{ formatEnum(attempt.status) }}
                  </span>
                  <span
                    v-if="attempt.passed !== null && attempt.passed !== undefined"
                    class="inline-flex items-center rounded-full px-3 py-1 text-xs font-medium"
                    :class="attempt.passed ? 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900 dark:text-emerald-200' : 'bg-red-100 text-red-700 dark:bg-red-900/40 dark:text-red-200'"
                  >
                    {{ attempt.passed ? t('admin.userDetail.passed', 'Passed') : t('admin.userDetail.failed', 'Failed') }}
                  </span>
                </div>
              </div>
              <div class="mt-4 grid gap-3 md:grid-cols-2 text-sm text-gray-600 dark:text-gray-300">
                <div>
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">{{ t('admin.userDetail.startedAt', 'Started at') }}</p>
                  <p class="font-medium text-gray-900 dark:text-gray-100">
                    {{ formatDateTime(attempt.startTime) }}
                  </p>
                </div>
                <div>
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">{{ t('admin.userDetail.completedAt', 'Completed at') }}</p>
                  <p class="font-medium text-gray-900 dark:text-gray-100">
                    {{ formatDateTime(attempt.endTime) }}
                  </p>
                </div>
                <div>
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">{{ t('admin.userDetail.score', 'Score') }}</p>
                  <p class="font-medium text-gray-900 dark:text-gray-100">
                    {{ formatNumber(attempt.score, 1) }}
                  </p>
                </div>
                <div>
                  <p class="text-xs uppercase text-gray-500 dark:text-gray-400">{{ t('admin.userDetail.duration', 'Duration') }}</p>
                  <p class="font-medium text-gray-900 dark:text-gray-100">
                    {{ formatDuration(attempt.durationMinutes) }}
                  </p>
                </div>
              </div>
            </div>
          </div>
          <div v-if="attempts.length" class="flex items-center justify-between text-xs text-gray-500 dark:text-gray-400">
            <span>
              {{ t('admin.userDetail.pageInfo', 'Page {current} of {total}', {
                current: attemptsPagination.page + 1,
                total: Math.max(attemptsPagination.totalPages || 0, attempts.length ? 1 : 0)
              }) }}
            </span>
            <div class="flex items-center gap-2">
              <ActionButton
                :text="t('common.previous', 'Previous')"
                size="xs"
                variant="ghost"
                :disabled="!canPrevAttempts"
                @click="changeAttemptsPage(-1)"
              />
              <ActionButton
                :text="t('common.next', 'Next')"
                size="xs"
                variant="ghost"
                :disabled="!canNextAttempts"
                @click="changeAttemptsPage(1)"
              />
            </div>
          </div>
        </div>
      </div>

    </template>
  </div>
</template>

<script setup>
import { computed, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { ArrowLeftIcon, LockClosedIcon, LockOpenIcon, InboxStackIcon, ClipboardDocumentListIcon } from '@heroicons/vue/24/outline'
import ActionButton from '@/components/ActionButton.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import api from '@/services/api'
import { useUiStore } from '@/stores/ui'
import { toDayjs } from '@/utils/temporal'

const route = useRoute()
const router = useRouter()
const { t } = useI18n()
const ui = useUiStore()

const countryLabelMap = {
  AO: 'profile.countries.angola',
  AU: 'profile.countries.australia',
  BR: 'profile.countries.brazil',
  CA: 'profile.countries.canada',
  CN: 'profile.countries.china',
  DE: 'profile.countries.germany',
  ES: 'profile.countries.spain',
  FR: 'profile.countries.france',
  IN: 'profile.countries.india',
  IT: 'profile.countries.italy',
  JP: 'profile.countries.japan',
  MX: 'profile.countries.mexico',
  MZ: 'profile.countries.mozambique',
  NL: 'profile.countries.netherlands',
  PT: 'profile.countries.portugal',
  UK: 'profile.countries.uk',
  US: 'profile.countries.us',
  OTHER: 'profile.countries.other'
}

const industryLabelMap = {
  Technology: 'profile.industries.technology',
  technology: 'profile.industries.technology',
  Finance: 'profile.industries.finance',
  finance: 'profile.industries.finance',
  'Financial Services': 'profile.industries.financialServices',
  'financial services': 'profile.industries.financialServices',
  Healthcare: 'profile.industries.healthcare',
  healthcare: 'profile.industries.healthcare',
  Manufacturing: 'profile.industries.manufacturing',
  manufacturing: 'profile.industries.manufacturing',
  Construction: 'profile.industries.construction',
  construction: 'profile.industries.construction',
  Government: 'profile.industries.government',
  government: 'profile.industries.government',
  Education: 'profile.industries.education',
  education: 'profile.industries.education',
  Consulting: 'profile.industries.consulting',
  consulting: 'profile.industries.consulting',
  Retail: 'profile.industries.retail',
  retail: 'profile.industries.retail',
  Energy: 'profile.industries.energy',
  energy: 'profile.industries.energy',
  Telecommunications: 'profile.industries.telecommunications',
  telecommunications: 'profile.industries.telecommunications',
  Other: 'profile.industries.other',
  other: 'profile.industries.other'
}

const experienceRangeMap = {
  1: 'profile.experienceRanges.entry',
  3: 'profile.experienceRanges.junior',
  6: 'profile.experienceRanges.mid',
  11: 'profile.experienceRanges.senior',
  16: 'profile.experienceRanges.expert',
  21: 'profile.experienceRanges.veteran'
}

const certificationLabelMap = {
  'CI-PMO': 'profile.certifications.ciPmo',
  'QP-PMO': 'profile.certifications.qpPmo',
  'EP-PMO': 'profile.certifications.epPmo',
  'CPMO-A': 'profile.certifications.cpmoA',
  'CR-PMO': 'profile.certifications.crPmo',
  'PS-PMO': 'profile.certifications.psPmo',
  'AI-PMO': 'profile.certifications.aiPmo',
  MULTIPLE: 'profile.certifications.multiple',
  Multiple: 'profile.certifications.multiple'
}

const userId = computed(() => route.params.id)

const loading = ref(true)
const error = ref('')
const user = ref(null)
const profile = ref(null)
const cpdSummary = ref(null)
const applications = ref([])
const attempts = ref([])

const locking = ref(false)
const applicationsLoading = ref(false)
const attemptsLoading = ref(false)

const applicationsPagination = ref({ page: 0, size: 5, total: 0, totalPages: 0 })
const attemptsPagination = ref({ page: 0, size: 5, total: 0, totalPages: 0 })

const profileCompletion = computed(() => Number(profile.value?.completionPercentage ?? 0))
const cycleProgress = computed(() => Math.round(cpdSummary.value?.currentCycleProgressPercentage ?? 0))
const userCountryDisplay = computed(() => resolveCountryLabel(profile.value?.country || user.value?.country) || '')

const userStatusLabel = computed(() =>
  user.value?.locked
    ? t('admin.users.status.locked', 'Locked')
    : t('admin.users.status.active', 'Active')
)

const userStatusBadgeClass = computed(() =>
  user.value?.locked
    ? 'bg-red-100 text-red-700 dark:bg-red-900/40 dark:text-red-200'
    : 'bg-emerald-100 text-emerald-700 dark:bg-emerald-900 dark:text-emerald-200'
)

const emailStatusLabel = computed(() =>
  user.value?.emailVerified
    ? t('admin.userDetail.emailVerified', 'Email verified')
    : t('admin.userDetail.emailPending', 'Email verification pending')
)

const emailStatusBadgeClass = computed(() =>
  user.value?.emailVerified
    ? 'bg-sky-100 text-sky-700 dark:bg-sky-900 dark:text-sky-200'
    : 'bg-yellow-100 text-yellow-700 dark:bg-yellow-900/40 dark:text-yellow-200'
)

const formatCpdCycleProgress = computed(() => {
  if (!cpdSummary.value?.hasCycle) {
    return t('admin.userDetail.noActiveCycle', 'No active cycle')
  }
  const earned = formatNumber(cpdSummary.value.currentCycleEarnedPoints)
  const required = formatNumber(cpdSummary.value.currentCycleRequiredPoints)
  return `${earned} / ${required} pts`
})

const canPrevApplications = computed(() => applicationsPagination.value.page > 0)
const canNextApplications = computed(() => {
  const totalPages = Math.max(applicationsPagination.value.totalPages || 0, applications.value.length ? 1 : 0)
  return applicationsPagination.value.page + 1 < totalPages
})

const canPrevAttempts = computed(() => attemptsPagination.value.page > 0)
const canNextAttempts = computed(() => {
  const totalPages = Math.max(attemptsPagination.value.totalPages || 0, attempts.value.length ? 1 : 0)
  return attemptsPagination.value.page + 1 < totalPages
})

const profileSections = computed(() => {
  if (!profile.value) return []

  const sections = []

  const contactItems = []
  if (profile.value.dateOfBirth) {
    contactItems.push({
      label: t('admin.userDetail.dateOfBirth', 'Date of birth'),
      display: formatDate(profile.value.dateOfBirth)
    })
  }
  if (profile.value.phone) {
    contactItems.push({
      label: t('admin.userDetail.phone', 'Phone'),
      display: profile.value.phone
    })
  }
  if (profile.value.linkedin) {
    const href = ensureUrl(profile.value.linkedin)
    if (href) {
      contactItems.push({
        label: t('admin.userDetail.linkedin', 'LinkedIn'),
        display: profile.value.linkedin,
        isLink: true,
        href
      })
    }
  }
  if (profile.value.personalWebsite) {
    const href = ensureUrl(profile.value.personalWebsite)
    if (href) {
      contactItems.push({
        label: t('admin.userDetail.personalWebsite', 'Website'),
        display: profile.value.personalWebsite,
        isLink: true,
        href
      })
    }
  }
  const addressLine = [profile.value.address, profile.value.city, profile.value.state]
    .filter(Boolean)
    .join(', ')
  if (addressLine) {
    contactItems.push({
      label: t('admin.userDetail.address', 'Address'),
      display: addressLine
    })
  }
  const resolvedCountry = resolveCountryLabel(profile.value.country || user.value?.country)
  if (resolvedCountry) {
    contactItems.push({
      label: t('admin.userDetail.country', 'Country'),
      display: resolvedCountry
    })
  }
  if (profile.value.postalCode) {
    contactItems.push({
      label: t('admin.userDetail.postalCode', 'Postal code'),
      display: profile.value.postalCode
    })
  }
  if (contactItems.length) {
    sections.push({
      title: t('admin.userDetail.contactSection', 'Contact & location'),
      items: contactItems
    })
  }

  const professionalItems = []
  if (profile.value.currentJobTitle) {
    professionalItems.push({
      label: t('admin.userDetail.jobTitle', 'Current job title'),
      display: profile.value.currentJobTitle
    })
  }
  if (profile.value.currentCompany) {
    professionalItems.push({
      label: t('admin.userDetail.company', 'Current company'),
      display: profile.value.currentCompany
    })
  }
  if (profile.value.industry) {
    professionalItems.push({
      label: t('admin.userDetail.industry', 'Industry'),
      display: resolveIndustryLabel(profile.value.industry)
    })
  }
  if (profile.value.yearsOfExperience !== null && profile.value.yearsOfExperience !== undefined) {
    professionalItems.push({
      label: t('admin.userDetail.experience', 'Years of experience'),
      display: resolveExperienceRange(profile.value.yearsOfExperience)
    })
  }
  if (profile.value.currentPMORole) {
    professionalItems.push({
      label: t('admin.userDetail.currentRole', 'Current PMO role'),
      display: profile.value.currentPMORole
    })
  }
  if (profile.value.pmoExperience) {
    professionalItems.push({
      label: t('admin.userDetail.pmoExperience', 'PMO experience'),
      display: profile.value.pmoExperience
    })
  }
  if (profile.value.education) {
    professionalItems.push({
      label: t('admin.userDetail.education', 'Education'),
      display: profile.value.education
    })
  }
  if (professionalItems.length) {
    sections.push({
      title: t('admin.userDetail.professionalSection', 'Professional background'),
      items: professionalItems
    })
  }

  const goalsItems = []
  if (profile.value.areasOfInterest) {
    goalsItems.push({
      label: t('admin.userDetail.interests', 'Areas of interest'),
      display: profile.value.areasOfInterest
    })
  }
  if (profile.value.targetCertifications) {
    goalsItems.push({
      label: t('admin.userDetail.targetCertifications', 'Target certifications'),
      display: resolveCertificationLabel(profile.value.targetCertifications)
    })
  }
  if (profile.value.motivationForCertification) {
    goalsItems.push({
      label: t('admin.userDetail.motivation', 'Motivation'),
      display: profile.value.motivationForCertification
    })
  }
  if (goalsItems.length) {
    sections.push({
      title: t('admin.userDetail.goalsSection', 'Goals & motivation'),
      items: goalsItems
    })
  }

  return sections
})

function ensureUrl(value) {
  if (!value) return ''
  const trimmed = String(value).trim()
  if (!trimmed) return ''
  if (/^https?:\/\//i.test(trimmed)) {
    return trimmed
  }
  return `https://${trimmed}`
}

const profileDateTimeFormatter = new Intl.DateTimeFormat(undefined, {
  year: 'numeric',
  month: 'short',
  day: '2-digit',
  hour: '2-digit',
  minute: '2-digit'
})

const profileDateFormatter = new Intl.DateTimeFormat(undefined, {
  year: 'numeric',
  month: 'short',
  day: '2-digit'
})

function formatDateTime(value) {
  if (!value) return '--'
  const parsed = toDayjs(value)
  if (!parsed) return '--'
  return profileDateTimeFormatter.format(parsed.toDate())
}

function formatDate(value) {
  if (!value) return '--'
  const parsed = toDayjs(value) || toDayjs(`${value}T00:00:00`)
  if (!parsed) {
    return '--'
  }
  return profileDateFormatter.format(parsed.toDate())
}

function formatEnum(value) {
  if (!value) return '--'
  const text = String(value)
  return text
    .replace(/_/g, ' ')
    .toLowerCase()
    .replace(/(^|\s)\w/g, (m) => m.toUpperCase())
}

function formatNumber(value, fractionDigits = 0) {
  if (value === null || value === undefined || Number.isNaN(Number(value))) return '--'
  const options = {
    minimumFractionDigits: fractionDigits,
    maximumFractionDigits: fractionDigits
  }
  return Number(value).toLocaleString(undefined, options)
}

function formatDuration(minutes) {
  if (minutes === null || minutes === undefined || Number.isNaN(Number(minutes))) return '--'
  const total = Number(minutes)
  if (total < 60) {
    return `${total} ${t('admin.userDetail.minutes', 'min')}`
  }
  const hours = Math.floor(total / 60)
  const mins = total % 60
  if (!mins) {
    return `${hours} ${t('admin.userDetail.hours', 'h')}`
  }
  return `${hours} ${t('admin.userDetail.hours', 'h')} ${mins} ${t('admin.userDetail.minutes', 'min')}`
}

function resolveCountryLabel(code) {
  if (!code && code !== 0) return ''
  const trimmed = String(code).trim()
  if (!trimmed) return ''
  const normalized = trimmed.toUpperCase()
  const key = countryLabelMap[normalized]
  if (key) {
    return t(key, trimmed)
  }
  return trimmed
}

function resolveIndustryLabel(value) {
  if (!value && value !== 0) return ''
  const trimmed = String(value).trim()
  if (!trimmed) return ''
  const key = industryLabelMap[trimmed] || industryLabelMap[trimmed.toLowerCase()]
  if (key) {
    return t(key, trimmed)
  }
  return trimmed
}

function resolveExperienceRange(value) {
  if (value === null || value === undefined || value === '') return ''
  const numeric = Number(value)
  const key = experienceRangeMap[numeric] || experienceRangeMap[String(value)]
  if (key) {
    return t(key, String(value))
  }
  if (!Number.isNaN(numeric)) {
    return formatNumber(numeric)
  }
  return String(value)
}

function resolveCertificationLabel(value) {
  if (!value && value !== 0) return ''
  const trimmed = String(value).trim()
  if (!trimmed) return ''
  const normalized = trimmed.toUpperCase()
  const key = certificationLabelMap[normalized]
  if (key) {
    return t(key, trimmed)
  }
  return trimmed
}

function getApplicationTypeLabel(type) {
  if (!type && type !== 0) return '--'
  const normalized = String(type).trim().toUpperCase()
  if (normalized === 'EXAM_WITH_TRAINING') {
    return t('myApplications.applicationType.examWithTraining', 'Exam + Course')
  }
  if (normalized === 'EXAM_ONLY') {
    return t('myApplications.applicationType.examOnly', 'Exam only')
  }
  return formatEnum(type)
}

function normalizePage(data, fallbackSize = 5) {
  if (!data) {
    return { items: [], page: 0, size: fallbackSize, total: 0, totalPages: 0 }
  }
  const items = Array.isArray(data.content)
    ? data.content
    : Array.isArray(data.items)
      ? data.items
      : Array.isArray(data)
        ? data
        : []
  const sizeRaw = data.pageSize ?? data.size ?? fallbackSize
  const size = sizeRaw && sizeRaw > 0 ? sizeRaw : fallbackSize
  const total = data.totalElements ?? data.total ?? items.length
  let totalPages = data.totalPages
  if (totalPages === undefined || totalPages === null) {
    totalPages = size > 0 ? Math.ceil(total / size) : items.length ? 1 : 0
  }
  if (total > 0 && totalPages === 0) {
    totalPages = size > 0 ? Math.ceil(total / size) : 1
  }
  const page = data.pageNumber ?? data.number ?? data.page ?? 0
  return { items, page, size, total, totalPages }
}

async function loadUserDetail() {
  if (!userId.value) return
  loading.value = true
  error.value = ''
  user.value = null
  profile.value = null
  cpdSummary.value = null
  applications.value = []
  attempts.value = []
  applicationsPagination.value = { page: 0, size: applicationsPagination.value.size, total: 0, totalPages: 0 }
  attemptsPagination.value = { page: 0, size: attemptsPagination.value.size, total: 0, totalPages: 0 }

  try {
    const userData = await api.adminGetUser(userId.value)
    user.value = userData
  } catch (err) {
    console.error('Error fetching user detail:', err)
    const status = err?.response?.status
    if (status === 404) {
      ui.pushToast(t('admin.userDetail.notFound', 'User not found'), 'error', 4000)
      router.replace({ name: 'admin-users' })
      loading.value = false
      return
    }
    error.value = err?.response?.data?.message || err?.message || t('admin.userDetail.unknownError', 'Unexpected error while loading user')
    loading.value = false
    return
  }

  await Promise.allSettled([
    fetchProfile(),
    fetchCpdSummary(),
    fetchApplications(0),
    fetchAttempts(0)
  ])

  loading.value = false
}

async function fetchProfile() {
  if (!userId.value) return
  try {
    profile.value = await api.adminGetUserProfile(userId.value)
  } catch (err) {
    console.error('Error fetching user profile:', err)
  }
}

async function fetchCpdSummary() {
  if (!userId.value) return
  try {
    cpdSummary.value = await api.adminGetUserCPDSummary(userId.value)
  } catch (err) {
    console.error('Error fetching CPD summary:', err)
    cpdSummary.value = null
  }
}

async function fetchApplications(page) {
  if (!userId.value) return
  applicationsLoading.value = true
  try {
    const data = await api.adminGetUserApplications(userId.value, {
      page,
      size: applicationsPagination.value.size
    })
    const normalized = normalizePage(data, applicationsPagination.value.size)
    applications.value = normalized.items || []
    applicationsPagination.value = {
      page: normalized.page,
      size: normalized.size,
      total: normalized.total,
      totalPages: normalized.totalPages
    }
  } catch (err) {
    console.error('Error fetching applications:', err)
  } finally {
    applicationsLoading.value = false
  }
}

async function fetchAttempts(page) {
  if (!userId.value) return
  attemptsLoading.value = true
  try {
    const payload = {
      userId: userId.value,
      page,
      size: attemptsPagination.value.size,
      sortBy: 'startTime',
      sortDirection: 'desc'
    }
    const data = await api.adminSearchAttempts(payload)
    const normalized = normalizePage(data, attemptsPagination.value.size)
    attempts.value = normalized.items || []
    attemptsPagination.value = {
      page: normalized.page,
      size: normalized.size,
      total: normalized.total,
      totalPages: normalized.totalPages
    }
  } catch (err) {
    console.error('Error fetching attempts:', err)
  } finally {
    attemptsLoading.value = false
  }
}

function changeApplicationsPage(step) {
  const target = applicationsPagination.value.page + step
  const totalPages = Math.max(applicationsPagination.value.totalPages || 0, applications.value.length ? 1 : 0)
  if (target < 0 || target >= totalPages) return
  fetchApplications(target)
}

function changeAttemptsPage(step) {
  const target = attemptsPagination.value.page + step
  const totalPages = Math.max(attemptsPagination.value.totalPages || 0, attempts.value.length ? 1 : 0)
  if (target < 0 || target >= totalPages) return
  fetchAttempts(target)
}

async function toggleLock() {
  if (!user.value) return
  const willLock = !user.value.locked
  const confirmed = await ui.confirm({
    title: willLock ? t('admin.users.confirm.lockUser.title', 'Lock user?') : t('admin.users.confirm.unlockUser.title', 'Unlock user?'),
    message: willLock
      ? t('admin.users.confirm.lockUser.message', 'This user will be immediately blocked from using the system. Continue?')
      : t('admin.users.confirm.unlockUser.message', 'This user will regain access to the system. Continue?'),
    confirmText: willLock ? t('admin.users.actions.lock', 'Lock') : t('admin.users.actions.unlock', 'Unlock'),
    cancelText: t('confirm.cancel', 'Cancel')
  })
  if (!confirmed) return
  locking.value = true
  try {
    await api.adminLockUser(user.value.id, willLock)
    user.value = { ...user.value, locked: willLock }
    ui.pushToast(
      willLock ? t('admin.users.toast.locked', 'User locked') : t('admin.users.toast.unlocked', 'User unlocked'),
      'success',
      3000
    )
  } catch (err) {
    console.error('Error toggling lock:', err)
    ui.pushToast(t('admin.userDetail.lockError', 'Unable to update lock status'), 'error', 4000)
  } finally {
    locking.value = false
  }
}

function goBack() {
  router.push({ name: 'admin-users' })
}

function retry() {
  loadUserDetail()
}

watch(
  () => userId.value,
  () => {
    loadUserDetail()
  },
  { immediate: true }
)
</script>
