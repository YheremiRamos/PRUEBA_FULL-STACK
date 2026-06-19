package com.yheremiramos.experiencia.infrastructure.adapter;

import com.fasterxml.jackson.databind.JsonNode;
import com.yheremiramos.experiencia.domain.model.OperacionCambio;
import com.yheremiramos.experiencia.domain.port.ListarOperacionesPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class SoporteListarOperacionesAdapter implements ListarOperacionesPort {

    private final WebClient soporteWebClient;

    @Override
    public Flux<OperacionCambio> listarPorUsuario(Long userId) {
        return soporteWebClient.get()
                .uri("/api/operaciones/usuario/{userId}", userId)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .flatMapMany(this::extractDataArray)
                .map(this::mapNode)
                .doOnError(e -> log.error("Error listando operaciones de userId={}: {}", userId, e.getMessage()));
    }

    @Override
    public Flux<OperacionCambio> listarTodas() {
        return soporteWebClient.get()
                .uri("/api/operaciones")
                .retrieve()
                .bodyToMono(JsonNode.class)
                .flatMapMany(this::extractDataArray)
                .map(this::mapNode)
                .doOnError(e -> log.error("Error listando todas las operaciones: {}", e.getMessage()));
    }

    private Flux<JsonNode> extractDataArray(JsonNode json) {
        JsonNode data = json.path("data");
        if (data.isMissingNode() || data.isNull() || !data.isArray()) {
            return Flux.empty();
        }
        return Flux.fromIterable(data);
    }

    private OperacionCambio mapNode(JsonNode node) {
        return OperacionCambio.builder()
                .id(node.path("id").asLong())
                .userId(node.path("userId").asLong())
                .nombreUsuario(node.path("nombreUsuario").asText())
                .montoInicial(new BigDecimal(node.path("montoInicial").asText("0")))
                .montoFinal(new BigDecimal(node.path("montoFinal").asText("0")))
                .monedaOrigen(node.path("monedaOrigen").asText())
                .monedaDestino(node.path("monedaDestino").asText())
                .tipoCambio(new BigDecimal(node.path("tipoCambio").asText("0")))
                .fechaProceso(node.path("fechaProceso").asText())
                .build();
    }
}
