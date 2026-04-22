import { defineConfig } from 'vite';
import vue from '@vitejs/plugin-vue';
import { resolve } from 'path';
import { copyFileSync, cpSync, existsSync, mkdirSync } from 'fs';

// Inline plugin to make self-hosted TinyMCE assets available
function tinymcePlugin() {
  const tinymceSrc = resolve(__dirname, 'node_modules/tinymce');
  const tinymceDest = resolve(__dirname, 'public/tinymce');

  return {
    name: 'vite-plugin-tinymce',
    buildStart() {
      if (!existsSync(tinymceDest)) {
        cpSync(tinymceSrc, tinymceDest, { recursive: true });
        console.log('[tinymce] Copied assets to public/tinymce');
      }
    }
  };
}

export default defineConfig({
  plugins: [vue(), tinymcePlugin()],
  resolve: {
    alias: {
      '@': resolve(__dirname, 'src')
    }
  },
  server: {
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
        secure: false
      }
    }
  }
});
