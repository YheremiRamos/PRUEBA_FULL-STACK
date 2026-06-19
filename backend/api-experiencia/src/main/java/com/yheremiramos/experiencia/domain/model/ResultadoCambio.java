package com.yheremiramos.experiencia.domain.model;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
public class ResultadoCambio {
    Long userId;
    String nombreUsuario;
    BigDecimal montoInicial;
    String monedaOrigen;
    BigDecimal montoFinal;
    String monedaDestino;
    BigDecimal tipoCambio;
    LocalDateTime fechaProceso;
}
