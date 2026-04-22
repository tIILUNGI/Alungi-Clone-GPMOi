<template>
  <!-- Loading Skeleton -->
  <ProfileSkeleton v-if="loading" />
  
  <!-- Main Content -->
  <div v-else class="max-w-7xl mx-auto px-6 py-10 space-y-8">

    <!-- ═══════════════════════════════════════ -->
    <!--  PROFILE HERO HEADER                   -->
    <!-- ═══════════════════════════════════════ -->
    <div class="card !p-0 overflow-hidden">
      <!-- Gradient banner -->
      <div class="h-40 bg-gradient-to-r from-brand-primary via-indigo-500 to-purple-600 relative">
        <div class="absolute inset-0 bg-[url('data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iNjAiIGhlaWdodD0iNjAiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyI+PGRlZnM+PHBhdHRlcm4gaWQ9ImEiIHdpZHRoPSI2MCIgaGVpZ2h0PSI2MCIgcGF0dGVyblVuaXRzPSJ1c2VyU3BhY2VPblVzZSI+PHBhdGggZD0iTTAgMGg2MHY2MEgweiIgZmlsbD0ibm9uZSIvPjxjaXJjbGUgY3g9IjMwIiBjeT0iMzAiIHI9IjEuNSIgZmlsbD0icmdiYSgyNTUsMjU1LDI1NSwwLjEpIi8+PC9wYXR0ZXJuPjwvZGVmcz48cmVjdCBmaWxsPSJ1cmwoI2EpIiB3aWR0aD0iMTAwJSIgaGVpZ2h0PSIxMDAlIi8+PC9zdmc+')] opacity-50"></div>
        <!-- Decorative shapes -->
        <div class="absolute top-0 right-0 w-72 h-72 bg-white/5 rounded-full -translate-y-1/2 translate-x-1/4"></div>
        <div class="absolute bottom-0 left-1/3 w-48 h-48 bg-white/5 rounded-full translate-y-1/2"></div>
        <div class="absolute top-4 left-1/4 w-24 h-24 bg-white/[0.03] rounded-full"></div>
      </div>

      <div class="px-8 pb-6">
        <div class="flex flex-col sm:flex-row sm:items-end gap-5 -mt-16 relative z-10">
          <!-- Avatar -->
          <div class="relative flex-shrink-0 group">
            <div v-if="fullAvatarUrl" class="w-32 h-32 rounded-full overflow-hidden border-[5px] border-white dark:border-gray-800 shadow-xl ring-4 ring-brand-primary/10 dark:ring-brand-primary/20">
              <img :src="fullAvatarUrl" :alt="user.name" class="w-full h-full object-cover" />
            </div>
            <div v-else class="w-32 h-32 rounded-full bg-gradient-to-br from-brand-primary to-purple-600 flex items-center justify-center text-white text-4xl font-bold border-[5px] border-white dark:border-gray-800 shadow-xl ring-4 ring-brand-primary/10 dark:ring-brand-primary/20">
              {{ getInitials(user.name) }}
            </div>
            <button 
              type="button" 
              @click="triggerFileUpload"
              class="absolute inset-0 w-32 h-32 rounded-full bg-black/50 flex items-center justify-center opacity-0 group-hover:opacity-100 transition-opacity duration-200 cursor-pointer"
            >
              <CameraIcon class="w-7 h-7 text-white" />
            </button>
            <input ref="fileInput" type="file" accept="image/*" @change="handleFileUpload" class="hidden" />
          </div>

          <!-- Name & Info row -->
          <div class="flex-1 min-w-0 pt-2 pb-1">
            <div class="flex flex-col sm:flex-row sm:items-center gap-3">
              <div class="min-w-0">
                <h1 class="text-2xl font-bold text-gray-900 dark:text-white truncate">{{ user.name }}</h1>
                <p class="text-sm text-gray-500 dark:text-gray-400 mt-0.5 truncate">{{ user.email }}</p>
              </div>
              <!-- Badges -->
              <div class="flex flex-wrap gap-2">
                <span v-if="form.currentJobTitle" class="inline-flex items-center gap-1.5 rounded-full bg-blue-50 dark:bg-blue-900/30 px-3 py-1 text-xs font-medium text-blue-700 dark:text-blue-300 border border-blue-200/50 dark:border-blue-700/50">
                  <BriefcaseIcon class="w-3 h-3" /> {{ form.currentJobTitle }}
                </span>
                <span v-if="membershipData?.status === 'ACTIVE'" class="inline-flex items-center gap-1.5 rounded-full bg-green-50 dark:bg-green-900/30 px-3 py-1 text-xs font-medium text-green-700 dark:text-green-300 border border-green-200/50 dark:border-green-700/50">
                  <ShieldCheckIcon class="w-3 h-3" /> {{ t('profile.memberBadge') }}
                </span>
              </div>
            </div>
          </div>
          
          <!-- Actions -->
          <div class="flex items-center gap-3 sm:pb-1">
            <button @click="showEditModal = true" class="btn btn-primary flex items-center gap-2">
              <PencilSquareIcon class="w-4 h-4" />
              {{ t('profile.editProfile') }}
            </button>
          </div>
        </div>

        <!-- Completion Bar — sleek inline -->
        <div v-if="profileData && !profileData.profileCompleted" class="mt-5 flex items-center gap-4">
          <div class="flex items-center gap-2 shrink-0">
            <div class="w-6 h-6 rounded-full bg-amber-100 dark:bg-amber-900/30 flex items-center justify-center">
              <ExclamationTriangleIcon class="w-3.5 h-3.5 text-amber-600 dark:text-amber-400" />
            </div>
            <span class="text-sm text-gray-600 dark:text-gray-300 font-medium hidden sm:inline">{{ t('profile.completeProfileTip') }}</span>
          </div>
          <div class="flex-1 bg-gray-100 dark:bg-gray-700/50 rounded-full h-2 overflow-hidden">
            <div class="h-full rounded-full bg-gradient-to-r from-brand-primary to-purple-500 transition-all duration-700 ease-out" :style="`width: ${completionPercentage}%`"></div>
          </div>
          <span class="text-sm font-bold text-brand-primary dark:text-purple-400 tabular-nums">{{ completionPercentage }}%</span>
        </div>

        <div v-else-if="profileData?.profileCompleted" class="mt-5 flex items-center gap-2 text-sm text-emerald-600 dark:text-emerald-400">
          <CheckCircleIcon class="w-5 h-5" />
          <span class="font-medium">{{ t('profile.profileComplete') }}</span>
          <span class="text-emerald-500 dark:text-emerald-400">— {{ completionPercentage }}%</span>
        </div>
      </div>
    </div>

    <!-- Onboarding banner (first-time users) -->
    <div v-if="isOnboarding" class="relative overflow-hidden rounded-2xl border border-purple-200/70 dark:border-purple-700/40 bg-gradient-to-r from-purple-50 via-blue-50 to-indigo-50 dark:from-purple-900/20 dark:via-blue-900/20 dark:to-indigo-900/20 p-6 shadow-soft">
      <div class="absolute top-0 right-0 w-40 h-40 bg-gradient-to-bl from-brand-primary/10 to-transparent rounded-full -translate-y-1/2 translate-x-1/4"></div>
      <div class="flex items-center gap-4 relative z-10">
        <div class="w-12 h-12 bg-gradient-to-br from-brand-primary to-purple-600 rounded-2xl flex items-center justify-center flex-shrink-0 shadow-md">
          <CheckCircleIcon class="w-7 h-7 text-white" />
        </div>
        <div class="flex-1 min-w-0">
          <p class="text-sm font-semibold text-gray-900 dark:text-white">{{ t('profile.accountCreated') }}</p>
          <p class="text-xs text-gray-600 dark:text-gray-400 mt-0.5">{{ t('profile.completeProfileBelow') }}</p>
        </div>
        <button @click="showEditModal = true" class="btn btn-primary btn-sm flex items-center gap-1.5 flex-shrink-0">
          <PencilSquareIcon class="w-4 h-4" />
          {{ t('profile.editProfile') }}
        </button>
      </div>
    </div>
    
    <div v-if="!user" class="text-sm text-gray-500">Not authenticated.</div>
    
    <template v-else>
      <div class="grid grid-cols-1 lg:grid-cols-3 gap-8">

        <!-- ═══════════════════════════════ -->
        <!--  LEFT COLUMN                   -->
        <!-- ═══════════════════════════════ -->
        <div class="space-y-6">

          <!-- Quick Info Card -->
          <div class="card p-5 space-y-4">
            <h3 class="text-sm font-semibold text-gray-500 dark:text-gray-400 uppercase tracking-wider">{{ t('profile.aboutMe') }}</h3>
            
            <div class="space-y-3">
              <div v-if="form.phone" class="flex items-center gap-3">
                <PhoneIcon class="w-4 h-4 text-gray-400 flex-shrink-0" />
                <span class="text-sm text-gray-700 dark:text-gray-300">{{ form.phone }}</span>
              </div>
              <div v-if="form.dateOfBirth" class="flex items-center gap-3">
                <CalendarIcon class="w-4 h-4 text-gray-400 flex-shrink-0" />
                <span class="text-sm text-gray-700 dark:text-gray-300">{{ formatDate(form.dateOfBirth) }}</span>
              </div>
              <div v-if="displayLocation" class="flex items-center gap-3">
                <MapPinIcon class="w-4 h-4 text-gray-400 flex-shrink-0" />
                <span class="text-sm text-gray-700 dark:text-gray-300">{{ displayLocation }}</span>
              </div>
              <div v-if="form.linkedin" class="flex items-center gap-3">
                <LinkIcon class="w-4 h-4 text-gray-400 flex-shrink-0" />
                <a :href="form.linkedin" target="_blank" class="text-sm text-brand-primary hover:underline truncate">LinkedIn</a>
              </div>
              <div v-if="form.personalWebsite" class="flex items-center gap-3">
                <GlobeAltIcon class="w-4 h-4 text-gray-400 flex-shrink-0" />
                <a :href="form.personalWebsite" target="_blank" class="text-sm text-brand-primary hover:underline truncate">{{ form.personalWebsite.replace(/^https?:\/\//, '') }}</a>
              </div>
            </div>

            <div v-if="!form.phone && !form.dateOfBirth && !displayLocation && !form.linkedin && !form.personalWebsite" 
                 class="text-center py-4">
              <UserIcon class="w-8 h-8 text-gray-300 dark:text-gray-600 mx-auto mb-2" />
              <p class="text-xs text-gray-400 dark:text-gray-500">{{ t('profile.noInfoYet') }}</p>
              <button @click="showEditModal = true" class="text-xs text-brand-primary hover:underline mt-1">{{ t('profile.editProfile') }}</button>
            </div>
          </div>

          <!-- Avatar management card -->
          <div class="card p-5 space-y-4">
            <h3 class="text-sm font-semibold text-gray-500 dark:text-gray-400 uppercase tracking-wider">{{ t('profile.profilePicture') }}</h3>
            <div class="flex flex-col gap-3">
              <button
                type="button"
                @click="triggerFileUpload"
                class="btn btn-outline flex items-center justify-center gap-2 w-full text-sm"
                :disabled="uploading"
              >
                <ArrowUpTrayIcon class="w-4 h-4" />
                {{ uploading ? t('profile.uploading') : t('profile.uploadPhoto') }}
              </button>
              <button
                v-if="fullAvatarUrl"
                type="button"
                @click="removeAvatar"
                class="btn btn-ghost text-red-600 hover:bg-red-50 dark:hover:bg-red-900/20 flex items-center justify-center gap-2 w-full text-sm"
                :disabled="uploading"
              >
                <TrashIcon class="w-4 h-4" />
                {{ t('profile.removePhoto') }}
              </button>
            </div>
            <p class="text-xs text-gray-400 dark:text-gray-500 text-center">{{ t('profile.uploadPhotoHint') }}</p>
          </div>
        </div>

        <!-- ═══════════════════════════════ -->
        <!--  RIGHT COLUMN (2/3)            -->
        <!-- ═══════════════════════════════ -->
        <div class="lg:col-span-2 space-y-6">

          <!-- ── Membership Section ── -->
          <div class="card overflow-hidden">
            <!-- Active membership -->
            <div v-if="membershipData?.status === 'ACTIVE'" class="p-5 bg-gradient-to-r from-green-50 to-emerald-50 dark:from-green-900/10 dark:to-emerald-900/10 border-l-4 border-l-green-500">
              <div class="flex items-start justify-between gap-4">
                <div class="flex items-start gap-3">
                  <div class="flex h-10 w-10 items-center justify-center rounded-xl bg-green-100 dark:bg-green-800 flex-shrink-0">
                    <ShieldCheckIcon class="w-5 h-5 text-green-600 dark:text-green-400" />
                  </div>
                  <div>
                    <h3 class="text-base font-semibold text-green-900 dark:text-green-100">{{ t('membership.activeTitle') }}</h3>
                    <p class="text-sm text-green-700 dark:text-green-300 mt-0.5">
                      {{ t('membership.type.' + membershipData.type) }} · {{ t('membership.validUntil') }}: {{ formatDate(membershipData.endDate) }}
                    </p>
                    <p v-if="membershipData.companyName" class="text-xs text-green-600 dark:text-green-400 mt-1">
                      {{ membershipData.companyName }}
                    </p>
                  </div>
                </div>
                <span class="inline-flex items-center rounded-full bg-green-100 dark:bg-green-800 px-2.5 py-0.5 text-xs font-medium text-green-800 dark:text-green-100">
                  {{ t('membership.status.ACTIVE') }}
                </span>
              </div>
              <!-- Extra details row -->
              <div class="mt-3 pt-3 border-t border-green-200/50 dark:border-green-700/30 grid grid-cols-2 sm:grid-cols-3 gap-3 text-xs">
                <div v-if="membershipData.startDate">
                  <span class="text-green-600/70 dark:text-green-400/70">{{ t('membership.memberSince') }}</span>
                  <p class="font-medium text-green-800 dark:text-green-200">{{ formatDate(membershipData.startDate) }}</p>
                </div>
                <div v-if="membershipData.daysRemaining != null">
                  <span class="text-green-600/70 dark:text-green-400/70">{{ t('membership.validUntil') }}</span>
                  <p class="font-medium text-green-800 dark:text-green-200">{{ t('membership.daysRemaining', { count: membershipData.daysRemaining }) }}</p>
                </div>
                <div v-if="membershipData.price">
                  <span class="text-green-600/70 dark:text-green-400/70">{{ t('membership.plans.individual.name') }}</span>
                  <p class="font-medium text-green-800 dark:text-green-200">${{ Number(membershipData.price).toFixed(2) }}/{{ t('membership.perYear') }}</p>
                </div>
              </div>
            </div>

            <!-- Pending membership -->
            <div v-else-if="membershipData?.status === 'PENDING'" class="p-5 bg-gradient-to-r from-amber-50 to-yellow-50 dark:from-amber-900/10 dark:to-yellow-900/10 border-l-4 border-l-amber-500">
              <div class="flex items-start justify-between gap-4">
                <div class="flex items-start gap-3">
                  <div class="flex h-10 w-10 items-center justify-center rounded-xl bg-amber-100 dark:bg-amber-800 flex-shrink-0">
                    <ClockIcon class="w-5 h-5 text-amber-600 dark:text-amber-400" />
                  </div>
                  <div>
                    <h3 class="text-base font-semibold text-amber-900 dark:text-amber-100">{{ t('membership.pendingTitle') }}</h3>
                    <p class="text-sm text-amber-700 dark:text-amber-300 mt-0.5">{{ t('membership.pendingDescription') }}</p>
                    <p class="text-xs text-amber-600 dark:text-amber-400 mt-1">
                      {{ t('membership.type.' + membershipData.type) }}
                    </p>
                  </div>
                </div>
                <span class="inline-flex items-center rounded-full bg-amber-100 dark:bg-amber-800 px-2.5 py-0.5 text-xs font-medium text-amber-800 dark:text-amber-100">
                  {{ t('membership.status.PENDING') }}
                </span>
              </div>
            </div>

            <!-- Rejected/Expired/No membership → CTA -->
            <div v-else class="p-5">
              <div class="flex flex-col sm:flex-row items-center gap-4">
                <div class="flex h-12 w-12 items-center justify-center rounded-2xl bg-brand-primary/10 flex-shrink-0">
                  <SparklesIcon class="w-6 h-6 text-brand-primary" />
                </div>
                <div class="flex-1 text-center sm:text-left">
                  <h3 class="text-base font-semibold text-gray-900 dark:text-white">{{ t('profile.becomeMember') }}</h3>
                  <p class="text-sm text-gray-500 dark:text-gray-400 mt-0.5">{{ t('profile.membershipCTA') }}</p>
                </div>
                <router-link :to="{ name: 'membership' }" class="btn btn-primary flex items-center gap-2 flex-shrink-0">
                  <SparklesIcon class="w-4 h-4" />
                  {{ t('profile.explorePlans') }}
                </router-link>
              </div>
            </div>
          </div>

          <!-- ── Professional Info Card ── -->
          <div class="card p-5">
            <div class="flex items-center justify-between mb-4">
              <h3 class="text-sm font-semibold text-gray-500 dark:text-gray-400 uppercase tracking-wider flex items-center gap-2">
                <BriefcaseIcon class="w-4 h-4" /> {{ t('profile.professionalInfo') }}
              </h3>
            </div>
            <div class="grid grid-cols-1 sm:grid-cols-2 gap-x-8 gap-y-4">
              <ProfileField :label="t('profile.currentJobTitle')" :value="form.currentJobTitle" />
              <ProfileField :label="t('profile.currentCompany')" :value="form.currentCompany" />
              <ProfileField :label="t('profile.industry')" :value="form.industry" />
              <ProfileField :label="t('profile.yearsExperience')" :value="form.yearsOfExperience ? `${form.yearsOfExperience}+ ${t('profile.years')}` : ''" />
              <ProfileField :label="t('profile.education')" :value="form.education" class="sm:col-span-2" />
            </div>
          </div>

          <!-- ── PMO Experience Card ── -->
          <div class="card p-5">
            <div class="flex items-center justify-between mb-4">
              <h3 class="text-sm font-semibold text-gray-500 dark:text-gray-400 uppercase tracking-wider flex items-center gap-2">
                <ChartBarIcon class="w-4 h-4" /> {{ t('profile.pmoExperience') }}
              </h3>
            </div>
            <div class="grid grid-cols-1 sm:grid-cols-2 gap-x-8 gap-y-4">
              <ProfileField :label="t('profile.currentPMORole')" :value="form.currentPMORole" />
              <ProfileField :label="t('profile.pmoExperience')" :value="form.pmoExperience" />
              <ProfileField :label="t('profile.areasOfInterest')" :value="form.areasOfInterest" class="sm:col-span-2" />
            </div>
          </div>

          <!-- ── Certification Goals Card ── -->
          <div class="card p-5">
            <div class="flex items-center justify-between mb-4">
              <h3 class="text-sm font-semibold text-gray-500 dark:text-gray-400 uppercase tracking-wider flex items-center gap-2">
                <AcademicCapIcon class="w-4 h-4" /> {{ t('profile.certificationGoals') }}
              </h3>
            </div>
            <div class="grid grid-cols-1 sm:grid-cols-2 gap-x-8 gap-y-4">
              <ProfileField :label="t('profile.targetCertifications')" :value="form.targetCertifications" />
              <ProfileField :label="t('profile.motivationForCertification')" :value="form.motivationForCertification" class="sm:col-span-2" />
            </div>
          </div>
        </div>
      </div>
    </template>

    <!-- ═══════════════════════════════════════ -->
    <!--  EDIT PROFILE MODAL                    -->
    <!-- ═══════════════════════════════════════ -->
    <Modal v-model="showEditModal" :title="t('profile.editProfile')" size="xl">
      <form @submit.prevent="save" class="space-y-6 px-1">
        
        <!-- Basic Information -->
        <div class="space-y-4">
          <div class="flex items-center gap-2 pb-3 border-b border-gray-200 dark:border-gray-700">
            <UserIcon class="w-4 h-4 text-brand-primary" />
            <h3 class="text-sm font-semibold text-gray-900 dark:text-gray-100">{{ t('profile.basicInformation') }}</h3>
          </div>
          <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.fullName') }} *</label>
              <input :value="user.name" disabled class="input opacity-60 text-sm" />
              <p class="text-xs text-gray-400 mt-0.5"><InformationCircleIcon class="w-3 h-3 inline mr-0.5" />{{ t('profile.contactSupport') }}</p>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.emailAddress') }}</label>
              <input :value="user.email" disabled class="input opacity-60 text-sm" />
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.phoneNumber') }}</label>
              <input v-model="form.phone" type="tel" class="input text-sm" placeholder="+1 (555) 123-4567" @input="formatPhoneInput" />
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.dateOfBirth') }}</label>
              <input v-model="form.dateOfBirth" type="date" class="input text-sm" />
            </div>
          </div>
        </div>

        <!-- Contact & Location -->
        <div class="space-y-4">
          <div class="flex items-center gap-2 pb-3 border-b border-gray-200 dark:border-gray-700">
            <MapPinIcon class="w-4 h-4 text-brand-primary" />
            <h3 class="text-sm font-semibold text-gray-900 dark:text-gray-100">{{ t('profile.contactLocation') }}</h3>
          </div>
          <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.linkedinProfile') }}</label>
              <input v-model="form.linkedin" class="input text-sm" placeholder="https://linkedin.com/in/yourprofile" />
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.personalWebsite') }}</label>
              <input v-model="form.personalWebsite" class="input text-sm" placeholder="https://yourwebsite.com" />
            </div>
            <div class="sm:col-span-2">
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.address') }}</label>
              <div class="grid grid-cols-2 sm:grid-cols-4 gap-3">
                <input v-model="form.address" class="input text-sm col-span-2" :placeholder="t('profile.streetAddress')" />
                <input v-model="form.city" class="input text-sm" :placeholder="t('profile.city')" />
                <input v-model="form.state" class="input text-sm" :placeholder="t('profile.state')" />
              </div>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.postalCode') }}</label>
              <input v-model="form.postalCode" class="input text-sm" :placeholder="t('profile.postalCode')" />
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.country') }} *</label>
              <select v-model="form.country" class="input text-sm" required>
                <option value="">{{ t('profile.selectCountry') }}</option>
                <option value="AO">{{ t('profile.countries.angola') }}</option>
                <option value="AU">{{ t('profile.countries.australia') }}</option>
                <option value="BR">{{ t('profile.countries.brazil') }}</option>
                <option value="CA">{{ t('profile.countries.canada') }}</option>
                <option value="CN">{{ t('profile.countries.china') }}</option>
                <option value="DE">{{ t('profile.countries.germany') }}</option>
                <option value="ES">{{ t('profile.countries.spain') }}</option>
                <option value="FR">{{ t('profile.countries.france') }}</option>
                <option value="IN">{{ t('profile.countries.india') }}</option>
                <option value="IT">{{ t('profile.countries.italy') }}</option>
                <option value="JP">{{ t('profile.countries.japan') }}</option>
                <option value="MX">{{ t('profile.countries.mexico') }}</option>
                <option value="MZ">{{ t('profile.countries.mozambique') }}</option>
                <option value="NL">{{ t('profile.countries.netherlands') }}</option>
                <option value="PT">{{ t('profile.countries.portugal') }}</option>
                <option value="UK">{{ t('profile.countries.uk') }}</option>
                <option value="US">{{ t('profile.countries.us') }}</option>
                <option value="OTHER">{{ t('profile.countries.other') }}</option>
              </select>
            </div>
          </div>
        </div>

        <!-- Professional Information -->
        <div class="space-y-4">
          <div class="flex items-center gap-2 pb-3 border-b border-gray-200 dark:border-gray-700">
            <BriefcaseIcon class="w-4 h-4 text-brand-primary" />
            <h3 class="text-sm font-semibold text-gray-900 dark:text-gray-100">{{ t('profile.professionalInfo') }}</h3>
          </div>
          <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.currentJobTitle') }} *</label>
              <input v-model="form.currentJobTitle" class="input text-sm" placeholder="e.g. Project Manager" required />
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.currentCompany') }} *</label>
              <input v-model="form.currentCompany" class="input text-sm" placeholder="Your current employer" required />
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.industry') }}</label>
              <select v-model="form.industry" class="input text-sm">
                <option value="">{{ t('profile.selectIndustry') }}</option>
                <option value="Technology">{{ t('profile.industries.technology') }}</option>
                <option value="Finance">{{ t('profile.industries.finance') }}</option>
                <option value="Healthcare">{{ t('profile.industries.healthcare') }}</option>
                <option value="Manufacturing">{{ t('profile.industries.manufacturing') }}</option>
                <option value="Construction">{{ t('profile.industries.construction') }}</option>
                <option value="Government">{{ t('profile.industries.government') }}</option>
                <option value="Education">{{ t('profile.industries.education') }}</option>
                <option value="Consulting">{{ t('profile.industries.consulting') }}</option>
                <option value="Other">{{ t('profile.industries.other') }}</option>
              </select>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.yearsExperience') }} *</label>
              <select v-model="form.yearsOfExperience" class="input text-sm" required>
                <option :value="null">{{ t('profile.selectExperience') }}</option>
                <option :value="1">{{ t('profile.experienceRanges.entry') }}</option>
                <option :value="3">{{ t('profile.experienceRanges.junior') }}</option>
                <option :value="6">{{ t('profile.experienceRanges.mid') }}</option>
                <option :value="11">{{ t('profile.experienceRanges.senior') }}</option>
                <option :value="16">{{ t('profile.experienceRanges.expert') }}</option>
                <option :value="21">{{ t('profile.experienceRanges.veteran') }}</option>
              </select>
            </div>
            <div class="sm:col-span-2">
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.education') }}</label>
              <input v-model="form.education" class="input text-sm" placeholder="Your highest education level" />
            </div>
          </div>
        </div>

        <!-- PMO Experience -->
        <div class="space-y-4">
          <div class="flex items-center gap-2 pb-3 border-b border-gray-200 dark:border-gray-700">
            <ChartBarIcon class="w-4 h-4 text-brand-primary" />
            <h3 class="text-sm font-semibold text-gray-900 dark:text-gray-100">{{ t('profile.pmoExperience') }}</h3>
          </div>
          <div class="grid grid-cols-1 sm:grid-cols-2 gap-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.currentPMORole') }}</label>
              <select v-model="form.currentPMORole" class="input text-sm">
                <option value="">{{ t('profile.selectPMORole') }}</option>
                <option value="PMO Director">PMO Director</option>
                <option value="PMO Manager">PMO Manager</option>
                <option value="PMO Analyst">PMO Analyst</option>
                <option value="Project Manager">Project Manager</option>
                <option value="Portfolio Manager">Portfolio Manager</option>
                <option value="Program Manager">Program Manager</option>
                <option value="PMO Coordinator">PMO Coordinator</option>
                <option value="Other">{{ t('profile.other') }}</option>
                <option value="Aspiring">{{ t('profile.aspiring') }}</option>
              </select>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.pmoExperience') }}</label>
              <select v-model="form.pmoExperience" class="input text-sm">
                <option value="">{{ t('profile.selectPMOExperience') }}</option>
                <option value="No Experience">{{ t('profile.noExperience') }}</option>
                <option value="0-1 years">0-1 {{ t('profile.years') }}</option>
                <option value="2-3 years">2-3 {{ t('profile.years') }}</option>
                <option value="4-6 years">4-6 {{ t('profile.years') }}</option>
                <option value="7-10 years">7-10 {{ t('profile.years') }}</option>
                <option value="10+ years">10+ {{ t('profile.years') }}</option>
              </select>
            </div>
            <div class="sm:col-span-2">
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.areasOfInterest') }}</label>
              <textarea v-model="form.areasOfInterest" class="input text-sm min-h-[80px]" :placeholder="t('profile.areasOfInterestPlaceholder')" />
            </div>
          </div>
        </div>

        <!-- Certification Goals -->
        <div class="space-y-4">
          <div class="flex items-center gap-2 pb-3 border-b border-gray-200 dark:border-gray-700">
            <AcademicCapIcon class="w-4 h-4 text-brand-primary" />
            <h3 class="text-sm font-semibold text-gray-900 dark:text-gray-100">{{ t('profile.certificationGoals') }}</h3>
          </div>
          <div class="grid grid-cols-1 gap-4">
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.targetCertifications') }} *</label>
              <select v-model="form.targetCertifications" class="input text-sm" required>
                <option value="">{{ t('profile.selectPrimaryTarget') }}</option>
                <option value="CI-PMO">{{ t('profile.certifications.ciPmo') }}</option>
                <option value="QP-PMO">{{ t('profile.certifications.qpPmo') }}</option>
                <option value="EP-PMO">{{ t('profile.certifications.epPmo') }}</option>
                <option value="CPMO-A">{{ t('profile.certifications.cpmoA') }}</option>
                <option value="CR-PMO">{{ t('profile.certifications.crPmo') }}</option>
                <option value="PS-PMO">{{ t('profile.certifications.psPmo') }}</option>
                <option value="AI-PMO">{{ t('profile.certifications.aiPmo') }}</option>
                <option value="Multiple">{{ t('profile.certifications.multiple') }}</option>
              </select>
            </div>
            <div>
              <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-1">{{ t('profile.motivationForCertification') }}</label>
              <textarea v-model="form.motivationForCertification" class="input text-sm min-h-[80px]" :placeholder="t('profile.motivationPlaceholder')" />
            </div>
          </div>
        </div>
      </form>

      <template #footer>
        <div class="flex justify-end gap-3">
          <button type="button" @click="showEditModal = false" class="btn btn-outline">{{ t('common.cancel') }}</button>
          <ActionButton 
            :success="saved"
            :loading="saving"
            :loading-text="t('profile.saving')"
            :text="t('profile.saveProfile')"
            @click="save"
          />
        </div>
      </template>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, h } from 'vue'
import { useRoute } from 'vue-router'
import { useAuthStore } from '@/stores/auth'
import { useMembershipStore } from '@/stores/membership'
import api from '@/services/api'
import { useUiStore } from '@/stores/ui'
import ProfileSkeleton from '@/components/ProfileSkeleton.vue'
import Modal from '@/components/Modal.vue'
import ActionButton from '@/components/ActionButton.vue'
import { useI18n } from 'vue-i18n'
import dayjs from 'dayjs'

// Heroicons
import {
  UserIcon,
  CameraIcon,
  ArrowUpTrayIcon,
  TrashIcon,
  InformationCircleIcon,
  MapPinIcon,
  LinkIcon,
  GlobeAltIcon,
  BriefcaseIcon,
  AcademicCapIcon,
  ChartBarIcon,
  ShieldCheckIcon,
  CheckCircleIcon,
  ExclamationTriangleIcon,
  PencilSquareIcon,
} from '@heroicons/vue/24/outline'

import {
  PhoneIcon,
  CalendarIcon,
  ClockIcon,
  SparklesIcon,
} from '@heroicons/vue/24/outline'

const ui = useUiStore()
const auth = useAuthStore()
const membershipStore = useMembershipStore()
const route = useRoute()
const { t } = useI18n()

const user = computed(() => auth.user)
const isOnboarding = computed(() => route.query.onboarding === 'true' && completionPercentage.value < 50)

// Profile data
const profileData = ref(null)
const loading = ref(true)
const membershipData = ref(null)

// Modal state
const showEditModal = ref(false)

// Avatar
const avatarUrl = ref('')
const uploading = ref(false)
const fileInput = ref(null)

const fullAvatarUrl = computed(() => {
  if (!avatarUrl.value) return ''
  return avatarUrl.value
})

// Form data
const form = ref({
  dateOfBirth: '',
  phone: '',
  linkedin: '',
  personalWebsite: '',
  address: '',
  city: '',
  state: '',
  country: '',
  postalCode: '',
  currentJobTitle: '',
  currentCompany: '',
  industry: '',
  yearsOfExperience: null,
  education: '',
  pmoExperience: '',
  currentPMORole: '',
  areasOfInterest: '',
  targetCertifications: '',
  motivationForCertification: ''
})

const saving = ref(false)
const saved = ref(false)

// ── Computed ──

const displayLocation = computed(() => {
  const parts = [form.value.city, form.value.state, form.value.country].filter(Boolean)
  return parts.join(', ')
})

const completionPercentage = computed(() => {
  if (!profileData.value) return 0
  if (profileData.value.completionPercentage !== undefined && profileData.value.completionPercentage !== null) {
    return profileData.value.completionPercentage
  }
  const requiredFields = ['country', 'currentJobTitle', 'currentCompany', 'yearsOfExperience', 'targetCertifications']
  let filledFields = requiredFields.filter(field => {
    const value = form.value[field]
    return value !== null && value !== undefined && value !== ''
  }).length
  if (user.value?.name?.trim()) filledFields++
  if (avatarUrl.value?.trim()) filledFields++
  return Math.round((filledFields / 7) * 100)
})

// ── Helpers ──

// Inline ProfileField component (uses render function for production compatibility)
const ProfileField = { 
  props: { label: String, value: [String, Number] },
  setup(props) {
    return () => h('div', [
      h('dt', { class: 'text-xs font-medium text-gray-500 dark:text-gray-400 uppercase tracking-wider' }, props.label),
      h('dd', { class: 'mt-1 text-sm text-gray-900 dark:text-gray-100' }, props.value || '—')
    ])
  }
}

function getInitials(name) {
  if (!name) return 'U'
  return name.split(' ').map(n => n[0]).join('').toUpperCase().slice(0, 2)
}

function formatPhoneInput(event) {
  const cleaned = event.target.value.replace(/[^\d\+\-\(\)\s]/g, '')
  if (cleaned.length > 20) {
    event.target.value = cleaned.slice(0, 20)
    form.value.phone = cleaned.slice(0, 20)
  } else {
    form.value.phone = cleaned
  }
}

function formatDate(date) {
  if (!date) return '—'
  return dayjs(date).format('DD/MM/YYYY')
}

function triggerFileUpload() {
  fileInput.value?.click()
}

async function handleFileUpload(event) {
  const file = event.target.files[0]
  if (!file) return
  try {
    uploading.value = true
    const formData = new FormData()
    formData.append('file', file)
    const response = await api.uploadAvatar(formData)
    avatarUrl.value = response
    ui.pushToast(t('toast.profileUpdated'), 'success')
    await auth.refreshUserData()
    avatarUrl.value = auth.user?.avatarUrl || ''
  } catch (e) {
    console.error('Failed to upload avatar:', e)
    ui.pushToast(t('toast.profileUpdateFailed'), 'error')
  } finally {
    uploading.value = false
    if (fileInput.value) fileInput.value.value = ''
  }
}

async function removeAvatar() {
  try {
    uploading.value = true
    await api.removeAvatar()
    avatarUrl.value = ''
    ui.pushToast(t('toast.profileUpdated'), 'success')
    await auth.refreshUserData()
    avatarUrl.value = auth.user?.avatarUrl || ''
  } catch (e) {
    console.error('Failed to remove avatar:', e)
    ui.pushToast(t('toast.profileUpdateFailed'), 'error')
  } finally {
    uploading.value = false
  }
}

async function loadProfile() {
  try {
    loading.value = true
    profileData.value = await api.getUserProfile()
    avatarUrl.value = auth.user?.avatarUrl || ''
    if (profileData.value?.userId) {
      Object.keys(form.value).forEach(key => {
        if (profileData.value[key] !== null && profileData.value[key] !== undefined) {
          form.value[key] = profileData.value[key]
        }
      })
    }
  } catch (e) {
    console.error('Failed to load profile:', e)
  } finally {
    loading.value = false
  }
}

async function loadMembership() {
  try {
    await membershipStore.fetchMyMembership()
    membershipData.value = membershipStore.myMembership?.currentMembership || null
  } catch (e) {
    // No membership — that's fine
  }
}

async function save() {
  saving.value = true
  saved.value = false
  try {
    profileData.value = await api.updateUserProfile(form.value)
    saved.value = true
    ui.pushToast(t('toast.profileUpdated'), 'success')
    setTimeout(() => {
      saved.value = false
      showEditModal.value = false
    }, 600)
  } catch (e) {
    console.error('Failed to update profile:', e)
    ui.pushToast(t('toast.profileUpdateFailed'), 'error')
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  loadProfile()
  loadMembership()
})
</script>