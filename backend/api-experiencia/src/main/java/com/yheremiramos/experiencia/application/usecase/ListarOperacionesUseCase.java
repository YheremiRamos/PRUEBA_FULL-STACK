package com.yheremiramos.experiencia.application.usecase;

import com.yheremiramos.experiencia.domain.model.OperacionCambio;
import com.yheremiramos.experiencia.domain.port.ListarOperacionesPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class ListarOperacionesUseCase {

    private final ListarOperacionesPort listarOperacionesPort;

    public Flux<OperacionCambio> ejecutarPorUsuario(Long userId) {
        return listarOperacionesPort.listarPorUsuario(userId);
    }

    public Flux<OperacionCambio> ejecutarTodas() {
        return listarOperacionesPort.listarTodas();
    }
}
