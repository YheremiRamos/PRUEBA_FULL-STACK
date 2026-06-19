package com.yheremiramos.soporte.domain.model;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
public class OperacionCambio {
    Long id;
    Long userId;
    String nombreUsuario;
    BigDecimal montoInicial;
    BigDecimal montoFinal;
    String monedaOrigen;
    String monedaDestino;
    BigDecimal tipoCambio;
    LocalDateTime fechaProceso;
}
