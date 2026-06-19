package com.yheremiramos.soporte.application.usecase;

import com.yheremiramos.soporte.domain.model.TipoCambio;
import com.yheremiramos.soporte.domain.port.TipoCambioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class ListarTiposCambioUseCase {

    private final TipoCambioRepository tipoCambioRepository;

    public Flux<TipoCambio> execute() {
        return tipoCambioRepository.findAll();
    }
}
