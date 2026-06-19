package com.yheremiramos.soporte.infrastructure.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class TipoCambioRequest {

    @NotBlank(message = "La moneda de origen es requerida")
    @Size(min = 3, max = 3, message = "La moneda debe tener 3 caracteres (ej: USD)")
    private String monedaOrigen;

    @NotBlank(message = "La moneda de destino es requerida")
    @Size(min = 3, max = 3, message = "La moneda debe tener 3 caracteres (ej: PEN)")
    private String monedaDestino;

    @NotNull(message = "La tasa es requerida")
    @DecimalMin(value = "0.000001", message = "La tasa debe ser mayor a cero")
    private BigDecimal tasa;
}
