<template>
	<div v-if="isImage && lesson.contentUrl" class="space-y-4">
		<div class="rounded-2xl border border-slate-200 bg-white shadow-sm overflow-hidden">
			<header class="px-6 py-4 flex items-start justify-between gap-4 bg-slate-50 border-b border-slate-100">
				<div class="flex items-start gap-3">
					<span class="inline-flex h-12 w-12 items-center justify-center rounded-xl bg-blue-100 text-blue-600">
						<PhotoIcon class="h-6 w-6" />
					</span>
					<div class="space-y-1">
						<h4 class="text-base font-semibold text-slate-900">{{ imageDisplayName }}</h4>
						<p class="text-xs text-slate-500">
							{{ t('elearning.lessonContent.image.meta', '{type} • {size}', { type: imageMimeTypeLabel, size: formattedImageSize }) }}
						</p>
					</div>
				</div>
				<div class="flex items-center gap-2">
					<button
						type="button"
						:title="t('elearning.lessonContent.image.preview', 'Preview')"
						:aria-label="t('elearning.lessonContent.image.preview', 'Preview')"
						class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-slate-200 bg-white text-slate-600 transition hover:border-slate-300 hover:text-slate-900 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
						@click="openImageModal"
					>
						<ArrowsPointingOutIcon class="h-5 w-5" />
					</button>
					<button
						type="button"
						:title="t('elearning.lessonContent.actions.download', 'Download')"
						:aria-label="t('elearning.lessonContent.actions.download', 'Download')"
						class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-slate-200 bg-white text-slate-600 transition hover:border-slate-300 hover:text-slate-900 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
						@click="handleImageDownload"
					>
						<ArrowDownTrayIcon class="h-5 w-5" />
					</button>
				</div>
			</header>
			<div class="px-6 py-6 bg-white">
				<div class="relative rounded-xl border border-slate-200 bg-slate-50 overflow-hidden">
					<img
						:src="lesson.contentUrl"
						:alt="lesson.title"
						class="w-full max-h-[28rem] object-contain bg-slate-100 cursor-zoom-in"
						@click="openImageModal"
					/>
					<span class="absolute bottom-3 left-3 inline-flex items-center gap-1 rounded-full bg-black/60 px-3 py-1 text-[11px] font-medium text-white">
						<PhotoIcon class="h-4 w-4" />
						{{ imageDisplayName }}
					</span>
				</div>
			</div>
		</div>

		<Teleport to="body" v-if="showImageModal">
			<div class="fixed inset-0 z-50 bg-black/80 backdrop-blur-sm" @click.self="handleImageViewed">
				<div class="absolute inset-0 flex flex-col">
					<header class="px-6 py-4 flex items-center justify-between gap-4 text-white">
						<div>
							<p class="text-sm uppercase tracking-wide text-white/70">
								{{ t('elearning.lessonContent.image.previewTitle', 'Image preview') }}
							</p>
							<h4 class="text-lg font-semibold">{{ imageDisplayName }}</h4>
						</div>
					<div class="flex items-center gap-2">
						<button
							type="button"
							:title="t('elearning.lessonContent.image.zoomOut', 'Zoom out')"
							:aria-label="t('elearning.lessonContent.image.zoomOut', 'Zoom out')"
							class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-white/30 bg-white/10 text-white transition hover:bg-white/20 focus:outline-none focus:ring-2 focus:ring-white focus:ring-offset-2 focus:ring-offset-transparent"
							:class="{ 'cursor-not-allowed opacity-50': zoomLevel <= 1 }"
							:disabled="zoomLevel <= 1"
							@click="adjustZoom(-0.25)"
						>
								<MagnifyingGlassMinusIcon class="h-5 w-5" />
							</button>
							<span class="text-sm font-medium w-12 text-center">{{ Math.round(zoomLevel * 100) }}%</span>
						<button
							type="button"
							:title="t('elearning.lessonContent.image.zoomIn', 'Zoom in')"
							:aria-label="t('elearning.lessonContent.image.zoomIn', 'Zoom in')"
							class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-white/30 bg-white/10 text-white transition hover:bg-white/20 focus:outline-none focus:ring-2 focus:ring-white focus:ring-offset-2 focus:ring-offset-transparent"
							:class="{ 'cursor-not-allowed opacity-50': zoomLevel >= 3 }"
							:disabled="zoomLevel >= 3"
							@click="adjustZoom(0.25)"
						>
								<MagnifyingGlassPlusIcon class="h-5 w-5" />
							</button>
						<button
							type="button"
							:title="t('elearning.lessonContent.image.resetZoom', 'Reset')"
							:aria-label="t('elearning.lessonContent.image.resetZoom', 'Reset')"
							class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-white/30 bg-white/10 text-white transition hover:bg-white/20 focus:outline-none focus:ring-2 focus:ring-white focus:ring-offset-2 focus:ring-offset-transparent"
							:class="{ 'cursor-not-allowed opacity-50': zoomLevel === 1 }"
							:disabled="zoomLevel === 1"
							@click="resetZoom"
						>
								<ArrowPathIcon class="h-5 w-5" />
							</button>
						<button
							type="button"
							:title="t('elearning.lessonContent.actions.download', 'Download')"
							:aria-label="t('elearning.lessonContent.actions.download', 'Download')"
							class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-white/30 bg-white/10 text-white transition hover:bg-white/20 focus:outline-none focus:ring-2 focus:ring-white focus:ring-offset-2 focus:ring-offset-transparent"
							@click="handleImageDownload"
						>
								<ArrowDownTrayIcon class="h-5 w-5" />
							</button>
						<button
							type="button"
							:title="t('elearning.lessonContent.actions.close', 'Close')"
							:aria-label="t('elearning.lessonContent.actions.close', 'Close')"
							class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-white/30 bg-white/10 text-white transition hover:bg-white/20 focus:outline-none focus:ring-2 focus:ring-white focus:ring-offset-2 focus:ring-offset-transparent"
							@click="handleImageViewed"
						>
								<XMarkIcon class="h-5 w-5" />
							</button>
					</div>
					</header>
					<div class="flex-1 overflow-auto" @wheel="handleWheelZoom">
						<div class="min-h-full flex items-center justify-center p-6">
							<img
								:src="lesson.contentUrl"
								:alt="lesson.title"
								class="max-w-full max-h-full transition-transform duration-200 ease-in-out"
								:style="{ transform: `scale(${zoomLevel})` }"
							/>
						</div>
					</div>
				</div>
			</div>
		</Teleport>
	</div>

	<div v-else-if="isDocument && lesson.contentUrl" class="rounded-2xl border border-slate-200 bg-white shadow-sm overflow-hidden">
		<header class="px-6 py-4 flex items-start justify-between gap-4 bg-slate-50 border-b border-slate-100">
			<div class="flex items-start gap-3">
				<span class="inline-flex h-12 w-12 items-center justify-center rounded-xl bg-purple-100 text-purple-600">
					<DocumentIcon class="h-6 w-6" />
				</span>
				<div class="space-y-1">
					<h4 class="text-base font-semibold text-slate-900">{{ documentDisplayName }}</h4>
					<p class="text-xs text-slate-500">
						{{ t('elearning.lessonContent.document.meta', '{type} • {extension} • {size}', {
							type: documentMimeTypeLabel,
							extension: documentExtension,
							size: formattedDocumentSize
						}) }}
					</p>
				</div>
			</div>
					<button
						type="button"
						:title="t('elearning.lessonContent.actions.download', 'Download')"
						:aria-label="t('elearning.lessonContent.actions.download', 'Download')"
						class="inline-flex h-10 w-10 items-center justify-center rounded-full border border-slate-200 bg-white text-slate-600 transition hover:border-slate-300 hover:text-slate-900 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
						@click="handleDocumentDownload"
					>
				<ArrowDownTrayIcon class="h-5 w-5" />
			</button>
		</header>
		<div class="px-6 py-6 space-y-4">
			<p class="text-sm text-slate-600">
				{{ t('elearning.lessonContent.document.instructions', 'Click download to open or save the document on your device.') }}
			</p>
			<div class="flex flex-wrap gap-2 text-xs text-slate-500">
				<span class="inline-flex items-center gap-1 rounded-full border border-slate-200 bg-slate-100 px-3 py-1 font-medium">
					{{ documentExtension }}
				</span>
				<span v-if="documentMimeType" class="inline-flex items-center gap-1 rounded-full border border-slate-200 bg-slate-100 px-3 py-1 font-medium">
					{{ documentMimeType }}
				</span>
				<span v-if="formattedDocumentSize" class="inline-flex items-center gap-1 rounded-full border border-slate-200 bg-slate-100 px-3 py-1 font-medium">
					{{ formattedDocumentSize }}
				</span>
			</div>
		</div>
	</div>

	<div v-else class="rounded-2xl border-2 border-dashed border-slate-200 bg-slate-50 p-10 text-center text-sm text-slate-500">
		<p>{{ t('elearning.lessonContent.empty', 'No content is available for this lesson.') }}</p>
	</div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useI18n } from 'vue-i18n'
import {
	ArrowDownTrayIcon,
	ArrowPathIcon,
	ArrowsPointingOutIcon,
	DocumentIcon,
	MagnifyingGlassMinusIcon,
	MagnifyingGlassPlusIcon,
	PhotoIcon,
	XMarkIcon
} from '@heroicons/vue/24/outline'
import { useToast } from '@/composables/useToast'

const props = defineProps({
	lesson: {
		type: Object,
		required: true
	}
})

const { t } = useI18n()
const { showToast } = useToast()

const showImageModal = ref(false)
const zoomLevel = ref(1)

const isImage = computed(() => props.lesson.lessonType === 'IMAGE')
const isDocument = computed(() => props.lesson.lessonType === 'DOCUMENT')

const fileMetadata = computed(() => props.lesson?.contentMetadata ?? {})

const fileSizeBytes = computed(() => {
	return props.lesson?.fileSizeBytes
		?? fileMetadata.value?.size
		?? props.lesson?.fileSize
		?? props.lesson?.contentSize
		?? null
})

const documentDisplayName = computed(() => extractFilename(props.lesson?.contentUrl) || props.lesson?.title || t('elearning.lessonContent.document.defaultName', 'Document'))
const documentExtension = computed(() => getFileExtension(props.lesson?.contentUrl || documentDisplayName.value))
const documentMimeType = computed(() => props.lesson?.contentMimeType || fileMetadata.value?.mimeType || null)
const documentMimeTypeLabel = computed(() => documentMimeType.value || t('elearning.lessonContent.document.unknownType', 'Unknown type'))
const formattedDocumentSize = computed(() => fileSizeBytes.value ? formatFileSize(fileSizeBytes.value) : t('elearning.lessonContent.document.unknownSize', 'Unknown size'))

const imageDisplayName = computed(() => extractFilename(props.lesson?.contentUrl) || props.lesson?.title || t('elearning.lessonContent.image.defaultName', 'Image'))
const imageMimeType = computed(() => props.lesson?.contentMimeType || fileMetadata.value?.mimeType || 'image/jpeg')
const imageMimeTypeLabel = computed(() => imageMimeType.value?.toUpperCase() ?? 'IMAGE')
const formattedImageSize = computed(() => fileSizeBytes.value ? formatFileSize(fileSizeBytes.value) : t('elearning.lessonContent.image.unknownSize', 'Unknown size'))

function openImageModal() {
	showImageModal.value = true
	zoomLevel.value = 1
}

async function handleImageDownload() {
	await triggerFileDownload(props.lesson.contentUrl, imageDisplayName.value)
}

function handleImageViewed() {
	showImageModal.value = false
	resetZoom()
}

function adjustZoom(delta) {
	const next = Math.min(3, Math.max(1, Number((zoomLevel.value + delta).toFixed(2))))
	zoomLevel.value = next
}

function resetZoom() {
	zoomLevel.value = 1
}

function handleWheelZoom(event) {
	if (!event.ctrlKey) return
	event.preventDefault()
	adjustZoom(event.deltaY > 0 ? -0.1 : 0.1)
}

async function handleDocumentDownload() {
	await triggerFileDownload(props.lesson.contentUrl, documentDisplayName.value)
}

function extractFilename(url) {
	if (!url) return ''
	const parts = url.split('/')
	const filename = parts[parts.length - 1]
	return filename.split('?')[0] || ''
}

function getFileExtension(urlOrFilename) {
	if (!urlOrFilename) return 'FILE'
	const filename = urlOrFilename.includes('/')
		? urlOrFilename.split('/').pop().split('?')[0]
		: urlOrFilename
	return filename.split('.').pop()?.toUpperCase() || 'FILE'
}

async function triggerFileDownload(url, filename) {
	if (!url) return false
	try {
		const response = await fetch(url, { credentials: 'include' })
		if (!response.ok) {
			throw new Error(`Download failed with status ${response.status}`)
		}
		const blob = await response.blob()
		const blobUrl = window.URL.createObjectURL(blob)
		const link = document.createElement('a')
		link.href = blobUrl
		link.download = filename || 'download'
		document.body.appendChild(link)
		link.click()
		document.body.removeChild(link)
		window.URL.revokeObjectURL(blobUrl)
		return true
	} catch (error) {
		console.error('Erro ao descarregar ficheiro:', error)
		showToast(t('elearning.lessonContent.downloadError', 'Não foi possível descarregar este ficheiro. Tente novamente.'), 'error')
		return false
	}
}

function formatFileSize(bytes) {
	if (!bytes || Number.isNaN(Number(bytes))) return ''
	const units = ['B', 'KB', 'MB', 'GB', 'TB']
	let size = Number(bytes)
	let unitIndex = 0
	while (size >= 1024 && unitIndex < units.length - 1) {
		size /= 1024
		unitIndex += 1
	}
	const display = size % 1 === 0 ? size : size.toFixed(1)
	return `${display} ${units[unitIndex]}`
}
</script>

