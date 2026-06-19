package com.yheremiramos.experiencia.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Value
@Builder
public class RealizarCambioResponse {
    Long userId;
    String nombreUsuario;
    BigDecimal montoInicial;
    String monedaOrigen;
    BigDecimal montoFinal;
    String monedaDestino;
    BigDecimal tipoCambio;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime fechaProceso;
}
