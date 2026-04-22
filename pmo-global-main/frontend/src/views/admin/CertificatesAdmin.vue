<template>
  <div class="min-h-screen bg-slate-50">
    <div class="max-w-7xl mx-auto px-6 py-10 space-y-10">
      <header class="flex flex-col gap-4 md:flex-row md:items-center md:justify-between">
        <div>
          <h1 class="text-3xl font-semibold text-slate-900">{{ t('admin.certificates.title') }}</h1>
          <p class="text-slate-600 mt-1">{{ t('admin.certificates.subtitle') }}</p>
        </div>
        <div class="flex flex-wrap items-center gap-3">
          <ActionButton
            variant="outline"
            :loading="isRefreshing"
            :left-icon="ArrowPathIcon"
            @click="refreshCurrent"
          >{{ t('admin.certificates.actions.refresh') }}</ActionButton>
          <ActionButton
            v-if="activeTab === 'templates'"
            variant="secondary"
            :left-icon="SparklesIcon"
            @click="openCreateTemplate"
          >{{ t('admin.certificates.actions.newTemplate') }}</ActionButton>
        </div>
      </header>

      <nav class="admin-tabs">
        <button
          v-for="tab in tabs"
          :key="tab.id"
          :class="['admin-tab', { 'admin-tab-active': tab.id === activeTab }]"
          @click="setActiveTab(tab.id)"
        >
          <span class="font-medium">{{ tab.label }}</span>
          <span class="text-xs text-slate-500">{{ tab.description }}</span>
        </button>
      </nav>

      <section v-if="activeTab === 'certificates'" class="space-y-6">
        <div class="grid grid-cols-1 gap-5 sm:grid-cols-2 xl:grid-cols-4">
          <StatsCard
            :value="certificateStats.certificatesIssued"
            :label="t('admin.certificates.stats.issued.label')"
            :description="t('admin.certificates.stats.issued.description')"
            :icon-component="AcademicCapIcon"
            variant="primary"
          />
          <StatsCard
            :value="certificateStats.certificatesActive"
            :label="t('admin.certificates.stats.active.label')"
            :description="t('admin.certificates.stats.active.description')"
            :icon-component="ShieldCheckIcon"
            variant="success"
          />
          <StatsCard
            :value="certificateStats.certificatesExpired"
            :label="t('admin.certificates.stats.expired.label')"
            :description="t('admin.certificates.stats.expired.description')"
            :icon-component="ClockIcon"
            variant="warning"
          />
          <StatsCard
            :value="certificateStats.certificatesRevoked"
            :label="t('admin.certificates.stats.revoked.label')"
            :description="t('admin.certificates.stats.revoked.description')"
            :icon-component="NoSymbolIcon"
            variant="danger"
          />
        </div>

        <div class="bg-white border border-slate-200/70 rounded-2xl shadow-sm">
          <DataTable
            :columns="certificateColumns"
            :data="certificateRows"
            :loading="loadingCertificates"
            :loading-text="t('admin.certificates.table.loading')"
            :pagination="true"
            :server-pagination="true"
            :current-page="certificatePagination.page"
            :page-size="certificateFilters.size"
            :total-items="certificatePagination.total"
            :sortable="false"
            row-key="id"
            row-clickable
            :empty-title="t('admin.certificates.table.emptyTitle')"
            :empty-text="t('admin.certificates.table.emptyDescription')"
            @row-click="viewCertificateDetails"
            @page-change="handlePageChange"
            @update:currentPage="handlePageChange"
          >
            <template #filters>
              <div class="flex flex-col gap-4 lg:flex-row lg:items-end lg:justify-between">
                <div class="grid flex-1 grid-cols-1 gap-4 md:grid-cols-2 xl:grid-cols-4">
                  <label class="flex flex-col gap-2">
                    <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.table.filters.certification') }}</span>
                    <select
                      v-model="certificateFilters.certificationId"
                      class="filter-input"
                    >
                      <option value="">{{ t('admin.certificates.table.filters.certificationAll') }}</option>
                      <option
                        v-for="cert in certifications"
                        :key="cert.id"
                        :value="cert.id"
                      >
                        {{ cert.code ? `${cert.code} - ${cert.name}` : cert.name }}
                      </option>
                    </select>
                  </label>
                  <label class="flex flex-col gap-2">
                    <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.table.filters.status') }}</span>
                    <select
                      v-model="certificateFilters.status"
                      class="filter-input"
                    >
                      <option v-for="option in certificateStatusOptions" :key="option.value" :value="option.value">
                        {{ option.label }}
                      </option>
                    </select>
                  </label>
                  <label class="flex flex-col gap-2">
                    <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.table.filters.sort') }}</span>
                    <select
                      v-model="certificateFilters.sort"
                      class="filter-input"
                    >
                      <option v-for="option in certificateSortOptions" :key="option.value" :value="option.value">
                        {{ option.label }}
                      </option>
                    </select>
                  </label>
                  <label class="flex flex-col gap-2">
                    <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.table.filters.direction') }}</span>
                    <select
                      v-model="certificateFilters.direction"
                      class="filter-input"
                    >
                      <option value="desc">{{ t('admin.certificates.table.filters.directionDesc') }}</option>
                      <option value="asc">{{ t('admin.certificates.table.filters.directionAsc') }}</option>
                    </select>
                  </label>
                </div>
                <div class="flex flex-col gap-2 md:w-64">
                  <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.table.filters.search') }}</span>
                  <div class="relative">
                    <input
                      v-model="certificateSearch"
                      type="text"
                      :placeholder="t('admin.certificates.table.filters.searchPlaceholder')"
                      class="filter-input pr-10"
                    />
                    <svg class="pointer-events-none absolute right-3 top-1/2 h-4 w-4 -translate-y-1/2 text-slate-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-5.2-5.2m2.2-4.8a7 7 0 11-14 0 7 7 0 0114 0z" />
                    </svg>
                  </div>
                </div>
              </div>
            </template>

            <template #cell-serialNumber="{ value }">
              <span class="font-mono text-sm text-slate-900">{{ value }}</span>
            </template>

            <template #cell-userName="{ row }">
              <div class="flex flex-col">
                <span class="font-medium text-slate-900">{{ row.userName || t('admin.certificates.table.noUser') }}</span>
                <span class="text-xs text-slate-500">{{ row.userEmail || t('admin.certificates.table.noEmail') }}</span>
              </div>
            </template>

            <template #cell-certificationName="{ row }">
              <div class="flex flex-col">
                <span class="font-medium text-slate-900">{{ row.certificationName || t('admin.certificates.table.noCertification') }}</span>
                <span class="text-xs text-slate-500">{{ row.certificationCode }}</span>
              </div>
            </template>

            <template #cell-issueDate="{ value }">
              <span class="text-sm text-slate-700">{{ formatDate(value) }}</span>
            </template>

            <template #cell-expireDate="{ value }">
              <span class="text-sm" :class="getExpiryClass(value)">{{ formatDate(value) }}</span>
            </template>

            <template #cell-revokedAt="{ value }">
              <span class="text-sm text-slate-700">{{ value ? formatDateTime(value) : '-' }}</span>
            </template>

            <template #cell-status="{ row }">
              <span :class="getStatusClasses(row.status)">{{ getStatusLabel(row.status) }}</span>
            </template>

            <template #cell-actions="{ row }">
              <div class="flex items-center gap-2">
                <button class="table-link" type="button" @click.stop="viewCertificateDetails(row)">{{ t('admin.certificates.table.actions.details') }}</button>
                <button class="table-link" type="button" @click.stop="downloadCertificate(row)">{{ t('admin.certificates.table.actions.pdf') }}</button>
                <button
                  class="table-link"
                  type="button"
                  :class="{ 'pointer-events-none opacity-50': isRegenerating(row.id) }"
                  :disabled="isRegenerating(row.id)"
                  :aria-disabled="isRegenerating(row.id)"
                  @click.stop="regenerateCertificate(row)"
                >{{ t('admin.certificates.table.actions.regenerate') }}</button>
                <button
                  v-if="row.status !== 'REVOKED'"
                  class="table-link-danger"
                  type="button"
                  @click.stop="openRevokeModal(row)"
                >{{ t('admin.certificates.table.actions.revoke') }}</button>
              </div>
            </template>
          </DataTable>
        </div>
      </section>

      <section v-else class="space-y-6">
        <div class="flex flex-col gap-4 md:flex-row md:items-end md:justify-between">
          <div>
            <h2 class="text-2xl font-semibold text-slate-900">{{ t('admin.certificates.templates.title') }}</h2>
            <p class="text-slate-600 text-sm">{{ t('admin.certificates.templates.subtitle') }}</p>
          </div>
          <div class="flex flex-col gap-2 md:w-80">
            <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.templates.filterLabel') }}</span>
            <select v-model="templateFilters.certificationId" class="filter-input">
              <option value="">{{ t('admin.certificates.templates.filterAll') }}</option>
              <option
                v-for="cert in certifications"
                :key="cert.id"
                :value="cert.id"
              >
                {{ cert.code ? `${cert.code} - ${cert.name}` : cert.name }}
              </option>
            </select>
          </div>
        </div>

        <div v-if="loadingTemplates" class="flex justify-center py-16">
          <LoadingSpinner size="lg" />
        </div>

        <div v-else>
          <div v-if="templates.length === 0" class="rounded-2xl border border-dashed border-slate-300 bg-white py-16 text-center">
            <p class="text-lg font-medium text-slate-900">{{ t('admin.certificates.templates.emptyTitle') }}</p>
            <p class="mt-2 text-sm text-slate-500">{{ t('admin.certificates.templates.emptyDescription') }}</p>
            <ActionButton class="mt-4" variant="primary" :left-icon="SparklesIcon" @click="openCreateTemplate">
              {{ t('admin.certificates.templates.emptyAction') }}
            </ActionButton>
          </div>

          <div v-else class="grid grid-cols-1 gap-6 lg:grid-cols-2">
            <article
              v-for="template in templates"
              :key="template.id"
              class="rounded-2xl border border-slate-200 bg-white p-6 shadow-sm transition hover:shadow"
            >
              <div class="flex items-start justify-between gap-4">
                <div>
                  <div class="flex items-center gap-2">
                    <h3 class="text-xl font-semibold text-slate-900">{{ template.name }}</h3>
                    <span v-if="template.active" class="badge-success">{{ t('admin.certificates.templates.badgeActive') }}</span>
                    <span v-else class="badge-muted">{{ t('admin.certificates.templates.badgeInactive') }}</span>
                  </div>
                  <p class="mt-1 text-sm text-slate-500">{{ template.description || t('admin.certificates.templates.noDescription') }}</p>
                  <p class="mt-2 text-xs text-slate-500">
                    {{ t('admin.certificates.templates.relatedCertification', { name: template.certificationName }) }}
                  </p>
                </div>
              </div>

              <dl class="mt-6 grid grid-cols-2 gap-4 text-sm">
                <div>
                  <dt class="text-slate-500">{{ t('admin.certificates.templates.currentFile') }}</dt>
                  <dd class="font-medium text-slate-900">{{ template.originalFilename || t('admin.certificates.templates.noUpload') }}</dd>
                </div>
                <div>
                  <dt class="text-slate-500">{{ t('admin.certificates.templates.updatedAt') }}</dt>
                  <dd class="font-medium text-slate-900">{{ formatDateTime(template.updatedAt) }}</dd>
                </div>
                <div>
                  <dt class="text-slate-500">{{ t('admin.certificates.templates.version') }}</dt>
                  <dd class="font-medium text-slate-900">{{ template.templateVersion ?? '-' }}</dd>
                </div>
                <div>
                  <dt class="text-slate-500">{{ t('admin.certificates.templates.preview') }}</dt>
                  <dd>
                    <button
                      v-if="template.previewUrl"
                      class="table-link"
                      type="button"
                      @click="openTemplatePreview(template)"
                    >{{ t('admin.certificates.templates.openPreview') }}</button>
                    <span v-else class="text-slate-400">{{ t('admin.certificates.templates.previewUnavailable') }}</span>
                  </dd>
                </div>
              </dl>

              <div class="mt-6 flex flex-wrap gap-3">
                <ActionButton
                  size="sm"
                  variant="outline"
                  :left-icon="ArrowUpTrayIcon"
                  @click="openUploadModal(template)"
                >{{ t('admin.certificates.templates.actions.upload') }}</ActionButton>
                <ActionButton
                  size="sm"
                  variant="outline"
                  :left-icon="EyeIcon"
                  @click="openEditTemplate(template)"
                >{{ t('admin.certificates.templates.actions.edit') }}</ActionButton>
                <ActionButton
                  size="sm"
                  variant="outline"
                  @click="toggleTemplateActive(template)"
                >
                  {{ template.active ? t('admin.certificates.templates.actions.deactivate') : t('admin.certificates.templates.actions.activate') }}
                </ActionButton>
                <ActionButton
                  size="sm"
                  variant="danger"
                  :left-icon="TrashIcon"
                  :loading="deletingTemplateId === template.id"
                  @click="requestDeleteTemplate(template)"
                >{{ t('admin.certificates.templates.actions.delete') }}</ActionButton>
              </div>
            </article>
          </div>
        </div>
      </section>
    </div>

    <!-- Certificate details -->
    <Modal v-model="detailModal.open" :title="t('admin.certificates.detailModal.title')" size="lg">
      <div v-if="detailModal.loading" class="flex justify-center py-10">
        <LoadingSpinner />
      </div>
      <div v-else-if="detailModal.data" class="space-y-6">
        <div class="grid grid-cols-1 gap-4 md:grid-cols-2">
          <div>
            <h3 class="text-sm font-semibold text-slate-600">{{ t('admin.certificates.detailModal.identification') }}</h3>
            <p class="mt-1 text-sm text-slate-900 font-mono">{{ detailModal.data.serialNumber }}</p>
            <p class="text-xs text-slate-500">{{ t('admin.certificates.detailModal.verificationCode', { code: detailModal.data.verificationCode }) }}</p>
          </div>
          <div>
            <h3 class="text-sm font-semibold text-slate-600">{{ t('admin.certificates.detailModal.status') }}</h3>
            <p class="mt-1">
              <span :class="getStatusClasses(detailModal.data.status)">{{ getStatusLabel(detailModal.data.status) }}</span>
            </p>
          </div>
          <div>
            <h3 class="text-sm font-semibold text-slate-600">{{ t('admin.certificates.detailModal.professional') }}</h3>
            <p class="mt-1 text-sm text-slate-900">{{ detailModal.data.userName }}</p>
            <p class="text-xs text-slate-500">{{ detailModal.data.userEmail }}</p>
          </div>
          <div>
            <h3 class="text-sm font-semibold text-slate-600">{{ t('admin.certificates.detailModal.certification') }}</h3>
            <p class="mt-1 text-sm text-slate-900">{{ detailModal.data.certificationName }}</p>
            <p class="text-xs text-slate-500">{{ detailModal.data.certificationCode }}</p>
          </div>
        </div>
        <div class="grid grid-cols-1 gap-4 md:grid-cols-2">
          <div>
            <h3 class="text-sm font-semibold text-slate-600">{{ t('admin.certificates.detailModal.issuedAt') }}</h3>
            <p class="mt-1 text-sm text-slate-900">{{ formatDate(detailModal.data.issueDate) }}</p>
          </div>
          <div>
            <h3 class="text-sm font-semibold text-slate-600">{{ t('admin.certificates.detailModal.expiresAt') }}</h3>
            <p class="mt-1 text-sm" :class="getExpiryClass(detailModal.data.expireDate)">{{ formatDate(detailModal.data.expireDate) }}</p>
          </div>
        </div>
        <div v-if="detailModal.data.revocationReason" class="rounded-lg border border-rose-200 bg-rose-50 p-4 text-sm text-rose-700">
          <p><strong>{{ t('admin.certificates.detailModal.revokedAt') }}:</strong> {{ formatDateTime(detailModal.data.revokedAt) }}</p>
          <p class="mt-1"><strong>{{ t('admin.certificates.detailModal.revocationReason') }}:</strong> {{ detailModal.data.revocationReason }}</p>
        </div>
        <div class="flex flex-wrap gap-3">
          <ActionButton variant="outline" :left-icon="DocumentArrowDownIcon" @click="downloadCertificate(detailModal.data)">
            {{ t('admin.certificates.detailModal.downloadPdf') }}
          </ActionButton>
          <ActionButton
            v-if="detailModal.data.status !== 'REVOKED'"
            variant="danger"
            @click="openRevokeModal(detailModal.data)"
          >{{ t('admin.certificates.detailModal.revoke') }}</ActionButton>
        </div>
      </div>
      <div v-else class="py-6">
        <p class="text-center text-sm text-slate-500">{{ t('admin.certificates.detailModal.emptyState') }}</p>
      </div>
    </Modal>

    <!-- Revoke certificate -->
    <Modal v-model="revokeModal.open" :title="t('admin.certificates.revokeModal.title')" size="md" variant="danger">
      <form class="space-y-4" @submit.prevent="submitRevocation">
        <p class="text-sm text-slate-600">
          {{ t('admin.certificates.revokeModal.description', { serial: revokeModal.certificate?.serialNumber }) }}
        </p>
        <label class="flex flex-col gap-2">
          <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.revokeModal.reasonLabel') }}</span>
          <textarea
            v-model.trim="revokeModal.reason"
            rows="4"
            required
            class="filter-input"
            :placeholder="t('admin.certificates.revokeModal.reasonPlaceholder')"
          ></textarea>
        </label>
        <div class="flex justify-end gap-3">
          <ActionButton type="button" variant="outline" @click="revokeModal.open = false">{{ t('common.cancel') }}</ActionButton>
          <ActionButton type="submit" variant="danger" :loading="revokeModal.loading">{{ t('admin.certificates.revokeModal.confirm') }}</ActionButton>
        </div>
      </form>
    </Modal>

    <!-- Template form -->
    <Modal
      v-model="templateModal.open"
      :title="templateModal.mode === 'create'
        ? t('admin.certificates.templateModal.createTitle')
        : t('admin.certificates.templateModal.editTitle')"
      size="lg"
      :close-on-overlay="!templateModal.loading"
      :close-on-escape="!templateModal.loading"
      :persistent="templateModal.loading"
      :show-close="!templateModal.loading"
    >
      <form class="space-y-4" @submit.prevent="submitTemplate">
        <div class="grid grid-cols-1 gap-4 md:grid-cols-2">
          <label class="flex flex-col gap-2">
            <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.templateModal.certificationLabel') }}</span>
            <select v-model="templateModal.form.certificationId" required class="filter-input" :disabled="templateModal.mode === 'edit' || templateModal.loading">
              <option value="" disabled>{{ t('admin.certificates.templateModal.certificationPlaceholder') }}</option>
              <option
                v-for="cert in certifications"
                :key="cert.id"
                :value="cert.id"
              >
                {{ cert.code ? `${cert.code} - ${cert.name}` : cert.name }}
              </option>
            </select>
          </label>
          <label class="flex flex-col gap-2">
            <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.templateModal.nameLabel') }}</span>
            <input v-model.trim="templateModal.form.name" type="text" required minlength="3" class="filter-input" :disabled="templateModal.loading" />
          </label>
        </div>
        <label class="flex flex-col gap-2">
          <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.templateModal.descriptionLabel') }}</span>
          <textarea
            v-model.trim="templateModal.form.description"
            rows="4"
            class="filter-input"
            :placeholder="t('admin.certificates.templateModal.descriptionPlaceholder')"
            :disabled="templateModal.loading"
          ></textarea>
        </label>
        <label class="flex flex-col gap-2">
          <span class="text-sm font-medium text-slate-600">{{ t('admin.certificates.templateModal.fileLabel') }}</span>
          <input
            ref="templateFileInput"
            type="file"
            accept=".pptx"
            class="filter-input"
            @change="handleTemplateFileChange"
            :disabled="templateModal.loading"
          />
          <span v-if="templateModal.file" class="text-xs font-medium text-slate-600">{{ t('admin.certificates.templateModal.fileSelected', { name: templateModal.file.name }) }}</span>
          <span v-else class="text-xs text-slate-500">{{ t('admin.certificates.templateModal.fileHint') }}</span>
        </label>
        <label class="inline-flex items-center gap-3">
          <input v-model="templateModal.form.active" type="checkbox" class="h-4 w-4 rounded border-slate-300 text-purple-600" :disabled="templateModal.loading" />
          <span class="text-sm text-slate-600">{{ t('admin.certificates.templateModal.activeLabel') }}</span>
        </label>
        <div class="flex justify-end gap-3">
          <ActionButton type="button" variant="outline" :disabled="templateModal.loading" @click="closeTemplateModal">{{ t('common.cancel') }}</ActionButton>
          <ActionButton type="submit" variant="primary" :loading="templateModal.loading" :disabled="templateModal.loading">
            {{ templateModal.mode === 'create' ? t('admin.certificates.templateModal.createAction') : t('admin.certificates.templateModal.saveAction') }}
          </ActionButton>
        </div>
      </form>
    </Modal>

    <!-- Template upload -->
    <Modal v-model="uploadModal.open" :title="t('admin.certificates.uploadModal.title')" size="md">
      <form class="space-y-4" @submit.prevent="submitTemplateUpload">
        <p class="text-sm text-slate-600">
          {{ t('admin.certificates.uploadModal.description', { name: uploadModal.template?.name || '' }) }}
        </p>
        <input ref="uploadInput" type="file" accept=".pptx" @change="handleUploadFile" />
        <div class="flex justify-end gap-3">
          <ActionButton type="button" variant="outline" @click="closeUploadModal">{{ t('common.cancel') }}</ActionButton>
          <ActionButton type="submit" variant="primary" :loading="uploadModal.loading">{{ t('admin.certificates.uploadModal.submit') }}</ActionButton>
        </div>
      </form>
    </Modal>

    <ImagePreviewOverlay
      v-model="templatePreview.open"
      :image-url="templatePreview.imageUrl"
      :title="templatePreview.templateName"
      :subtitle="templatePreview.fileName"
      :alt="t('admin.certificates.templatePreview.alt', { name: templatePreview.templateName || '' })"
      :zoom-in-label="t('admin.certificates.templatePreview.zoomIn')"
      :zoom-out-label="t('admin.certificates.templatePreview.zoomOut')"
      :reset-label="t('admin.certificates.templatePreview.reset')"
      :close-label="t('admin.certificates.templatePreview.close')"
      @close="closeTemplatePreview"
    />

  </div>
</template>

<script setup>
import { ref, reactive, computed, watch, onMounted, nextTick } from 'vue'
import dayjs from 'dayjs'
import { useDebounceFn } from '@vueuse/core'
import {
  AcademicCapIcon,
  ArrowPathIcon,
  ArrowUpTrayIcon,
  ClockIcon,
  DocumentArrowDownIcon,
  EyeIcon,
  NoSymbolIcon,
  ShieldCheckIcon,
  SparklesIcon,
  TrashIcon
} from '@heroicons/vue/24/outline'
import api from '@/services/api'
import DataTable from '@/components/DataTable.vue'
import ActionButton from '@/components/ActionButton.vue'
import StatsCard from '@/components/StatsCard.vue'
import Modal from '@/components/Modal.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import { useToast } from '@/composables/useToast'
import { useUiStore } from '@/stores/ui'
import { useI18n } from 'vue-i18n'
import ImagePreviewOverlay from '@/components/ImagePreviewOverlay.vue'

const { showToast } = useToast()
const uiStore = useUiStore()
const { t } = useI18n()

const tabs = computed(() => [
  {
    id: 'certificates',
    label: t('admin.certificates.tabs.certificates.label'),
    description: t('admin.certificates.tabs.certificates.description')
  },
  {
    id: 'templates',
    label: t('admin.certificates.tabs.templates.label'),
    description: t('admin.certificates.tabs.templates.description')
  }
])
const activeTab = ref('certificates')

const certificateColumns = computed(() => [
  { key: 'serialNumber', label: t('admin.certificates.table.columns.serial'), width: '160px' },
  { key: 'userName', label: t('admin.certificates.table.columns.professional') },
  { key: 'certificationName', label: t('admin.certificates.table.columns.certification') },
  { key: 'issueDate', label: t('admin.certificates.table.columns.issueDate'), width: '120px' },
  { key: 'expireDate', label: t('admin.certificates.table.columns.expireDate'), width: '120px' },
  { key: 'revokedAt', label: t('admin.certificates.table.columns.revokedAt'), width: '120px' },
  { key: 'status', label: t('admin.certificates.table.columns.status'), width: '120px' },
  { key: 'actions', label: t('admin.certificates.table.columns.actions'), sortable: false, width: '140px' }
])

const certificateStatusOptions = computed(() => [
  { value: 'ALL', label: t('admin.certificates.table.filters.statusOptions.all') },
  { value: 'ACTIVE', label: t('admin.certificates.table.filters.statusOptions.active') },
  { value: 'EXPIRED', label: t('admin.certificates.table.filters.statusOptions.expired') },
  { value: 'REVOKED', label: t('admin.certificates.table.filters.statusOptions.revoked') },
  { value: 'SUSPENDED', label: t('admin.certificates.table.filters.statusOptions.suspended') }
])

const certificateSortOptions = computed(() => [
  { value: 'issueDate', label: t('admin.certificates.table.filters.sortOptions.issueDate') },
  { value: 'expireDate', label: t('admin.certificates.table.filters.sortOptions.expireDate') },
  { value: 'serialNumber', label: t('admin.certificates.table.filters.sortOptions.serialNumber') }
])

const certificateFilters = reactive({
  certificationId: '',
  status: 'ALL',
  sort: 'issueDate',
  direction: 'desc',
  page: 0,
  size: 20
})

const certificateSearch = ref('')
const certificateSearchTerm = ref('')
const debouncedSearch = useDebounceFn((value) => {
  certificateSearchTerm.value = value.trim().toLowerCase()
}, 300)
watch(certificateSearch, (value) => debouncedSearch(value))

const certificatePage = ref({
  content: [],
  number: 0,
  size: certificateFilters.size,
  totalElements: 0,
  totalPages: 0
})

const certificateRows = computed(() => {
  const rows = certificatePage.value?.content ?? []
  return rows.filter((row) => {
    if (certificateFilters.status !== 'ALL' && row.status !== certificateFilters.status) {
      return false
    }
    if (!certificateSearchTerm.value) {
      return true
    }
    const haystack = [
      row.serialNumber,
      row.verificationCode,
  row.userName,
  row.userEmail,
  row.userId,
      row.certificationName,
      row.certificationCode
    ]
      .filter(Boolean)
      .join(' ')
      .toLowerCase()
    return haystack.includes(certificateSearchTerm.value)
  })
})

const certificatePagination = computed(() => ({
  page: (certificatePage.value?.number ?? 0) + 1,
  total: certificatePage.value?.totalElements ?? 0
}))

const certificateStats = reactive({
  certificatesIssued: 0,
  certificatesActive: 0,
  certificatesExpired: 0,
  certificatesRevoked: 0
})

const certifications = ref([])
const templates = ref([])
const deletingTemplateId = ref(null)

const loadingCertificates = ref(false)
const loadingTemplates = ref(false)
const isRefreshing = computed(() =>
  activeTab.value === 'certificates' ? loadingCertificates.value : loadingTemplates.value
)

const revokeModal = reactive({
  open: false,
  loading: false,
  certificate: null,
  reason: ''
})

const detailModal = reactive({
  open: false,
  loading: false,
  data: null
})

const regeneratingCertificates = reactive({})

const templateModal = reactive({
  open: false,
  loading: false,
  mode: 'create',
  file: null,
  form: {
    id: '',
    certificationId: '',
    name: '',
    description: '',
    active: true
  }
})

const uploadModal = reactive({
  open: false,
  loading: false,
  template: null,
  file: null
})

const templateFilters = reactive({ certificationId: '' })

const templateFileInput = ref(null)

const templatePreview = reactive({
  open: false,
  imageUrl: '',
  fileName: '',
  templateName: ''
})

function setActiveTab(tabId) {
  activeTab.value = tabId
  if (tabId === 'certificates') {
    refreshCertificates()
  } else if (templates.value.length === 0) {
    loadTemplates()
  }
}

async function loadCertifications() {
  try {
    const data = await api.adminListCertifications({ page: 0, size: 100, sort: 'title,asc' })
    const items = Array.isArray(data?.content)
      ? data.content
      : Array.isArray(data)
        ? data
        : data?.items ?? []

    certifications.value = items.map((cert) => {
      const name = cert?.name ?? cert?.title ?? cert?.displayName ?? cert?.label ?? ''
      const code = cert?.code ?? cert?.identifier ?? cert?.shortCode ?? ''
      const fallbackName = name || code || t('admin.certificates.table.noCertification')
      return {
        ...cert,
        code,
        name: fallbackName,
        title: cert?.title ?? fallbackName
      }
    })
  } catch (error) {
    showToast(t('admin.certificates.toast.certificationsError'), 'error')
  }
}

async function loadCertificates() {
  loadingCertificates.value = true
  try {
    const baseParams = {
      page: certificateFilters.page,
      size: certificateFilters.size,
      sort: certificateFilters.sort,
      direction: certificateFilters.direction
    }
    const data = certificateFilters.certificationId
      ? await api.adminListCertificatesByCertification(certificateFilters.certificationId, baseParams)
      : await api.adminListCertificates(baseParams)

    certificatePage.value = {
      content: data?.content ?? [],
      number: data?.number ?? 0,
      size: data?.size ?? certificateFilters.size,
      totalElements: data?.totalElements ?? 0,
      totalPages: data?.totalPages ?? 0
    }
  } catch (error) {
    showToast(t('admin.certificates.toast.certificatesError'), 'error')
  } finally {
    loadingCertificates.value = false
  }
}

async function loadCertificateStats() {
  try {
    const filter = templateFilters.certificationId || certificateFilters.certificationId
      ? { certificationIds: [templateFilters.certificationId || certificateFilters.certificationId] }
      : {}
    const stats = await api.adminGetCertificateStats(filter)
    if (stats) {
      certificateStats.certificatesIssued = stats.certificatesIssued ?? 0
      certificateStats.certificatesActive = stats.certificatesActive ?? 0
      certificateStats.certificatesExpired = stats.certificatesExpired ?? 0
      certificateStats.certificatesRevoked = stats.certificatesRevoked ?? 0
    }
  } catch (error) {
    showToast(t('admin.certificates.toast.statsError'), 'error')
  }
}

async function loadTemplates() {
  loadingTemplates.value = true
  try {
    const data = await api.adminGetCertificateTemplates(templateFilters.certificationId || undefined)
    templates.value = Array.isArray(data?.content)
      ? data.content
      : Array.isArray(data)
        ? data
        : data?.items ?? []
  } catch (error) {
    showToast(t('admin.certificates.toast.templatesError'), 'error')
  } finally {
    loadingTemplates.value = false
  }
}

function refreshCertificates() {
  Promise.all([loadCertificates(), loadCertificateStats()]).catch(() => {
    /* falha já tratada individualmente */
  })
}

function refreshCurrent() {
  if (activeTab.value === 'certificates') {
    refreshCertificates()
  } else {
    loadTemplates()
  }
}

function handlePageChange(page) {
  const normalized = Math.max(Number(page) || 1, 1) - 1
  if (normalized === certificateFilters.page) return
  certificateFilters.page = normalized
  loadCertificates()
}

// Normalize backend temporal representations (ISO strings, epoch objects, arrays)
function normalizeTemporalValue(value) {
  if (value === null || value === undefined || value === '') {
    return null
  }

  if (typeof value === 'string') {
    const parsed = Date.parse(value)
    if (!Number.isNaN(parsed)) {
      return parsed
    }
    const coerced = dayjs(value)
    return coerced.isValid() ? coerced.valueOf() : null
  }

  if (value instanceof Date) {
    const millis = value.getTime()
    return Number.isNaN(millis) ? null : millis
  }

  if (typeof value === 'number') {
    return Number.isFinite(value) ? value : null
  }

  if (Array.isArray(value)) {
    const [year, month = 1, day = 1, hour = 0, minute = 0, second = 0, nano = 0] = value
    const millis = Date.UTC(year, month - 1, day, hour, minute, second, Math.floor(nano / 1e6))
    return Number.isNaN(millis) ? null : millis
  }

  if (typeof value === 'object') {
    if (typeof value.epochSecond === 'number' || typeof value.seconds === 'number') {
      const epoch = typeof value.epochSecond === 'number' ? value.epochSecond : value.seconds
      const nanos = value.nano ?? value.nanoOfSecond ?? value.nanos ?? 0
      const baseMillis = epoch * 1000
      const nanoMillis = Math.floor(nanos / 1e6)
      return baseMillis + nanoMillis
    }

    if (typeof value.year === 'number' && typeof value.monthValue === 'number' && typeof value.dayOfMonth === 'number') {
      const millis = Date.UTC(
        value.year,
        value.monthValue - 1,
        value.dayOfMonth,
        value.hour || 0,
        value.minute || 0,
        value.second || 0,
        value.nano ? Math.floor(value.nano / 1e6) : 0
      )
      return Number.isNaN(millis) ? null : millis
    }
  }

  return null
}

function formatDate(value) {
  const normalized = normalizeTemporalValue(value)
  if (!normalized) {
    return t('common.notAvailable', 'N/A')
  }
  const formatted = dayjs(normalized)
  return formatted.isValid() ? formatted.format('DD/MM/YYYY') : t('common.notAvailable', 'N/A')
}

function formatDateTime(value) {
  const normalized = normalizeTemporalValue(value)
  if (!normalized) {
    return t('common.notAvailable', 'N/A')
  }
  const formatted = dayjs(normalized)
  return formatted.isValid() ? formatted.format('DD/MM/YYYY HH:mm') : t('common.notAvailable', 'N/A')
}

function getStatusLabel(status) {
  if (!status) {
    return t('admin.certificates.statuses.unknown')
  }
  return t(`admin.certificates.statuses.${status}`, status)
}

function getStatusClasses(status) {
  const base = 'inline-flex items-center rounded-full px-2.5 py-1 text-xs font-semibold'
  const variants = {
    ACTIVE: 'bg-emerald-100 text-emerald-700',
    EXPIRED: 'bg-amber-100 text-amber-700',
    REVOKED: 'bg-rose-100 text-rose-700',
    SUSPENDED: 'bg-slate-200 text-slate-700'
  }
  return `${base} ${variants[status] ?? 'bg-slate-100 text-slate-600'}`
}

function getExpiryClass(date) {
  if (!date) return 'text-slate-700'
  const now = dayjs()
  const target = dayjs(date)
  if (target.isBefore(now, 'day')) return 'text-rose-600'
  if (target.diff(now, 'day') <= 30) return 'text-amber-600'
  return 'text-slate-700'
}

function viewCertificateDetails(row) {
  if (!row?.id) return
  detailModal.open = true
  detailModal.loading = true
  detailModal.data = null
  api.getCertificateById(row.id)
    .then((data) => {
      detailModal.data = data
    })
    .catch(() => {
      showToast(t('admin.certificates.toast.detailsError'), 'error')
      detailModal.open = false
    })
    .finally(() => {
      detailModal.loading = false
    })
}

async function downloadCertificate(row) {
  try {
    const url = row?.pdfUrl || detailModal.data?.pdfUrl || await api.generateCertificatePdf(row.id)
    if (url) {
      window.open(url, '_blank', 'noopener')
    } else {
      showToast(t('admin.certificates.toast.pdfUnavailable'), 'warning')
    }
  } catch (error) {
    showToast(t('admin.certificates.toast.pdfError'), 'error')
  }
}

function isRegenerating(id) {
  return Boolean(id && regeneratingCertificates[id])
}

async function regenerateCertificate(row) {
  const id = row?.id
  if (!id || regeneratingCertificates[id]) {
    return
  }
  regeneratingCertificates[id] = true
  try {
    const updated = await api.adminRegenerateCertificate(id)
    showToast(t('admin.certificates.toast.regenerateSuccess'), 'success')
    if (detailModal.data?.id === id && updated) {
      detailModal.data = { ...detailModal.data, ...updated }
    }
    await Promise.all([loadCertificates(), loadCertificateStats()])
  } catch (error) {
    showToast(t('admin.certificates.toast.regenerateError'), 'error')
  } finally {
    regeneratingCertificates[id] = false
  }
}

function openRevokeModal(row) {
  revokeModal.certificate = row
  revokeModal.reason = ''
  revokeModal.open = true
}

async function submitRevocation() {
  if (!revokeModal.certificate) return
  revokeModal.loading = true
  try {
    await api.adminRevokeCertificate(revokeModal.certificate.id, revokeModal.reason)
    showToast(t('admin.certificates.toast.revoked'), 'success')
    revokeModal.open = false
    if (detailModal.data?.id === revokeModal.certificate.id) {
      detailModal.data.status = 'REVOKED'
      detailModal.data.revocationReason = revokeModal.reason
      detailModal.data.revokedAt = dayjs().toISOString()
    }
    refreshCertificates()
  } catch (error) {
    showToast(t('admin.certificates.toast.revokeError'), 'error')
  } finally {
    revokeModal.loading = false
  }
}

function openCreateTemplate() {
  templateModal.mode = 'create'
  templateModal.form = {
    id: '',
    certificationId: templateFilters.certificationId || certificateFilters.certificationId || '',
    name: '',
    description: '',
    active: true
  }
  templateModal.file = null
  templateModal.open = true
  nextTick(() => {
    clearTemplateFileSelection()
  })
}

function openEditTemplate(template) {
  templateModal.mode = 'edit'
  templateModal.form = {
    id: template.id,
    certificationId: template.certificationId,
    name: template.name,
    description: template.description || '',
    active: Boolean(template.active)
  }
  templateModal.file = null
  templateModal.open = true
  nextTick(() => {
    clearTemplateFileSelection()
  })
}

async function submitTemplate() {
  if (templateModal.file && !templateModal.file.name.toLowerCase().endsWith('.pptx')) {
    showToast(t('admin.certificates.templates.upload.invalidType'), 'warning')
    clearTemplateFileSelection()
    templateModal.file = null
    return
  }
  templateModal.loading = true
  let shouldCloseModal = false
  try {
    const payload = {
      certificationId: templateModal.form.certificationId,
      name: templateModal.form.name,
      description: templateModal.form.description,
      active: templateModal.form.active
    }
    let saved
    if (templateModal.mode === 'create') {
      saved = await api.adminCreateCertificateTemplate(payload)
      showToast(t('admin.certificates.templates.toast.createSuccess'), 'success')
    } else {
      saved = await api.adminUpdateCertificateTemplate(templateModal.form.id, payload)
      showToast(t('admin.certificates.templates.toast.updateSuccess'), 'success')
    }
    const templateId = templateModal.mode === 'create' ? saved?.id : templateModal.form.id
    if (templateModal.file && templateId) {
      try {
        await api.adminUploadCertificateTemplateFile(templateId, templateModal.file)
        showToast(t('admin.certificates.templates.upload.success'), 'success')
      } catch (error) {
        showToast(t('admin.certificates.templates.toast.partialUploadFailure'), 'error')
      }
    }
    await loadTemplates()
    shouldCloseModal = true
  } catch (error) {
    showToast(t('admin.certificates.templates.toast.saveError'), 'error')
  } finally {
    templateModal.loading = false
    if (shouldCloseModal) {
      closeTemplateModal()
    }
  }
}

function handleTemplateFileChange(event) {
  const file = event.target.files?.[0] || null
  templateModal.file = file
}

function clearTemplateFileSelection() {
  if (templateFileInput.value) {
    templateFileInput.value.value = ''
  }
}

function closeTemplateModal() {
  if (templateModal.loading) {
    return
  }
  clearTemplateFileSelection()
  templateModal.file = null
  templateModal.open = false
}

function openUploadModal(template) {
  uploadModal.template = template
  uploadModal.file = null
  uploadModal.open = true
  nextTick(() => {
    if (uploadInput.value) {
      uploadInput.value.value = ''
    }
  })
}

function closeUploadModal() {
  uploadModal.open = false
  uploadModal.template = null
  uploadModal.file = null
}

const uploadInput = ref(null)

function handleUploadFile(event) {
  const file = event.target.files?.[0]
  uploadModal.file = file ?? null
}

async function submitTemplateUpload() {
  if (!uploadModal.template) return
  if (!uploadModal.file || !uploadModal.file.name.toLowerCase().endsWith('.pptx')) {
    showToast(t('admin.certificates.templates.upload.invalidType'), 'warning')
    return
  }
  uploadModal.loading = true
  try {
    await api.adminUploadCertificateTemplateFile(uploadModal.template.id, uploadModal.file)
    showToast(t('admin.certificates.templates.upload.success'), 'success')
    closeUploadModal()
    loadTemplates()
  } catch (error) {
    const response = error?.response?.data
    const missing = response?.details?.missingPlaceholders
    const expected = response?.details?.expectedPlaceholders
    if (Array.isArray(missing) && missing.length) {
      const missingList = missing.join(', ')
      const expectedList = Array.isArray(expected) && expected.length ? expected.join(', ') : missingList
      showToast(
        t('admin.certificates.templates.upload.missingPlaceholders', {
          missing: missingList,
          expected: expectedList
        }),
        'warning'
      )
    } else if (response?.message) {
      showToast(response.message, 'error')
    } else {
      showToast(t('admin.certificates.templates.upload.genericFailure'), 'error')
    }
  } finally {
    uploadModal.loading = false
  }
}

async function requestDeleteTemplate(template) {
  if (!template?.id) return
  const confirmed = await uiStore.confirm({
    title: t('admin.certificates.templates.confirmDelete.title'),
    message: t('admin.certificates.templates.confirmDelete.message', { name: template.name || t('admin.certificates.templates.noName') }),
    confirmText: t('admin.certificates.templates.confirmDelete.confirm'),
    cancelText: t('common.cancel')
  })
  if (!confirmed) return

  deletingTemplateId.value = template.id
  try {
    await api.adminDeleteCertificateTemplate(template.id)
    showToast(t('admin.certificates.templates.toast.deleteSuccess'), 'success')
    await loadTemplates()
  } catch (error) {
    showToast(t('admin.certificates.templates.toast.deleteError'), 'error')
  } finally {
    deletingTemplateId.value = null
  }
}

async function toggleTemplateActive(template) {
  try {
    await api.adminSetCertificateTemplateActive(template.id, !template.active)
    showToast(t('admin.certificates.templates.toast.statusUpdated'), 'success')
    loadTemplates()
  } catch (error) {
    showToast(t('admin.certificates.templates.toast.statusError'), 'error')
  }
}

function openTemplatePreview(template) {
  if (!template?.previewUrl) return
  templatePreview.templateName = template.name || t('admin.certificates.templates.noName')
  templatePreview.fileName = template.originalFilename || 'preview.png'
  templatePreview.imageUrl = template.previewUrl
  templatePreview.open = true
}

function closeTemplatePreview() {
  templatePreview.open = false
}
watch(
  () => templateModal.open,
  (isOpen) => {
    if (!isOpen) {
      clearTemplateFileSelection()
      templateModal.file = null
    }
  }
)

watch(
  () => certificateFilters.certificationId,
  () => {
    certificateFilters.page = 0
    loadCertificates()
    loadCertificateStats()
  }
)

watch(
  () => [certificateFilters.sort, certificateFilters.direction, certificateFilters.size],
  () => {
    certificateFilters.page = 0
    loadCertificates()
  }
)

watch(
  () => certificateFilters.status,
  () => {
    certificateFilters.page = 0
    loadCertificates()
  }
)

watch(
  () => templateFilters.certificationId,
  () => {
    if (activeTab.value === 'templates') {
      loadTemplates()
    }
    loadCertificateStats()
  }
)

onMounted(() => {
  loadCertifications()
  refreshCertificates()
  loadTemplates()
})
</script>

<style scoped>
.admin-tabs {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  border-bottom: 1px solid #e2e8f0;
  padding-bottom: 0.5rem;
}

.admin-tab {
  display: flex;
  flex-direction: column;
  border-radius: 0.75rem;
  padding: 0.75rem 1rem;
  text-align: left;
  border: 1px solid transparent;
  background-color: transparent;
  transition: background-color 150ms ease, box-shadow 150ms ease, border-color 150ms ease;
}

.admin-tab:hover {
  background-color: #f1f5f9;
}

.admin-tab-active {
  background-color: #ffffff;
  border-color: #e2e8f0;
  box-shadow: 0 1px 2px 0 rgba(15, 23, 42, 0.08);
}

.filter-input {
  width: 100%;
  border: 1px solid #cbd5e1;
  border-radius: 0.75rem;
  padding: 0.5rem 0.75rem;
  font-size: 0.875rem;
  color: #334155;
  background-color: #ffffff;
  transition: border-color 150ms ease, box-shadow 150ms ease;
}

.filter-input:focus {
  border-color: #8b5cf6;
  box-shadow: 0 0 0 3px rgba(139, 92, 246, 0.25);
  outline: none;
}

.table-link,
.table-link-danger {
  background: none;
  border: none;
  padding: 0;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
}

.table-link {
  color: #7c3aed;
}

.table-link:hover {
  color: #6d28d9;
}

.table-link-danger {
  color: #e11d48;
}

.table-link-danger:hover {
  color: #be123c;
}

.badge-success,
.badge-muted {
  display: inline-flex;
  align-items: center;
  border-radius: 9999px;
  padding: 0.125rem 0.625rem;
  font-size: 0.75rem;
  font-weight: 600;
}

.badge-success {
  background-color: #d1fae5;
  color: #047857;
}

.badge-muted {
  background-color: #e2e8f0;
  color: #475569;
}

</style>
