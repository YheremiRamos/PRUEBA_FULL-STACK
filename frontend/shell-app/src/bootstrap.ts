import { bootstrapApplication } from '@angular/platform-browser';
import { AppComponent } from './app/app.component';
import { appConfig } from './app/app.config';

console.log('[bootstrap.ts] Starting bootstrapApplication...');

bootstrapApplication(AppComponent, appConfig)
  .then(() => console.log('[bootstrap.ts] ✅ App bootstrapped successfully!'))
  .catch(err => console.error('[bootstrap.ts] ❌ Bootstrap failed:', err));
