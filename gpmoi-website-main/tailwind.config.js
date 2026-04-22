import tailwindforms from '@tailwindcss/forms'
import tailwindTypography from '@tailwindcss/typography'

/** @type {import('tailwindcss').Config} */
export default {
  darkMode: 'class',
  content: [
    './components/**/*.{vue,js}',
    './layouts/**/*.vue',
    './pages/**/*.vue',
    './composables/**/*.{js,vue}',
    './plugins/**/*.{js,vue}',
    './app.{js,vue}',
    './error.vue'
  ],
  theme: {
    extend: {
      colors: {
        'gpmo-purple': '#3F51B5', // Indigo primary
        'gpmo-green': '#00BFA5',  // Teal secondary
        'gpmo-dark': '#0F172A',
        'gpmo-night': '#0B1120',
        'gpmo-midnight': '#111827',
        'gpmo-sand': '#F8FAFC'
      },
      fontFamily: {
        sans: ['Inter', 'system-ui', 'sans-serif']
      },
      boxShadow: {
        glow: '0 20px 45px -18px rgba(112, 48, 160, 0.35)',
        card: '0 24px 52px -26px rgba(15, 23, 42, 0.35)'
      },
      maxWidth: {
        '8xl': '90rem'
      },
      backgroundImage: {
        'radial-glow': 'radial-gradient(circle at top left, rgba(112,48,160,0.18), transparent 55%)'
      }
    }
  },
  plugins: [tailwindforms, tailwindTypography]
}
