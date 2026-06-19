package com.yheremiramos.experiencia.domain.port;

import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public interface TipoCambioPort {
    Mono<BigDecimal> obtenerTasa(String monedaOrigen, String monedaDestino);
}
