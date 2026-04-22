<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <!-- Header Section -->
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <ClipboardDocumentCheckIcon class="w-8 h-8 text-brand-primary" />
          {{ t('admin.examApplications.title', 'Applications & Assignments') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">
          {{ t('admin.examApplications.subtitle', 'Review candidate applications and manage exam assignments.') }}
        </p>
      </div>
      
      <!-- Quick Actions -->
      <div class="flex items-center gap-3">
        <ActionButton
          :text="t('common.refresh', 'Refresh')"
          variant="primary"
          size="sm"
          :left-icon="ArrowPathIcon"
          @click="refresh"
          :loading="loading"
        />
      </div>
    </div>

    <!-- Statistics Cards -->
    <div class="grid gap-6 md:grid-cols-2 lg:grid-cols-4">
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.pendingApproval || 0"
        :label="t('admin.examApplications.stats.pendingApproval', 'Pending Approval')"
        :description="t('admin.examApplications.stats.pendingApprovalDesc', 'Awaiting admin review')"
        :icon-component="ClockIcon"
        variant="warning"
      />
      
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.awaitingPayment || 0"
        :label="t('admin.examApplications.stats.awaitingPayment', 'Awaiting Payment')"
        :description="t('admin.examApplications.stats.awaitingPaymentDesc', 'Approved, pending payment')"
        :icon-component="CurrencyDollarIcon"
        variant="secondary"
      />
      
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.paymentConfirmed || 0"
        :label="t('admin.examApplications.stats.paymentConfirmed', 'Payment Confirmed')"
        :description="t('admin.examApplications.stats.paymentConfirmedDesc', 'Ready to schedule')"
        :icon-component="CheckCircleIcon"
        variant="primary"
      />
      
      <component :is="statsLoading ? StatsCardSkeleton : StatsCard"
        :value="stats?.completed || 0"
        :label="t('admin.examApplications.stats.completed', 'Completed')"
        :description="t('admin.examApplications.stats.completedDesc', 'Exams taken')"
        :icon-component="AcademicCapIcon"
        variant="primary"
      />
    </div>

    <!-- Advanced Filters -->
    <div class="card p-6">
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white flex items-center gap-2">
          <FunnelIcon class="w-5 h-5 text-gray-500 dark:text-gray-400" />
          {{ t('admin.examApplications.filters.title', 'Advanced Filters') }}
        </h2>
        <div class="flex items-center gap-2">
          <ActionButton
            :text="t('admin.examApplications.filters.reset', 'Reset')"
            variant="ghost"
            size="sm"
            @click="clearFilters"
          />
          <ActionButton
            :text="t('admin.examApplications.filters.apply', 'Apply')"
            variant="primary"
            size="sm"
            :left-icon="MagnifyingGlassIcon"
            @click="searchApplications"
            :loading="loading"
          />
        </div>
      </div>
      
      <div class="grid gap-4 md:grid-cols-2 lg:grid-cols-4">

        <!-- Status Filter -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.filters.status', 'Status') }}
          </label>
          <select v-model="filters.status" class="input">
            <option value="">{{ t('admin.examApplications.filters.allStatuses', 'All statuses') }}</option>
            <option value="PENDING_APPROVAL">{{ t('admin.examApplications.status.pending', 'Pending') }}</option>
            <option value="APPROVED">{{ t('admin.examApplications.status.approved', 'Approved') }}</option>
            <option value="AWAITING_PAYMENT">{{ t('admin.examApplications.status.awaitingPayment', 'Awaiting Payment') }}</option>
            <option value="PAYMENT_CONFIRMED">{{ t('admin.examApplications.status.paymentConfirmed', 'Payment Confirmed') }}</option>
            <option value="ASSIGNED">{{ t('admin.examApplications.status.assigned', 'Assigned') }}</option>
            <option value="REJECTED">{{ t('admin.examApplications.status.rejected', 'Rejected') }}</option>
            <option value="COMPLETED">{{ t('admin.examApplications.status.completed', 'Completed') }}</option>
            <option value="CANCELLED">{{ t('admin.examApplications.status.cancelled', 'Cancelled') }}</option>
            <option value="EXPIRED">{{ t('admin.examApplications.status.expired', 'Expired') }}</option>
          </select>
        </div>
        
        <!-- Certification Filter -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.filters.certification', 'Certification') }}
          </label>
          <select v-model="filters.certificationId" class="input">
            <option value="">{{ t('admin.examApplications.filters.allCertifications', 'All certifications') }}</option>
            <option v-for="cert in certifications" :key="cert.id" :value="cert.id">
              {{ cert.code }}
            </option>
          </select>
        </div>
        
        <!-- Application Type Filter -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.filters.applicationType', 'Type') }}
          </label>
          <select v-model="filters.applicationType" class="input">
            <option value="">{{ t('admin.examApplications.filters.allTypes', 'All types') }}</option>
            <option value="EXAM_WITH_TRAINING">{{ t('admin.examApplications.applicationType.courseExam', 'Course + Exam') }}</option>
            <option value="EXAM_ONLY">{{ t('admin.examApplications.applicationType.examOnly', 'Exam Only') }}</option>
          </select>
        </div>
        
        <!-- Payment Status Filter -->
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.filters.paymentStatus', 'Payment') }}
          </label>
          <select v-model="filters.paymentStatus" class="input">
            <option value="">{{ t('admin.examApplications.filters.allPaymentStatuses', 'All payment statuses') }}</option>
            <option value="PENDING">{{ t('admin.examApplications.paymentStatus.pending', 'Pending') }}</option>
            <option value="PAID">{{ t('admin.examApplications.paymentStatus.paid', 'Paid') }}</option>
            <option value="CONFIRMED">{{ t('admin.examApplications.paymentStatus.confirmed', 'Confirmed') }}</option>
            <option value="FAILED">{{ t('admin.examApplications.paymentStatus.failed', 'Failed') }}</option>
            <option value="REFUNDED">{{ t('admin.examApplications.paymentStatus.refunded', 'Refunded') }}</option>
            <option value="WAIVED">{{ t('admin.examApplications.paymentStatus.waived', 'Waived') }}</option>
            <option value="NOT_REQUIRED">{{ t('admin.examApplications.paymentStatus.notRequired', 'Not Required') }}</option>
          </select>
        </div>
      </div>
    </div>

    <!-- Applications Table -->
    <div class="card p-6">
      <div class="flex items-center justify-between mb-6">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.examApplications.table.title', 'Applications & Assignments') }}
        </h2>
      </div>
      
      <DataTable
        :data="applications"
        :columns="applicationsColumns"
        :loading="loading"
        :pagination="true"
        :server-pagination="true"
        :page-size="pageSize"
        :current-page="currentPage"
        :total-items="totalElements"
        :selectable="false"
        :empty-title="t('admin.examApplications.emptyTitle', 'No applications found')"
        :empty-text="t('admin.examApplications.emptyDescription', 'No applications match your current filters.')"
        @page-change="handlePageChange"
        @row-click="viewApplication"
      >
        <template #cell-code="{ row }">
          <div class="text-sm font-mono text-gray-900 dark:text-gray-100">
            {{ row.applicationCode || row.id.substring(0, 8).toUpperCase() }}
          </div>
        </template>

        <template #cell-candidate="{ row }">
          <div class="flex items-center">
            <div class="h-10 w-10 flex-shrink-0">
              <img v-if="row.user.avatar" 
                   :src="row.user.avatar" 
                   :alt="row.user.fullName"
                   class="h-10 w-10 rounded-full object-cover ring-2 ring-white dark:ring-gray-800">
              <div v-else class="h-10 w-10 rounded-full bg-brand-primary/10 flex items-center justify-center text-sm font-semibold text-brand-primary">
                {{ getUserInitials(row.user.fullName) }}
              </div>
            </div>
            <div class="ml-4">
              <div class="text-sm font-bold text-gray-900 dark:text-gray-100">
                {{ row.user.fullName }}
              </div>
              <div class="text-sm text-gray-500 dark:text-gray-400">
                {{ row.user.email }}
              </div>
            </div>
          </div>
        </template>

        <template #cell-certification="{ row }">
          <div class="flex items-center">
            <AcademicCapIcon class="h-5 w-5 text-brand-primary mr-2" />
            <div>
              <div class="text-sm font-medium text-gray-900 dark:text-gray-100">
                {{ row.certification?.code || 'N/A' }}
              </div>
              <div class="text-xs text-gray-500 dark:text-gray-400 max-w-xs truncate">
                {{ row.certification?.title || row.certificationTitle || 'N/A' }}
              </div>
            </div>
          </div>
        </template>

        <template #cell-type="{ row }">
          <span class="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-medium"
                :class="getApplicationTypeColor(row.applicationType)">
            <BookOpenIcon v-if="row.applicationType === 'EXAM_WITH_TRAINING'" class="h-3.5 w-3.5" />
            <DocumentTextIcon v-else class="h-3.5 w-3.5" />
            {{ getApplicationTypeLabel(row.applicationType) }}
          </span>
        </template>

        <template #cell-price="{ row }">
          <div class="flex items-center">
            <CurrencyDollarIcon class="h-4 w-4 mr-1.5 text-gray-400" />
            <span class="text-sm font-semibold text-gray-900 dark:text-gray-100">
              {{ formatPrice(row.price) }}
            </span>
          </div>
        </template>

        <template #cell-status="{ row }">
          <span class="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-medium"
                :class="getStatusColor(row.status)">
            <component :is="getStatusIcon(row.status)" class="h-3.5 w-3.5" />
            {{ getStatusLabel(row.status) }}
          </span>
        </template>

        <template #cell-payment="{ row }">
          <span class="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-medium"
                :class="getPaymentStatusColor(row.paymentStatus)">
            <CurrencyDollarIcon class="h-3.5 w-3.5" />
            {{ getPaymentStatusLabel(row.paymentStatus) }}
          </span>
        </template>

        <template #cell-applied="{ row }">
          <div class="flex items-center">
            <CalendarIcon class="h-4 w-4 mr-1.5 text-gray-400" />
            <span class="text-sm text-gray-500 dark:text-gray-400">
              {{ formatDate(row.createdAt) }}
            </span>
          </div>
        </template>

        <template #cell-actions="{ row }">
          <div class="flex justify-end">
            <ActionButton
              :text="t('admin.examApplications.actions.view', 'View Details')"
              variant="ghost"
              size="sm"
              @click="viewApplication(row)"
            />
          </div>
        </template>
      </DataTable>
    </div>

    <!-- Approval Modal -->
    <Modal
      v-if="showApprovalModal"
      :title="t('admin.examApplications.approval.title')"
      @close="closeApprovalModal"
    >
      <div class="space-y-4">
        <div class="bg-blue-50 dark:bg-blue-900/20 border border-blue-200 dark:border-blue-800 rounded-lg p-4">
          <p class="text-sm text-blue-700 dark:text-blue-300">
            {{ t('admin.examApplications.approval.description', { 
              candidate: selectedApplication?.user?.fullName,
              certification: selectedApplication?.certification?.code 
            }) }}
          </p>
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.approval.comments') }}
          </label>
          <textarea 
            v-model="approvalComments"
            class="input"
            rows="3"
            :placeholder="t('admin.examApplications.approval.commentsPlaceholder')"
          />
        </div>
      </div>
      
      <template #actions>
        <ActionButton
          :label="t('common.cancel')"
          variant="outline"
          @click="closeApprovalModal"
        />
        <ActionButton
          :label="t('admin.examApplications.approval.approve')"
          variant="success"
          :loading="submitting"
          @click="approveApplication"
        />
      </template>
    </Modal>

    <!-- Rejection Modal -->
    <Modal
      v-if="showRejectionModal"
      :title="t('admin.examApplications.rejection.title')"
      @close="closeRejectionModal"
    >
      <div class="space-y-4">
        <div class="bg-red-50 dark:bg-red-900/20 border border-red-200 dark:border-red-800 rounded-lg p-4">
          <p class="text-sm text-red-700 dark:text-red-300">
            {{ t('admin.examApplications.rejection.description', { 
              candidate: selectedApplication?.user?.fullName,
              certification: selectedApplication?.certification?.code 
            }) }}
          </p>
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.rejection.reason') }} *
          </label>
          <textarea 
            v-model="rejectionReason"
            class="input"
            rows="3"
            :placeholder="t('admin.examApplications.rejection.reasonPlaceholder')"
            required
          />
        </div>
      </div>
      
      <template #actions>
        <ActionButton
          :label="t('common.cancel')"
          variant="outline"
          @click="closeRejectionModal"
        />
        <ActionButton
          :label="t('admin.examApplications.rejection.reject')"
          variant="danger"
          :loading="submitting"
          :disabled="!rejectionReason?.trim()"
          @click="rejectApplication"
        />
      </template>
    </Modal>

    <!-- Grant Access Modal -->
    <Modal
      v-if="showGrantAccessModal"
      :title="t('admin.examApplications.grantAccess.title', 'Grant Access')"
      @close="closeGrantAccessModal"
    >
      <div class="space-y-4">
        <div class="bg-green-50 dark:bg-green-900/20 border border-green-200 dark:border-green-800 rounded-lg p-4">
          <p class="text-sm text-green-700 dark:text-green-300">
            {{ t('admin.examApplications.grantAccess.description', { 
              candidate: selectedApplication?.user?.fullName,
              certification: selectedApplication?.certification?.code 
            }, 'You are about to grant final access to {candidate} for {certification} certification. This confirms payment and allows the user to access materials and schedule the exam.') }}
          </p>
        </div>
        
        <div>
          <label class="block text-sm font-medium text-gray-700 dark:text-gray-300 mb-2">
            {{ t('admin.examApplications.grantAccess.comments', 'Comments (Optional)') }}
          </label>
          <textarea 
            v-model="grantAccessComments"
            class="input"
            rows="2"
            :placeholder="t('admin.examApplications.grantAccess.commentsPlaceholder', 'Add any comments or notes...')"
          />
        </div>
      </div>
      
      <template #actions>
        <ActionButton
          :label="t('common.cancel')"
          variant="outline"
          @click="closeGrantAccessModal"
        />
        <ActionButton
          :label="t('admin.examApplications.grantAccess.grant', 'Grant Access')"
          variant="success"
          :loading="submitting"
          @click="grantAccess"
        />
      </template>
    </Modal>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, nextTick } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRouter } from 'vue-router';
import { 
  ClipboardDocumentCheckIcon,
  ArrowPathIcon,
  UserIcon,
  AcademicCapIcon,
  CheckCircleIcon,
  XCircleIcon,
  EyeIcon,
  CurrencyDollarIcon,
  ClockIcon,
  CalendarIcon,
  FunnelIcon,
  MagnifyingGlassIcon,
  KeyIcon,
  BookOpenIcon,
  DocumentTextIcon,
  ExclamationTriangleIcon,
  ShieldCheckIcon
} from '@heroicons/vue/24/outline';
import ActionButton from '@/components/ActionButton.vue';
import EmptyState from '@/components/EmptyState.vue';
import TableSkeleton from '@/components/TableSkeleton.vue';
import StatsCard from '@/components/StatsCard.vue';
import StatsCardSkeleton from '@/components/StatsCardSkeleton.vue';
import Modal from '@/components/Modal.vue';
import DataTable from '@/components/DataTable.vue';
import api from '@/services/api';
import { useToast } from '@/composables/useToast';
import { toDayjs } from '@/utils/temporal';

const { t } = useI18n();
const router = useRouter();
const { pushToast } = useToast();

// Estado reativo
const loading = ref(false);
const statsLoading = ref(false);
const submitting = ref(false);
const applications = ref([]);
const certifications = ref([]);
const stats = ref({
  pendingApproval: 0,
  awaitingPayment: 0,
  paymentConfirmed: 0,
  completed: 0
});
const currentPage = ref(1);
const totalPages = ref(0);
const totalElements = ref(0);
const pageSize = ref(10);

// Filtros
const filters = ref({
  status: '',
  certificationId: '',
  applicationType: '',
  paymentStatus: ''
});

// Modais
const showApprovalModal = ref(false);
const showRejectionModal = ref(false);
const showGrantAccessModal = ref(false);
const selectedApplication = ref(null);
const approvalComments = ref('');
const rejectionReason = ref('');
const grantAccessComments = ref('');



// Definição das colunas da tabela
const applicationsColumns = computed(() => [
  { key: 'code', label: t('admin.examApplications.table.code', 'Code'), sortable: false },
  { key: 'candidate', label: t('admin.examApplications.table.candidate', 'Candidate'), sortable: false },
  { key: 'certification', label: t('admin.examApplications.table.certification', 'Certification'), sortable: false },
  { key: 'type', label: t('admin.examApplications.table.type', 'Type'), sortable: false },
  { key: 'price', label: t('admin.examApplications.table.price', 'Price'), sortable: false },
  { key: 'status', label: t('admin.examApplications.table.status', 'Status'), sortable: false },
  { key: 'payment', label: t('admin.examApplications.table.payment', 'Payment'), sortable: false },
  { key: 'applied', label: t('admin.examApplications.table.applied', 'Applied'), sortable: false },
  { key: 'actions', label: t('admin.examApplications.table.actions', 'Actions'), sortable: false }
]);



// Funções de utilidade
function getUserInitials(fullName) {
  if (!fullName) return '??';
  const names = fullName.trim().split(' ');
  if (names.length === 1) {
    return names[0].substring(0, 2).toUpperCase();
  }
  return (names[0][0] + names[names.length - 1][0]).toUpperCase();
}

function viewApplication(application) {
  // Navegar para a página de detalhes da candidatura
  router.push(`/admin/applications/${application.id}`);
}

function scheduleExam(application) {
  // Implementar modal/página de agendamento
  pushToast(t('admin.examApplications.actions.scheduleComingSoon', 'Exam scheduling coming soon'), 'info');
}

function addNotes(application) {
  // Implementar modal de notas
  pushToast(t('admin.examApplications.actions.notesComingSoon', 'Notes feature coming soon'), 'info');
}

function viewHistory(application) {
  // Implementar modal/página de histórico
  pushToast(t('admin.examApplications.actions.historyComingSoon', 'History view coming soon'), 'info');
}

function cancelApplication(application) {
  // Implementar modal de cancelamento
  pushToast(t('admin.examApplications.actions.cancelComingSoon', 'Cancel feature coming soon'), 'info');
}

function handlePaginationUpdate(pagination) {
  currentPage.value = pagination.page;
  pageSize.value = pagination.size;
  loadApplications();
}

function handlePageChange(page) {
  currentPage.value = page;
  loadApplications();
}

// Métodos
async function loadApplications() {
  try {
    loading.value = true;
    
    const searchRequest = {
      page: currentPage.value - 1,
      size: pageSize.value
    };
    
    // Adiciona todos os filtros disponíveis
    if (filters.value.status && filters.value.status !== '') {
      searchRequest.status = filters.value.status;
    }
    
    if (filters.value.certificationId && filters.value.certificationId !== '') {
      searchRequest.certificationId = filters.value.certificationId;
    }
    
    if (filters.value.applicationType && filters.value.applicationType !== '') {
      searchRequest.applicationType = filters.value.applicationType;
    }
    
    if (filters.value.paymentStatus && filters.value.paymentStatus !== '') {
      searchRequest.paymentStatus = filters.value.paymentStatus;
    }
    
    const response = await api.searchExamApplications(searchRequest);
    
    applications.value = response.content || [];
    currentPage.value = Math.max(1, (response.pageNumber || 0) + 1);
    totalPages.value = Math.max(0, response.totalPages || 0);
    totalElements.value = Math.max(0, response.totalElements || 0);
    
  } catch (error) {
    console.error('Failed to load applications:', error);
    pushToast(t('admin.examApplications.loadError', 'Failed to load applications'), 'error');
  } finally {
    loading.value = false;
  }
}

async function loadCertifications() {
  try {
    const response = await api.getCertifications({ size: 100 });
    certifications.value = response.content || response.items || [];
  } catch (error) {
    console.error('Failed to load certifications:', error);
  }
}

async function loadStats() {
  try {
    statsLoading.value = true;
    
    // Carrega estatísticas de status diferentes em paralelo
    const [pending, awaiting, confirmed, completed] = await Promise.all([
      api.searchExamApplications({ page: 0, size: 1, status: 'PENDING_APPROVAL' }),
      api.searchExamApplications({ page: 0, size: 1, status: 'AWAITING_PAYMENT' }),
      api.searchExamApplications({ page: 0, size: 1, status: 'PAYMENT_CONFIRMED' }),
      api.searchExamApplications({ page: 0, size: 1, status: 'COMPLETED' })
    ]);
    
    stats.value = {
      pendingApproval: pending.totalElements || 0,
      awaitingPayment: awaiting.totalElements || 0,
      paymentConfirmed: confirmed.totalElements || 0,
      completed: completed.totalElements || 0
    };
    
  } catch (error) {
    console.error('Failed to load stats:', error);
  } finally {
    statsLoading.value = false;
  }
}

async function searchApplications() {
  currentPage.value = 1;
  await loadApplications();
}

function clearFilters() {
  filters.value = {
    status: '',
    certificationId: '',
    applicationType: '',
    paymentStatus: ''
  };
  searchApplications();
}

async function refresh() {
  await Promise.all([
    loadApplications(),
    loadStats()
  ]);
}

function previousPage() {
  if (currentPage.value > 1) {
    currentPage.value--;
    loadApplications();
  }
}

function nextPage() {
  if (currentPage.value < totalPages.value) {
    currentPage.value++;
    loadApplications();
  }
}

// Funções de modal
function openApprovalModal(application) {
  selectedApplication.value = application;
  approvalComments.value = '';
  showApprovalModal.value = true;
}

function closeApprovalModal() {
  showApprovalModal.value = false;
  selectedApplication.value = null;
  approvalComments.value = '';
}

function openRejectionModal(application) {
  selectedApplication.value = application;
  rejectionReason.value = '';
  showRejectionModal.value = true;
}

function closeRejectionModal() {
  showRejectionModal.value = false;
  selectedApplication.value = null;
  rejectionReason.value = '';
}

function openGrantAccessModal(application) {
  selectedApplication.value = application;
  grantAccessComments.value = '';
  showGrantAccessModal.value = true;
}

function closeGrantAccessModal() {
  showGrantAccessModal.value = false;
  selectedApplication.value = null;
  grantAccessComments.value = '';
}

async function approveApplication() {
  if (!selectedApplication.value) return;
  
  try {
    submitting.value = true;
    
    await api.approveExamApplication(
      selectedApplication.value.id, 
      approvalComments.value || undefined
    );
    
    pushToast(t('admin.examApplications.approval.success', 'Application approved successfully'), 'success');
    closeApprovalModal();
    await Promise.all([
      loadApplications(),
      loadStats()
    ]);
    
  } catch (error) {
    console.error('Failed to approve application:', error);
    pushToast(t('admin.examApplications.approval.error', 'Failed to approve application'), 'error');
  } finally {
    submitting.value = false;
  }
}

async function rejectApplication() {
  if (!selectedApplication.value || !rejectionReason.value?.trim()) return;
  
  try {
    submitting.value = true;
    
    await api.rejectExamApplication(
      selectedApplication.value.id,
      rejectionReason.value.trim()
    );
    
    pushToast(t('admin.examApplications.rejection.success', 'Application rejected successfully'), 'success');
    closeRejectionModal();
    await Promise.all([
      loadApplications(),
      loadStats()
    ]);
    
  } catch (error) {
    console.error('Failed to reject application:', error);
    pushToast(t('admin.examApplications.rejection.error', 'Failed to reject application'), 'error');
  } finally {
    submitting.value = false;
  }
}

async function grantAccess() {
  if (!selectedApplication.value) return;
  
  try {
    submitting.value = true;
    
    await api.grantAccessExamApplication(
      selectedApplication.value.id,
      grantAccessComments.value || undefined
    );
    
    pushToast(t('admin.examApplications.grantAccess.success', 'Access granted successfully'), 'success');
    closeGrantAccessModal();
    await Promise.all([
      loadApplications(),
      loadStats()
    ]);
    
  } catch (error) {
    console.error('Failed to grant access:', error);
    pushToast(t('admin.examApplications.grantAccess.error', 'Failed to grant access'), 'error');
  } finally {
    submitting.value = false;
  }
}

// Funções utilitárias
function getStatusIcon(status) {
  const icons = {
    'PENDING_APPROVAL': ClockIcon,
    'APPROVED': CheckCircleIcon,
    'AWAITING_PAYMENT': CurrencyDollarIcon,
    'PAYMENT_CONFIRMED': CheckCircleIcon,
    'REJECTED': XCircleIcon,
    'ASSIGNED': AcademicCapIcon,
    'COMPLETED': ShieldCheckIcon,
    'EXPIRED': ExclamationTriangleIcon,
    'CANCELLED': XCircleIcon
  };
  return icons[status] || ClockIcon;
}

function getStatusColor(status) {
  const colors = {
    'PENDING_APPROVAL': 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/20 dark:text-yellow-400',
    'APPROVED': 'bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400',
    'AWAITING_PAYMENT': 'bg-orange-100 text-orange-800 dark:bg-orange-900/20 dark:text-orange-400',
    'PAYMENT_CONFIRMED': 'bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400',
    'REJECTED': 'bg-red-100 text-red-800 dark:bg-red-900/20 dark:text-red-400',
    'ASSIGNED': 'bg-purple-100 text-purple-800 dark:bg-purple-900/20 dark:text-purple-400',
    'COMPLETED': 'bg-emerald-100 text-emerald-800 dark:bg-emerald-900/20 dark:text-emerald-400',
    'EXPIRED': 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400',
    'CANCELLED': 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400'
  };
  return colors[status] || 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400';
}

function getStatusLabel(status) {
  const labels = {
    'PENDING_APPROVAL': t('admin.examApplications.status.pending', 'Pending'),
    'APPROVED': t('admin.examApplications.status.approved', 'Approved'),
    'AWAITING_PAYMENT': t('admin.examApplications.status.awaitingPayment', 'Awaiting Payment'),
    'PAYMENT_CONFIRMED': t('admin.examApplications.status.paymentConfirmed', 'Payment Confirmed'),
    'REJECTED': t('admin.examApplications.status.rejected', 'Rejected'),
    'ASSIGNED': t('admin.examApplications.status.assigned', 'Assigned'),
    'COMPLETED': t('admin.examApplications.status.completed', 'Completed'),
    'EXPIRED': t('admin.examApplications.status.expired', 'Expired'),
    'CANCELLED': t('admin.examApplications.status.cancelled', 'Cancelled')
  };
  return labels[status] || status;
}

function getApplicationTypeColor(type) {
  const colors = {
    'EXAM_WITH_TRAINING': 'bg-purple-100 text-purple-800 dark:bg-purple-900/20 dark:text-purple-400',
    'EXAM_ONLY': 'bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400'
  };
  return colors[type] || 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400';
}

function getApplicationTypeLabel(type) {
  const labels = {
    'EXAM_WITH_TRAINING': t('admin.examApplications.applicationType.courseExam', 'Course + Exam'),
    'EXAM_ONLY': t('admin.examApplications.applicationType.examOnly', 'Exam Only')
  };
  return labels[type] || type;
}

function getPaymentStatusColor(status) {
  const colors = {
    'PENDING': 'bg-yellow-100 text-yellow-800 dark:bg-yellow-900/20 dark:text-yellow-400',
    'PAID': 'bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400',
    'CONFIRMED': 'bg-green-100 text-green-800 dark:bg-green-900/20 dark:text-green-400',
    'FAILED': 'bg-red-100 text-red-800 dark:bg-red-900/20 dark:text-red-400',
    'REFUNDED': 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400',
    'WAIVED': 'bg-blue-100 text-blue-800 dark:bg-blue-900/20 dark:text-blue-400',
    'NOT_REQUIRED': 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400'
  };
  return colors[status] || 'bg-gray-100 text-gray-800 dark:bg-gray-900/20 dark:text-gray-400';
}

function getPaymentStatusLabel(status) {
  const labels = {
    'PENDING': t('admin.examApplications.paymentStatus.pending', 'Pending'),
    'PAID': t('admin.examApplications.paymentStatus.paid', 'Paid'),
    'CONFIRMED': t('admin.examApplications.paymentStatus.confirmed', 'Confirmed'),
    'FAILED': t('admin.examApplications.paymentStatus.failed', 'Failed'),
    'REFUNDED': t('admin.examApplications.paymentStatus.refunded', 'Refunded'),
    'WAIVED': t('admin.examApplications.paymentStatus.waived', 'Waived'),
    'NOT_REQUIRED': t('admin.examApplications.paymentStatus.notRequired', 'Not Required')
  };
  return labels[status] || status;
}

const applicationDateFormatter = new Intl.DateTimeFormat('pt-PT', {
  year: 'numeric',
  month: 'short',
  day: 'numeric'
});

function formatDate(dateString) {
  if (!dateString) return '-';
  const parsed = toDayjs(dateString);
  if (!parsed) {
    return '-';
  }
  return applicationDateFormatter.format(parsed.toDate());
}

function formatPrice(price) {
  if (!price && price !== 0) return '-';
  return new Intl.NumberFormat('en-US', {
    style: 'currency',
    currency: 'USD'
  }).format(price);
}

// Lifecycle
onMounted(async () => {
  await Promise.all([
    loadApplications(),
    loadCertifications(),
    loadStats()
  ]);
});
</script>
