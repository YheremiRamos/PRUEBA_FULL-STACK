package com.yheremiramos.experiencia.infrastructure.adapter;

import com.yheremiramos.experiencia.domain.port.TipoCambioPort;
import com.yheremiramos.experiencia.infrastructure.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class SoporteTipoCambioAdapter implements TipoCambioPort {

    private final WebClient soporteWebClient;

    @Override
    public Mono<BigDecimal> obtenerTasa(String monedaOrigen, String monedaDestino) {
        return soporteWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/tipo-cambio/buscar")
                        .queryParam("origen", monedaOrigen.toUpperCase())
                        .queryParam("destino", monedaDestino.toUpperCase())
                        .build())
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    Map<?, ?> data = (Map<?, ?>) response.get("data");
                    Object tasa = data.get("tasa");
                    return new BigDecimal(tasa.toString());
                })
                .onErrorMap(WebClientResponseException.NotFound.class,
                        e -> new NotFoundException("No existe tasa de cambio para "
                                + monedaOrigen + " → " + monedaDestino))
                .doOnError(e -> log.error("Error obteniendo tasa {}->{}: {}", monedaOrigen, monedaDestino, e.getMessage()));
    }
}
