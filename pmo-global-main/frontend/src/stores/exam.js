import { defineStore } from 'pinia'
import api from '../services/api'

const computeRemainingSeconds = (expiryIso) => {
  if (!expiryIso) return null
  const expiry = new Date(expiryIso).getTime()
  if (Number.isNaN(expiry)) return null
  const diff = Math.floor((expiry - Date.now()) / 1000)
  return diff > 0 ? diff : 0
}

const normalizeQuestion = (question, index = 0) => ({
  id: question.id,
  questionId: question.questionId || question.id,
  content: question.content || question.stem || '',
  type: question.type || question.questionType || 'SINGLE_CHOICE',
  options: (question.options || question.choices || []).map((option, order) => ({
    id: option.id,
    text: option.text || option.label || '',
    displayOrder: option.displayOrder ?? order + 1
  })),
  selectedOptionIds: [...(question.selectedOptionIds || [])],
  flagged: Boolean(question.flagged),
  displayOrder: question.displayOrder ?? index + 1,
  domain: question.domain || null
})

const normalizeAttempt = (detail, extras = {}) => {
  const questions = (detail.questions || []).map((q, idx) => normalizeQuestion(q, idx))
  const expiryTime = detail.expiryTime || extras.expiryTime || null
  const startTime = detail.startTime || extras.startTime || null

  return {
    attemptId: detail.attemptId,
    certificationId: detail.certificationId,
    certificationTitle: detail.certificationTitle,
    attemptType: detail.attemptType,
    status: detail.status,
    startTime,
    expiryTime,
    durationMinutes: detail.timeLimit ?? extras.durationMinutes ?? null,
    questionCount: detail.questionCount ?? questions.length,
    questions,
    timerToken: extras.timerToken ?? null,
    result: extras.result ?? null,
    submitted: detail.status === 'COMPLETED' || detail.status === 'GRADED',
    remainingSeconds: computeRemainingSeconds(expiryTime),
    expiryEpoch: expiryTime ? new Date(expiryTime).getTime() : null,
    assignmentId: detail.assignmentId ?? extras.assignmentId ?? null,
    allowReview: detail.allowReview ?? extras.allowReview ?? true,
    allowFlagging: detail.allowFlagging ?? extras.allowFlagging ?? true,
    randomizeQuestions: detail.randomizeQuestions ?? extras.randomizeQuestions ?? true,
    randomizeOptions: detail.randomizeOptions ?? extras.randomizeOptions ?? true
  }
}

export const useExamStore = defineStore('exam', {
  state: () => ({
    simulatorAttempt: null,
    examAttempts: [],
    assignments: [],
    liveAttempt: null,
    submitting: false,
    lastError: null,
    expired: false,
    attemptsPage: 0,
    attemptsSize: 10,
    attemptsTotal: 0,
    attemptsTotalPages: 0
  }),

  actions: {
    async startSimulator(certificationId, count, duration) {
      this.simulatorAttempt = await api.startSimulator({ certificationId, count, duration })
      return this.simulatorAttempt
    },

    async submitSimulator(answers) {
      if (!this.simulatorAttempt) return

      const res = await api.submitSimulator({
        attemptId: this.simulatorAttempt.id,
        answers
      })

      this.simulatorAttempt = {
        ...this.simulatorAttempt,
        ...res,
        submitted: true
      }

      return res
    },

    resetSimulator() {
      this.simulatorAttempt = null
    },

    async applyForExam(certificationId) {
      await api.applyForExam({ certificationId })
      this.assignments = (await api.getMyExams()).assignments
    },

    async fetchMyExams() {
      const data = await api.getMyExams()
      this.assignments = data.assignments
      this.examAttempts = data.attempts
    },

    async loadAttemptsPaged(page = 0, size = this.attemptsSize) {
      const res = await api.myExamAttempts({ page, size })
      this.examAttempts = res.items || res
      this.attemptsPage = res.page ?? page
      this.attemptsSize = res.size ?? size
      this.attemptsTotal = res.total ?? this.examAttempts.length
      this.attemptsTotalPages = res.totalPages ?? 1
    },

    async startExam({ certificationId, count, durationMinutes, assignmentId }) {
      this.lastError = null
      try {
        const startResponse = await api.startExam({
          certificationId,
          count,
          durationMinutes,
          assignmentId
        })

        const attemptId = startResponse.id || startResponse.attemptId
        const detail = await api.getAttemptDetail(attemptId)
        this.liveAttempt = normalizeAttempt(detail, {
          timerToken: startResponse.timerToken,
          durationMinutes: startResponse.durationMinutes,
          expiryTime: startResponse.expiryTime,
          startTime: startResponse.startTime,
          assignmentId,
          allowReview: startResponse.allowReview,
          allowFlagging: startResponse.allowFlagging,
          randomizeQuestions: startResponse.randomizeQuestions,
          randomizeOptions: startResponse.randomizeOptions
        })
        this.expired = false
        return this.liveAttempt
      } catch (error) {
        this.lastError = error?.apiError?.code || error.message
        throw error
      }
    },

    async resumeExam(attemptId) {
      this.lastError = null
      try {
        const detail = await api.getAttemptDetail(attemptId)
        this.liveAttempt = normalizeAttempt(detail)
        this.expired = this.liveAttempt.status === 'EXPIRED'
        return this.liveAttempt
      } catch (error) {
        this.lastError = error?.apiError?.code || error.message
        throw error
      }
    },

    async saveQuestionAnswer({ attemptQuestionId, selectedOptionIds, flagged, timeSpent }) {
      if (!this.liveAttempt) return

      const question = this.liveAttempt.questions.find((q) => q.id === attemptQuestionId)
      if (question) {
        if (selectedOptionIds) {
          question.selectedOptionIds = [...selectedOptionIds]
        }
        if (typeof flagged === 'boolean') {
          question.flagged = flagged
        }
      }

      try {
        await api.saveQuestionAnswer({
          attemptId: this.liveAttempt.attemptId,
          attemptQuestionId,
          selectedOptionIds,
          flagged,
          timeSpent
        })
      } catch (error) {
        this.lastError = error?.apiError?.code || error.message
        throw error
      }
    },

    async markExpired() {
      if (this.expired || !this.liveAttempt) return

      this.expired = true
      this.lastError = 'attempt.expired'
      this.liveAttempt.status = 'EXPIRED'

      try {
        await api.expireExam(this.liveAttempt.attemptId)
      } catch (error) {
        // Mantém estado local mesmo que backend falhe; erro será exibido via toast
        this.lastError = error?.apiError?.code || error.message
      }
    },

    async submitExam(questionAnswers) {
      if (!this.liveAttempt) return null

      this.submitting = true
      this.lastError = null
      try {
        const payload = (questionAnswers || []).map((answer) => ({
          attemptQuestionId: answer.attemptQuestionId,
          selectedOptionIds: Array.isArray(answer.selectedOptionIds)
            ? answer.selectedOptionIds
            : answer.selectedOptionIds
              ? [answer.selectedOptionIds]
              : [],
          flagged: typeof answer.flagged === 'boolean' ? answer.flagged : undefined,
          timeSpent: answer.timeSpent
        }))

        const res = await api.submitExam({
          attemptId: this.liveAttempt.attemptId,
          answers: payload
        })

        this.liveAttempt = {
          ...this.liveAttempt,
          submitted: true,
          status: 'COMPLETED',
          result: res
        }

        await this.loadAttemptsPaged(0, this.attemptsSize)
        return res
      } catch (error) {
        this.lastError = error?.apiError?.code || error.message
        throw error
      } finally {
        this.submitting = false
      }
    },

    async fetchAttempt(attemptId) {
      return this.resumeExam(attemptId)
    },

    clearLiveAttempt() {
      this.liveAttempt = null
      this.expired = false
      this.lastError = null
    }
  }
})