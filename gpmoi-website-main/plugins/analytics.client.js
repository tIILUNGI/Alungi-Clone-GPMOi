export default defineNuxtPlugin(() => {
  const config = useRuntimeConfig().public

  if (!config.gaId) return

  useHead({
    script: [
      {
        src: `https://www.googletagmanager.com/gtag/js?id=${config.gaId}`,
        async: true
      },
      {
        children: `
          window.dataLayer = window.dataLayer || [];
          function gtag(){dataLayer.push(arguments);}
          gtag('js', new Date());
          gtag('config', '${config.gaId}', { send_page_view: true });
        `
      }
    ]
  })
})
