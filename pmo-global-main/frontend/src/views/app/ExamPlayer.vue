<template>
	<div class="min-h-screen flex flex-col bg-gray-50 text-gray-900 dark:bg-slate-950 dark:text-slate-100">
		<div v-if="loading" class="flex-1 flex flex-col items-center justify-center gap-4">
			<LoadingSpinner class="w-10 h-10 text-gray-400 dark:text-slate-200" />
			<p class="text-sm text-gray-600 dark:text-slate-300">{{ t('loadingExam', 'Preparing your official exam...') }}</p>
		</div>

		<div v-else-if="loadingError" class="flex-1 flex items-center justify-center px-6">
			<div class="max-w-md w-full text-center space-y-4 bg-white border border-gray-200 rounded-2xl p-8 shadow-sm dark:bg-slate-900/60 dark:border-slate-800">
				<svg class="mx-auto h-12 w-12 text-amber-400" fill="none" viewBox="0 0 24 24" stroke="currentColor">
					<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
				</svg>
				<h2 class="text-xl font-semibold">{{ t('loadErrorTitle', "We couldn't open the exam") }}</h2>
				<p class="text-sm text-gray-600 dark:text-slate-300">{{ loadingError }}</p>
				<ActionButton :text="t('backToExams', 'Back to my exams')" variant="primary" @click="router.push({ name: 'exams' })" />
			</div>
		</div>

		<div v-else-if="attempt" class="flex-1 flex flex-col">
			<header class="border-b border-gray-200 bg-white/90 backdrop-blur dark:border-slate-800 dark:bg-slate-900/80">
				<div class="w-full px-6 py-4 flex flex-col gap-4 lg:flex-row lg:items-center lg:justify-between">
					<div class="flex items-start gap-3">
						<button @click="handleExit" class="exit-button" :aria-label="t('leaveExam', 'Leave exam?')">
							<span aria-hidden="true">←</span>
						</button>
						<div>
							<p class="text-xs uppercase tracking-[0.3em] text-gray-500 dark:text-slate-500">{{ t('officialExam', 'Official exam') }}</p>
							<h1 class="text-2xl font-semibold text-gray-900 dark:text-slate-50">{{ attempt.certificationTitle }}</h1>
							<p class="text-sm text-gray-500 dark:text-slate-400">{{ t('candidateLabel', 'Candidate') }}: {{ candidateName }}</p>
						</div>
					</div>

					<div class="flex flex-wrap items-center gap-4">
						<div
							class="flex items-center gap-3 px-4 py-2 rounded-xl border border-gray-200 bg-gray-50 dark:border-slate-800 dark:bg-slate-950/60"
							role="timer"
							:aria-live="timeWarning ? 'assertive' : 'off'"
						>
	                        <svg class="h-5 w-5" :class="timeWarning ? 'text-amber-500' : 'text-gray-500 dark:text-slate-400'" fill="none" viewBox="0 0 24 24" stroke="currentColor">
								<path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
							</svg>
							<span class="text-2xl tabular-nums font-semibold" :class="timeWarning ? 'text-amber-500' : 'text-gray-900 dark:text-slate-100'">{{ timerDisplay }}</span>
							<span v-if="timeWarning" class="text-xs font-medium uppercase text-amber-500">{{ t('timeWarning', 'Only a few minutes left') }}</span>
							<span v-if="expired" class="text-xs font-medium uppercase text-rose-500 dark:text-rose-400">{{ t('expired', 'Time expired') }}</span>
						</div>

						<div class="flex flex-col items-end gap-1">
							<p class="text-sm text-gray-600 dark:text-slate-300">{{ answeredCount }} / {{ attempt.questionCount }} {{ t('answeredShort', 'answered') }}</p>
							<p v-if="allowFlagging" class="text-xs text-gray-500 dark:text-slate-500">{{ flaggedCount }} {{ t('flaggedShort', 'flagged') }}</p>
						</div>

						<ActionButton
							:text="t('submitExam', 'Submit exam')"
							variant="primary"
							size="lg"
							class="whitespace-nowrap"
							:disabled="submitting || expired"
							@click="openSubmitModal"
						/>
					</div>
				</div>
			</header>

			<div class="flex-1 flex overflow-hidden">
				<aside v-if="allowReview" class="hidden lg:block w-72 border-r border-gray-200 bg-white overflow-y-auto dark:border-slate-800 dark:bg-slate-900/60">
					<div class="p-6 space-y-6">
						<div>
							<h2 class="text-sm font-semibold text-gray-900 uppercase tracking-wide dark:text-slate-100">{{ t('questionNavigation', 'Navigation') }}</h2>
							<p class="text-xs text-gray-500 mt-1 dark:text-slate-400">{{ t('navigationHint', 'Select a question to revisit quickly.') }}</p>
						</div>
						<div class="grid grid-cols-4 gap-3">
							<button
								v-for="(question, idx) in questions"
								:key="question.id"
								@click="goToQuestion(idx)"
								class="question-chip"
								:class="getQuestionChipClass(question, idx)"
							>
								{{ idx + 1 }}
							</button>
						</div>
						<div class="space-y-3 text-xs text-gray-500 dark:text-slate-400">
							<div class="flex items-center gap-2">
								<span class="legend legend-answered"></span>
								{{ t('legendAnswered', 'Answered') }}
							</div>
							<div v-if="allowFlagging" class="flex items-center gap-2">
								<span class="legend legend-flagged"></span>
								{{ t('legendFlagged', 'Flagged for review') }}
							</div>
							<div class="flex items-center gap-2">
								<span class="legend legend-current"></span>
								{{ t('legendCurrent', 'Current question') }}
							</div>
						</div>
					</div>
				</aside>

				<main class="flex-1 overflow-y-auto px-6 py-8">
					<div class="max-w-4xl mx-auto space-y-6" v-if="currentQuestion">
						<div class="flex flex-wrap items-start justify-between gap-3">
							<div>
								<p class="text-xs uppercase tracking-[0.3em] text-gray-500 dark:text-slate-500">{{ t('questionLabel', 'Question') }} {{ currentIndex + 1 }} / {{ attempt.questionCount }}</p>
								<h2 class="text-xl font-semibold text-gray-900 dark:text-slate-50">{{ t('focusInstruction', 'Review carefully and choose the correct answer.') }}</h2>
							</div>
							<button v-if="allowFlagging" @click="toggleFlag" class="flag-button" :class="flagged[currentQuestion.id] ? 'flagged' : ''">
								<svg class="h-4 w-4" viewBox="0 0 20 20" fill="currentColor">
									<path d="M17 6a1 1 0 00-.553-.894l-4-2A1 1 0 0011 4v6l-3.447-1.724A1 1 0 006 9v9a1 1 0 102 0v-4.382l3.447 1.723A1 1 0 0013 14V8l3.447 1.723A1 1 0 0017 8V6z" />
								</svg>
								<span>{{ flagged[currentQuestion.id] ? t('flagged', 'Flagged') : t('markForReview', 'Flag') }}</span>
							</button>
						</div>

						<article class="question-card">
							<p class="whitespace-pre-line leading-relaxed text-lg text-gray-900 dark:text-slate-100">{{ currentQuestion.content }}</p>
							<p v-if="currentQuestion.domain" class="mt-4 text-xs text-gray-500 uppercase tracking-wide dark:text-slate-500">{{ currentQuestion.domain }}</p>
						</article>

						<section class="space-y-3">
							<label
								v-for="option in currentQuestion.options"
								:key="option.id"
								class="option-card"
								:class="isOptionSelected(currentQuestion.id, option.id) ? 'option-selected' : ''"
							>
								<input
									:type="isMultiple(currentQuestion) ? 'checkbox' : 'radio'"
									:name="`question-${currentQuestion.id}`"
									class="option-input"
									:value="option.id"
									:checked="isOptionSelected(currentQuestion.id, option.id)"
									@change="toggleOption(option.id)"
								/>
								<span class="flex-1 text-gray-700 leading-relaxed dark:text-slate-100">{{ option.text }}</span>
							</label>
						</section>

						<div class="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-3 pt-4 border-t border-slate-800">
							<ActionButton
								:text="t('previous', 'Previous question')"
								variant="outline"
								size="sm"
								:disabled="currentIndex === 0 || !allowReview"
								@click="previousQuestion"
							/>
							<div class="flex gap-3">
								<ActionButton
									:text="t('next', 'Next question')"
									variant="outline"
									size="sm"
									:disabled="currentIndex >= questions.length - 1"
									@click="nextQuestion"
								/>
							</div>
						</div>
					</div>

					<div v-else class="max-w-3xl mx-auto py-20 text-center space-y-4">
						<p class="text-lg text-gray-600 dark:text-slate-300">{{ t('noQuestions', 'Nenhuma questão disponível no momento.') }}</p>
						<ActionButton :text="t('backToExams', 'Voltar para meus exames')" variant="primary" @click="router.push({ name: 'exams' })" />
					</div>
				</main>

				<aside class="w-full lg:w-80 border-l border-gray-200 bg-white overflow-y-auto dark:border-slate-800 dark:bg-slate-900/60">
					<div class="p-6 space-y-6">
						<div>
							<h2 class="text-sm font-semibold text-gray-900 uppercase tracking-wide dark:text-slate-100">{{ t('progress', 'Progresso geral') }}</h2>
							<div class="mt-4 grid grid-cols-3 gap-3">
								<div class="stats-pill">
									<span class="text-xs text-gray-500 dark:text-slate-400">{{ t('answered', 'Respondidas') }}</span>
									<span class="text-lg font-semibold text-emerald-500 dark:text-emerald-300">{{ answeredCount }}</span>
								</div>
								<div class="stats-pill">
									<span class="text-xs text-gray-500 dark:text-slate-400">{{ t('pending', 'Pendentes') }}</span>
									<span class="text-lg font-semibold text-gray-900 dark:text-slate-200">{{ unansweredCount }}</span>
								</div>
								<div v-if="allowFlagging" class="stats-pill">
									<span class="text-xs text-gray-500 dark:text-slate-400">{{ t('flagged', 'Marcadas') }}</span>
									<span class="text-lg font-semibold text-amber-500 dark:text-amber-300">{{ flaggedCount }}</span>
								</div>
							</div>
						</div>

						<div class="space-y-2">
							<p class="text-xs font-semibold uppercase tracking-wide text-gray-500 dark:text-slate-500">{{ t('autosave', 'Salvamento automático') }}</p>
							<p :class="['text-sm', autosaveTone]">{{ autosaveLabel }}</p>
						</div>

						<div class="rounded-2xl border border-gray-200 bg-gray-50 p-5 space-y-3 text-sm text-gray-600 dark:border-slate-800 dark:bg-slate-950/60 dark:text-slate-300">
							<h3 class="text-sm font-semibold text-gray-900 dark:text-slate-100">{{ t('reminders', 'Lembretes rápidos') }}</h3>
							<ul class="space-y-2 list-disc list-inside">
								<li>{{ t('reminderTimer', 'O relógio não para quando sair desta página.') }}</li>
								<li v-if="allowFlagging">{{ t('reminderFlag', 'Marque questões para revisitar antes de entregar.') }}</li>
								<li>{{ t('reminderSubmit', 'Clique em "Entregar exame" para concluir a prova.') }}</li>
							</ul>
						</div>

						<ActionButton
							:text="t('submitExam', 'Submit exam')"
							variant="primary"
							class="w-full"
							:disabled="submitting || expired"
							@click="openSubmitModal"
						/>
					</div>
				</aside>
			</div>
		</div>

		<div v-else class="flex-1 flex items-center justify-center">
			<p class="text-gray-600 dark:text-slate-300">{{ t('noAttempt', 'Nenhuma tentativa ativa foi encontrada.') }}</p>
		</div>

		<!-- Submit confirmation -->
		<div v-if="showSubmitModal" class="fixed inset-0 z-40 flex items-center justify-center bg-black/40 backdrop-blur-sm px-4">
			<div class="w-full max-w-lg rounded-3xl border border-gray-200 bg-white p-8 space-y-6 shadow-xl dark:border-slate-800 dark:bg-slate-900/90">
				<div class="space-y-2">
					<h2 class="text-xl font-semibold text-gray-900 dark:text-slate-50">{{ t('confirmSubmitTitle', 'Deseja entregar o exame?') }}</h2>
					<p class="text-sm text-gray-600 dark:text-slate-300">{{ t('confirmSubmitBody', 'Após a submissão não será possível alterar respostas. Certifique-se de ter revisado as questões marcadas.') }}</p>
				</div>
				<div class="grid grid-cols-3 gap-4 text-center text-sm">
					<div class="summary-chip">
						<span class="text-2xl font-semibold text-emerald-500 dark:text-emerald-300">{{ answeredCount }}</span>
						<span class="text-xs text-gray-500 dark:text-slate-400">{{ t('answered', 'Respondidas') }}</span>
					</div>
					<div v-if="allowFlagging" class="summary-chip">
						<span class="text-2xl font-semibold text-amber-500 dark:text-amber-300">{{ flaggedCount }}</span>
						<span class="text-xs text-gray-500 dark:text-slate-400">{{ t('flagged', 'Marcadas') }}</span>
					</div>
					<div class="summary-chip">
						<span class="text-2xl font-semibold text-gray-900 dark:text-slate-200">{{ unansweredCount }}</span>
						<span class="text-xs text-gray-500 dark:text-slate-400">{{ t('pending', 'Pendentes') }}</span>
					</div>
				</div>
				<div class="flex flex-col sm:flex-row sm:justify-end gap-3">
					<ActionButton :text="t('cancel', 'Cancelar')" variant="outline" @click="showSubmitModal = false" />
					<ActionButton :text="t('confirmSubmit', 'Submit now')" variant="primary" :loading="submitting" @click="handleSubmit" />
				</div>
			</div>
		</div>

		<Modal
			:open="showFocusWarningModal"
			:title="focusWarningTitle"
			variant="warning"
			size="md"
			:close-on-overlay="false"
			:close-on-escape="false"
			:show-close="false"
			:show-default-actions="true"
			:show-cancel="false"
			:confirm-text="t('focusWarningConfirm', 'I understand')"
			@update:open="setFocusWarningOpen"
			@confirm="handleFocusWarningConfirm"
		>
			<template #default>
				<div class="space-y-4 text-sm text-gray-700 dark:text-slate-200">
					<p>{{ focusWarningMessage }}</p>
					<div class="rounded-xl border border-amber-200 bg-amber-50/70 px-4 py-3 text-xs text-amber-700 dark:border-amber-500/40 dark:bg-amber-500/10 dark:text-amber-200">
						<p v-if="focusWarningInfoLine" class="font-medium">{{ focusWarningInfoLine }}</p>
						<p>{{ t('focusWarningReminder', 'Keep the exam window focused until you submit. Suspicious activity may lead to cancellation.') }}</p>
					</div>
				</div>
			</template>
		</Modal>

	</div>
</template>

<script setup>
import { computed, reactive, ref, watch, onMounted, onBeforeUnmount } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useI18n } from 'vue-i18n'
import { useExamStore } from '@/stores/exam'
import { useAuthStore } from '@/stores/auth'
import { useToast } from '@/composables/useToast'
import { useUiStore } from '@/stores/ui'
import api from '@/services/api'
import ActionButton from '@/components/ActionButton.vue'
import LoadingSpinner from '@/components/LoadingSpinner.vue'
import Modal from '@/components/Modal.vue'
import dayjs from 'dayjs'
import { toDayjs } from '@/utils/temporal'

const route = useRoute()
const router = useRouter()
const examStore = useExamStore()
const authStore = useAuthStore()
const { showToast } = useToast()
const uiStore = useUiStore()
const { t: rawT } = useI18n()

const loading = ref(true)
const loadingError = ref(null)
const autosaveStatus = ref('idle')
const timeRemaining = ref(0)
const currentIndex = ref(0)
const showSubmitModal = ref(false)
const redirectingToResult = ref(false)
const showFocusWarningModal = ref(false)
const focusWarningQueued = ref(false)
const focusWarningReason = ref('focus')
const focusWarningMetadata = ref({})

const answers = reactive({})
const flagged = reactive({})
const timeSpent = reactive({})

const focusLostCounter = ref(0)
const multipleTabCounter = ref(0)
const telemetryReady = ref(false)
let telemetryHeartbeat = null
let telemetryTabKey = null
let lastFocusLossCause = 'blur'
const answeredMilestonesReached = new Set()
const flaggedMilestonesReached = new Set()

const telemetryTabId = typeof crypto !== 'undefined' && typeof crypto.randomUUID === 'function'
	? crypto.randomUUID()
	: `tab-${Date.now()}-${Math.random().toString(36).slice(2, 10)}`
const networkConnection = typeof navigator !== 'undefined'
	? navigator.connection || navigator.mozConnection || navigator.webkitConnection || null
	: null

const attempt = computed(() => examStore.liveAttempt)
const questions = computed(() => attempt.value?.questions || [])
const currentQuestion = computed(() => questions.value[currentIndex.value] || null)
const answeredCount = computed(() => questions.value.filter((q) => (answers[q.id] || []).length > 0).length)
const allowReview = computed(() => attempt.value?.allowReview !== false)
const allowFlagging = computed(() => attempt.value?.allowFlagging !== false)
const flaggedCount = computed(() => (allowFlagging.value ? Object.values(flagged).filter(Boolean).length : 0))
const unansweredCount = computed(() => (attempt.value?.questionCount || 0) - answeredCount.value)
const submitting = computed(() => examStore.submitting)
const expired = computed(() => examStore.expired)
const storageKey = computed(() => (attempt.value ? `official-exam-${attempt.value.attemptId}` : null))
const candidateName = computed(() => authStore.user?.name || t('candidateFallback', 'Candidate'))

const reasonPriority = {
	multipleTabs: 2,
	focus: 1
}

const focusWarningTitle = computed(() => {
	return focusWarningReason.value === 'multipleTabs'
		? t('focusWarningTitleTabs', 'Multiple exam tabs detected')
		: t('focusWarningTitle', 'Stay in the exam window')
})

const focusWarningMessage = computed(() => {
	if (focusWarningReason.value === 'multipleTabs') {
		return t(
			'focusWarningMessageTabs',
			'We detected this exam open in another browser tab or window. This is strictly monitored and may lead to immediate cancellation.'
		)
	}
	const causeKey = focusWarningMetadata.value?.triggeredBy === 'hidden'
		? 'focusWarningCauseHidden'
		: 'focusWarningCauseBlur'
	const base = t(
		'focusWarningMessageFocus',
		'Leaving the official exam view is recorded as suspicious behaviour. Repeated incidents may invalidate your attempt.'
	)
	const detail = t(
		causeKey,
		focusWarningMetadata.value?.triggeredBy === 'hidden'
			? 'The exam tab was minimized or hidden behind other content.'
			: 'Another window or tab received focus while the exam timer kept running.'
	)
	return [base, detail].filter(Boolean).join(' ')
})

const focusWarningInfoLine = computed(() => {
	if (focusWarningReason.value === 'multipleTabs') {
		const count = focusWarningMetadata.value?.multipleTabCount
		if (typeof count === 'number' && count > 0) {
			return t('focusWarningMultipleTabInfo', 'Concurrent exam windows recorded: {count}', { count })
		}
		return ''
	}
	const count = focusWarningMetadata.value?.focusLostCount
	if (typeof count === 'number' && count > 0) {
		return t('focusWarningFocusInfo', 'Focus losses recorded: {count}', { count })
	}
	return ''
})

const timerDisplay = computed(() => {
	const mins = Math.floor(timeRemaining.value / 60)
	const secs = timeRemaining.value % 60
	return `${String(mins).padStart(2, '0')}:${String(secs).padStart(2, '0')}`
})
const timeWarning = computed(() => timeRemaining.value > 0 && timeRemaining.value <= 300)

const autosaveLabel = computed(() => {
	switch (autosaveStatus.value) {
		case 'saving':
			return t('autosaving', 'Saving answers…')
		case 'saved':
			return t('saved', 'Answers saved')
		case 'error':
			return t('autosaveError', 'We could not save the answer. We will try again.')
		case 'pending':
			return t('pendingSave', 'Unsaved changes…')
		default:
			return t('autosaveIdle', 'Autosave is active')
	}
})

const autosaveTone = computed(() => {
	switch (autosaveStatus.value) {
		case 'saving':
			return 'text-sky-600 dark:text-sky-300'
		case 'saved':
			return 'text-emerald-600 dark:text-emerald-300'
		case 'error':
			return 'text-amber-600 dark:text-amber-300'
		case 'pending':
			return 'text-gray-600 dark:text-slate-300'
		default:
			return 'text-gray-500 dark:text-slate-500'
	}
})

watch(focusLostCounter, (value, previous) => {
	if (value <= 0 || value === previous) return
	queueFocusWarning('focus', { focusLostCount: value, triggeredBy: lastFocusLossCause })
	if (value === 1) {
		sendTelemetry('focus.lost.once', {
			severity: 'NOTICE',
			message: 'Candidate window lost focus'
		})
	} else if (value >= 3 && (value === 3 || value === 5 || value % 5 === 0)) {
		sendTelemetry('focus.lost.threshold', {
			severity: value >= 5 ? 'ALERT' : 'WARNING',
			message: `Window lost focus ${value} times`,
			suspicious: value >= 5
		})
	}
})

watch(multipleTabCounter, (value, previous) => {
	if (value <= 0 || value === previous) return
	const severity = value === 1 ? 'ALERT' : 'CRITICAL'
	queueFocusWarning('multipleTabs', { multipleTabCount: value, triggeredBy: 'multipleTabs' })
	sendTelemetry('environment.multiple_tab_count', {
		severity,
		message: `Detected ${value} concurrent exam tab${value > 1 ? 's' : ''}`,
		multipleTabsDetected: true,
		suspicious: true
	})
})

watch(flaggedCount, (value, previous) => {
	if (!allowFlagging.value || value === previous || value <= 0) return
	const threshold = value >= Math.max(3, Math.ceil((attempt.value?.questionCount || 0) * 0.5))
	if (!flaggedMilestonesReached.has(value)) {
		flaggedMilestonesReached.add(value)
		sendTelemetry('question.flagged.summary', {
			severity: threshold ? 'WARNING' : 'NOTICE',
			message: `Candidate flagged ${value} question${value > 1 ? 's' : ''}`,
			suspicious: threshold,
			metadata: { flaggedCount: value }
		})
	}
})

const progressMilestones = [0.25, 0.5, 0.75, 1]

watch(answeredCount, (value, previous) => {
	if (!attempt.value?.questionCount || value === previous) return
	for (const milestone of progressMilestones) {
		const required = Math.ceil(milestone * attempt.value.questionCount)
		if (value >= required && !answeredMilestonesReached.has(milestone)) {
			answeredMilestonesReached.add(milestone)
			sendTelemetry('attempt.progress.milestone', {
				severity: 'INFO',
				message: `Reached ${(milestone * 100).toFixed(0)}% progress`,
				metadata: { milestone, answered: value, total: attempt.value.questionCount }
			})
			break
		}
	}
})

function formatFallback(template, params = {}) {
	if (!template || typeof template !== 'string') return template
	return template.replace(/\{(\w+)\}/g, (_, token) => {
		const replacement = params[token]
		return replacement === undefined || replacement === null ? '' : String(replacement)
	})
}

const t = (key, fallback, params) => {
	const resolvedParams = params ?? (typeof fallback === 'object' ? fallback : undefined)
	const fallbackText = typeof fallback === 'string' ? fallback : undefined
	const candidates = [`examPlayer.${key}`, `exam.${key}`, `common.${key}`, key]
	for (const candidate of candidates) {
		const value = rawT(candidate, resolvedParams)
		if (value !== candidate) {
			return value
		}
	}
	if (fallbackText) {
		return formatFallback(fallbackText, resolvedParams)
	}
	return rawT(key, resolvedParams ?? key)
}

function queueFocusWarning(reason, metadata = {}) {
	const incomingPriority = reasonPriority[reason] ?? 0
	const currentPriority = reasonPriority[focusWarningReason.value] ?? 0
	if (incomingPriority >= currentPriority) {
		focusWarningReason.value = reason
		focusWarningMetadata.value = { ...metadata }
	} else if (reason === focusWarningReason.value) {
		focusWarningMetadata.value = { ...focusWarningMetadata.value, ...metadata }
	}
	focusWarningQueued.value = true
	if (typeof document === 'undefined' || document.hasFocus()) {
		maybeShowFocusWarning()
	}
}

function maybeShowFocusWarning() {
	if (!focusWarningQueued.value) return
	focusWarningQueued.value = false
	showFocusWarningModal.value = true
	const metadata = {
		reason: focusWarningReason.value,
		...(focusWarningMetadata.value || {})
	}
	const severity = focusWarningReason.value === 'multipleTabs' ? 'ALERT' : 'WARNING'
	const message = focusWarningReason.value === 'multipleTabs'
		? 'Candidate warned about multiple exam tabs'
		: 'Candidate warned about exam window losing focus'
	sendTelemetry('exam.focus_warning.displayed', {
		severity,
		message,
		metadata
	})
}

function handleFocusWarningConfirm() {
	showFocusWarningModal.value = false
	focusWarningMetadata.value = {}
}

function setFocusWarningOpen(value) {
	showFocusWarningModal.value = value
	if (!value) {
		focusWarningMetadata.value = {}
	}
}

function getNetworkQuality() {
	if (typeof navigator === 'undefined') return 'unknown'
	if (!navigator.onLine) return 'offline'
	const connection = networkConnection
	if (!connection) return 'unknown'
	const parts = []
	if (connection.effectiveType) parts.push(connection.effectiveType.toUpperCase())
	if (typeof connection.downlink === 'number') parts.push(`${connection.downlink.toFixed(1)}Mbps`)
	if (parts.length === 0 && typeof connection.rtt === 'number') parts.push(`${connection.rtt}ms`)
	return parts.length ? parts.join(' ') : 'unknown'
}

function buildTelemetryPayload(eventType, options = {}) {
	const activeQuestion = options.questionId ? questions.value.find((q) => q.id === options.questionId) : currentQuestion.value
	const payload = {
		eventType,
		severity: options.severity || 'INFO',
		stage: options.stage,
		message: options.message,
		metadata: {
			...options.metadata
		},
		answeredCount: answeredCount.value,
		flaggedCount: allowFlagging.value ? flaggedCount.value : undefined,
		questionIndex: typeof options.questionIndex === 'number' ? options.questionIndex : currentIndex.value,
		questionId: options.questionId || activeQuestion?.id || null,
		remainingSeconds: timeRemaining.value,
		hasFocus: options.hasFocus ?? (typeof document !== 'undefined' ? document.hasFocus() : true),
		multipleTabsDetected: options.multipleTabsDetected ?? false,
		networkQuality: getNetworkQuality(),
		suspicious: options.suspicious ?? false
	}

	if (typeof options.focusLostCount === 'number') {
		payload.metadata.focusLostCount = options.focusLostCount
	}
	if (typeof options.multipleTabCount === 'number') {
		payload.metadata.multipleTabCount = options.multipleTabCount
	}

	if (activeQuestion) {
		payload.metadata.questionDisplayOrder = activeQuestion.displayOrder ?? null
		payload.metadata.selectedOptionCount = (answers[activeQuestion.id] || []).length
	}

	if (attempt.value?.questionCount) {
		payload.metadata.answerProgressRatio = Number(((answeredCount.value / attempt.value.questionCount) * 100).toFixed(1))
	}

	return payload
}

function sendTelemetry(eventType, options = {}) {
	if (!attempt.value?.attemptId) return
	const payload = buildTelemetryPayload(eventType, options)
	api.sendAttemptTelemetry(attempt.value.attemptId, payload).catch((error) => {
		if (options.log !== false) {
			console.warn('Attempt telemetry send failed:', eventType, error)
		}
	})
}

function startTelemetryHeartbeat() {
	stopTelemetryHeartbeat()
	telemetryHeartbeat = window.setInterval(() => {
		sendTelemetry('attempt.heartbeat', {
			severity: 'TRACE',
			message: 'Periodic progress heartbeat'
		})
	}, 45000)
}

function stopTelemetryHeartbeat() {
	if (telemetryHeartbeat) {
		clearInterval(telemetryHeartbeat)
		telemetryHeartbeat = null
	}
}

function registerPresence() {
	if (!attempt.value?.attemptId) return
	telemetryTabKey = `exam-presence-${attempt.value.attemptId}`
	try {
		const existing = localStorage.getItem(telemetryTabKey)
		if (existing && existing !== telemetryTabId) {
			multipleTabCounter.value += 1
			sendTelemetry('environment.multiple_tab_detected', {
				severity: 'ALERT',
				message: 'Another browser tab already has this exam open',
				multipleTabsDetected: true,
				suspicious: true,
				metadata: { otherTab: existing },
				multipleTabCount: multipleTabCounter.value
			})
		}
		localStorage.setItem(telemetryTabKey, telemetryTabId)
	} catch (error) {
		console.warn('Failed to register exam tab presence', error)
	}
}

function handleStorageEvent(event) {
	if (!telemetryTabKey || event.key !== telemetryTabKey) return
	if (!event.newValue || event.newValue === telemetryTabId) return
	multipleTabCounter.value += 1
	sendTelemetry('environment.multiple_tab_detected', {
		severity: 'CRITICAL',
		message: 'Exam detected in another browser context',
		multipleTabsDetected: true,
		suspicious: true,
		metadata: { otherTab: event.newValue },
		multipleTabCount: multipleTabCounter.value
	})
}

let focusBlurTimeout = null

function handleVisibilityChange() {
	if (typeof document === 'undefined') return
	if (document.hidden) {
		lastFocusLossCause = 'hidden'
		focusLostCounter.value += 1
		sendTelemetry('focus.hidden', {
			severity: 'WARNING',
			message: 'Exam tab hidden or running in background',
			hasFocus: false,
			focusLostCount: focusLostCounter.value,
			metadata: { visibilityState: document.visibilityState }
		})
	} else {
		sendTelemetry('focus.visible', {
			severity: 'NOTICE',
			message: 'Exam tab visible again',
			hasFocus: true,
			focusLostCount: focusLostCounter.value
		})
		maybeShowFocusWarning()
	}
}

function handleWindowBlur() {
	if (typeof document !== 'undefined' && document.hidden) return
	if (focusBlurTimeout) clearTimeout(focusBlurTimeout)
	focusBlurTimeout = setTimeout(() => {
		if (typeof document !== 'undefined' && document.hasFocus()) return
		lastFocusLossCause = 'blur'
		focusLostCounter.value += 1
		sendTelemetry('focus.blur', {
			severity: 'NOTICE',
			message: 'Exam window lost focus to another app or tab',
			hasFocus: false,
			focusLostCount: focusLostCounter.value
		})
	}, 150)
}

function handleWindowFocus() {
	if (focusBlurTimeout) {
		clearTimeout(focusBlurTimeout)
		focusBlurTimeout = null
	}
	sendTelemetry('focus.restored', {
		severity: 'NOTICE',
		message: 'Exam window focus restored',
		hasFocus: true,
		focusLostCount: focusLostCounter.value
	})
	maybeShowFocusWarning()
}

function handleOnline() {
	sendTelemetry('network.online', {
		severity: 'NOTICE',
		message: 'Browser connection restored'
	})
}

function handleOffline() {
	sendTelemetry('network.offline', {
		severity: 'WARNING',
		message: 'Browser went offline',
		suspicious: true
	})
}

function handleConnectionChange() {
	sendTelemetry('network.change', {
		severity: 'NOTICE',
		message: 'Network quality changed',
		metadata: {
			effectiveType: networkConnection?.effectiveType,
			downlink: networkConnection?.downlink,
			rtt: networkConnection?.rtt
		}
	})
}

function setupTelemetry(context = 'start') {
	if (telemetryReady.value || !attempt.value?.attemptId) return
	telemetryReady.value = true
	registerPresence()
	if (typeof document !== 'undefined') {
		document.addEventListener('visibilitychange', handleVisibilityChange)
	}
	window.addEventListener('blur', handleWindowBlur)
	window.addEventListener('focus', handleWindowFocus)
	window.addEventListener('storage', handleStorageEvent)
	window.addEventListener('online', handleOnline)
	window.addEventListener('offline', handleOffline)
	if (networkConnection?.addEventListener) {
		networkConnection.addEventListener('change', handleConnectionChange)
	}
	sendTelemetry(context === 'resume' ? 'attempt.resumed' : 'attempt.entered', {
		severity: 'INFO',
		message: context === 'resume' ? 'Candidate resumed the exam session' : 'Candidate entered the exam session'
	})
	startTelemetryHeartbeat()
}

function cleanupTelemetry() {
	stopTelemetryHeartbeat()
	if (!telemetryReady.value) return
	telemetryReady.value = false
	if (typeof document !== 'undefined') {
		document.removeEventListener('visibilitychange', handleVisibilityChange)
	}
	window.removeEventListener('blur', handleWindowBlur)
	window.removeEventListener('focus', handleWindowFocus)
	window.removeEventListener('storage', handleStorageEvent)
	window.removeEventListener('online', handleOnline)
	window.removeEventListener('offline', handleOffline)
	if (networkConnection?.removeEventListener) {
		networkConnection.removeEventListener('change', handleConnectionChange)
	}
	if (telemetryTabKey) {
		try {
			const currentValue = localStorage.getItem(telemetryTabKey)
			if (currentValue === telemetryTabId) {
				localStorage.removeItem(telemetryTabKey)
			}
		} catch (error) {
			console.warn('Failed to clear exam tab presence', error)
		}
		telemetryTabKey = null
	}
	if (focusBlurTimeout) {
		clearTimeout(focusBlurTimeout)
		focusBlurTimeout = null
	}
}

let flushTimer = null
let flushing = false
const pendingUpdates = new Map()
let questionStartStamp = Date.now()
let timerInterval = null

const beforeUnload = (event) => {
	if (!attempt.value || attempt.value.submitted) return
	event.preventDefault()
	event.returnValue = ''
}

onMounted(async () => {
	window.addEventListener('beforeunload', beforeUnload)
	await bootstrap()
})

onBeforeUnmount(() => {
	window.removeEventListener('beforeunload', beforeUnload)
	stopTimer()
	cleanupTelemetry()
	flushPendingUpdates(true)
})

watch(() => attempt.value?.status, (status) => {
	if (status === 'EXPIRED') {
		timeRemaining.value = 0
		navigateToResult()
	}
})

watch(() => attempt.value?.submitted, (submitted) => {
	if (submitted) {
		navigateToResult()
	}
})

async function navigateToResult() {
	if (redirectingToResult.value) return
	const attemptId = attempt.value?.attemptId
	if (!attemptId) return
	redirectingToResult.value = true
	stopTimer()
	clearLocalState()
	try {
		await router.push({ name: 'exam-result', params: { id: attemptId } })
	} catch (error) {
		redirectingToResult.value = false
		const message = String(error?.message || '')
		if (!message.includes('Avoided redundant navigation')) {
			console.error('Falha ao redirecionar para o resultado do exame:', error)
		}
	}
}

async function bootstrap() {
	loading.value = true
	loadingError.value = null

	try {
		if (route.params.attemptId) {
			await examStore.resumeExam(route.params.attemptId)
		} else {
			const assignmentId = route.query.assignmentId
			const certId = route.query.certId
			if (!assignmentId || !certId) {
				throw new Error('missing-assignment')
			}
			await examStore.startExam({ certificationId: certId, assignmentId })
			if (examStore.liveAttempt?.attemptId) {
				router.replace({ name: 'exam-play', params: { attemptId: examStore.liveAttempt.attemptId } })
			}
		}

		if (!attempt.value) {
			throw new Error('attempt-not-found')
		}

		initializeAttemptState()
	} catch (error) {
		loadingError.value = resolveErrorMessage(error)
		showToast(resolveErrorMessage(error), 'error')
	} finally {
		loading.value = false
	}
}

function initializeAttemptState() {
	cleanupTelemetry()
	answeredMilestonesReached.clear()
	flaggedMilestonesReached.clear()
	focusLostCounter.value = 0
	multipleTabCounter.value = 0
	focusWarningQueued.value = false
	showFocusWarningModal.value = false
	focusWarningReason.value = 'focus'
	focusWarningMetadata.value = {}
	Object.keys(answers).forEach((key) => delete answers[key])
	Object.keys(flagged).forEach((key) => delete flagged[key])
	Object.keys(timeSpent).forEach((key) => delete timeSpent[key])

	questions.value.forEach((question, index) => {
		answers[question.id] = [...(question.selectedOptionIds || [])]
		flagged[question.id] = allowFlagging.value ? Boolean(question.flagged) : false
		timeSpent[question.id] = timeSpent[question.id] || 0
		question.displayOrder ??= index + 1
	})

	const restoredIndex = restoreLocalState()
	timeRemaining.value = computeRemainingSeconds(attempt.value)
	currentIndex.value = Math.min(Math.max(restoredIndex ?? 0, 0), Math.max(questions.value.length - 1, 0))
	questionStartStamp = Date.now()
	persistLocalState()
	startTimer()

	const resumedSession = restoredIndex !== null || answeredCount.value > 0
	setupTelemetry(resumedSession ? 'resume' : 'start')
	sendTelemetry('attempt.session.ready', {
		severity: 'INFO',
		message: 'Exam player ready',
		metadata: { resumed: resumedSession }
	})
}

function computeRemainingSeconds(sourceAttempt) {
	if (!sourceAttempt) return 0
	if (sourceAttempt.remainingSeconds != null) {
		return Math.max(0, sourceAttempt.remainingSeconds)
	}
	if (sourceAttempt.expiryTime) {
		const expiry = toDayjs(sourceAttempt.expiryTime)
		if (!expiry) {
			return 0
		}
		const diff = expiry.diff(dayjs(), 'second')
		return diff > 0 ? diff : 0
	}
	if (sourceAttempt.durationMinutes) {
		return sourceAttempt.durationMinutes * 60
	}
	return 0
}

function startTimer() {
	stopTimer()
	if (timeRemaining.value <= 0) return
	timerInterval = setInterval(() => {
		if (timeRemaining.value <= 0) {
			stopTimer()
			handleExpiration()
			return
		}
		timeRemaining.value -= 1
		if (timeRemaining.value === 0) {
			stopTimer()
			handleExpiration()
		} else if (timeRemaining.value % 30 === 0) {
			persistLocalState()
		}
	}, 1000)
}

function stopTimer() {
	if (timerInterval) {
		clearInterval(timerInterval)
		timerInterval = null
	}
}

function persistLocalState() {
	if (!storageKey.value || !attempt.value || attempt.value.submitted) return
	try {
		const payload = {
			answers: Object.fromEntries(Object.entries(answers).map(([key, value]) => [key, [...value]])),
			flagged: { ...flagged },
			timeSpent: { ...timeSpent },
			currentIndex: currentIndex.value,
			remaining: timeRemaining.value
		}
		localStorage.setItem(storageKey.value, JSON.stringify(payload))
	} catch (error) {
		console.warn('Falha ao guardar estado local do exame', error)
	}
}

function restoreLocalState() {
	if (!storageKey.value || !attempt.value || attempt.value.submitted) return null
	try {
		const raw = localStorage.getItem(storageKey.value)
		if (!raw) return null
		const payload = JSON.parse(raw)
		Object.entries(payload.answers || {}).forEach(([questionId, values]) => {
			answers[questionId] = [...values]
			syncQuestion(questionId)
		})
		Object.entries(payload.flagged || {}).forEach(([questionId, value]) => {
			flagged[questionId] = allowFlagging.value ? Boolean(value) : false
			syncQuestion(questionId)
		})
		Object.entries(payload.timeSpent || {}).forEach(([questionId, value]) => {
			timeSpent[questionId] = value
		})
		if (typeof payload.remaining === 'number' && payload.remaining > 0) {
			timeRemaining.value = payload.remaining
		}
		if (typeof payload.currentIndex === 'number') {
			return payload.currentIndex
		}
	} catch (error) {
		console.warn('Falha ao restaurar estado local do exame', error)
	}
	return null
}

function clearLocalState() {
	if (storageKey.value) {
		localStorage.removeItem(storageKey.value)
	}
}

function syncQuestion(questionId) {
	const question = questions.value.find((q) => q.id === questionId)
	if (!question) return
	question.selectedOptionIds = [...(answers[questionId] || [])]
	question.flagged = allowFlagging.value ? Boolean(flagged[questionId]) : false
}

function getQuestionChipClass(question, idx) {
	const answered = (answers[question.id] || []).length > 0
	const isFlagged = flagged[question.id]
	const isCurrent = idx === currentIndex.value
	return [
		answered ? 'question-chip-answered' : 'question-chip-default',
		isFlagged ? 'question-chip-flagged' : '',
		isCurrent ? 'question-chip-current' : ''
	]
}

function isMultiple(question) {
	if (!question) return false
	const type = String(question.type || '').toUpperCase()
	return type.includes('MULTIPLE')
}

function isOptionSelected(questionId, optionId) {
	return (answers[questionId] || []).includes(optionId)
}

function toggleOption(optionId) {
	const question = currentQuestion.value
	if (!question) return
	const key = question.id

	if (isMultiple(question)) {
		const set = new Set(answers[key] || [])
		set.has(optionId) ? set.delete(optionId) : set.add(optionId)
		answers[key] = Array.from(set)
	} else {
		answers[key] = [optionId]
	}

	syncQuestion(key)
	queueUpdate(key)
}

function toggleFlag() {
	const question = currentQuestion.value
	if (!question || !allowFlagging.value) return
	const key = question.id
	flagged[key] = !flagged[key]
	syncQuestion(key)
	queueUpdate(key, { flagged: flagged[key] })
}

function queueUpdate(questionId, overrides = {}) {
	const update = {
		attemptQuestionId: questionId,
		selectedOptionIds: [...(answers[questionId] || [])],
		flagged: flagged[questionId],
		timeSpent: timeSpent[questionId] || 0,
		...overrides
	}
	if (!allowFlagging.value) {
		delete update.flagged
	}
	pendingUpdates.set(questionId, update)
	autosaveStatus.value = 'pending'
	persistLocalState()

	if (flushTimer) {
		clearTimeout(flushTimer)
	}
	flushTimer = setTimeout(() => flushPendingUpdates(), 700)
}

async function flushPendingUpdates(force = false) {
	if (!force && pendingUpdates.size === 0) return
	if (flushing) return
	flushing = true

	if (flushTimer) {
		clearTimeout(flushTimer)
		flushTimer = null
	}

	const updates = Array.from(pendingUpdates.values())
	pendingUpdates.clear()

	if (updates.length === 0) {
		flushing = false
		return
	}

	autosaveStatus.value = 'saving'

	try {
		for (const update of updates) {
			await examStore.saveQuestionAnswer(update)
		}
		autosaveStatus.value = 'saved'
		setTimeout(() => {
			if (autosaveStatus.value === 'saved') autosaveStatus.value = 'idle'
		}, 1500)
	} catch (error) {
		updates.forEach((update) => pendingUpdates.set(update.attemptQuestionId, update))
		autosaveStatus.value = 'error'
		showToast(t('autosaveError', 'Não foi possível guardar a resposta.'), 'error')
		if (!flushTimer) {
			flushTimer = setTimeout(() => flushPendingUpdates(), 5000)
		}
	} finally {
		flushing = false
		persistLocalState()
	}
}

function recordTimeSpent() {
	const question = currentQuestion.value
	if (!question) return
	const elapsed = Math.max(0, Math.floor((Date.now() - questionStartStamp) / 1000))
	if (elapsed > 0) {
		timeSpent[question.id] = (timeSpent[question.id] || 0) + elapsed
		queueUpdate(question.id, { timeSpent: timeSpent[question.id] })
	}
	questionStartStamp = Date.now()
}

function goToQuestion(idx) {
	if (idx === currentIndex.value) return
	if (!allowReview.value && idx < currentIndex.value) return
	recordTimeSpent()
	currentIndex.value = idx
	persistLocalState()
}

function nextQuestion() {
	if (currentIndex.value >= questions.value.length - 1) return
	goToQuestion(currentIndex.value + 1)
}

function previousQuestion() {
	if (!allowReview.value || currentIndex.value === 0) return
	goToQuestion(currentIndex.value - 1)
}

function openSubmitModal() {
	if (expired.value) return
	showSubmitModal.value = true
}

async function handleSubmit() {
	recordTimeSpent()
	await flushPendingUpdates(true)

	try {
		const payload = questions.value.map((question) => ({
			attemptQuestionId: question.id,
			selectedOptionIds: [...(answers[question.id] || [])],
			flagged: allowFlagging.value ? flagged[question.id] : false,
			timeSpent: timeSpent[question.id] || 0
		}))

		await examStore.submitExam(payload)
		showSubmitModal.value = false
		showToast(t('submitSuccess', 'Exame submetido com sucesso!'), 'success')
		navigateToResult()
	} catch (error) {
		showToast(resolveErrorMessage(error), 'error')
	}
}

async function handleExpiration() {
	if (expired.value) return
	await flushPendingUpdates(true)
	await examStore.markExpired()
	showToast(t('expired', 'Tempo esgotado'), 'error')
	navigateToResult()
}

async function handleExit() {
	if (!attempt.value) {
		router.push({ name: 'exams' })
		return
	}

	if (attempt.value.submitted) {
		navigateToResult()
		return
	}

	const confirmed = await uiStore.confirm({
		title: t('leaveExam', 'Sair do exame?'),
		message: t('leaveExamMessage', 'Suas respostas serão guardadas automaticamente. Você poderá retomar este exame a partir da área de exames agendados.'),
		confirmText: t('leave', 'Sair'),
		cancelText: t('cancel', 'Cancelar')
	})

	if (!confirmed) return

	recordTimeSpent()
	await flushPendingUpdates(true)
	persistLocalState()
	router.push({ name: 'exams' })
}

function resolveErrorMessage(error) {
	const code = error?.apiError?.code || error?.message
	switch (code) {
		case 'attempt.expired':
			return t('errorExpired', 'Este exame já expirou.')
		case 'attempt.not_found':
			return t('errorNotFound', 'Tentativa não encontrada.')
		case 'attempt.in_progress_exists':
			return t('errorInProgress', 'Já existe um exame em andamento para esta certificação.')
		case 'missing-assignment':
			return t('errorMissingAssignment', 'Não foi possível identificar o exame agendado.')
		default:
			return error?.apiError?.message || t('genericError', 'Ocorreu um erro inesperado. Tente novamente.')
	}
}
</script>

<style scoped lang="postcss">
.exit-button {
	@apply flex h-10 w-10 items-center justify-center rounded-full border border-gray-200 bg-white text-gray-500 transition-colors hover:border-gray-300 hover:text-gray-700 dark:border-slate-800 dark:bg-slate-950/60 dark:text-slate-300 dark:hover:border-slate-600 dark:hover:text-slate-100;
}

.question-card {
	@apply rounded-3xl border border-gray-200 bg-white p-6 shadow-sm dark:border-slate-800 dark:bg-slate-900/70 dark:shadow-inner dark:shadow-black/40;
}

.option-card {
	@apply flex items-start gap-3 rounded-2xl border border-gray-200 bg-white p-4 transition-all hover:border-gray-300 hover:bg-gray-50 dark:border-slate-800 dark:bg-slate-900/50 dark:hover:border-slate-600 dark:hover:bg-slate-900;
}

.option-selected {
	@apply border-emerald-500/40 bg-emerald-50 dark:border-emerald-400/50 dark:bg-emerald-500/10;
}

.option-input {
	@apply mt-1 h-5 w-5 cursor-pointer rounded border-gray-300 text-emerald-500 focus:ring-emerald-500 dark:border-slate-600 dark:text-emerald-400 dark:focus:ring-emerald-400;
}

.question-chip {
	@apply flex h-12 items-center justify-center rounded-2xl border border-gray-200 text-sm font-medium text-gray-600 transition-all hover:border-gray-300 hover:text-gray-900 dark:border-slate-800 dark:text-slate-300 dark:hover:border-slate-600 dark:hover:text-slate-100;
}

.question-chip-default {
	@apply bg-gray-50 dark:bg-slate-900/40;
}

.question-chip-answered {
	@apply border-emerald-500/40 bg-emerald-50 text-emerald-600 dark:border-emerald-400/40 dark:bg-emerald-500/20 dark:text-emerald-200;
}

.question-chip-flagged {
	@apply ring-2 ring-amber-200 dark:ring-amber-300/70;
}

.question-chip-current {
	@apply border-gray-400 bg-gray-100 text-gray-900 dark:border-slate-100/60 dark:bg-slate-100/10 dark:text-slate-100;
}

.legend {
	@apply inline-flex h-4 w-4 items-center justify-center rounded-full border border-gray-300 dark:border-slate-700;
}

.legend-answered {
	@apply border-emerald-500 bg-emerald-100 dark:border-emerald-400 dark:bg-emerald-500/30;
}

.legend-flagged {
	@apply border-amber-400 bg-amber-100 dark:bg-amber-400/30;
}

.legend-current {
	@apply border-gray-400 bg-gray-200 dark:border-slate-200 dark:bg-slate-200/30;
}

.flag-button {
	@apply inline-flex items-center gap-2 rounded-full border border-gray-200 bg-white px-4 py-2 text-sm font-medium text-gray-600 transition-colors hover:border-gray-300 hover:bg-gray-50 hover:text-gray-900 dark:border-slate-800 dark:bg-slate-900/60 dark:text-slate-300 dark:hover:border-slate-600 dark:hover:text-slate-100;
}

.flag-button.flagged {
	@apply border-amber-300 bg-amber-50 text-amber-600 dark:border-amber-400/60 dark:bg-amber-500/20 dark:text-amber-200;
}

.stats-pill {
	@apply flex flex-col items-center gap-1 rounded-2xl border border-gray-200 bg-white p-4 text-center dark:border-slate-800 dark:bg-slate-900/60;
}

.summary-chip {
	@apply flex flex-col items-center gap-1 rounded-2xl border border-gray-200 bg-white p-4 dark:border-slate-800 dark:bg-slate-900/70;
}

</style>