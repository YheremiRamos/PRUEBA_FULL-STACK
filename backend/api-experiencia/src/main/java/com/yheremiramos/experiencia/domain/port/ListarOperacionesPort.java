package com.yheremiramos.experiencia.domain.port;

import com.yheremiramos.experiencia.domain.model.OperacionCambio;
import reactor.core.publisher.Flux;

public interface ListarOperacionesPort {
    Flux<OperacionCambio> listarPorUsuario(Long userId);
    Flux<OperacionCambio> listarTodas();
}
