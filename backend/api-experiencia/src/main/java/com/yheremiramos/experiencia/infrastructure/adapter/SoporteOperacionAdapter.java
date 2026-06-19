package com.yheremiramos.experiencia.infrastructure.adapter;

import com.yheremiramos.experiencia.domain.model.ResultadoCambio;
import com.yheremiramos.experiencia.domain.port.RegistrarOperacionPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class SoporteOperacionAdapter implements RegistrarOperacionPort {

    private final WebClient soporteWebClient;

    @Override
    public Mono<ResultadoCambio> registrar(ResultadoCambio resultado) {
        Map<String, Object> body = new HashMap<>();
        body.put("userId", resultado.getUserId());
        body.put("nombreUsuario", resultado.getNombreUsuario());
        body.put("montoInicial", resultado.getMontoInicial());
        body.put("montoFinal", resultado.getMontoFinal());
        body.put("monedaOrigen", resultado.getMonedaOrigen());
        body.put("monedaDestino", resultado.getMonedaDestino());
        body.put("tipoCambio", resultado.getTipoCambio());

        return soporteWebClient.post()
                .uri("/api/operaciones")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Void.class)
                .thenReturn(resultado)
                .doOnSuccess(r -> log.info("Operación registrada en api-soporte para userId={}", r.getUserId()))
                .doOnError(e -> log.error("Error registrando operación en api-soporte: {}", e.getMessage()))
                .onErrorReturn(resultado); // si falla el registro de auditoría, igual retorna el resultado
    }
}
