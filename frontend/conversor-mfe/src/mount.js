import { createApp } from 'vue';
import ConversorApp from './components/ConversorApp.vue';

export function mount(el) {
  const app = createApp(ConversorApp);
  app.mount(el);
}
