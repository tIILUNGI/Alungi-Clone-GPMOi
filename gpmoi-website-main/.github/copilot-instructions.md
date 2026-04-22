# GitHub Copilot Instructions

## Project Snapshot
- Nuxt 3 marketing site with Composition API, Tailwind CSS, @nuxt/image, @vueuse/motion, and nuxt-simple-sitemap.
- All pages render inside `layouts/default.vue`, which wires the skip link, sticky `AppHeader`, `<main>` slot, and `AppFooter`.
- `app.vue` applies global font loading, default SEO meta, and reads `useRuntimeConfig().public` for site defaults.

## Core Patterns
- Page files call `usePageSeo(options)` to set title/description, canonical URL, and optional JSON-LD. Always pass an explicit `path` when generating non-root routes.
- Schema blocks use `computed` objects to keep them reactive; stringify happens inside the composable.
- Navigation items live in `composables/useNavigation.js`; update there instead of scattering links.
- Dark-mode support comes from `useTheme()` (`composables/useTheme.js`) which wraps `useColorMode`. Use `ThemeToggle` rather than reimplementing toggles.
- Buttons and links should use `BaseButton` to inherit shared styling/variants. Set `to` for Nuxt routes, `href` for externals.
- Wrap content sections with `BaseContainer` and choose an appropriate `size` (`default|wide|full`) for consistent gutters.
- Motion/animations use the globally registered `<Motion>` component via the `@vueuse/motion` plugin (`plugins/motion.*`). Prefer it over manual transitions.

## Styling & Assets
- Tailwind theme tokens are defined in `tailwind.config.js`; favour custom colours like `gpmo-purple`, `gpmo-green`, etc.
- Global typography and link behaviour are extended in `assets/css/tailwind.css`; rely on these instead of duplicating styles.
- Images should use `<NuxtImg>` for responsive/optimized loading. Default OG image path lives in runtime config.

## SEO & Content Ops
- Runtime config (`nuxt.config.js`) exposes `siteUrl`, `defaultOgImage`, organization info, and `gaId`. Access via `useRuntimeConfig().public`.
- Enable Google Analytics by setting `NUXT_PUBLIC_GA_ID`; the `analytics.client.js` plugin injects the gtag scripts automatically.
- `nuxt-simple-sitemap` and the custom `server/routes/robots.txt.ts` rely on `siteUrl`; ensure new routes are either auto-discovered or added to `sitemap.routes` and `nitro.prerender.routes`.

## Developer Workflow
- Install deps: `npm install`; local dev: `npm run dev` (Nuxt server). Production build: `npm run build`; static export: `npm run generate`; preview: `npm run preview`.
- Lint Vue/JS via `npm run lint` (ESLint with `eslint-plugin-vue`). Fix issues before committing.
- When adding client-only features, place plugins in `plugins/*.client.js` to avoid SSR mismatches.

## Contribution Tips
- Prefer composition utilities/composables for shared logic; check `composables/` before adding new helpers.
- Keep copy decks in sync with `site.txt`, which captures the long-form marketing content used across sections.
- For new sections, follow the structure in `components/sections/home/*`: Tailwind utility classes, motion hooks, and CTAs via base components.
- Respect accessibility patterns: maintain heading hierarchy, use ARIA labels like in `AppHeader`, and keep the skip link intact.

> Let me know if any flow or convention above needs clarification so we can refine these instructions further.
