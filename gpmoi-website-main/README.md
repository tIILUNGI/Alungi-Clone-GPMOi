# Academia Ilungi Website

Marketing website for the Academia Ilungi (Academia Ilungi) built with Nuxt 3, Vue 3 (Composition API) and Tailwind CSS. The project implements advanced SEO, accessibility, and performance optimisations to showcase the institute's certifications, membership, learning programmes, and partner ecosystem.

## ✨ Highlights

- **Nuxt 3 + Composition API** architecture with reusable components and global layout.
- **Tailwind CSS** design system aligned with the Academia Ilungi brand palette.
- **Advanced SEO** via canonical links, dynamic meta tags, open graph, JSON-LD schema, sitemap, and robots configuration.
- **Performance oriented**: responsive images (`@nuxt/image`), preconnect, lazy-loaded media, motion animations, and prerendered static routes.
- **Accessibility** improvements including semantic headings, skip links, focus states and colour contrast.
- **Analytics-ready** with optional Google Analytics integration via `NUXT_PUBLIC_GA_ID` environment variable.

## 🧱 Project Structure

```
.
├── app.vue
├── assets/
│   └── css/tailwind.css
├── components/
│   ├── AppFooter.vue
│   ├── AppHeader.vue
│   ├── sections/home/*.vue
│   └── ui/*.vue
├── composables/
│   ├── useNavigation.js
│   └── usePageSeo.js
├── layouts/default.vue
├── pages/
│   ├── certification.vue
│   ├── explore.vue
│   ├── index.vue
│   ├── learning.vue
│   └── membership.vue
├── plugins/
│   ├── analytics.client.js
│   └── motion.client.js
├── public/
│   ├── images/gpmo.png
│   ├── images/gpmo-mark.png
│   └── site.webmanifest
├── nuxt.config.js
├── tailwind.config.js
└── README.md
```

## 🛠️ Getting Started

1. Install dependencies:
   ```bash
   npm install
   ```
2. Start the development server:
   ```bash
   npm run dev
   ```
3. Build for production:
   ```bash
   npm run build
   ```
4. Preview the production build locally:
   ```bash
   npm run preview
   ```

> ℹ️ Set `NUXT_PUBLIC_GA_ID` in a `.env` file to enable Google Analytics (e.g. `G-XXXXXXXX`). Leave unset to disable tracking scripts.

## 🧩 Key Features

- **Global layout** (`layouts/default.vue`) with accessible skip link, sticky header, and consistent footer.
- **Hero & content sections** extracted into dedicated components for clarity and reuse.
- **SEO utility** (`usePageSeo.js`) to streamline meta generation per route, including JSON-LD schema injection.
- **Navigation composable** to maintain a single source of truth for top-level routes.
- **Nuxt modules**: Tailwind CSS, Nuxt Image, VueUse, Motion, simple sitemap, and robots.
- **Performance tweaks**: route prerendering, responsive images, gradient backgrounds, and micro-interactions powered by VueUse Motion.

## 🔐 Accessibility & UX

- Semantic heading hierarchy and descriptive text.
- Focus-visible outlines and high-contrast palette based on brand colours (#7030A0, #47D45A).
- Skip-to-content link and keyboard-friendly navigation menus.
- Responsive grid/flex layouts tested for mobile-first experience.

## 📈 SEO & Analytics

- Canonical URLs, dynamic meta tags, Open Graph and Twitter cards.
- JSON-LD for Organisation, Membership, Course Catalog, Educational Organization, and WebPage schemas.
- Automated `sitemap.xml` and `robots.txt` via Nuxt modules.
- Optional Google Analytics integration through runtime configuration.

## 🔮 Future Enhancements

1. Integrate CMS (e.g. Storyblok, Sanity) for dynamic content management.
2. Add localisation/i18n to support multilingual audiences.
3. Implement contact and lead capture forms integrated with CRM workflows.
4. Expand blog section into a dynamic listing with pagination and SEO-friendly article pages.
5. Add automated testing (unit + e2e) and CI pipelines for continuous deployment.

## 📦 NPM Scripts

- `npm run dev` – start the Nuxt development server.
- `npm run build` – create the production build.
- `npm run preview` – preview the production build locally.
- `npm run generate` – generate a static version of the site.
- `npm run lint` – run ESLint across `.vue` and `.js` files.

## 🚢 Docker Swarm Deployment

1. Build and push the production image (update the tag as needed):
   ```bash
   docker buildx build -t mauropm1998/Academia Ilungi-site:latest .
   docker push mauropm1998/Academia Ilungi-site:latest
   ```
2. Deploy the stack on the existing `select` overlay network managed by Traefik:
   ```bash
   docker stack deploy -c deploy/Academia Ilungi-site-stack.yml Academia Ilungi-site
   ```
3. Validate rollout:
   ```bash
   docker service ls
   docker service ps Academia Ilungi-site_Academia Ilungi_site
   ```

---
Built with care to deliver a performant, accessible, and search-optimised experience for the Academia Ilungi.
