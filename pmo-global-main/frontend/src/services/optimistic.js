// Generic optimistic update helper
// usage: optimistic(() => applyLocalChange(), () => apiCall(), () => revertLocalChange())
export async function optimistic(apply, remote, revert, options = {}) {
  const { onError, onSuccess } = options
  let applied = false
  try {
    apply(); applied = true
    const result = await remote()
    onSuccess && onSuccess(result)
    return { ok: true, result }
  } catch (e) {
    if (applied) {
      try { revert() } catch (revertErr) { console.warn('Rollback failed', revertErr) }
    }
    onError && onError(e)
    return { ok: false, error: e }
  }
}

// Specialized helper for list item patch
// optimisticListItem(listRef, id, partial, () => api.patch(id, partial))
export async function optimisticListItem(listRef, id, partial, remote, key = 'id') {
  const idx = listRef.value.findIndex(i => i[key] === id)
  if (idx === -1) return { ok: false, error: 'not-found' }
  const prev = { ...listRef.value[idx] }
  Object.assign(listRef.value[idx], partial)
  try {
    const res = await remote()
    return { ok: true, result: res }
  } catch (e) {
    listRef.value[idx] = prev
    return { ok: false, error: e }
  }
}
