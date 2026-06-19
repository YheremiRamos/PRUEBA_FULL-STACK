# api-experiencia

**Autor:** YheremiRamos  
**Puerto:** 8080  
**Stack:** Java 21 · Spring Boot 3.3 · Spring WebFlux · Spring Security WebFlux · R2DBC · JWT (JJWT 0.12) · OpenAPI 3

---

## Responsabilidad

API pública y punto de entrada del sistema. Gestiona autenticación JWT, valida usuarios contra **GoRest API** (API externa pública), aplica el tipo de cambio solicitando la tasa a `api-soporte`, y persiste la operación para auditoría.

---

## Arquitectura

Diseño hexagonal (DDD) con separación estricta de capas:

```
domain/
  model/      → entidades inmutables (@Value @Builder): User, GoRestUser,
                SolicitudCambio, ResultadoCambio, OperacionCambio
  port/       → interfaces (contratos de puertos): AuthPort, GoRestPort,
                TipoCambioPort, RegistrarOperacionPort, ListarOperacionesPort

application/
  usecase/    → orquestadores reactivos: AuthenticateUserUseCase,
                RealizarCambioUseCase, GetGoRestUserUseCase,
                ListarOperacionesUseCase

infrastructure/
  adapter/    → implementaciones: InMemoryAuthAdapter, GoRestWebClientAdapter,
                SoporteTipoCambioAdapter, SoporteRegistrarOperacionAdapter,
                SoporteListarOperacionesAdapter
  security/   → JwtTokenProvider, JwtAuthenticationFilter (sin @Component),
                SecurityConfig (SecurityWebFilterChain)
  web/        → AuthController, UserController, TipoCambioController,
                OperacionController
  dto/        → LoginRequest/Response, RealizarCambioRequest/Response,
                ApiResponse<T>
  config/     → WebClientConfig, OpenApiConfig
  exception/  → GlobalExceptionHandler, NotFoundException,
                UnauthorizedException
```

---

## Endpoints

| Método | Ruta                               | Auth | Descripción                          |
|--------|------------------------------------|------|--------------------------------------|
| POST   | `/api/auth/login`                  | No   | Login → devuelve JWT                 |
| GET    | `/api/users/{userId}`              | JWT  | Consulta perfil en GoRest API        |
| POST   | `/api/tipo-cambio`                 | JWT  | Realiza conversión de moneda         |
| GET    | `/api/operaciones`                 | JWT  | Todas las operaciones (proxy)        |
| GET    | `/api/operaciones/usuario/{userId}`| JWT  | Operaciones por usuario (proxy)      |

**Swagger UI:** http://localhost:8080/swagger-ui.html

---

## Seguridad

- `JwtAuthenticationFilter` se registra **solo** via `addFilterBefore()` en `SecurityConfig` (sin `@Component`) para evitar doble registro como `WebFilter`.
- Rutas públicas: `/api/auth/**`, `/v3/api-docs/**`, `/swagger-ui/**`, `/actuator/**`
- Todas las demás requieren `Bearer <token>` válido.

---

## Integración GoRest

- Token Bearer: `a77fbdab0c28a07d5ad31b0d9542dddbb56a6cfd97b1357c3710a669c0c92e81`
- Base URL: `https://gorest.co.in/public/v2`
- Si GoRest no encuentra el `userId`, el sistema usa el username del JWT como `fallbackNombre` (no falla la operación).

---

## Iniciar

```bash
mvn spring-boot:run
```

---

## Usuarios en memoria

| Username  | Password       | userId GoRest |
|-----------|----------------|---------------|
| yheremir  | Pichincha2024! | 8512080       |
| admin     | admin123       | 8512076       |
