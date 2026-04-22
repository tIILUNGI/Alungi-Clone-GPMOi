
import type { DefineComponent, SlotsType } from 'vue'
type IslandComponent<T> = DefineComponent<{}, {refresh: () => Promise<void>}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, SlotsType<{ fallback: { error: unknown } }>> & T

type HydrationStrategies = {
  hydrateOnVisible?: IntersectionObserverInit | true
  hydrateOnIdle?: number | true
  hydrateOnInteraction?: keyof HTMLElementEventMap | Array<keyof HTMLElementEventMap> | true
  hydrateOnMediaQuery?: string
  hydrateAfter?: number
  hydrateWhen?: boolean
  hydrateNever?: true
}
type LazyComponent<T> = DefineComponent<HydrationStrategies, {}, {}, {}, {}, {}, {}, { hydrated: () => void }> & T

interface _GlobalComponents {
  'AppFooter': typeof import("../../components/AppFooter.vue")['default']
  'AppHeader': typeof import("../../components/AppHeader.vue")['default']
  'AppLogo': typeof import("../../components/AppLogo.vue")['default']
  'InsightCard': typeof import("../../components/insights/InsightCard.vue")['default']
  'InsightCardFeatured': typeof import("../../components/insights/InsightCardFeatured.vue")['default']
  'InsightFilters': typeof import("../../components/insights/InsightFilters.vue")['default']
  'CertificationsGrid': typeof import("../../components/sections/home/CertificationsGrid.vue")['default']
  'ExploreConnect': typeof import("../../components/sections/home/ExploreConnect.vue")['default']
  'FrameworkSpotlight': typeof import("../../components/sections/home/FrameworkSpotlight.vue")['default']
  'HomeHero': typeof import("../../components/sections/home/HomeHero.vue")['default']
  'LearningOpportunities': typeof import("../../components/sections/home/LearningOpportunities.vue")['default']
  'MembershipInvite': typeof import("../../components/sections/home/MembershipInvite.vue")['default']
  'ValueProposition': typeof import("../../components/sections/home/ValueProposition.vue")['default']
  'BaseButton': typeof import("../../components/ui/BaseButton.vue")['default']
  'BaseContainer': typeof import("../../components/ui/BaseContainer.vue")['default']
  'ThemeToggle': typeof import("../../components/ui/ThemeToggle.vue")['default']
  'NuxtWelcome': typeof import("../../node_modules/nuxt/dist/app/components/welcome.vue")['default']
  'NuxtLayout': typeof import("../../node_modules/nuxt/dist/app/components/nuxt-layout")['default']
  'NuxtErrorBoundary': typeof import("../../node_modules/nuxt/dist/app/components/nuxt-error-boundary.vue")['default']
  'ClientOnly': typeof import("../../node_modules/nuxt/dist/app/components/client-only")['default']
  'DevOnly': typeof import("../../node_modules/nuxt/dist/app/components/dev-only")['default']
  'ServerPlaceholder': typeof import("../../node_modules/nuxt/dist/app/components/server-placeholder")['default']
  'NuxtLink': typeof import("../../node_modules/nuxt/dist/app/components/nuxt-link")['default']
  'NuxtLoadingIndicator': typeof import("../../node_modules/nuxt/dist/app/components/nuxt-loading-indicator")['default']
  'NuxtTime': typeof import("../../node_modules/nuxt/dist/app/components/nuxt-time.vue")['default']
  'NuxtRouteAnnouncer': typeof import("../../node_modules/nuxt/dist/app/components/nuxt-route-announcer")['default']
  'NuxtImg': typeof import("../../node_modules/@nuxt/image/dist/runtime/components/NuxtImg.vue")['default']
  'NuxtPicture': typeof import("../../node_modules/@nuxt/image/dist/runtime/components/NuxtPicture.vue")['default']
  'SiteLink': typeof import("../../node_modules/nuxt-site-config/dist/runtime/nuxt/component/SiteLink.vue")['default']
  'NuxtPage': typeof import("../../node_modules/nuxt/dist/pages/runtime/page")['default']
  'NoScript': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['NoScript']
  'Link': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Link']
  'Base': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Base']
  'Title': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Title']
  'Meta': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Meta']
  'Style': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Style']
  'Head': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Head']
  'Html': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Html']
  'Body': typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Body']
  'NuxtIsland': typeof import("../../node_modules/nuxt/dist/app/components/nuxt-island")['default']
  'LazyAppFooter': LazyComponent<typeof import("../../components/AppFooter.vue")['default']>
  'LazyAppHeader': LazyComponent<typeof import("../../components/AppHeader.vue")['default']>
  'LazyAppLogo': LazyComponent<typeof import("../../components/AppLogo.vue")['default']>
  'LazyInsightCard': LazyComponent<typeof import("../../components/insights/InsightCard.vue")['default']>
  'LazyInsightCardFeatured': LazyComponent<typeof import("../../components/insights/InsightCardFeatured.vue")['default']>
  'LazyInsightFilters': LazyComponent<typeof import("../../components/insights/InsightFilters.vue")['default']>
  'LazyCertificationsGrid': LazyComponent<typeof import("../../components/sections/home/CertificationsGrid.vue")['default']>
  'LazyExploreConnect': LazyComponent<typeof import("../../components/sections/home/ExploreConnect.vue")['default']>
  'LazyFrameworkSpotlight': LazyComponent<typeof import("../../components/sections/home/FrameworkSpotlight.vue")['default']>
  'LazyHomeHero': LazyComponent<typeof import("../../components/sections/home/HomeHero.vue")['default']>
  'LazyLearningOpportunities': LazyComponent<typeof import("../../components/sections/home/LearningOpportunities.vue")['default']>
  'LazyMembershipInvite': LazyComponent<typeof import("../../components/sections/home/MembershipInvite.vue")['default']>
  'LazyValueProposition': LazyComponent<typeof import("../../components/sections/home/ValueProposition.vue")['default']>
  'LazyBaseButton': LazyComponent<typeof import("../../components/ui/BaseButton.vue")['default']>
  'LazyBaseContainer': LazyComponent<typeof import("../../components/ui/BaseContainer.vue")['default']>
  'LazyThemeToggle': LazyComponent<typeof import("../../components/ui/ThemeToggle.vue")['default']>
  'LazyNuxtWelcome': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/welcome.vue")['default']>
  'LazyNuxtLayout': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/nuxt-layout")['default']>
  'LazyNuxtErrorBoundary': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/nuxt-error-boundary.vue")['default']>
  'LazyClientOnly': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/client-only")['default']>
  'LazyDevOnly': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/dev-only")['default']>
  'LazyServerPlaceholder': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/server-placeholder")['default']>
  'LazyNuxtLink': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/nuxt-link")['default']>
  'LazyNuxtLoadingIndicator': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/nuxt-loading-indicator")['default']>
  'LazyNuxtTime': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/nuxt-time.vue")['default']>
  'LazyNuxtRouteAnnouncer': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/nuxt-route-announcer")['default']>
  'LazyNuxtImg': LazyComponent<typeof import("../../node_modules/@nuxt/image/dist/runtime/components/NuxtImg.vue")['default']>
  'LazyNuxtPicture': LazyComponent<typeof import("../../node_modules/@nuxt/image/dist/runtime/components/NuxtPicture.vue")['default']>
  'LazySiteLink': LazyComponent<typeof import("../../node_modules/nuxt-site-config/dist/runtime/nuxt/component/SiteLink.vue")['default']>
  'LazyNuxtPage': LazyComponent<typeof import("../../node_modules/nuxt/dist/pages/runtime/page")['default']>
  'LazyNoScript': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['NoScript']>
  'LazyLink': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Link']>
  'LazyBase': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Base']>
  'LazyTitle': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Title']>
  'LazyMeta': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Meta']>
  'LazyStyle': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Style']>
  'LazyHead': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Head']>
  'LazyHtml': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Html']>
  'LazyBody': LazyComponent<typeof import("../../node_modules/nuxt/dist/head/runtime/components")['Body']>
  'LazyNuxtIsland': LazyComponent<typeof import("../../node_modules/nuxt/dist/app/components/nuxt-island")['default']>
}

declare module 'vue' {
  export interface GlobalComponents extends _GlobalComponents { }
}

export {}
