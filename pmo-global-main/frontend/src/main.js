import { createApp } from 'vue';
import { createPinia } from 'pinia';
import piniaPersist from 'pinia-plugin-persistedstate';
import draggable from 'vuedraggable';
import App from './App.vue';
import router from './router';
import i18n from './plugins/i18n';
import './assets/styles.css';

const pinia = createPinia();
pinia.use(piniaPersist);

const app = createApp(App);
app.use(pinia).use(router).use(i18n);
app.component('draggable', draggable);
app.mount('#app');
