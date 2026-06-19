import { initFederation } from '@angular-architects/native-federation';

console.log('[main.ts] Starting initFederation...');

initFederation('/assets/federation.manifest.json')
  .then(() => {
    console.log('[main.ts] initFederation resolved, importing bootstrap...');
    return import('./bootstrap');
  })
  .catch(err => {
    console.error('[main.ts] initFederation failed:', err);
    console.log('[main.ts] Attempting bootstrap anyway...');
    return import('./bootstrap');
  })
  .catch(err => {
    console.error('[main.ts] bootstrap import failed:', err);
  });
