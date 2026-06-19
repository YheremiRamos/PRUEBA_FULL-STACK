package com.yheremiramos.soporte.infrastructure.adapter;

import com.yheremiramos.soporte.domain.model.TipoCambio;
import com.yheremiramos.soporte.domain.port.TipoCambioRepository;
import com.yheremiramos.soporte.infrastructure.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class TipoCambioRepositoryAdapter implements TipoCambioRepository {

    private final TipoCambioR2dbcRepository r2dbcRepository;

    @Override
    public Mono<TipoCambio> findByMonedaOrigenAndMonedaDestino(String monedaOrigen, String monedaDestino) {
        return r2dbcRepository.findByMonedaOrigenAndMonedaDestino(monedaOrigen, monedaDestino)
                .map(this::toDomain);
    }

    @Override
    public Mono<TipoCambio> findById(Long id) {
        return r2dbcRepository.findById(id)
                .map(this::toDomain)
                .switchIfEmpty(Mono.error(new NotFoundException("Tipo de cambio no encontrado con id: " + id)));
    }

    @Override
    public Flux<TipoCambio> findAll() {
        return r2dbcRepository.findAll().map(this::toDomain);
    }

    @Override
    public Mono<TipoCambio> save(TipoCambio tipoCambio) {
        return r2dbcRepository.save(toEntity(tipoCambio)).map(this::toDomain);
    }

    @Override
    public Mono<TipoCambio> actualizarTasa(Long id, BigDecimal nuevaTasa) {
        return r2dbcRepository.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Tipo de cambio no encontrado con id: " + id)))
                .flatMap(entity -> {
                    entity.setTasa(nuevaTasa);
                    entity.setFechaActualizacion(LocalDateTime.now());
                    return r2dbcRepository.save(entity);
                })
                .map(this::toDomain);
    }

    private TipoCambio toDomain(TipoCambioEntity e) {
        return TipoCambio.builder()
                .id(e.getId())
                .monedaOrigen(e.getMonedaOrigen())
                .monedaDestino(e.getMonedaDestino())
                .tasa(e.getTasa())
                .activo(e.isActivo())
                .fechaActualizacion(e.getFechaActualizacion())
                .build();
    }

    private TipoCambioEntity toEntity(TipoCambio t) {
        return TipoCambioEntity.builder()
                .id(t.getId())
                .monedaOrigen(t.getMonedaOrigen())
                .monedaDestino(t.getMonedaDestino())
                .tasa(t.getTasa())
                .activo(t.isActivo())
                .fechaActualizacion(t.getFechaActualizacion())
                .build();
    }
}
