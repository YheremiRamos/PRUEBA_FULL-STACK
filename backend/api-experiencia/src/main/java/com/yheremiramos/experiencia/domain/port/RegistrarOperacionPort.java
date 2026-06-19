package com.yheremiramos.experiencia.domain.port;

import com.yheremiramos.experiencia.domain.model.ResultadoCambio;
import reactor.core.publisher.Mono;

public interface RegistrarOperacionPort {
    Mono<ResultadoCambio> registrar(ResultadoCambio resultado);
}
