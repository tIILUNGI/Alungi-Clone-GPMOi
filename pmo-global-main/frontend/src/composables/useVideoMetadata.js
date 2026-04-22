import { ref } from 'vue'

/**
 * Composable for extracting video metadata (duration and thumbnail)
 * Used when uploading video lessons
 */
export const useVideoMetadata = () => {
  const extractingMetadata = ref(false)
  const extractionError = ref(null)

  /**
   * Extract duration and thumbnail from a video file
   * @param {File} videoFile - The video file to extract metadata from
   * @param {number} thumbnailTime - Time in seconds to extract thumbnail (default: 1s)
   * @returns {Promise<{duration: number, thumbnail: Blob, thumbnailUrl: string}>}
   */
  async function extractVideoMetadata(videoFile, thumbnailTime = 1) {
    if (!videoFile || !videoFile.type.startsWith('video/')) {
      throw new Error('Invalid video file');
    }

    return new Promise((resolve, reject) => {
      extractingMetadata.value = true
      extractionError.value = null

      try {
        const videoElement = document.createElement('video')
        videoElement.style.display = 'none'
        document.body.appendChild(videoElement)

        // Set up event listeners
        const handleMetadata = () => {
          try {
            const duration = Math.round(videoElement.duration)
            
            if (isNaN(duration) || duration <= 0) {
              throw new Error('Could not determine video duration')
            }

            // Extract thumbnail
            const canvas = document.createElement('canvas')
            canvas.width = videoElement.videoWidth || 320
            canvas.height = videoElement.videoHeight || 240

            if (canvas.width === 0 || canvas.height === 0) {
              throw new Error('Could not get video dimensions')
            }

            // Seek to thumbnail time and render frame
            videoElement.currentTime = Math.min(thumbnailTime, duration - 1)

            // Wait for frame to render
            setTimeout(() => {
              try {
                const ctx = canvas.getContext('2d')
                ctx.drawImage(videoElement, 0, 0, canvas.width, canvas.height)

                // Convert canvas to blob
                canvas.toBlob(
                  (thumbnailBlob) => {
                    if (!thumbnailBlob) {
                      throw new Error('Failed to generate thumbnail')
                    }

                    const thumbnailUrl = URL.createObjectURL(thumbnailBlob)

                    // Clean up
                    document.body.removeChild(videoElement)
                    canvas.remove()

                    extractingMetadata.value = false

                    resolve({
                      duration,
                      thumbnail: thumbnailBlob,
                      thumbnailUrl
                    })
                  },
                  'image/jpeg',
                  0.7 // Quality
                )
              } catch (error) {
                document.body.removeChild(videoElement)
                canvas.remove()
                extractionError.value = error.message
                extractingMetadata.value = false
                reject(error)
              }
            }, 100)
          } catch (error) {
            document.body.removeChild(videoElement)
            extractionError.value = error.message
            extractingMetadata.value = false
            reject(error)
          }
        }

        const handleError = (error) => {
          document.body.removeChild(videoElement)
          extractionError.value = 'Failed to load video'
          extractingMetadata.value = false
          reject(new Error('Failed to load video file'))
        }

        // Add event listeners
        videoElement.addEventListener('loadedmetadata', handleMetadata, { once: true })
        videoElement.addEventListener('error', handleError, { once: true })

        // Set video source
        const videoUrl = URL.createObjectURL(videoFile)
        videoElement.src = videoUrl

        // Add timeout to prevent hanging
        const timeout = setTimeout(() => {
          document.body.removeChild(videoElement)
          extractionError.value = 'Video metadata extraction timeout'
          extractingMetadata.value = false
          reject(new Error('Timeout loading video metadata'))
        }, 30000) // 30 second timeout

        // Clean up timeout on metadata load
        videoElement.addEventListener('loadedmetadata', () => clearTimeout(timeout), { once: true })

      } catch (error) {
        extractionError.value = error.message
        extractingMetadata.value = false
        reject(error)
      }
    })
  }

  return {
    extractingMetadata,
    extractionError,
    extractVideoMetadata
  }
}
