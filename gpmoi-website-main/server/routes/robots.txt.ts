export default defineEventHandler((event) => {
  const config = useRuntimeConfig().public
  const baseUrl = config.siteUrl?.replace(/\/$/, '') || ''

  setHeader(event, 'Content-Type', 'text/plain; charset=utf-8')

  return [
    'User-agent: *',
    'Allow: /',
    baseUrl ? `Sitemap: ${baseUrl}/sitemap.xml` : '',
    baseUrl ? `Host: ${baseUrl}` : ''
  ]
    .filter(Boolean)
    .join('\n')
})
