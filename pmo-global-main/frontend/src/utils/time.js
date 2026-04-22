/**
 * Converte segundos para formato HH:MM:SS ou MM:SS
 * Mostra horas apenas se > 0
 * @param {number} seconds - Segundos totais
 * @returns {string} Tempo formatado
 */
export function formatSeconds(seconds) {
  if (!seconds || isNaN(seconds)) return '0:00'
  const hours = Math.floor(seconds / 3600)
  const minutes = Math.floor((seconds % 3600) / 60)
  const secs = Math.floor(seconds % 60)

  if (hours > 0) {
    return `${hours}:${String(minutes).padStart(2, '0')}:${String(secs).padStart(2, '0')}`
  }
  return `${minutes}:${String(secs).padStart(2, '0')}`
}
