package com.yheremiramos.soporte.domain.model;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
public class TipoCambio {
    Long id;
    String monedaOrigen;
    String monedaDestino;
    BigDecimal tasa;
    boolean activo;
    LocalDateTime fechaActualizacion;
}
