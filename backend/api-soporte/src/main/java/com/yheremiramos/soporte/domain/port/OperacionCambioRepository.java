package com.yheremiramos.soporte.domain.port;

import com.yheremiramos.soporte.domain.model.OperacionCambio;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OperacionCambioRepository {
    Mono<OperacionCambio> save(OperacionCambio operacion);
    Flux<OperacionCambio> findAll();
    Flux<OperacionCambio> findByUserId(Long userId);
}
