import { defineStore } from 'pinia'
import api from '@/services/api'

function findLesson(course, lessonId) {
  if (!course || !course.modules) {
    return null
  }
  for (const module of course.modules) {
    const candidate = module.lessons?.find((lesson) => lesson.id === lessonId)
    if (candidate) {
      return candidate
    }
  }
  return null
}

export const useElearningLearnerStore = defineStore('elearning-learner', {
  state: () => ({
    courses: [],
    selectedCourseId: null,
    courseDetail: null,
    loadingCourses: false,
    loadingCourseDetail: false,
    savingLessonProgress: {},
    savingLessonNotes: {},
    lastError: null
  }),

  getters: {
    selectedCourse(state) {
      return state.courseDetail && state.courseDetail.id === state.selectedCourseId
        ? state.courseDetail
        : null
    }
  },

  actions: {
    async fetchCourses() {
      this.loadingCourses = true
      this.lastError = null
      try {
        console.log('[elearningLearner] Fetching courses...')
        const courses = await api.listLearnerCourses()
        console.log('[elearningLearner] Courses fetched:', courses)
        this.courses = Array.isArray(courses) ? courses : []
        if (this.courses.length && !this.selectedCourseId) {
          this.selectedCourseId = this.courses[0].id
        }
        return this.courses
      } catch (error) {
        console.error('[elearningLearner] Error fetching courses:', error)
        this.lastError = error
        throw error
      } finally {
        this.loadingCourses = false
      }
    },

    setSelectedCourse(courseId) {
      this.selectedCourseId = courseId
    },

    async fetchCourseDetail(courseId) {
      if (!courseId) {
        this.courseDetail = null
        return null
      }
      this.loadingCourseDetail = true
      this.lastError = null
      try {
        const course = await api.getLearnerCourseDetail(courseId)
        this.courseDetail = course
        this.selectedCourseId = courseId
        const summary = this.courses.find((c) => c.id === courseId)
        if (summary) {
          summary.progressPercent = course?.progressPercent ?? summary.progressPercent ?? 0
          summary.completed = !!course?.completed
          summary.completedLessons = course?.completedLessons ?? summary.completedLessons ?? 0
          summary.totalLessons = course?.totalLessons ?? summary.totalLessons
          summary.lastAccessedAt = course?.lastAccessedAt ?? summary.lastAccessedAt
        }
        return course
      } catch (error) {
        this.lastError = error
        throw error
      } finally {
        this.loadingCourseDetail = false
      }
    },

    async refreshCourseProgress(courseId) {
      if (!courseId) {
        return null
      }
      try {
        const progress = await api.getLearnerCourseProgress(courseId)
        if (this.courseDetail && this.courseDetail.id === courseId) {
          this.courseDetail.progressPercent = progress?.progressPercent ?? 0
          this.courseDetail.completedLessons = progress?.completedLessons ?? 0
          this.courseDetail.totalLessons = progress?.totalLessons ?? this.courseDetail.totalLessons
          this.courseDetail.completed = !!progress?.completed
          this.courseDetail.totalTimeSpentSeconds = progress?.totalTimeSpentSeconds ?? this.courseDetail.totalTimeSpentSeconds
          this.courseDetail.lastAccessedAt = progress?.lastAccessedAt ?? this.courseDetail.lastAccessedAt
        }
        const summary = this.courses.find((c) => c.id === courseId)
        if (summary) {
          summary.progressPercent = progress?.progressPercent ?? summary.progressPercent ?? 0
          summary.completed = !!progress?.completed
          summary.completedLessons = progress?.completedLessons ?? summary.completedLessons ?? 0
          summary.lastAccessedAt = progress?.lastAccessedAt ?? summary.lastAccessedAt
        }
        return progress
      } catch (error) {
        this.lastError = error
        throw error
      }
    },

    async updateLessonProgress(courseId, lessonId, { progressPercent = 0, timeSpentSeconds = 0, markCompleted = false } = {}) {
      if (!lessonId) {
        return null
      }
      this.savingLessonProgress = { ...this.savingLessonProgress, [lessonId]: true }
      try {
        const payload = {
          lessonId,
          progressPercent,
          timeSpentSeconds,
          markCompleted
        }
        const response = await api.updateLessonProgress(payload)
        if (this.courseDetail && this.courseDetail.id === courseId) {
          const lesson = findLesson(this.courseDetail, lessonId)
          if (lesson) {
            const existing = lesson.progress || {}
            const currentPercent = existing.progressPercent ?? 0
            const incomingPercent = response?.progressPercent ?? currentPercent
            const nextPercent = Math.max(currentPercent, incomingPercent)

            const currentTime = existing.timeSpentSeconds ?? 0
            const incomingTime = response?.timeSpentSeconds ?? currentTime
            const nextTime = Math.max(currentTime, incomingTime)

            const existingStatus = existing.status ?? null
            const responseStatus = response?.status ?? null
            let nextStatus = existingStatus
            if (nextStatus === 'COMPLETED') {
              nextStatus = 'COMPLETED'
            } else if (
              responseStatus === 'COMPLETED' ||
              existing.completed === true ||
              response?.completed === true ||
              nextPercent >= 100 ||
              response?.completedAt
            ) {
              nextStatus = 'COMPLETED'
            } else if (responseStatus) {
              nextStatus = responseStatus
            } else if (nextPercent > 0) {
              nextStatus = 'IN_PROGRESS'
            }

            const existingCompletedAt = existing.completedAt ?? null
            const responseCompletedAt = response?.completedAt ?? null
            const nextCompletedAt = responseCompletedAt || existingCompletedAt || (nextStatus === 'COMPLETED' ? existingCompletedAt || new Date().toISOString() : null)

            const completionFlag = existing.completed === true || response?.completed === true || nextPercent >= 100 || nextStatus === 'COMPLETED' || !!nextCompletedAt

            lesson.progress = {
              ...existing,
              ...response,
              progressPercent: nextPercent,
              timeSpentSeconds: nextTime,
              status: nextStatus,
              completedAt: nextCompletedAt,
              completed: completionFlag
            }
          }
        }
        await this.refreshCourseProgress(courseId)
        return response
      } catch (error) {
        this.lastError = error
        throw error
      } finally {
        this.savingLessonProgress = { ...this.savingLessonProgress, [lessonId]: false }
      }
    },

    async upsertLessonNote(courseId, lessonId, content) {
      if (!lessonId) {
        return null
      }
      this.savingLessonNotes = { ...this.savingLessonNotes, [lessonId]: true }
      try {
        const note = await api.updateLessonNote({ lessonId, content })
        if (this.courseDetail && this.courseDetail.id === courseId) {
          const lesson = findLesson(this.courseDetail, lessonId)
          if (lesson) {
            lesson.note = note
          }
        }
        return note
      } catch (error) {
        this.lastError = error
        throw error
      } finally {
        this.savingLessonNotes = { ...this.savingLessonNotes, [lessonId]: false }
      }
    },

    async deleteLessonNote(courseId, lessonId, noteId) {
      if (!noteId) {
        return
      }
      this.savingLessonNotes = { ...this.savingLessonNotes, [lessonId]: true }
      try {
        await api.deleteLessonNote(noteId)
        if (this.courseDetail && this.courseDetail.id === courseId) {
          const lesson = findLesson(this.courseDetail, lessonId)
          if (lesson && lesson.note && lesson.note.id === noteId) {
            lesson.note = null
          }
        }
      } catch (error) {
        this.lastError = error
        throw error
      } finally {
        this.savingLessonNotes = { ...this.savingLessonNotes, [lessonId]: false }
      }
    }
  }
})
