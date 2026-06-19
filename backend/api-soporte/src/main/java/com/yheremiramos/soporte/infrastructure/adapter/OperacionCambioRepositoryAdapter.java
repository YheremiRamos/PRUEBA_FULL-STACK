package com.yheremiramos.soporte.infrastructure.adapter;

import com.yheremiramos.soporte.domain.model.OperacionCambio;
import com.yheremiramos.soporte.domain.port.OperacionCambioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class OperacionCambioRepositoryAdapter implements OperacionCambioRepository {

    private final OperacionCambioR2dbcRepository r2dbcRepository;

    @Override
    public Mono<OperacionCambio> save(OperacionCambio operacion) {
        return r2dbcRepository.save(toEntity(operacion)).map(this::toDomain);
    }

    @Override
    public Flux<OperacionCambio> findAll() {
        return r2dbcRepository.findAll().map(this::toDomain);
    }

    @Override
    public Flux<OperacionCambio> findByUserId(Long userId) {
        return r2dbcRepository.findByUserId(userId).map(this::toDomain);
    }

    private OperacionCambio toDomain(OperacionCambioEntity e) {
        return OperacionCambio.builder()
                .id(e.getId())
                .userId(e.getUserId())
                .nombreUsuario(e.getNombreUsuario())
                .montoInicial(e.getMontoInicial())
                .montoFinal(e.getMontoFinal())
                .monedaOrigen(e.getMonedaOrigen())
                .monedaDestino(e.getMonedaDestino())
                .tipoCambio(e.getTipoCambio())
                .fechaProceso(e.getFechaProceso())
                .build();
    }

    private OperacionCambioEntity toEntity(OperacionCambio o) {
        return OperacionCambioEntity.builder()
                .id(o.getId())
                .userId(o.getUserId())
                .nombreUsuario(o.getNombreUsuario())
                .montoInicial(o.getMontoInicial())
                .montoFinal(o.getMontoFinal())
                .monedaOrigen(o.getMonedaOrigen())
                .monedaDestino(o.getMonedaDestino())
                .tipoCambio(o.getTipoCambio())
                .fechaProceso(o.getFechaProceso())
                .build();
    }
}
