-- =============================================
-- BANCO PICHINCHA — API SOPORTE
-- Schema de base de datos H2
-- Autor: YheremiRamos
-- =============================================

CREATE TABLE IF NOT EXISTS tipo_cambio (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    moneda_origen       VARCHAR(3)     NOT NULL,
    moneda_destino      VARCHAR(3)     NOT NULL,
    tasa                DECIMAL(14, 6) NOT NULL,
    activo              BOOLEAN        NOT NULL DEFAULT TRUE,
    fecha_actualizacion TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_par_monedas UNIQUE (moneda_origen, moneda_destino)
);

CREATE TABLE IF NOT EXISTS operacion_cambio (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id         BIGINT         NOT NULL,
    nombre_usuario  VARCHAR(255)   NOT NULL,
    monto_inicial   DECIMAL(18, 2) NOT NULL,
    monto_final     DECIMAL(18, 2) NOT NULL,
    moneda_origen   VARCHAR(3)     NOT NULL,
    moneda_destino  VARCHAR(3)     NOT NULL,
    tipo_cambio     DECIMAL(14, 6) NOT NULL,
    fecha_proceso   TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP
);
