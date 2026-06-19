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
@Table("tipo_cambio")
public class TipoCambioEntity {

    @Id
    private Long id;

    @Column("moneda_origen")
    private String monedaOrigen;

    @Column("moneda_destino")
    private String monedaDestino;

    private BigDecimal tasa;

    private boolean activo;

    @Column("fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
}
