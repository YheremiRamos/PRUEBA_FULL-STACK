# api-soporte

**Autor:** YheremiRamos  
**Puerto:** 8081  
**Stack:** Java 21 · Spring Boot 3.3 · Spring WebFlux · R2DBC · H2 (in-memory) · OpenAPI 3

---

## Responsabilidad

Microservicio interno de soporte. Administra el catálogo de **tasas de cambio** (CRUD) y persiste el registro de **operaciones de cambio** para auditoría. Es consumido exclusivamente por `api-experiencia` vía WebClient.

---

## Arquitectura

Diseño hexagonal (DDD):

```
domain/
  model/      → TipoCambio, OperacionCambio
  port/       → TipoCambioRepository, OperacionCambioRepository

application/
  usecase/    → BuscarTipoCambioUseCase, ListarTiposCambioUseCase,
                RegistrarTipoCambioUseCase, ActualizarTipoCambioUseCase,
                RegistrarOperacionUseCase, ListarOperacionesUseCase

infrastructure/
  adapter/    → TipoCambioEntity, OperacionCambioEntity,
                TipoCambioR2dbcRepository, OperacionCambioR2dbcRepository,
                TipoCambioRepositoryAdapter, OperacionCambioRepositoryAdapter
  web/        → TipoCambioController, OperacionCambioController
  dto/        → TipoCambioRequest, ActualizarTasaRequest,
                OperacionCambioRequest, ApiResponse<T>
  security/   → SecurityConfig (permitAll — confianza interna)
  config/     → DatabaseConfig (R2DBC + H2)
  exception/  → GlobalExceptionHandler, NotFoundException
```

---

## Endpoints

### Tasas de cambio

| Método | Ruta                                          | Descripción                  |
|--------|-----------------------------------------------|------------------------------|
| GET    | `/api/tipo-cambio`                            | Lista todas las tasas        |
| GET    | `/api/tipo-cambio/buscar?origen=X&destino=Y`  | Busca tasa por par           |
| POST   | `/api/tipo-cambio`                            | Registra nueva tasa          |
| PUT    | `/api/tipo-cambio/{id}`                       | Actualiza tasa existente     |

### Operaciones (auditoría)

| Método | Ruta                                 | Descripción                      |
|--------|--------------------------------------|----------------------------------|
| POST   | `/api/operaciones`                   | Registra una operación de cambio |
| GET    | `/api/operaciones`                   | Lista todas las operaciones      |
| GET    | `/api/operaciones/usuario/{userId}`  | Operaciones por usuario          |

**Swagger UI:** http://localhost:8081/swagger-ui.html

---

## Base de datos H2

- Driver: R2DBC H2 in-memory (`r2dbc:h2:mem:soportedb`)
- Esquema: `schema.sql` — crea tablas `tipo_cambio` y `operacion_cambio`
- Datos iniciales: `data.sql` — 14 pares de monedas precargados (USD/PEN, USD/EUR, EUR/PEN, USD/COP, USD/MXN, USD/BRL, USD/GBP, etc.)
- `spring.sql.init.mode: never` evita doble inicialización con `DatabaseConfig`

---

## Pares de monedas precargados

| Origen | Destino | Tasa   |
|--------|---------|--------|
| USD    | PEN     | 3.78   |
| USD    | EUR     | 0.92   |
| EUR    | USD     | 1.09   |
| USD    | COP     | 4100.0 |
| USD    | MXN     | 17.15  |
| USD    | BRL     | 4.97   |
| USD    | GBP     | 0.79   |
| EUR    | PEN     | 4.13   |
| PEN    | USD     | 0.26   |
| EUR    | GBP     | 0.86   |
| GBP    | USD     | 1.27   |
| COP    | USD     | 0.00024|
| MXN    | USD     | 0.058  |
| BRL    | USD     | 0.20   |

---

## Iniciar

```bash
mvn spring-boot:run
```
