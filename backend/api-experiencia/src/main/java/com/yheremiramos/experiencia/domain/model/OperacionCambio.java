package com.yheremiramos.experiencia.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OperacionCambio {
    private Long id;
    private Long userId;
    private String nombreUsuario;
    private BigDecimal montoInicial;
    private BigDecimal montoFinal;
    private String monedaOrigen;
    private String monedaDestino;
    private BigDecimal tipoCambio;
    private String fechaProceso;
}
