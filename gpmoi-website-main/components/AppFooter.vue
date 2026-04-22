<template>
  <footer class="border-t border-slate-200 bg-gpmo-night text-slate-200 dark:border-slate-800/60">
    <BaseContainer size="wide">
      <div class="grid gap-10 py-12 lg:grid-cols-[2fr,1fr,1fr]">
        <div class="space-y-5">
          <NuxtLink
            to="/"
            class="inline-flex items-center gap-3"
          >
            <img
              src="/Logo.png"
              alt="Academia Ilungi logo"
              class="h-14 w-auto rounded-3xl bg-white/5 p-2 object-contain"
              style="object-position: center"
              width="400"
              height="140"
              loading="lazy"
              decoding="async"
            />
          </NuxtLink>
        </div>

        <div>
          <h3 class="text-sm font-semibold uppercase tracking-widest text-slate-100">Quick Links</h3>
          <nav class="mt-4 flex flex-col gap-3 text-sm text-slate-300">
            <NuxtLink
              v-for="item in navigation"
              :key="item.to"
              :to="item.to"
              class="transition-colors hover:text-gpmo-green"
            >
              {{ item.label }}
            </NuxtLink>
            <a
              href="https://app.ailungi.org/auth/sign-in"
              class="transition-colors hover:text-gpmo-green"
            >
              Member Login
            </a>
            <a
              href="https://app.ailungi.org/auth/register"
              class="transition-colors hover:text-gpmo-green"
            >
              Create Account
            </a>
          </nav>
        </div>

        <div class="space-y-8">
          <div>
            <h3 class="text-sm font-semibold uppercase tracking-widest text-slate-100">Resources</h3>
            <ul class="mt-4 space-y-3 text-sm text-slate-300">
              <li>
                <NuxtLink
                  to="/certification"
                  class="transition-colors hover:text-gpmo-green"
                >
                  Certifications
                </NuxtLink>
              </li>
              <li>
                <NuxtLink
                  to="/certification/verify"
                  class="transition-colors hover:text-gpmo-green"
                >
                  Verify Certificate
                </NuxtLink>
              </li>
              <li>
                <NuxtLink
                  to="/learning"
                  class="transition-colors hover:text-gpmo-green"
                >
                  Training & Learning
                </NuxtLink>
              </li>
              <li>
                <NuxtLink
                  to="/explore"
                  class="transition-colors hover:text-gpmo-green"
                >
                  Partners & Insights
                </NuxtLink>
              </li>
            </ul>
          </div>

          <!-- Legal section removed -->
        </div>
      </div>
      
      <div class="flex flex-col items-center justify-between gap-6 border-t border-slate-700/60 py-8 text-xs text-slate-400 md:flex-row">
        <p>© {{ currentYear }} Academia Ilungi. All rights reserved.</p>
        
        <img
          src="/Info.png"
          alt="Academia Ilungi Partnerships"
          class="h-10 w-auto object-contain opacity-70 transition-opacity hover:opacity-100"
          loading="lazy"
          decoding="async"
        />

        <a
          href="/sitemap.xml"
          class="transition-colors hover:text-gpmo-green"
        >Sitemap</a>
      </div>
    </BaseContainer>
  </footer>
</template>

<script setup>
const navigation = useNavigation()
const currentYear = new Date().getFullYear()
</script>
