package com.yheremiramos.soporte.application.usecase;

import com.yheremiramos.soporte.domain.model.OperacionCambio;
import com.yheremiramos.soporte.domain.port.OperacionCambioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class ListarOperacionesUseCase {

    private final OperacionCambioRepository operacionCambioRepository;

    public Flux<OperacionCambio> executeAll() {
        return operacionCambioRepository.findAll();
    }

    public Flux<OperacionCambio> executeByUser(Long userId) {
        return operacionCambioRepository.findByUserId(userId);
    }
}
