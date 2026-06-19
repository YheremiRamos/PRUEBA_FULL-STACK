# Banco Pichincha — Reto Full Stack

**Autor:** YheremiRamos  
**Stack:** Java 21 · Spring Boot 3.3 · WebFlux · Angular 19 · Vue 3 · Module Federation · R2DBC · H2 · JWT

---

## Descripción

Sistema de conversión de moneda compuesto por dos microservicios reactivos (Spring WebFlux) y un frontend micro-frontend (Angular 19 + Vue 3 via Module Federation).

El flujo principal: el usuario se autentica con JWT, ingresa un monto y par de monedas, el sistema valida su identidad en **GoRest API**, aplica la tasa de cambio registrada en base de datos y persiste la operación para auditoría.

---

## Estructura

```
PRUEBA/
├── backend/
│   ├── api-experiencia/      # Puerto 8080 — Auth JWT, GoRest, proxy de operaciones
│   └── api-soporte/          # Puerto 8081 — CRUD tasas de cambio, auditoría de operaciones
├── frontend/
│   ├── shell-app/            # Puerto 4200 — Angular 19 (host Module Federation)
│   └── conversor-mfe/        # Puerto 3001 — Vue 3 (remote Module Federation)
└── postman/
    └── pichincha-reto.postman_collection.json
```

---

## Levantamiento rápido

```bash
# 1. API Experiencia
cd backend/api-experiencia && mvn spring-boot:run

# 2. API Soporte
cd backend/api-soporte && mvn spring-boot:run

# 3. Conversor MFE (Vue 3)
cd frontend/conversor-mfe && npm install && npm run build && npm run preview

# 4. Shell App (Angular 19)
cd frontend/shell-app && npm install && npm start
```

| Servicio       | URL                        |
|----------------|----------------------------|
| api-experiencia | http://localhost:8080      |
| api-soporte     | http://localhost:8081      |
| conversor-mfe   | http://localhost:3001      |
| shell-app       | http://localhost:4200      |

---

## Credenciales de prueba

| Usuario   | Contraseña     | userId GoRest |
|-----------|----------------|---------------|
| yheremir  | Pichincha2024! | 8512080       |
| admin     | admin123       | 8512076       |

---

## Flujo de autenticación

1. `POST /api/auth/login` → JWT firmado HS256, expira en 1 hora
2. Angular `JwtInterceptor` agrega `Authorization: Bearer <token>` a cada request
3. `JwtAuthenticationFilter` valida el token en api-experiencia vía `ReactiveSecurityContextHolder`
4. api-soporte permite todas las peticiones (confianza interna entre microservicios)

---

## Postman

Importar `postman/pichincha-reto.postman_collection.json`.

Variables precargadas: `BASE_EXP=http://localhost:8080`, `BASE_SOP=http://localhost:8081`.  
Ejecutar **Login (yheremir)** primero — el token se guarda automáticamente en `{{TOKEN}}`.

---

*YheremiRamos — Banco Pichincha Reto Full Stack*
