package com.yheremiramos.experiencia.infrastructure.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class RealizarCambioRequest {

    @NotNull(message = "El userId es requerido")
    private Long userId;

    @NotNull(message = "El monto es requerido")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a cero")
    private BigDecimal monto;

    @NotBlank(message = "La moneda de origen es requerida")
    @Size(min = 3, max = 3, message = "La moneda debe tener 3 caracteres (ej: USD)")
    private String monedaOrigen;

    @NotBlank(message = "La moneda de destino es requerida")
    @Size(min = 3, max = 3, message = "La moneda debe tener 3 caracteres (ej: PEN)")
    private String monedaDestino;
}
