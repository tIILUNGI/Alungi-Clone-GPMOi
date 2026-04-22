<template>
  <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
    <slot name="skeleton" v-if="loading">
      <div v-for="n in 4" :key="n" class="animate-pulse h-28 rounded-xl bg-slate-200/60"></div>
    </slot>
    <div
      v-else
      v-for="card in cards"
      :key="card.key"
      class="bg-white rounded-xl border border-slate-200 shadow-sm p-5 flex flex-col gap-3 relative overflow-hidden"
    >
      <div class="flex items-start justify-between">
        <div>
          <p class="text-xs uppercase tracking-wide font-medium text-slate-500">{{ card.title }}</p>
          <p class="mt-1 text-2xl font-semibold text-slate-900" data-testid="stat-value">{{ card.value }}</p>
        </div>
        <div :class="['h-10 w-10 rounded-lg flex items-center justify-center', card.iconWrapper]">
          <component :is="card.icon" class="h-6 w-6" :class="card.iconClass" />
        </div>
      </div>
      <div class="flex items-center gap-2 text-xs">
        <span :class="trendClass(card.trend)">
          <ArrowTrendingUpIcon v-if="card.trend && card.trend.direction === 'up'" class="w-4 h-4" />
            <ArrowTrendingDownIcon v-else-if="card.trend && card.trend.direction === 'down'" class="w-4 h-4" />
          <span>{{ formatTrend(card.trend) }}</span>
        </span>
        <span class="text-slate-400">{{ card.description }}</span>
      </div>
      <div v-if="card.progress != null" class="w-full h-1.5 mt-1 rounded-full bg-slate-100">
        <div class="h-1.5 rounded-full bg-gradient-to-r from-indigo-500 to-purple-500" :style="{ width: card.progress + '%' }" />
      </div>
    </div>
  </div>
</template>
<script setup>
import { computed } from 'vue'
import { TrophyIcon, CheckCircleIcon, PauseCircleIcon, ChartBarIcon, ArrowTrendingUpIcon, ArrowTrendingDownIcon } from '@heroicons/vue/24/outline'

const props = defineProps({
  stats: { type: Object, required: true },
  loading: { type: Boolean, default: false }
})

const cards = computed(() => [
  {
    key: 'total',
    title: 'Total Certifications',
    value: props.stats.totalCertifications ?? 0,
    icon: TrophyIcon,
    iconWrapper: 'bg-indigo-50 text-indigo-600',
    iconClass: '',
    trend: props.stats.totalTrend,
    description: 'All blueprints'
  },
  {
    key: 'active',
    title: 'Active Certifications',
    value: props.stats.activeCertifications ?? 0,
    icon: CheckCircleIcon,
    iconWrapper: 'bg-green-50 text-green-600',
    iconClass: '',
    trend: props.stats.activeTrend,
    description: 'Available for exams'
  },
  {
    key: 'inactive',
    title: 'Inactive Certifications',
    value: props.stats.inactiveCertifications ?? 0,
    icon: PauseCircleIcon,
    iconWrapper: 'bg-yellow-50 text-yellow-600',
    iconClass: '',
    trend: props.stats.inactiveTrend,
    description: 'Paused or draft'
  },
  {
    key: 'passing',
    title: 'Average Passing Score',
    value: (props.stats.averagePassingScore ?? 0) + '%',
    icon: ChartBarIcon,
    iconWrapper: 'bg-purple-50 text-purple-600',
    iconClass: '',
    trend: props.stats.passingScoreTrend,
    description: 'Across all levels',
    progress: props.stats.averagePassingScore
  }
])

const formatTrend = (trend) => {
  if (!trend || trend.value == null) return '0%'
  return `${trend.value}%`
}

const trendClass = (trend) => {
  if (!trend) return 'text-slate-400 flex items-center gap-1'
  if (trend.direction === 'up') return 'text-green-600 flex items-center gap-1'
  if (trend.direction === 'down') return 'text-red-600 flex items-center gap-1'
  return 'text-slate-400 flex items-center gap-1'
}
</script>
