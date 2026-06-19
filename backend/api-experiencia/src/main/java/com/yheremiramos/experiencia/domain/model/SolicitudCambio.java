package com.yheremiramos.experiencia.domain.model;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder
public class SolicitudCambio {
    Long userId;
    BigDecimal monto;
    String monedaOrigen;
    String monedaDestino;
    String fallbackNombre;
}
