<template>
  <div class="max-w-7xl mx-auto px-6 py-10 space-y-8">
    <div class="flex flex-col md:flex-row md:items-center justify-between gap-6">
      <div>
        <h1 class="text-3xl font-bold text-gray-900 dark:text-white flex items-center gap-3">
          <BuildingOffice2Icon class="w-8 h-8 text-brand-primary" />
          {{ t('admin.partners.title', 'Partners') }}
        </h1>
        <p class="mt-2 text-gray-600 dark:text-gray-400">{{ t('admin.partners.subtitle', 'Manage all partner organizations') }}</p>
      </div>
      <div class="flex items-center gap-3 flex-wrap">
        <ActionButton
          :text="t('common.refresh', 'Refresh')"
          variant="ghost"
          size="sm"
          :left-icon="ArrowPathIcon"
          :loading="loading"
          @click="refreshData"
        />
      </div>
    </div>

    <section class="card p-6 space-y-6">
      <header class="space-y-1">
        <h2 class="text-lg font-semibold text-gray-900 dark:text-white">
          {{ t('admin.partners.table.title', 'Partner applications') }}
        </h2>
        <p class="text-sm text-gray-500 dark:text-gray-400">
          {{ t('admin.partners.table.subtitle', 'Review and manage incoming partnership requests from organizations worldwide.') }}
        </p>
      </header>

      <DataTable
        :data="partners"
        :columns="tableColumns"
        :loading="loading"
        :sortable="true"
        :row-clickable="true"
        :empty-title="t('admin.partners.empty.title', 'No partners found')"
        :empty-text="t('admin.partners.empty.description', 'There are no partner applications yet')"
        @row-click="viewPartnerDetails"
      >
        <template #cell-legalOrganizationName="{ row }">
          <div class="flex items-center gap-3">
            <div class="flex h-10 w-10 items-center justify-center rounded-full bg-blue-100 text-blue-700 dark:bg-blue-900/40 dark:text-blue-200">
              <BuildingOffice2Icon class="h-5 w-5" />
            </div>
            <div class="min-w-0">
              <p class="font-medium text-gray-900 dark:text-white truncate">
                {{ row.legalOrganizationName }}
              </p>
              <p v-if="row.tradingName" class="text-xs text-gray-500 dark:text-gray-400 truncate">
                {{ row.tradingName }}
              </p>
            </div>
          </div>
        </template>

        <template #cell-partnershipCategory="{ value }">
          <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-blue-100 text-blue-800 dark:bg-blue-900 dark:text-blue-200">
            {{ getCategoryLabel(value) }}
          </span>
        </template>

        <template #cell-primaryContactName="{ row }">
          <div class="flex flex-col text-sm">
            <span class="font-medium text-gray-900 dark:text-white">{{ row.primaryContactName || '-' }}</span>
            <span v-if="row.primaryContactEmail" class="text-xs text-gray-500 dark:text-gray-400 truncate">
              {{ row.primaryContactEmail }}
            </span>
          </div>
        </template>

        <template #cell-submittedAt="{ value }">
          <div class="text-sm text-gray-700 dark:text-gray-300">
            {{ formatDate(value) }}
          </div>
        </template>

        <template #cell-actions="{ row }">
          <ActionButton
            :text="t('common.view', 'View')"
            variant="primary"
            size="sm"
            @click.stop="viewPartnerDetails(row.id)"
          />
        </template>

        <template #empty>
          <div class="py-16">
            <EmptyState
              icon="users"
              :title="t('admin.partners.empty.title', 'No partners found')"
              :description="t('admin.partners.empty.description', 'There are no partner applications yet')"
            />
          </div>
        </template>
      </DataTable>
    </section>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { ArrowPathIcon, BuildingOffice2Icon } from '@heroicons/vue/24/outline';
import ActionButton from '../../components/ActionButton.vue';
import DataTable from '../../components/DataTable.vue';
import EmptyState from '../../components/EmptyState.vue';
import { useUiStore } from '../../stores/ui';
import api from '../../services/api';
import { toDayjs } from '@/utils/temporal';

const { t } = useI18n();
const router = useRouter();
const uiStore = useUiStore();

const partners = ref([]);
const loading = ref(false);

const tableColumns = computed(() => [
  {
    key: 'legalOrganizationName',
    label: t('admin.partners.table.organization', 'Organization'),
    sortable: true,
    width: '28%'
  },
  {
    key: 'partnershipCategory',
    label: t('admin.partners.table.category', 'Category'),
    sortable: true,
    width: '16%'
  },
  {
    key: 'countryOfRegistration',
    label: t('admin.partners.table.country', 'Country'),
    sortable: true,
    width: '18%'
  },
  {
    key: 'primaryContactName',
    label: t('admin.partners.table.contact', 'Primary Contact'),
    sortable: true,
    width: '20%'
  },
  {
    key: 'submittedAt',
    label: t('admin.partners.table.submitted', 'Submitted'),
    sortable: true,
    width: '18%'
  },
  {
    key: 'actions',
    label: '',
    align: 'right',
    width: '10%'
  }
]);

const categoryLabels = {
  ACCREDITED_TRAINING_AND_EXAM_PARTNER: 'Training & Exam Partner',
  ACADEMIC_PARTNER: 'Academic Partner',
  CORPORATE_PARTNER: 'Corporate Partner',
  GOVERNMENT_PARTNER: 'Government Partner'
};

const getCategoryLabel = (category) => {
  return categoryLabels[category] || category;
};

const formatDate = (dateString) => {
  if (!dateString) return '-';
  const normalized = typeof dateString === 'string'
    ? dateString.replace(/(\.\d{3})\d+(Z|[+\-]\d{2}:?\d{2})$/, '$1$2')
    : dateString;
  const parsed = toDayjs(normalized);
  if (!parsed) {
    return '-';
  }
  return partnerDateFormatter.format(parsed.toDate());
};

const partnerDateFormatter = new Intl.DateTimeFormat(undefined, {
  year: 'numeric',
  month: 'short',
  day: 'numeric'
});

const loadPartners = async () => {
  loading.value = true;
  try {
    const response = await api.adminListPartners();
    partners.value = response || [];
  } catch (error) {
    console.error('Failed to load partners:', error);
    uiStore.pushToast(
      t('admin.partners.error.load', 'Could not load partner applications'),
      'error'
    );
  } finally {
    loading.value = false;
  }
};

const refreshData = async () => {
  await loadPartners();
};

const viewPartnerDetails = (partnerId) => {
  router.push({ name: 'admin-partner-detail', params: { id: partnerId } });
};

onMounted(() => {
  loadPartners();
});
</script>

<style scoped>
table {
  border-collapse: collapse;
}
</style>
