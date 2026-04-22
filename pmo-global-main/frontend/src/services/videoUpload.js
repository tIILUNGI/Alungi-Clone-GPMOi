/**
 * Serviço para extração e upload de vídeos com thumbnail
 * Extrai duração e gera thumbnail no frontend antes do upload
 */

/**
 * Extrai metadados do vídeo (duração e gera thumbnail)
 * @param {File} videoFile - Arquivo de vídeo
 * @returns {Promise<{duration: number, thumbnail: Blob, videoDurationSeconds: number}>}
 */
export async function extractVideoMetadata(videoFile) {
  return new Promise((resolve, reject) => {
    const videoElement = document.createElement('video')
    videoElement.preload = 'metadata'
    
    const fileUrl = URL.createObjectURL(videoFile)
    videoElement.src = fileUrl

    videoElement.onloadedmetadata = () => {
      try {
        // Extrai duração em segundos
        const durationSeconds = Math.floor(videoElement.duration)
        
        // Gera thumbnail no tempo 25% do vídeo
        const thumbnailTime = Math.min(durationSeconds * 0.25, 5) // máximo 5 segundos
        videoElement.currentTime = thumbnailTime
      } catch (error) {
        reject(new Error(`Erro ao extrair metadados: ${error.message}`))
      }
    }

    videoElement.onseeked = () => {
      try {
        // Gera imagem (thumbnail) a partir do frame atual
        const canvas = document.createElement('canvas')
        canvas.width = 1280
        canvas.height = 720
        
        const ctx = canvas.getContext('2d')
        ctx.drawImage(videoElement, 0, 0, 1280, 720)
        
        canvas.toBlob(
          (thumbnailBlob) => {
            const durationSeconds = Math.floor(videoElement.duration)
            
            // Limpa recursos
            URL.revokeObjectURL(fileUrl)
            videoElement.src = ''
            
            resolve({
              duration: durationSeconds,
              thumbnail: thumbnailBlob,
              videoDurationSeconds: durationSeconds
            })
          },
          'image/jpeg',
          0.8 // qualidade JPEG
        )
      } catch (error) {
        reject(new Error(`Erro ao gerar thumbnail: ${error.message}`))
      }
    }

    videoElement.onerror = () => {
      URL.revokeObjectURL(fileUrl)
      reject(new Error('Erro ao carregar vídeo'))
    }
  })
}

/**
 * Faz upload do vídeo com thumbnail e duração
 * @param {File} videoFile - Arquivo de vídeo
 * @param {string} lessonId - ID da lição
 * @param {Function} onProgress - Callback de progresso (0-100)
 * @returns {Promise<{contentUrl: string, thumbnailUrl: string, durationSeconds: number}>}
 */
export async function uploadVideoWithMetadata(videoFile, lessonId, onProgress = null) {
  try {
    // Extrai metadados
    if (onProgress) onProgress(10)
    const metadata = await extractVideoMetadata(videoFile)
    if (onProgress) onProgress(30)
    
    // Prepara FormData
    const formData = new FormData()
    formData.append('video', videoFile)
    formData.append('thumbnail', metadata.thumbnail, 'thumbnail.jpg')
    formData.append('durationSeconds', metadata.duration)
    formData.append('lessonId', lessonId)
    
    if (onProgress) onProgress(40)
    
    // Faz upload
    const response = await fetch('/api/admin/elearning/lessons/upload', {
      method: 'POST',
      body: formData,
      // Nota: não definir Content-Type para FormData - browser faz automaticamente
    })
    
    if (onProgress) onProgress(90)
    
    if (!response.ok) {
      const error = await response.json().catch(() => ({}))
      throw new Error(error.message || `Upload falhou: ${response.statusText}`)
    }
    
    const result = await response.json()
    if (onProgress) onProgress(100)
    
    return result
  } catch (error) {
    throw new Error(`Erro no upload: ${error.message}`)
  }
}

/**
 * Valida arquivo de vídeo antes do upload
 * @param {File} file - Arquivo a validar
 * @param {number} maxSizeMB - Tamanho máximo em MB (padrão: 500)
 * @returns {Object} {valid: boolean, error?: string}
 */
export function validateVideoFile(file, maxSizeMB = 500) {
  const validTypes = ['video/mp4', 'video/webm', 'video/ogg', 'video/quicktime']
  const maxSizeBytes = maxSizeMB * 1024 * 1024

  if (!file) {
    return { valid: false, error: 'Nenhum arquivo selecionado' }
  }

  if (!validTypes.includes(file.type)) {
    return { valid: false, error: 'Formato de vídeo não suportado. Use MP4, WebM ou OGG' }
  }

  if (file.size > maxSizeBytes) {
    return { valid: false, error: `Arquivo muito grande. Máximo: ${maxSizeMB}MB` }
  }

  return { valid: true }
}
