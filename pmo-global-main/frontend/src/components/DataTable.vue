<template>
  <div class="data-table" :class="containerClasses">
    <!-- Header Section -->
    <div v-if="title || $slots.header || searchable || $slots.actions" class="data-table-header">
      <div class="data-table-header-left">
        <h3 v-if="title" class="data-table-title">{{ title }}</h3>
        <p v-if="description" class="data-table-description">{{ description }}</p>
        <slot name="header" />
      </div>
      
      <div class="data-table-header-right">
        <!-- Search -->
        <div v-if="searchable" class="data-table-search">
          <div class="relative">
            <svg class="data-table-search-icon" fill="none" stroke="currentColor" viewBox="0 0 24 24">
              <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
            </svg>
            <input
              v-model="searchQuery"
              type="text"
              :placeholder="searchPlaceholder"
              class="data-table-search-input"
            />
            <button
              v-if="searchQuery"
              @click="clearSearch"
              class="data-table-search-clear"
            >
              <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" />
              </svg>
            </button>
          </div>
        </div>
        
        <!-- Actions Slot -->
        <div v-if="$slots.actions" class="data-table-actions">
          <slot name="actions" />
        </div>
      </div>
    </div>

    <!-- Filters Section -->
    <div v-if="$slots.filters" class="data-table-filters">
      <slot name="filters" />
    </div>

    <!-- Table Container -->
    <div class="data-table-container" :class="{ 'data-table-loading': loading }">
      <!-- Loading Overlay -->
      <div v-if="loading" class="data-table-loading-overlay">
        <div class="data-table-spinner">
          <div class="data-table-spinner-ring"></div>
        </div>
        <p class="data-table-loading-text">{{ loadingText }}</p>
      </div>

      <!-- Table -->
      <div class="data-table-wrapper">
        <table class="data-table-table">
          <!-- Table Header -->
          <thead class="data-table-thead">
            <tr>
              <!-- Select All Checkbox -->
              <th v-if="selectable" class="data-table-th data-table-th-select">
                <label class="data-table-checkbox-container">
                  <input
                    type="checkbox"
                    :checked="isAllSelected"
                    :indeterminate.prop="isIndeterminate"
                    @change="toggleSelectAll"
                    class="data-table-checkbox"
                  />
                  <span class="data-table-checkbox-mark"></span>
                </label>
              </th>
              
              <!-- Column Headers -->
              <th
                v-for="column in visibleColumns"
                :key="column.key"
                class="data-table-th"
                :class="[
                  column.align ? `text-${column.align}` : 'text-left',
                  column.sortable ? 'data-table-th-sortable' : '',
                  column.width ? '' : 'data-table-th-auto'
                ]"
                :style="column.width ? { width: column.width } : {}"
                @click="column.sortable ? sort(column.key) : null"
              >
                <div class="data-table-th-content">
                  <span>{{ column.label }}</span>
                  <div v-if="column.sortable" class="data-table-sort-icons">
                    <svg 
                      class="data-table-sort-icon"
                      :class="{
                        'data-table-sort-active': sortKey === column.key && sortOrder === 'asc'
                      }"
                      fill="none" stroke="currentColor" viewBox="0 0 24 24"
                    >
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 15l7-7 7 7" />
                    </svg>
                    <svg 
                      class="data-table-sort-icon"
                      :class="{
                        'data-table-sort-active': sortKey === column.key && sortOrder === 'desc'
                      }"
                      fill="none" stroke="currentColor" viewBox="0 0 24 24"
                    >
                      <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
                    </svg>
                  </div>
                </div>
              </th>
            </tr>
          </thead>

          <!-- Table Body -->
          <tbody class="data-table-tbody">
            <!-- Empty State -->
            <tr v-if="!loading && processedData.length === 0" class="data-table-empty">
              <td :colspan="visibleColumns.length + (selectable ? 1 : 0)" class="data-table-empty-cell">
                <div class="data-table-empty-content">
                  <slot name="empty">
                    <div class="data-table-empty-icon">
                      <svg fill="none" stroke="currentColor" viewBox="0 0 24 24" class="w-12 h-12">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1" d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4" />
                      </svg>
                    </div>
                    <h4 class="data-table-empty-title">{{ emptyTitle }}</h4>
                    <p class="data-table-empty-text">{{ emptyText }}</p>
                  </slot>
                </div>
              </td>
            </tr>

            <!-- Data Rows -->
            <tr
              v-for="(row, index) in processedData"
              :key="getRowKey(row, index)"
              class="data-table-row"
              :class="{
                'data-table-row-selected': isRowSelected(row),
                'data-table-row-clickable': rowClickable
              }"
              @click="handleRowClick(row, index)"
            >
              <!-- Select Checkbox -->
              <td v-if="selectable" class="data-table-td data-table-td-select">
                <label class="data-table-checkbox-container">
                  <input
                    type="checkbox"
                    :checked="isRowSelected(row)"
                    @change="toggleRowSelection(row)"
                    @click.stop
                    class="data-table-checkbox"
                  />
                  <span class="data-table-checkbox-mark"></span>
                </label>
              </td>

              <!-- Data Cells -->
              <td
                v-for="column in visibleColumns"
                :key="column.key"
                class="data-table-td"
                :class="[
                  column.align ? `text-${column.align}` : 'text-left',
                  `data-table-td-${column.key}`
                ]"
              >
                <slot
                  :name="`cell-${column.key}`"
                  :row="row"
                  :value="getCellValue(row, column.key)"
                  :index="index"
                  :column="column"
                >
                  <span class="data-table-cell-content">
                    {{ formatCellValue(getCellValue(row, column.key), column, row) }}
                  </span>
                </slot>
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>

    <!-- Footer Section -->
    <div v-if="pagination || $slots.footer" class="data-table-footer">
      <!-- Results Info -->
      <div v-if="pagination" class="data-table-results">
        <span class="data-table-results-text">
          Showing {{ startItem }} to {{ endItem }} of {{ totalItems }} results
        </span>
      </div>

      <!-- Pagination -->
      <div v-if="pagination && totalPages > 1" class="data-table-pagination">
        <button
          @click="goToPage(currentPage - 1)"
          :disabled="currentPage <= 1"
          class="data-table-pagination-btn data-table-pagination-prev"
        >
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 19l-7-7 7-7" />
          </svg>
          Previous
        </button>

        <div class="data-table-pagination-numbers">
          <button
            v-for="page in visiblePages"
            :key="page"
            @click="goToPage(page)"
            class="data-table-pagination-btn data-table-pagination-number"
            :class="{ 'data-table-pagination-active': page === currentPage }"
          >
            {{ page }}
          </button>
        </div>

        <button
          @click="goToPage(currentPage + 1)"
          :disabled="currentPage >= totalPages"
          class="data-table-pagination-btn data-table-pagination-next"
        >
          Next
          <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 5l7 7-7 7" />
          </svg>
        </button>
      </div>

      <!-- Footer Slot -->
      <div v-if="$slots.footer" class="data-table-footer-slot">
        <slot name="footer" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch } from 'vue'

const props = defineProps({
  // Data
  data: { type: Array, default: () => [] },
  columns: { type: Array, required: true },
  
  // Table Config
  title: { type: String, default: '' },
  description: { type: String, default: '' },
  rowKey: { type: [String, Function], default: 'id' },
  
  // Features
  searchable: { type: Boolean, default: false },
  searchPlaceholder: { type: String, default: 'Search...' },
  sortable: { type: Boolean, default: true },
  selectable: { type: Boolean, default: false },
  rowClickable: { type: Boolean, default: false },
  
  // Pagination
  pagination: { type: Boolean, default: false },
  serverPagination: { type: Boolean, default: false },
  pageSize: { type: Number, default: 10 },
  currentPage: { type: Number, default: 1 },
  totalItems: { type: Number, default: 0 },
  
  // States
  loading: { type: Boolean, default: false },
  loadingText: { type: String, default: 'Loading...' },
  
  // Empty State
  emptyTitle: { type: String, default: 'No data found' },
  emptyText: { type: String, default: 'There are no items to display' },
  
  // Styling
  size: { type: String, default: 'md', validator: v => ['sm', 'md', 'lg'].includes(v) },
  striped: { type: Boolean, default: false },
  bordered: { type: Boolean, default: false },
  dense: { type: Boolean, default: false }
})

const emit = defineEmits([
  'row-click', 'selection-change', 'sort-change', 
  'page-change', 'search', 'update:currentPage'
])

// Internal State
const searchQuery = ref('')
const sortKey = ref('')
const sortOrder = ref('asc')
const selectedRows = ref(new Set())

// Computed Properties
const containerClasses = computed(() => [
  `data-table-${props.size}`,
  { 
    'data-table-striped': props.striped,
    'data-table-bordered': props.bordered,
    'data-table-dense': props.dense
  }
])

const visibleColumns = computed(() => 
  props.columns.filter(col => col.visible !== false)
)

const processedData = computed(() => {
  let data = [...props.data]
  
  // Search Filter
  if (searchQuery.value && props.searchable) {
    const query = searchQuery.value.toLowerCase()
    data = data.filter(row => 
      visibleColumns.value.some(col => 
        String(getCellValue(row, col.key)).toLowerCase().includes(query)
      )
    )
  }
  
  // Sorting
  if (sortKey.value && props.sortable) {
    data.sort((a, b) => {
      const aVal = getCellValue(a, sortKey.value)
      const bVal = getCellValue(b, sortKey.value)
      
      let result = 0
      if (aVal < bVal) result = -1
      if (aVal > bVal) result = 1
      
      return sortOrder.value === 'desc' ? -result : result
    })
  }
  
  // Pagination
  if (props.pagination && !props.serverPagination) {
    const start = (props.currentPage - 1) * props.pageSize
    const end = start + props.pageSize
    data = data.slice(start, end)
  }
  
  return data
})

const totalPages = computed(() => {
  const total = props.totalItems || props.data.length || 0;
  const size = props.pageSize || 10;
  return Math.ceil(total / size);
})

const startItem = computed(() => {
  const current = props.currentPage || 1;
  const size = props.pageSize || 10;
  const total = props.totalItems || props.data.length || 0;
  return Math.min((current - 1) * size + 1, total);
})

const endItem = computed(() => {
  const current = props.currentPage || 1;
  const size = props.pageSize || 10;
  const total = props.totalItems || props.data.length || 0;
  return Math.min(current * size, total);
})

const visiblePages = computed(() => {
  const pages = []
  const total = totalPages.value
  const current = props.currentPage
  
  // Show up to 7 pages
  let start = Math.max(1, current - 3)
  let end = Math.min(total, current + 3)
  
  // Adjust if we're near the beginning or end
  if (end - start < 6) {
    if (start === 1) {
      end = Math.min(total, start + 6)
    } else if (end === total) {
      start = Math.max(1, end - 6)
    }
  }
  
  for (let i = start; i <= end; i++) {
    pages.push(i)
  }
  
  return pages
})

// Selection Logic
const isAllSelected = computed(() => 
  processedData.value.length > 0 && 
  processedData.value.every(row => selectedRows.value.has(getRowKey(row)))
)

const isIndeterminate = computed(() => 
  selectedRows.value.size > 0 && !isAllSelected.value
)

// Methods
function getCellValue(row, key) {
  return key.includes('.') 
    ? key.split('.').reduce((obj, prop) => obj?.[prop], row)
    : row[key]
}

function formatCellValue(value, column, row) {
  if (column.formatter && typeof column.formatter === 'function') {
    try {
      return column.formatter(value, row)
    } catch (error) {
      console.error('Error formatting cell value:', error, { column: column.key, value, row })
      return value !== null && value !== undefined ? String(value) : '-'
    }
  }
  
  if (value === null || value === undefined) return '-'
  if (typeof value === 'boolean') return value ? 'Yes' : 'No'
  
  return String(value)
}

function getRowKey(row, index) {
  if (typeof props.rowKey === 'function') {
    return props.rowKey(row, index)
  }
  return row[props.rowKey] ?? index
}

function sort(key) {
  if (sortKey.value === key) {
    sortOrder.value = sortOrder.value === 'asc' ? 'desc' : 'asc'
  } else {
    sortKey.value = key
    sortOrder.value = 'asc'
  }
  
  emit('sort-change', { key: sortKey.value, order: sortOrder.value })
}

function isRowSelected(row) {
  return selectedRows.value.has(getRowKey(row))
}

function toggleRowSelection(row) {
  const key = getRowKey(row)
  if (selectedRows.value.has(key)) {
    selectedRows.value.delete(key)
  } else {
    selectedRows.value.add(key)
  }
  
  emit('selection-change', Array.from(selectedRows.value))
}

function toggleSelectAll() {
  if (isAllSelected.value) {
    processedData.value.forEach(row => {
      selectedRows.value.delete(getRowKey(row))
    })
  } else {
    processedData.value.forEach(row => {
      selectedRows.value.add(getRowKey(row))
    })
  }
  
  emit('selection-change', Array.from(selectedRows.value))
}

function handleRowClick(row, index) {
  if (props.rowClickable) {
    emit('row-click', row, index)
  }
}

function goToPage(page) {
  if (page >= 1 && page <= totalPages.value) {
    emit('update:currentPage', page)
    emit('page-change', page)
  }
}

function clearSearch() {
  searchQuery.value = ''
}

// Watchers
watch(searchQuery, (newValue) => {
  emit('search', newValue)
})
</script>

<style scoped>
/* Base Container */
.data-table {
  @apply bg-white dark:bg-gray-800 rounded-2xl border border-gray-200/70 dark:border-gray-700/50 
         shadow-soft overflow-hidden;
}

/* Header */
.data-table-header {
  @apply flex items-start justify-between gap-4 p-6 border-b border-gray-200 dark:border-gray-700;
}

.data-table-header-left {
  @apply flex-1;
}

.data-table-header-right {
  @apply flex items-center gap-3;
}

.data-table-title {
  @apply text-lg font-semibold text-gray-900 dark:text-white;
}

.data-table-description {
  @apply text-sm text-gray-600 dark:text-gray-400 mt-1;
}

/* Search */
.data-table-search {
  @apply relative;
}

.data-table-search-input {
  @apply pl-10 pr-10 w-64 px-3 py-2 border border-gray-300 dark:border-gray-600 
         rounded-md bg-white dark:bg-gray-700 text-gray-900 dark:text-white
         focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent;
}

.data-table-search-icon {
  @apply absolute left-3 top-1/2 -translate-y-1/2 w-4 h-4 text-gray-400;
}

.data-table-search-clear {
  @apply absolute right-3 top-1/2 -translate-y-1/2 text-gray-400 hover:text-gray-600 
         dark:hover:text-gray-300 transition-colors;
}

/* Filters */
.data-table-filters {
  @apply p-4 bg-gray-50 dark:bg-gray-700/50 border-b border-gray-200 dark:border-gray-700;
}

/* Actions */
.data-table-actions {
  @apply flex items-center gap-2;
}

/* Table Container */
.data-table-container {
  @apply relative;
}

.data-table-loading {
  @apply pointer-events-none;
}

.data-table-loading-overlay {
  @apply absolute inset-0 bg-white/80 dark:bg-gray-800/80 backdrop-blur-sm z-10 
         flex flex-col items-center justify-center py-8;
}

.data-table-spinner {
  @apply relative w-8 h-8 mb-4;
}

.data-table-spinner-ring {
  @apply w-8 h-8 border-2 border-gray-300 border-t-brand-primary rounded-full animate-spin;
}

.data-table-loading-text {
  @apply text-sm text-gray-600 dark:text-gray-400;
}

/* Table */
.data-table-wrapper {
  @apply overflow-x-auto;
}

.data-table-table {
  @apply w-full;
}

.data-table-thead {
  @apply bg-gray-50 dark:bg-gray-700/50;
}

.data-table-th {
  @apply px-6 py-4 text-left text-xs font-medium text-gray-500 dark:text-gray-400 
         uppercase tracking-wider border-b border-gray-200 dark:border-gray-700;
}

.data-table-th-sortable {
  @apply cursor-pointer hover:bg-gray-100 dark:hover:bg-gray-700 transition-colors;
}

.data-table-th-select {
  @apply w-12 px-6;
}

.data-table-th-content {
  @apply flex items-center justify-between;
}

.data-table-sort-icons {
  @apply flex flex-col ml-2;
}

.data-table-sort-icon {
  @apply w-3 h-3 text-gray-400 transition-colors;
}

.data-table-sort-active {
  @apply text-brand-primary;
}

/* Table Body */
.data-table-tbody {
  @apply bg-white dark:bg-gray-800 divide-y divide-gray-200 dark:divide-gray-700;
}

.data-table-row {
  @apply transition-colors;
}
.data-table-row-clickable:hover {
  @apply bg-gray-50 dark:bg-gray-700/50;
}

.data-table-row-selected {
  @apply bg-purple-50 dark:bg-purple-900/20;
}

.data-table-row-clickable {
  @apply cursor-pointer;
}

.data-table-td {
  @apply px-6 py-4 whitespace-nowrap text-sm text-gray-900 dark:text-gray-100;
}

.data-table-td-select {
  @apply w-12;
}

/* Checkbox */
.data-table-checkbox-container {
  @apply relative flex items-center cursor-pointer;
}

.data-table-checkbox {
  @apply sr-only;
}

.data-table-checkbox-mark {
  @apply w-4 h-4 border border-gray-300 dark:border-gray-600 rounded 
         bg-white dark:bg-gray-700 transition-all duration-200
         flex items-center justify-center;
}

.data-table-checkbox:checked + .data-table-checkbox-mark {
  @apply bg-brand-primary border-brand-primary;
}

.data-table-checkbox:checked + .data-table-checkbox-mark::after {
  content: '';
  @apply w-2 h-2 bg-white rounded-sm;
}

/* Empty State */
.data-table-empty-cell {
  @apply px-6 py-12 text-center;
}

.data-table-empty-content {
  @apply flex flex-col items-center justify-center;
}

.data-table-empty-icon {
  @apply text-gray-300 dark:text-gray-600 mb-4;
}

.data-table-empty-title {
  @apply text-lg font-medium text-gray-900 dark:text-white mb-2;
}

.data-table-empty-text {
  @apply text-gray-500 dark:text-gray-400;
}

/* Footer */
.data-table-footer {
  @apply flex items-center justify-between gap-4 px-6 py-4 border-t border-gray-200 dark:border-gray-700
         bg-gray-50 dark:bg-gray-700/50;
}

.data-table-results-text {
  @apply text-sm text-gray-700 dark:text-gray-300;
}

/* Pagination */
.data-table-pagination {
  @apply flex items-center gap-2;
}

.data-table-pagination-btn {
  @apply px-3 py-2 text-sm font-medium text-gray-700 dark:text-gray-200 
         bg-white dark:bg-gray-800 border border-gray-300 dark:border-gray-600
         rounded-md hover:bg-gray-50 dark:hover:bg-gray-700 
         disabled:opacity-50 disabled:cursor-not-allowed
         transition-colors;
}

.data-table-pagination-numbers {
  @apply flex items-center gap-1;
}

.data-table-pagination-number {
  @apply w-10 h-10 !p-0;
}

.data-table-pagination-active {
  @apply !bg-brand-primary !text-white;
}

/* Size Variants */
.data-table-sm .data-table-th,
.data-table-sm .data-table-td {
  @apply px-4 py-2 text-xs;
}

.data-table-lg .data-table-th,
.data-table-lg .data-table-td {
  @apply px-8 py-6 text-base;
}

/* Striped */
.data-table-striped .data-table-tbody .data-table-row:nth-child(even) {
  @apply bg-gray-50/50 dark:bg-gray-700/25;
}

/* Bordered */
.data-table-bordered .data-table-th,
.data-table-bordered .data-table-td {
  @apply border-r border-gray-200 dark:border-gray-700 last:border-r-0;
}

/* Dense */
.data-table-dense .data-table-th,
.data-table-dense .data-table-td {
  @apply py-2;
}
</style>