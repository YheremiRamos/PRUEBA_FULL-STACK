package com.yheremiramos.soporte.application.usecase;

import com.yheremiramos.soporte.domain.model.TipoCambio;
import com.yheremiramos.soporte.domain.port.TipoCambioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ActualizarTipoCambioUseCase {

    private final TipoCambioRepository tipoCambioRepository;

    public Mono<TipoCambio> execute(Long id, BigDecimal nuevaTasa) {
        return tipoCambioRepository.actualizarTasa(id, nuevaTasa);
    }
}
