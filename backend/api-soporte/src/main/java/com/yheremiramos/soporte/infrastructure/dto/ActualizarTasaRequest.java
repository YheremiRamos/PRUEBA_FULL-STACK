package com.yheremiramos.soporte.infrastructure.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ActualizarTasaRequest {

    @NotNull(message = "La nueva tasa es requerida")
    @DecimalMin(value = "0.000001", message = "La tasa debe ser mayor a cero")
    private BigDecimal tasa;
}
