package com.yheremiramos.soporte.application.usecase;

import com.yheremiramos.soporte.domain.model.TipoCambio;
import com.yheremiramos.soporte.domain.port.TipoCambioRepository;
import com.yheremiramos.soporte.infrastructure.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BuscarTipoCambioUseCase {

    private final TipoCambioRepository tipoCambioRepository;

    public Mono<TipoCambio> execute(String monedaOrigen, String monedaDestino) {
        return tipoCambioRepository
                .findByMonedaOrigenAndMonedaDestino(
                        monedaOrigen.toUpperCase(),
                        monedaDestino.toUpperCase()
                )
                .switchIfEmpty(Mono.error(new NotFoundException(
                        "No se encontró tipo de cambio para " + monedaOrigen + " → " + monedaDestino
                )));
    }
}
