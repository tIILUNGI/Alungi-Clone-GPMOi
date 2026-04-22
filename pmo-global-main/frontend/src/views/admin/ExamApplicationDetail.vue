<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section - Loading State -->
    <section v-if="loading" class="card border-none bg-gradient-to-r from-blue-50 via-white to-indigo-50 text-slate-900 shadow-xl dark:from-slate-900 dark:via-slate-800 dark:to-slate-900 dark:text-white">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-4">
          <div class="inline-flex items-center gap-2 rounded-full bg-blue-500/10 px-3 py-1.5">
            <div class="w-4 h-4 bg-gray-200 dark:bg-gray-700 rounded animate-pulse"></div>
            <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
          </div>
          
          <div class="flex flex-col gap-2">
            <div class="flex items-center gap-3 flex-wrap">
              <div class="h-9 bg-gray-200 dark:bg-gray-700 rounded w-48 animate-pulse"></div>
              <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
            </div>
            <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-64 animate-pulse"></div>
          </div>
          
          <div class="flex flex-wrap items-center gap-3">
            <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-28 animate-pulse"></div>
            <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
            <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
          </div>
        </div>
        
        <div class="flex flex-col items-stretch gap-3 sm:flex-row">
          <div class="h-8 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
          <div class="h-8 bg-gray-200 dark:bg-gray-700 rounded w-20 animate-pulse"></div>
          <div class="h-8 bg-gray-200 dark:bg-gray-700 rounded w-28 animate-pulse"></div>
        </div>
      </div>
    </section>

    <!-- Header Section - Loaded State -->
    <section v-else class="card border-none bg-gradient-to-r from-blue-50 via-white to-indigo-50 text-slate-900 shadow-xl dark:from-slate-900 dark:via-slate-800 dark:to-slate-900 dark:text-white">
      <div class="flex flex-col gap-6 px-8 py-10 lg:flex-row lg:items-center lg:justify-between">
        <div class="space-y-4">
          <span class="inline-flex items-center gap-2 rounded-full bg-blue-500/10 px-3 py-1.5 text-sm font-medium text-blue-700 shadow-sm dark:bg-white/10 dark:text-blue-300">
            <ClipboardDocumentCheckIcon class="h-4 w-4" />
            {{ t('admin.examApplications.detail.badge', 'Application Details') }}
          </span>
          
          <div class="flex flex-col gap-2">
            <div class="flex items-center gap-3 flex-wrap">
              <h1 class="text-3xl font-bold text-slate-900 dark:text-white">
                {{ application?.applicationCode || t('admin.examApplications.detail.loading', 'Loading...') }}
              </h1>
              <span v-if="application" class="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-medium"
                    :class="getStatusColor(application.status)">
                <component :is="getStatusIcon(application.status)" class="h-3.5 w-3.5" />
                {{ getStatusLabel(application.status) }}
              </span>
            </div>
            <p class="text-base text-slate-600 dark:text-white/70">
              {{ application?.certification?.title || t('admin.examApplications.detail.noDescription', 'Application details loading...') }}
            </p>
          </div>
          
          <div v-if="application" class="flex flex-wrap items-center gap-3 text-sm text-slate-600 dark:text-white/70">
            <span class="inline-flex items-center gap-2 rounded-full bg-emerald-600/10 px-3 py-1 text-emerald-700 dark:bg-white/10 dark:text-emerald-200">
              <UserIcon class="h-4 w-4" />
              {{ application.candidate?.name }}
            </span>
            <span class="inline-flex items-center gap-2 rounded-full bg-blue-500/10 px-3 py-1 text-blue-700 dark:bg-white/10 dark:text-blue-200">
              <AcademicCapIcon class="h-4 w-4" />
              {{ application.certification?.code }}
            </span>
            <span class="inline-flex items-center gap-2 rounded-full bg-amber-500/10 px-3 py-1 text-amber-700 dark:bg-white/10 dark:text-amber-200">
              <CurrencyDollarIcon class="h-4 w-4" />
              {{ getPaymentStatusLabel(application.paymentStatus) }}
            </span>
          </div>
        </div>
        
        <div class="flex flex-col items-stretch gap-3 sm:flex-row">
          <ActionButton
            :text="t('common.back', 'Back to list')"
            variant="ghost"
            size="sm"
            :left-icon="ArrowLeftIcon"
            @click="goBack"
          />
          <ActionButton
            v-if="canApprove"
            :text="t('admin.examApplications.actions.approve', 'Approve')"
            variant="primary"
            size="sm"
            :left-icon="CheckCircleIcon"
            @click="openApprovalModal"
          />
          <ActionButton
            v-if="canReject"
            :text="t('admin.examApplications.actions.reject', 'Reject')"
            variant="danger"
            size="sm"
            :left-icon="XCircleIcon"
            @click="openRejectionModal"
          />
          <ActionButton
            v-if="canGrantAccess"
            :text="t('admin.examApplications.actions.grantAccess', 'Grant Access')"
            variant="primary"
            size="sm"
            :left-icon="KeyIcon"
            @click="openGrantAccessModal"
          />
        </div>
      </div>
    </section>

    <!-- Loading Skeleton -->
    <div v-if="loading" class="grid grid-cols-1 lg:grid-cols-3 gap-8">
      <!-- Main Content Skeleton -->
      <div class="lg:col-span-2 space-y-6">
        <!-- Overview Skeleton -->
        <div class="card">
          <div class="p-6">
            <div class="flex items-center gap-2 mb-4">
              <div class="w-5 h-5 bg-gray-200 dark:bg-gray-700 rounded animate-pulse"></div>
              <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-48 animate-pulse"></div>
            </div>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div class="space-y-2">
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
                <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
              </div>
              <div class="space-y-2">
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
                <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
              </div>
              <div class="space-y-2">
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
                <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
              </div>
              <div class="space-y-2">
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
                <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
              </div>
            </div>
          </div>
        </div>

        <!-- Payment Info Skeleton -->
        <div class="card">
          <div class="p-6">
            <div class="flex items-center gap-2 mb-4">
              <div class="w-5 h-5 bg-gray-200 dark:bg-gray-700 rounded animate-pulse"></div>
              <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-40 animate-pulse"></div>
            </div>
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div class="space-y-2">
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-16 animate-pulse"></div>
                <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-20 animate-pulse"></div>
              </div>
              <div class="space-y-2">
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-28 animate-pulse"></div>
                <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Sidebar Skeleton -->
      <div class="space-y-6">
        <!-- Candidate Info Skeleton -->
        <div class="card">
          <div class="p-6">
            <div class="flex items-center gap-2 mb-4">
              <div class="w-5 h-5 bg-gray-200 dark:bg-gray-700 rounded animate-pulse"></div>
              <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
            </div>
            <div class="flex items-center gap-3 mb-4">
              <div class="w-12 h-12 bg-gray-200 dark:bg-gray-700 rounded-full animate-pulse"></div>
              <div class="space-y-1">
                <div class="h-5 bg-gray-200 dark:bg-gray-700 rounded w-24 animate-pulse"></div>
                <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-32 animate-pulse"></div>
              </div>
            </div>
            <div class="space-y-3">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-full animate-pulse"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-3/4 animate-pulse"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-full animate-pulse"></div>
            </div>
          </div>
        </div>

        <!-- Certification Info Skeleton -->
        <div class="card">
          <div class="p-6">
            <div class="flex items-center gap-2 mb-4">
              <div class="w-5 h-5 bg-gray-200 dark:bg-gray-700 rounded animate-pulse"></div>
              <div class="h-6 bg-gray-200 dark:bg-gray-700 rounded w-40 animate-pulse"></div>
            </div>
            <div class="space-y-3">
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-full animate-pulse"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-2/3 animate-pulse"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-full animate-pulse"></div>
              <div class="h-4 bg-gray-200 dark:bg-gray-700 rounded w-3/4 animate-pulse"></div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Content Grid -->
    <div v-else class="grid grid-cols-1 lg:grid-cols-3 gap-8">
      <!-- Main Content - Application Details -->
      <div class="lg:col-span-2 space-y-6">
        <!-- Application Overview -->
        <div class="card">
          <div class="p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
              <ClipboardDocumentCheckIcon class="w-5 h-5 text-gray-500 dark:text-gray-400" />
              {{ t('admin.examApplications.detail.overview', 'Application Overview') }}
            </h2>
            
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.type', 'Application Type') }}
                </label>
                <div v-if="application" class="flex items-center gap-2">
                  <component :is="application.applicationType === 'EXAM_WITH_TRAINING' ? BookOpenIcon : DocumentTextIcon" 
                             class="h-4 w-4 text-gray-400" />
                  <span class="text-sm text-gray-900 dark:text-white">
                    {{ getApplicationTypeLabel(application.applicationType) }}
                  </span>
                </div>
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.appliedAt', 'Applied At') }}
                </label>
                <div v-if="application" class="flex items-center gap-2">
                  <CalendarIcon class="h-4 w-4 text-gray-400" />
                  <span class="text-sm text-gray-900 dark:text-white">
                    {{ formatDate(application.createdAt) }}
                  </span>
                </div>
              </div>

              <div v-if="application?.scheduledDate">
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.scheduledDate', 'Scheduled Date') }}
                </label>
                <div class="flex items-center gap-2">
                  <ClockIcon class="h-4 w-4 text-gray-400" />
                  <span class="text-sm text-gray-900 dark:text-white">
                    {{ formatDate(application.scheduledDate) }}
                  </span>
                </div>
              </div>

              <div v-if="application?.expireDate">
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.expireDate', 'Expire Date') }}
                </label>
                <div class="flex items-center gap-2">
                  <ExclamationTriangleIcon class="h-4 w-4 text-amber-500" />
                  <span class="text-sm text-gray-900 dark:text-white">
                    {{ formatDate(application.expireDate) }}
                  </span>
                </div>
              </div>
            </div>

            <div v-if="application?.notes" class="mt-4">
              <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-2">
                {{ t('admin.examApplications.detail.notes', 'Notes') }}
              </label>
              <div class="p-3 bg-gray-50 dark:bg-gray-800 rounded-lg">
                <p class="text-sm text-gray-700 dark:text-gray-300">{{ application.notes }}</p>
              </div>
            </div>

            <div v-if="application?.rejectionReason" class="mt-4">
              <label class="block text-sm font-medium text-red-500 mb-2">
                {{ t('admin.examApplications.detail.rejectionReason', 'Rejection Reason') }}
              </label>
              <div class="p-3 bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800 rounded-lg">
                <p class="text-sm text-red-700 dark:text-red-300">{{ application.rejectionReason }}</p>
              </div>
            </div>
          </div>
        </div>

        <!-- Payment Information -->
        <div class="card">
          <div class="p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
              <CurrencyDollarIcon class="w-5 h-5 text-gray-500 dark:text-gray-400" />
              {{ t('admin.examApplications.detail.paymentInfo', 'Payment Information') }}
            </h2>
            
            <div class="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.price', 'Price') }}
                </label>
                <div v-if="application" class="flex items-center gap-2">
                  <CurrencyDollarIcon class="h-4 w-4 text-gray-400" />
                  <span class="text-lg font-bold text-gray-900 dark:text-white">
                    {{ formatPrice(application.price) }}
                  </span>
                </div>
              </div>
              
              <div>
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.paymentStatus', 'Payment Status') }}
                </label>
                <span v-if="application" class="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-medium"
                      :class="getPaymentStatusColor(application.paymentStatus)">
                  <CurrencyDollarIcon class="h-3.5 w-3.5" />
                  {{ getPaymentStatusLabel(application.paymentStatus) }}
                </span>
              </div>

              <div v-if="application?.paidAmount">
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.paidAmount', 'Paid Amount') }}
                </label>
                <span class="text-sm font-semibold text-gray-900 dark:text-white">
                  ${{ application.paidAmount.toFixed(2) }}
                </span>
              </div>

              <div v-if="application?.paymentMethod">
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.paymentMethod', 'Payment Method') }}
                </label>
                <span class="text-sm text-gray-900 dark:text-white">
                  {{ application.paymentMethod }}
                </span>
              </div>

              <div v-if="application?.paymentReference">
                <label class="block text-sm font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.paymentReference', 'Payment Reference') }}
                </label>
                <span class="text-sm text-gray-900 dark:text-white font-mono">
                  {{ application.paymentReference }}
                </span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Sidebar - Candidate & Certification Info -->
      <div class="space-y-6">
        <!-- Candidate Information -->
        <div class="card">
          <div class="p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
              <UserIcon class="w-5 h-5 text-gray-500 dark:text-gray-400" />
              {{ t('admin.examApplications.detail.candidateInfo', 'Candidate Information') }}
            </h2>

            <div v-if="application?.candidate" class="space-y-4">
              <!-- Avatar and Basic Info -->
              <div class="flex items-center gap-3">
                <div class="w-12 h-12 flex-shrink-0 rounded-full bg-gray-200 dark:bg-gray-700 flex items-center justify-center overflow-hidden">
                  <img v-if="application.candidate.avatarUrl" 
                       :src="application.candidate.avatarUrl" 
                       :alt="application.candidate.name"
                       class="w-full h-full object-cover" />
                  <UserIcon v-else class="w-6 h-6 text-gray-400" />
                </div>
                <div class="min-w-0 flex-1">
                  <h3 class="text-sm font-semibold text-gray-900 dark:text-white">
                    {{ application.candidate.name }}
                  </h3>
                  <p class="text-xs text-gray-500 dark:text-gray-400">
                    {{ t('admin.examApplications.detail.memberSince', 'Member since') }} 
                    {{ formatDate(application.candidate.memberSince) }}
                  </p>
                </div>
              </div>

              <!-- Contact Information -->
              <div class="space-y-2">
                <div class="flex items-center gap-2 text-sm">
                  <EnvelopeIcon class="w-4 h-4 text-gray-400" />
                  <a :href="`mailto:${application.candidate.email}`" 
                     class="text-blue-600 dark:text-blue-400 hover:underline">
                    {{ application.candidate.email }}
                  </a>
                </div>
                
                <div v-if="application.candidate.phone" class="flex items-center gap-2 text-sm">
                  <PhoneIcon class="w-4 h-4 text-gray-400" />
                  <a :href="`tel:${application.candidate.phone}`" 
                     class="text-blue-600 dark:text-blue-400 hover:underline">
                    {{ application.candidate.phone }}
                  </a>
                </div>

                <div v-if="application.candidate.linkedin" class="flex items-center gap-2 text-sm">
                  <svg class="w-4 h-4 text-gray-400" fill="currentColor" viewBox="0 0 24 24">
                    <path d="M20.447 20.452h-3.554v-5.569c0-1.328-.027-3.037-1.852-3.037-1.853 0-2.136 1.445-2.136 2.939v5.667H9.351V9h3.414v1.561h.046c.477-.9 1.637-1.85 3.37-1.85 3.601 0 4.267 2.37 4.267 5.455v6.286zM5.337 7.433c-1.144 0-2.063-.926-2.063-2.065 0-1.138.92-2.063 2.063-2.063 1.14 0 2.064.925 2.064 2.063 0 1.139-.925 2.065-2.064 2.065zm1.782 13.019H3.555V9h3.564v11.452zM22.225 0H1.771C.792 0 0 .774 0 1.729v20.542C0 23.227.792 24 1.771 24h20.451C23.2 24 24 23.227 24 22.271V1.729C24 .774 23.2 0 22.222 0h.003z"/>
                  </svg>
                  <a :href="application.candidate.linkedin" target="_blank" 
                     class="text-blue-600 dark:text-blue-400 hover:underline">
                    {{ t('admin.examApplications.detail.linkedinProfile', 'LinkedIn Profile') }}
                  </a>
                </div>

                <div v-if="application.candidate.personalWebsite" class="flex items-center gap-2 text-sm">
                  <GlobeAltIcon class="w-4 h-4 text-gray-400" />
                  <a :href="application.candidate.personalWebsite" target="_blank" 
                     class="text-blue-600 dark:text-blue-400 hover:underline">
                    {{ t('admin.examApplications.detail.personalWebsite', 'Personal Website') }}
                  </a>
                </div>
              </div>

              <!-- Professional Information -->
              <div class="border-t border-gray-200 dark:border-gray-700 pt-4 space-y-2">
                <div v-if="application.candidate.currentJobTitle || application.candidate.currentCompany">
                  <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                    {{ t('admin.examApplications.detail.currentPosition', 'Current Position') }}
                  </label>
                  <p class="text-sm text-gray-900 dark:text-white">
                    {{ application.candidate.currentJobTitle }}
                    <span v-if="application.candidate.currentCompany" class="text-gray-500">
                      {{ t('admin.examApplications.detail.at', 'at') }} {{ application.candidate.currentCompany }}
                    </span>
                  </p>
                </div>

                <div v-if="application.candidate.industry">
                  <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                    {{ t('admin.examApplications.detail.industry', 'Industry') }}
                  </label>
                  <p class="text-sm text-gray-900 dark:text-white">{{ application.candidate.industry }}</p>
                </div>

                <div v-if="application.candidate.yearsOfExperience">
                  <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                    {{ t('admin.examApplications.detail.experience', 'Years of Experience') }}
                  </label>
                  <p class="text-sm text-gray-900 dark:text-white">{{ application.candidate.yearsOfExperience }} {{ t('admin.examApplications.detail.years', 'years') }}</p>
                </div>

                <div v-if="application.candidate.currentPMORole">
                  <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                    {{ t('admin.examApplications.detail.pmoRole', 'Current PMO Role') }}
                  </label>
                  <p class="text-sm text-gray-900 dark:text-white">{{ application.candidate.currentPMORole }}</p>
                </div>
              </div>

              <!-- Profile Completion Status -->
              <div class="border-t border-gray-200 dark:border-gray-700 pt-4">
                <div class="flex items-center gap-2">
                  <component :is="application.candidate.profileCompleted ? CheckCircleIcon : ExclamationTriangleIcon" 
                             :class="application.candidate.profileCompleted ? 'text-green-500' : 'text-amber-500'"
                             class="w-4 h-4" />
                  <span class="text-xs font-medium"
                        :class="application.candidate.profileCompleted ? 'text-green-700 dark:text-green-400' : 'text-amber-700 dark:text-amber-400'">
                    {{ application.candidate.profileCompleted 
                        ? t('admin.examApplications.detail.profileComplete', 'Profile Complete') 
                        : t('admin.examApplications.detail.profileIncomplete', 'Profile Incomplete') 
                    }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- Certification Information -->
        <div class="card">
          <div class="p-6">
            <h2 class="text-lg font-semibold text-gray-900 dark:text-white mb-4 flex items-center gap-2">
              <AcademicCapIcon class="w-5 h-5 text-gray-500 dark:text-gray-400" />
              {{ t('admin.examApplications.detail.certificationInfo', 'Certification Details') }}
            </h2>

            <div v-if="application?.certification" class="space-y-3">
              <div>
                <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.certificationCode', 'Code') }}
                </label>
                <span class="inline-flex items-center px-2.5 py-0.5 rounded text-xs font-medium bg-gray-100 dark:bg-gray-800 text-gray-800 dark:text-gray-200">
                  {{ application.certification.code }}
                </span>
              </div>

              <div>
                <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.certificationTitle', 'Title') }}
                </label>
                <p class="text-sm font-medium text-gray-900 dark:text-white">{{ application.certification.title }}</p>
              </div>

              <div v-if="application.certification.description">
                <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                  {{ t('admin.examApplications.detail.description', 'Description') }}
                </label>
                <p class="text-sm text-gray-700 dark:text-gray-300">{{ application.certification.description }}</p>
              </div>

              <div class="flex gap-4">
                <div v-if="application.certification.level">
                  <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                    {{ t('admin.examApplications.detail.level', 'Level') }}
                  </label>
                  <span class="inline-flex items-center px-2 py-1 rounded text-xs font-medium bg-blue-100 dark:bg-blue-900/30 text-blue-800 dark:text-blue-200">
                    {{ application.certification.level }}
                  </span>
                </div>

                <div v-if="application.certification.validityPeriod">
                  <label class="block text-xs font-medium text-gray-500 dark:text-gray-400 mb-1">
                    {{ t('admin.examApplications.detail.validity', 'Validity') }}
                  </label>
                  <span class="text-xs text-gray-600 dark:text-gray-400">
                    {{ application.certification.validityPeriod }}
                  </span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Modals -->
    <!-- Approval Modal -->
    <Modal
      :open="showApprovalModal"
      :title="t('admin.examApplications.approval.title', 'Approve Application')"
      @close="closeApprovalModal"
    >
      <div class="space-y-4">
        <div class="bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-lg p-4">
          <p class="text-sm text-green-700 dark:text-green-300">
            {{ $t('admin.examApplications.approval.description', {
                candidate: application?.candidate?.name || 'Unknown Candidate',
                certification: application?.certification?.title || application?.certificationTitle || 'Unknown Certification'
              }) }}
          </p>
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.approval.comments', 'Comments (optional)') }}
          </label>
          <textarea 
            v-model="approvalComments"
            class="input"
            rows="3"
            :placeholder="t('admin.examApplications.approval.commentsPlaceholder', 'Add any comments for the candidate...')"
          />
        </div>
      </div>
      
      <template #footer>
        <div class="flex gap-3 justify-end">
          <ActionButton
            :text="t('common.cancel', 'Cancel')"
            variant="outline"
            @click="closeApprovalModal"
          />
          <ActionButton
            :text="t('admin.examApplications.approval.approve', 'Approve Application')"
            variant="primary"
            :loading="submitting"
            @click="approveApplication"
          />
        </div>
      </template>
    </Modal>

    <!-- Rejection Modal -->
    <Modal
      :open="showRejectionModal"
      :title="t('admin.examApplications.rejection.title', 'Reject Application')"
      @close="closeRejectionModal"
    >
      <div class="space-y-4">
        <div class="bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800 rounded-lg p-4">
          <p class="text-sm text-red-700 dark:text-red-300">
            {{ $t('admin.examApplications.rejection.description', {
                candidate: application?.candidate?.name || 'Unknown Candidate',
                certification: application?.certification?.title || application?.certificationTitle || 'Unknown Certification'
              }) }}
          </p>
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.rejection.reason', 'Rejection Reason') }} *
          </label>
          <textarea 
            v-model="rejectionReason"
            class="input"
            rows="3"
            :placeholder="t('admin.examApplications.rejection.reasonPlaceholder', 'Explain why this application is being rejected...')"
            required
          />
        </div>
      </div>
      
      <template #footer>
        <div class="flex gap-3 justify-end">
          <ActionButton
            :text="t('common.cancel', 'Cancel')"
            variant="outline"
            @click="closeRejectionModal"
          />
          <ActionButton
            :text="t('admin.examApplications.rejection.reject', 'Reject Application')"
            variant="danger"
            :loading="submitting"
            :disabled="!rejectionReason?.trim()"
            @click="rejectApplication"
          />
        </div>
      </template>
    </Modal>



    <!-- Grant Access Modal -->
    <Modal
      :open="showGrantAccessModal"
      :title="t('admin.examApplications.grantAccess.title', 'Grant Access')"
      @close="closeGrantAccessModal"
    >
      <div class="space-y-4">
        <div class="bg-blue-50 dark:bg-blue-900/20 border border-blue-200 dark:border-blue-800 rounded-lg p-4">
          <p class="text-sm text-blue-700 dark:text-blue-300">
            {{ $t('admin.examApplications.grantAccess.description', {
                candidate: application?.candidate?.name || 'Unknown Candidate',
                certification: application?.certification?.title || application?.certificationTitle || 'Unknown Certification'
              }) }}
          </p>
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.grantAccess.comments', 'Comments (optional)') }}
          </label>
          <textarea 
            v-model="grantAccessComments"
            class="input"
            rows="3"
            :placeholder="t('admin.examApplications.grantAccess.commentsPlaceholder', 'Add any final instructions for the candidate...')"
          />
        </div>
      </div>
      
      <template #footer>
        <div class="flex gap-3 justify-end">
          <ActionButton
            :text="t('common.cancel', 'Cancel')"
            variant="outline"
            @click="closeGrantAccessModal"
          />
          <ActionButton
            :text="t('admin.examApplications.grantAccess.grant', 'Grant Access')"
            variant="primary"
            :loading="submitting"
            @click="grantAccess"
          />
        </div>
      </template>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute, useRouter } from 'vue-router';
import { 
  ClipboardDocumentCheckIcon,
  ArrowLeftIcon,
  UserIcon,
  AcademicCapIcon,
  CheckCircleIcon,
  XCircleIcon,
  KeyIcon,
  CurrencyDollarIcon,
  CalendarIcon,
  ClockIcon,
  ExclamationTriangleIcon,
  EnvelopeIcon,
  PhoneIcon,
  GlobeAltIcon,
  BookOpenIcon,
  DocumentTextIcon
} from '@heroicons/vue/24/outline';
import ActionButton from '@/components/ActionButton.vue';
import Modal from '@/components/Modal.vue';
import api from '@/services/api';
import { useToast } from '@/composables/useToast';
import { toDayjs } from '@/utils/temporal';

const { t } = useI18n();
const route = useRoute();
const router = useRouter();
const { showToast } = useToast();

// Estado reativo
const loading = ref(false);
const submitting = ref(false);
const application = ref(null);

// Estados dos modals
const showApprovalModal = ref(false);
const showRejectionModal = ref(false);
const showGrantAccessModal = ref(false);

// Dados dos modals
const approvalComments = ref('');
const rejectionReason = ref('');
const grantAccessComments = ref('');

// Computed properties para ações
const canApprove = computed(() => {
  return application.value?.status === 'PENDING_APPROVAL';
});

const canReject = computed(() => {
  return application.value?.status === 'PENDING_APPROVAL';
});

const canGrantAccess = computed(() => {
  return application.value?.status === 'AWAITING_PAYMENT';
});

// Métodos de navegação
function goBack() {
  router.push('/admin/applications');
}

// Métodos de carregamento
async function loadApplication() {
  try {
    loading.value = true;
    const applicationId = route.params.id;
    
    if (!applicationId) {
      showToast(t('admin.examApplications.detail.invalidId', 'Invalid application ID'), 'error');
      router.push('/admin/applications');
      return;
    }

    application.value = await api.getExamApplicationById(applicationId);
  } catch (error) {
    console.error('Failed to load application:', error);
    showToast(t('admin.examApplications.detail.loadError', 'Failed to load application details'), 'error');
    router.push('/admin/applications');
  } finally {
    loading.value = false;
  }
}

// Métodos dos modals
function openApprovalModal() {
  approvalComments.value = '';
  showApprovalModal.value = true;
}

function closeApprovalModal() {
  showApprovalModal.value = false;
  approvalComments.value = '';
}

function openRejectionModal() {
  rejectionReason.value = '';
  showRejectionModal.value = true;
}

function closeRejectionModal() {
  showRejectionModal.value = false;
  rejectionReason.value = '';
}

function openGrantAccessModal() {
  grantAccessComments.value = '';
  showGrantAccessModal.value = true;
}

function closeGrantAccessModal() {
  showGrantAccessModal.value = false;
  grantAccessComments.value = '';
}

// Métodos de ação
async function approveApplication() {
  try {
    submitting.value = true;
    
    await api.approveExamApplication(application.value.id, approvalComments.value);
    
    showToast(t('admin.examApplications.approval.success', 'Application approved successfully'), 'success');
    closeApprovalModal();
    await loadApplication(); // Recarrega dados
  } catch (error) {
    console.error('Failed to approve application:', error);
    showToast(t('admin.examApplications.approval.error', 'Failed to approve application'), 'error');
  } finally {
    submitting.value = false;
  }
}

async function rejectApplication() {
  try {
    submitting.value = true;
    
    await api.rejectExamApplication(application.value.id, rejectionReason.value);
    
    showToast(t('admin.examApplications.rejection.success', 'Application rejected successfully'), 'success');
    closeRejectionModal();
    await loadApplication(); // Recarrega dados
  } catch (error) {
    console.error('Failed to reject application:', error);
    showToast(t('admin.examApplications.rejection.error', 'Failed to reject application'), 'error');
  } finally {
    submitting.value = false;
  }
}

async function grantAccess() {
  try {
    submitting.value = true;
    
    await api.grantAccessExamApplication(application.value.id, grantAccessComments.value);
    
    showToast(t('admin.examApplications.grantAccess.success', 'Access granted successfully'), 'success');
    closeGrantAccessModal();
    await loadApplication(); // Recarrega dados
  } catch (error) {
    console.error('Failed to grant access:', error);
    showToast(t('admin.examApplications.grantAccess.error', 'Failed to grant access'), 'error');
  } finally {
    submitting.value = false;
  }
}

// Métodos de formatação e estilos
const applicationDetailFormatter = new Intl.DateTimeFormat('pt-PT', {
  year: 'numeric',
  month: 'long',
  day: 'numeric',
  hour: '2-digit',
  minute: '2-digit'
});

function formatDate(date) {
  if (!date) return 'N/A';
  const parsed = toDayjs(date);
  if (!parsed) {
    return 'N/A';
  }
  return applicationDetailFormatter.format(parsed.toDate());
}

function formatPrice(price) {
  if (!price && price !== 0) return 'N/A';
  return new Intl.NumberFormat('en-US', {
    style: 'currency',
    currency: 'USD'
  }).format(price);
}

function getStatusColor(status) {
  const colors = {
    'PENDING_APPROVAL': 'bg-amber-100 text-amber-800 dark:bg-amber-900/30 dark:text-amber-200',
    'APPROVED': 'bg-blue-100 text-blue-800 dark:bg-blue-900/30 dark:text-blue-200',
    'AWAITING_PAYMENT': 'bg-orange-100 text-orange-800 dark:bg-orange-900/30 dark:text-orange-200',
    'PAYMENT_CONFIRMED': 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-200',
    'COMPLETED': 'bg-emerald-100 text-emerald-800 dark:bg-emerald-900/30 dark:text-emerald-200',
    'REJECTED': 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-200',
    'CANCELLED': 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-200',
    'EXPIRED': 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-200'
  };
  return colors[status] || 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-200';
}

function getStatusIcon(status) {
  const icons = {
    'PENDING_APPROVAL': ClockIcon,
    'APPROVED': CheckCircleIcon,
    'AWAITING_PAYMENT': CurrencyDollarIcon,
    'PAYMENT_CONFIRMED': CheckCircleIcon,
    'COMPLETED': CheckCircleIcon,
    'REJECTED': XCircleIcon,
    'CANCELLED': XCircleIcon,
    'EXPIRED': ExclamationTriangleIcon
  };
  return icons[status] || ClockIcon;
}

function getStatusLabel(status) {
  const labels = {
    'PENDING_APPROVAL': t('admin.examApplications.status.pending', 'Pending Approval'),
    'APPROVED': t('admin.examApplications.status.approved', 'Approved'),
    'AWAITING_PAYMENT': t('admin.examApplications.status.awaitingPayment', 'Awaiting Payment'),
    'PAYMENT_CONFIRMED': t('admin.examApplications.status.paymentConfirmed', 'Payment Confirmed'),
    'COMPLETED': t('admin.examApplications.status.completed', 'Completed'),
    'REJECTED': t('admin.examApplications.status.rejected', 'Rejected'),
    'CANCELLED': t('admin.examApplications.status.cancelled', 'Cancelled'),
    'EXPIRED': t('admin.examApplications.status.expired', 'Expired')
  };
  return labels[status] || status;
}

function getPaymentStatusColor(status) {
  const colors = {
    'PENDING': 'bg-amber-100 text-amber-800 dark:bg-amber-900/30 dark:text-amber-200',
    'CONFIRMED': 'bg-green-100 text-green-800 dark:bg-green-900/30 dark:text-green-200',
    'FAILED': 'bg-red-100 text-red-800 dark:bg-red-900/30 dark:text-red-200',
    'REFUNDED': 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-200'
  };
  return colors[status] || 'bg-gray-100 text-gray-800 dark:bg-gray-900/30 dark:text-gray-200';
}

function getPaymentStatusLabel(status) {
  const labels = {
    'PENDING': t('admin.examApplications.payment.pending', 'Pending'),
    'CONFIRMED': t('admin.examApplications.payment.confirmed', 'Confirmed'),
    'FAILED': t('admin.examApplications.payment.failed', 'Failed'),
    'REFUNDED': t('admin.examApplications.payment.refunded', 'Refunded')
  };
  return labels[status] || status;
}

function getApplicationTypeLabel(type) {
  const labels = {
    'EXAM_ONLY': t('admin.examApplications.type.examOnly', 'Exam Only'),
    'EXAM_WITH_TRAINING': t('admin.examApplications.type.examWithTraining', 'Exam with Training')
  };
  return labels[type] || type;
}

// Inicialização
onMounted(() => {
  loadApplication();
});
</script>