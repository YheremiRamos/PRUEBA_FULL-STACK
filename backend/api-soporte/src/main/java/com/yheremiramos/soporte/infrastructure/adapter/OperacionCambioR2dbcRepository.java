package com.yheremiramos.soporte.infrastructure.adapter;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface OperacionCambioR2dbcRepository extends ReactiveCrudRepository<OperacionCambioEntity, Long> {
    Flux<OperacionCambioEntity> findByUserId(Long userId);
}
