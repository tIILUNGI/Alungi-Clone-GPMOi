<template>
  <component
    :is="componentTag"
    v-bind="componentAttrs"
    :class="buttonClasses"
  >
    <slot />
  </component>
</template>

<script setup>
import { computed, resolveComponent } from 'vue'

const props = defineProps({
  to: {
    type: [String, Object],
    default: null
  },
  href: {
    type: String,
    default: null
  },
  variant: {
    type: String,
    default: 'primary',
    validator: (value) => ['primary', 'secondary', 'ghost'].includes(value)
  },
  size: {
    type: String,
    default: 'md',
    validator: (value) => ['sm', 'md', 'lg'].includes(value)
  },
  type: {
    type: String,
    default: 'button'
  },
  target: {
    type: String,
    default: null
  },
  rel: {
    type: String,
    default: null
  },
  ariaLabel: {
    type: String,
    default: null
  },
  download: {
    type: [Boolean, String],
    default: null
  }
})

const componentTag = computed(() => {
  if (props.to) return resolveComponent('NuxtLink')
  if (props.href) return 'a'
  return 'button'
})

const assignAria = (attrs) => {
  Object.keys(attrs).forEach((key) => {
    if (attrs[key] === null || attrs[key] === undefined) {
      delete attrs[key]
    }
  })
  if (props.ariaLabel) {
    attrs['aria-label'] = props.ariaLabel
  }
  return attrs
}

const componentAttrs = computed(() => {
  if (props.to) {
    return assignAria({ to: props.to })
  }

  if (props.href) {
    return assignAria({ href: props.href, target: props.target, rel: props.rel, download: props.download })
  }

  return assignAria({ type: props.type })
})

const buttonClasses = computed(() => {
  const base = 'inline-flex items-center justify-center rounded-full font-medium tracking-tight transition-all duration-200 focus-visible:outline focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-gpmo-green'

  const variants = {
    primary: 'bg-gpmo-purple text-white hover:bg-[#5a2588] shadow-glow dark:shadow-none',
    secondary:
      'bg-gpmo-green text-gpmo-night hover:bg-[#3bb54d] shadow-glow dark:shadow-none dark:text-white',
    ghost:
      'bg-white text-gpmo-purple ring-1 ring-gpmo-purple/40 hover:ring-gpmo-purple hover:bg-gpmo-purple/5 dark:bg-gpmo-midnight dark:text-slate-100 dark:ring-slate-700 dark:hover:bg-slate-800 dark:hover:ring-gpmo-green'
  }

  const sizes = {
    sm: 'px-4 py-2 text-sm',
    md: 'px-6 py-3 text-base',
    lg: 'px-7 py-3.5 text-lg'
  }

  return [base, variants[props.variant], sizes[props.size]].join(' ')
})
</script>
