<template>
  <DataTable
    :data="rows"
    :columns="columns"
    :loading="loading"
    :pagination="true"
    :page-size="pagination.size"
    :current-page="pagination.page + 1"
    :total-items="pagination.total"
    :selectable="bulk"
    :empty-title="computedEmptyTitle"
    :empty-text="computedEmptyText"
    @update:pagination="handlePaginationUpdate"
    @row-click="row => $emit('row-click', row)"
    @selection-change="onSelectionChange"
    @sort-change="onSortChange"
  >
    <template v-if="loading" #empty>
      <div class="space-y-2 w-full">
        <div v-for="n in 8" :key="n" class="h-10 rounded-md bg-slate-200 animate-pulse"></div>
      </div>
    </template>
    <template #cell-code="{ row }">
      <div class="flex items-center gap-3">
        <div class="w-10 h-10 bg-gradient-to-br from-indigo-400 to-purple-500 rounded-lg flex items-center justify-center text-white text-sm font-bold">
          {{ getInitials(row.code) }}
        </div>
        <div>
          <div class="font-medium text-slate-900">{{ row.code }}</div>
        </div>
      </div>
    </template>
    <template #cell-title="{ row }">
      <div>
        <div class="font-medium text-slate-900">{{ row.title }}</div>
        <div class="text-xs text-slate-500 truncate max-w-xs">{{ row.description || '—' }}</div>
        <div class="flex items-center gap-2 mt-1">
          <span v-if="row.featured" class="inline-flex items-center gap-1 px-2 py-0.5 rounded-full text-[10px] font-semibold bg-purple-100 text-purple-700">
            <SparklesIcon class="w-3.5 h-3.5" />
            {{ t('admin.certifications.table.badges.featured', 'Featured') }}
          </span>
          <span v-if="!row.publiclyVisible" class="inline-flex items-center gap-1 px-2 py-0.5 rounded-full text-[10px] font-semibold bg-slate-200 text-slate-700">
            <EyeSlashIcon class="w-3.5 h-3.5" />
            {{ t('admin.certifications.table.badges.hidden', 'Hidden') }}
          </span>
        </div>
      </div>
    </template>
    <template #cell-level="{ row }">
      <span :class="levelClass(row.level)">
        <component :is="levelIcon(row.level)" class="w-4 h-4 mr-1" />
        {{ row.level ? t(`level.${row.level}`) : t('common.notSpecified') }}
      </span>
    </template>
    <template #cell-status="{ row }">
      <span :class="statusClass(row.active)">
        {{ row.active ? t('common.active') : t('common.inactive') }}
      </span>
    </template>
    <template #cell-passingScore="{ row }">
      <div class="flex items-center gap-2 w-40">
        <div class="w-full bg-slate-200 rounded-full h-2">
          <div class="bg-gradient-to-r from-green-400 to-blue-500 h-2 rounded-full" :style="{ width: Math.min(formatPassingScore(row.passingScore), 100) + '%' }" />
        </div>
        <span class="text-sm font-medium">{{ formatPassingScore(row.passingScore) }}%</span>
      </div>
    </template>
    <template #cell-actions="{ row }">
      <div class="flex justify-end">
        <button
          type="button"
          class="inline-flex h-9 w-9 items-center justify-center rounded-lg border border-slate-200 bg-white text-slate-600 shadow-sm hover:bg-slate-50 focus:outline-none focus:ring-2 focus:ring-brand-primary/50"
          :aria-label="t('common.actions', 'Actions')"
          @click.stop="toggleMenu(row, $event)">
          <EllipsisVerticalIcon class="w-5 h-5" />
        </button>
      </div>
      <Teleport to="body">
        <transition
          enter-active-class="transition ease-out duration-100"
          enter-from-class="transform opacity-0 scale-95"
          enter-to-class="transform opacity-100 scale-100"
          leave-active-class="transition ease-in duration-75"
          leave-from-class="transform opacity-100 scale-100"
          leave-to-class="transform opacity-0 scale-95"
        >
          <div
            v-if="openMenuId === row.id"
            :ref="setMenuRef"
            class="z-[60] w-64 rounded-xl border border-slate-200 bg-white p-2 shadow-2xl ring-1 ring-black/5"
            :class="menuPlacementClass"
            :style="menuInlineStyle"
            @click.stop
          >
            <div class="flex flex-col gap-1">
              <button
                type="button"
                class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-slate-600 transition-colors hover:bg-slate-100"
                @click="emitAction('view', row)"
              >
                <EyeIcon class="w-4 h-4" />
                {{ t('common.view') }}
              </button>
              <button
                type="button"
                class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-slate-600 transition-colors hover:bg-slate-100"
                @click="emitAction('edit', row)"
              >
                <PencilSquareIcon class="w-4 h-4" />
                {{ t('common.edit') }}
              </button>
              <div class="my-1 h-px bg-slate-200"></div>
              <button
                type="button"
                class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium transition-colors hover:bg-slate-100"
                :class="row.active ? 'text-green-600 hover:text-green-700' : 'text-slate-600 hover:text-slate-700'"
                @click="emitAction('toggle-active', row)"
              >
                <PowerIcon class="w-4 h-4" />
                {{ row.active ? t('common.deactivate', 'Deactivate') : t('common.activate', 'Activate') }}
              </button>
              <button
                type="button"
                class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium transition-colors hover:bg-slate-100"
                :class="row.featured ? 'text-purple-600 hover:text-purple-700' : 'text-slate-600 hover:text-slate-700'"
                @click="emitAction('toggle-featured', row)"
              >
                <SparklesIcon class="w-4 h-4" />
                {{ row.featured ? t('admin.certifications.table.actions.unfeature', 'Remove highlight') : t('admin.certifications.table.actions.feature', 'Highlight') }}
              </button>
              <button
                type="button"
                class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium transition-colors hover:bg-slate-100"
                :class="row.publiclyVisible ? 'text-teal-600 hover:text-teal-700' : 'text-slate-600 hover:text-slate-700'"
                @click="emitAction('toggle-visible', row)"
              >
                <component :is="row.publiclyVisible ? EyeIcon : EyeSlashIcon" class="w-4 h-4" />
                {{ row.publiclyVisible ? t('admin.certifications.table.actions.hide', 'Hide') : t('admin.certifications.table.actions.show', 'Show') }}
              </button>
              <div class="my-1 h-px bg-slate-200"></div>
              <button
                type="button"
                class="inline-flex w-full items-center gap-2 rounded-lg px-3 py-2 text-sm font-medium text-red-600 transition-colors hover:bg-red-50"
                @click="emitAction('delete', row)"
              >
                <TrashIcon class="w-4 h-4" />
                {{ t('common.delete') }}
              </button>
            </div>
          </div>
        </transition>
      </Teleport>
    </template>
  </DataTable>
</template>
<script setup>
import { computed, ref, reactive, onMounted, onBeforeUnmount, nextTick } from 'vue'
import DataTable from '@/components/DataTable.vue'
import { TrophyIcon, SparklesIcon, RocketLaunchIcon, StarIcon, EyeIcon, EyeSlashIcon, PencilSquareIcon, TrashIcon, PowerIcon, EllipsisVerticalIcon } from '@heroicons/vue/24/outline'
import { useI18n } from 'vue-i18n'

const { t } = useI18n()

const props = defineProps({
  rows: { type: Array, default: () => [] },
  columns: { type: Array, required: true },
  loading: { type: Boolean, default: false },
  pagination: { type: Object, required: true },
  bulk: { type: Boolean, default: true },
  emptyTitle: { type: String },
  emptyText: { type: String }
})

const emit = defineEmits(['update:pagination','row-click','view','edit','delete','bulk-selection','sort-change','toggle-active','toggle-featured','toggle-visible'])

// Computed properties for default translations
const computedEmptyTitle = computed(() => props.emptyTitle || t('admin.certifications.table.empty'))
const computedEmptyText = computed(() => props.emptyText || t('admin.certifications.table.emptyDesc'))

const handlePaginationUpdate = (paginationEvent) => {
  // Convert DataTable pagination format to our format
  const updatedPagination = {
    ...props.pagination,
    page: paginationEvent.currentPage - 1, // Convert to 0-based
    size: paginationEvent.pageSize
  }
  emit('update:pagination', updatedPagination)
}

const getInitials = (code) => code?.substring(0,2)?.toUpperCase() || '??'

const levelIcon = (lvl) => ({
  BASIC: SparklesIcon,
  INTERMEDIATE: StarIcon,
  ADVANCED: RocketLaunchIcon,
  EXPERT: TrophyIcon
})[lvl] || SparklesIcon

const levelClass = (level) => ({
  BASIC: 'inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-green-100 text-green-800',
  INTERMEDIATE: 'inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-blue-100 text-blue-800',
  ADVANCED: 'inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-purple-100 text-purple-800',
  EXPERT: 'inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-red-100 text-red-800'
})[level] || 'inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-gray-100 text-gray-800'

const statusClass = (isActive) => (
  isActive
    ? 'inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-green-100 text-green-800'
    : 'inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-gray-100 text-gray-800'
)

const formatPassingScore = (score) => Math.round(score ?? 0)

function onSelectionChange(selection){
  emit('bulk-selection', selection)
}

function onSortChange(payload){
  emit('sort-change', payload)
}

const openMenuId = ref(null)
const menuPosition = reactive({ top: 0, left: 0 })
const openMenuPlacement = ref('bottom')
const menuRef = ref(null)
const activeButtonEl = ref(null)
let lastButtonRect = null

const menuInlineStyle = computed(() => {
  if (!openMenuId.value) return {}
  return {
    position: 'fixed',
    top: `${menuPosition.top}px`,
    left: `${menuPosition.left}px`,
    transformOrigin: openMenuPlacement.value === 'top' ? 'bottom right' : 'top right'
  }
})

const menuPlacementClass = computed(() => (
  openMenuPlacement.value === 'top' ? 'origin-bottom-right' : 'origin-top-right'
))

function emitAction(action, row) {
  emit(action, row)
  closeMenu()
}

function toggleMenu(row, event) {
  if (openMenuId.value === row.id) {
    closeMenu()
    return
  }

  event.stopPropagation()
  const buttonRect = event.currentTarget.getBoundingClientRect()
  activeButtonEl.value = event.currentTarget
  lastButtonRect = buttonRect

  // Initial guess before measurement
  const estimatedWidth = 256
  const margin = 16
  let left = Math.min(buttonRect.right - estimatedWidth, window.innerWidth - estimatedWidth - margin)
  if (left < margin) left = margin
  let top = buttonRect.bottom + 8

  menuPosition.top = top
  menuPosition.left = left
  openMenuPlacement.value = 'bottom'
  openMenuId.value = row.id

  nextTick(() => {
    adjustMenuPosition(buttonRect)
  })
}

function adjustMenuPosition(buttonRect) {
  const menuEl = menuRef.value
  if (!menuEl || !buttonRect) return

  const menuRect = menuEl.getBoundingClientRect()
  const margin = 16

  let left = buttonRect.right - menuRect.width
  if (left < margin) left = margin
  if (left + menuRect.width + margin > window.innerWidth) {
    left = Math.max(margin, window.innerWidth - menuRect.width - margin)
  }

  let top = buttonRect.bottom + 8
  let placement = 'bottom'
  const spaceBelow = window.innerHeight - buttonRect.bottom

  if (spaceBelow < menuRect.height + margin && buttonRect.top > menuRect.height + margin) {
    top = buttonRect.top - menuRect.height - 8
    placement = 'top'
  } else if (top + menuRect.height + margin > window.innerHeight) {
    top = Math.max(margin, window.innerHeight - menuRect.height - margin)
  }

  menuPosition.top = top
  menuPosition.left = left
  openMenuPlacement.value = placement
}

function closeMenu() {
  openMenuId.value = null
  menuRef.value = null
  activeButtonEl.value = null
  lastButtonRect = null
}

function handleGlobalClick(event) {
  if (!openMenuId.value) return
  const target = event.target
  if (menuRef.value && menuRef.value.contains(target)) return
  if (activeButtonEl.value && activeButtonEl.value.contains(target)) return
  closeMenu()
}

function handleKeydown(event) {
  if (event.key === 'Escape' && openMenuId.value) {
    closeMenu()
  }
}

function handleResize() {
  if (!openMenuId.value || !activeButtonEl.value) return
  lastButtonRect = activeButtonEl.value.getBoundingClientRect()
  adjustMenuPosition(lastButtonRect)
}

function handleScroll(event) {
  if (!openMenuId.value) return
  if (menuRef.value && menuRef.value.contains(event.target)) return
  closeMenu()
}

function setMenuRef(el) {
  menuRef.value = el
  if (el && lastButtonRect) {
    adjustMenuPosition(lastButtonRect)
  }
}

onMounted(() => {
  document.addEventListener('mousedown', handleGlobalClick)
  document.addEventListener('keydown', handleKeydown)
  window.addEventListener('resize', handleResize)
  window.addEventListener('scroll', handleScroll, true)
})

onBeforeUnmount(() => {
  document.removeEventListener('mousedown', handleGlobalClick)
  document.removeEventListener('keydown', handleKeydown)
  window.removeEventListener('resize', handleResize)
  window.removeEventListener('scroll', handleScroll, true)
})
</script>
