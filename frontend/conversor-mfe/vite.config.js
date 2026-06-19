import { defineConfig } from 'vite';
import vue from '@vitejs/plugin-vue';
import federation from '@originjs/vite-plugin-federation';
import fs from 'fs';
import path from 'path';

function nativeFederationCompat() {
  let config;
  return {
    name: 'native-federation-compat',
    configResolved(c) { config = c; },
    closeBundle() {
      const outDir = path.resolve(config.build.outDir || 'dist');
      const assetsDir = path.join(outDir, 'assets');
      if (!fs.existsSync(assetsDir)) return;
      const files = fs.readdirSync(assetsDir);
      const exposeFile = files.find(f => f.startsWith('__federation_expose_ConversorApp'));
      if (!exposeFile) return;
      const remoteEntry = {
        name: 'conversor',
        shared: [],
        exposes: [
          {
            key: './ConversorApp',
            outFileName: `assets/${exposeFile}`
          }
        ]
      };
      fs.writeFileSync(
        path.join(outDir, 'remoteEntry.json'),
        JSON.stringify(remoteEntry, null, 2)
      );
    }
  };
}

export default defineConfig({
  plugins: [
    vue(),
    nativeFederationCompat(),
    federation({
      name: 'conversor',
      filename: 'remoteEntry.js',
      exposes: {
        './ConversorApp': './src/mount.js'
      },
      shared: ['vue']
    })
  ],
  build: {
    target: 'esnext',
    minify: false,
    cssCodeSplit: false
  },
  server: {
    port: 3001,
    cors: true,
    headers: {
      'Access-Control-Allow-Origin': '*'
    }
  },
  preview: {
    port: 3001,
    cors: true,
    headers: {
      'Access-Control-Allow-Origin': '*'
    }
  }
});
