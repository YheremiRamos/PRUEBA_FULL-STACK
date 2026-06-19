package com.yheremiramos.soporte.infrastructure.adapter;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface TipoCambioR2dbcRepository extends ReactiveCrudRepository<TipoCambioEntity, Long> {
    Mono<TipoCambioEntity> findByMonedaOrigenAndMonedaDestino(String monedaOrigen, String monedaDestino);
}
