package com.yheremiramos.soporte.domain.port;

import com.yheremiramos.soporte.domain.model.TipoCambio;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public interface TipoCambioRepository {
    Mono<TipoCambio> findByMonedaOrigenAndMonedaDestino(String monedaOrigen, String monedaDestino);
    Mono<TipoCambio> findById(Long id);
    Flux<TipoCambio> findAll();
    Mono<TipoCambio> save(TipoCambio tipoCambio);
    Mono<TipoCambio> actualizarTasa(Long id, BigDecimal nuevaTasa);
}
