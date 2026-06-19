# conversor-mfe

**Autor:** YheremiRamos  
**Puerto:** 3001  
**Stack:** Vue 3 · Vite · @originjs/vite-plugin-federation · Composition API (`<script setup>`)

---

## Responsabilidad

Micro-frontend remoto que implementa el conversor de moneda. Se expone como módulo federado y es consumido dinámicamente por `shell-app` (Angular 19). Funciona como componente independiente montado en el DOM del shell.

---

## Estructura

```
src/
├── mount.js            → función mount() exportada para Module Federation
└── components/
    └── ConversorApp.vue → componente principal (formulario + resultado + historial de sesión)
```

---

## Funcionamiento

1. El shell Angular llama `loadRemoteModule('conversor', './ConversorApp')` y obtiene `{ mount }`.
2. `mount(element)` crea la app Vue y la monta en el `<div>` del wrapper Angular.
3. El componente llama directamente a `http://localhost:8080/api/tipo-cambio` con el JWT del `localStorage`.

---

## Formulario

| Campo          | Descripción                              |
|----------------|------------------------------------------|
| ID Usuario     | userId GoRest para auditoría             |
| Monto          | Cantidad a convertir                     |
| Moneda Origen  | USD / PEN / EUR / COP / MXN / BRL / GBP |
| Moneda Destino | Mismo catálogo, con botón swap ⇄         |

Al confirmar, muestra: nombre del usuario (GoRest), monto inicial, tasa aplicada y monto final. Mantiene historial de las últimas 5 operaciones de la sesión.

---

## Module Federation

```js
// vite.config.js
federation({
  name: 'conversor',
  filename: 'remoteEntry.js',
  exposes: { './ConversorApp': './src/mount.js' },
  shared: ['vue']
})
```

El plugin `nativeFederationCompat` genera `dist/remoteEntry.json` en el build para compatibilidad con `@angular-architects/native-federation`.

---

## Iniciar (desarrollo con hot-reload)

```bash
npm install
npm run dev
```

## Iniciar (producción — requerido para Module Federation)

```bash
npm run build
npm run preview
```

> El shell Angular consume el build estático (`remoteEntry.json`). En modo `dev`, el `remoteEntry.json` no se genera, por lo que se debe usar `build + preview`.
