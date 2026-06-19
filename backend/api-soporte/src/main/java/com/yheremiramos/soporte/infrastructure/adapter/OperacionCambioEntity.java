package com.yheremiramos.soporte.infrastructure.adapter;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("operacion_cambio")
public class OperacionCambioEntity {

    @Id
    private Long id;

    @Column("user_id")
    private Long userId;

    @Column("nombre_usuario")
    private String nombreUsuario;

    @Column("monto_inicial")
    private BigDecimal montoInicial;

    @Column("monto_final")
    private BigDecimal montoFinal;

    @Column("moneda_origen")
    private String monedaOrigen;

    @Column("moneda_destino")
    private String monedaDestino;

    @Column("tipo_cambio")
    private BigDecimal tipoCambio;

    @Column("fecha_proceso")
    private LocalDateTime fechaProceso;
}
