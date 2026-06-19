# shell-app

**Autor:** YheremiRamos  
**Puerto:** 4200  
**Stack:** Angular 19 · TypeScript · @angular-architects/native-federation · RxJS · SCSS

---

## Responsabilidad

Aplicación host del sistema. Gestiona autenticación, navegación protegida y carga dinámica del micro-frontend Vue 3 (`conversor-mfe`) via **Module Federation nativa**.

---

## Estructura

```
src/app/
├── core/
│   ├── guards/       → AuthGuard (protege rutas con token JWT)
│   ├── interceptors/ → JwtInterceptor (agrega Bearer token a cada request HTTP)
│   └── services/
│       ├── auth.service.ts   → login, logout, estado del usuario (Signal)
│       └── api.service.ts    → llamadas HTTP a api-experiencia (8080)
├── features/
│   ├── login/        → formulario de inicio de sesión
│   ├── dashboard/    → perfil GoRest + últimas 5 operaciones
│   ├── history/      → historial completo con filtro por moneda
│   ├── conversor/    → wrapper que carga el MFE Vue 3
│   └── not-found/    → página 404
└── federation.manifest.json  → apunta a http://localhost:3001/remoteEntry.json
```

---

## Rutas

| Ruta         | Componente               | Guard     |
|--------------|--------------------------|-----------|
| `/login`     | LoginComponent           | —         |
| `/dashboard` | DashboardComponent       | AuthGuard |
| `/history`   | HistoryComponent         | AuthGuard |
| `/conversor` | ConversorWrapperComponent| AuthGuard |
| `/`          | → redirect `/login`      | —         |

---

## Module Federation

- **Host:** shell-app (Angular 19, Native Federation)
- **Remote:** `conversor` → `http://localhost:3001/remoteEntry.json`
- Carga el módulo con `loadRemoteModule('conversor', './ConversorApp')` y llama `mount(element)` para montar el componente Vue en el DOM.

---

## Iniciar

```bash
npm install
npm start
```

App disponible en: http://localhost:4200
