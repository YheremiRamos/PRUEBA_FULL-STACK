package com.yheremiramos.soporte.infrastructure.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class OperacionCambioRequest {

    @NotNull(message = "El userId es requerido")
    private Long userId;

    @NotBlank(message = "El nombre de usuario es requerido")
    private String nombreUsuario;

    @NotNull(message = "El monto inicial es requerido")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a cero")
    private BigDecimal montoInicial;

    @NotNull(message = "El monto final es requerido")
    private BigDecimal montoFinal;

    @NotBlank(message = "La moneda de origen es requerida")
    private String monedaOrigen;

    @NotBlank(message = "La moneda de destino es requerida")
    private String monedaDestino;

    @NotNull(message = "El tipo de cambio es requerido")
    private BigDecimal tipoCambio;
}
