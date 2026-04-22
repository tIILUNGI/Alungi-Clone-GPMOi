# Certifications Admin Module

This directory contains modular components used by the refactored `CertificationsAdmin.vue` page.

## Components

- `CertificationStats.vue` – Displays key certification KPIs (total, active, inactive, average passing score) using Heroicons with an optional loading skeleton.
- `CertificationTable.vue` – Data table wrapper providing heroicon-based level/status pill rendering and action buttons (view/edit/activate/deactivate/delete/restore) via emitted events.

## Interaction Flow

`CertificationsAdmin.vue` orchestrates:
1. Server-side pagination: requests paged data (`page`, `size`, `q`, `status`, `deleted`). Sorting is currently disabled in UI until backend support is available.
2. Filters are directly integrated in the main component with manual Apply/Clear buttons.
3. Table renders the current page (no longer holds the entire dataset in memory).
4. Bulk selection enabled: selected rows drive a contextual bulk toolbar (activate / deactivate / delete / restore).
5. Single-item & bulk actions use optimistic UI updates with rollback via `optimisticListItem` helper.
6. Advanced form (`CertificationsForm.vue`) covers extended domain fields (pricing, scheduling, exam config, security, certificate) organized in collapsible panels without requiring JSX.
8. All state-changing actions (activate, deactivate, delete, restore) use global confirmation (`uiStore.confirm`).

## Global Confirmation API

Provided by `uiStore.confirm(opts)` returning a `Promise<boolean>`; the dialog lives globally in `App.vue` as `<ConfirmDialog />`.

Example usage:
```js
const confirmed = await uiStore.confirm({
  title: 'Delete Certification',
  message: 'This will soft-delete the certification. Continue?',
  confirmText: 'Delete'
});
if (confirmed) { /* proceed */ }
```

## Implemented Enhancements
- Server-side pagination (sorting pending backend support).
- Debounced server search & filter mapping (quick filters -> status filter).
- Extended advanced form with domain sections (pricing, scheduling, exam configuration, security, certificate issuance).
- Bulk actions (activate, deactivate, delete, restore) with contextual toolbar and selection clearing.
- Filter preset persistence (localStorage) with save/apply/delete.
- Optimistic updates + rollback helper (`src/services/optimistic.js`).
- Removal of unsupported sorting controls (clearly indicated in UI).

## Remaining Backlog / Considerations
- Backend sorting support (expose `sort` and `dir` query params).
- Historical metrics to power stat trends in `CertificationStats`.
- Inline row editing (potential future UX improvement).
- Dedicated audit trail view integration once backend endpoint is available.

## Coding Conventions
- Use Heroicons (outline set) for all symbolic actions.
- Keep badges consistent with Tailwind semantic color mapping (green=active, gray=inactive, red=deleted).
- Avoid emojis in admin UI for accessibility and branding consistency.

## Testing Notes
- Mock API module for unit tests of: pagination loader, optimistic rollback (force network error), bulk selection toolbar visibility logic, filter preset creation & retrieval.
- Edge cases: empty result page, deleted-only filters, large page size changes, rollback after failed bulk action mid-loop (remaining operations continue).

## Ownership
Maintained as part of the Admin platform modernization initiative. Extend cautiously; prefer adding new focused components over bloating existing ones.
