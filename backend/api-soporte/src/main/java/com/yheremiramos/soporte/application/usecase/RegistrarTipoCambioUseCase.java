package com.yheremiramos.soporte.application.usecase;

import com.yheremiramos.soporte.domain.model.TipoCambio;
import com.yheremiramos.soporte.domain.port.TipoCambioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RegistrarTipoCambioUseCase {

    private final TipoCambioRepository tipoCambioRepository;

    public Mono<TipoCambio> execute(TipoCambio tipoCambio) {
        TipoCambio conDefaults = TipoCambio.builder()
                .monedaOrigen(tipoCambio.getMonedaOrigen().toUpperCase())
                .monedaDestino(tipoCambio.getMonedaDestino().toUpperCase())
                .tasa(tipoCambio.getTasa())
                .activo(true)
                .fechaActualizacion(LocalDateTime.now())
                .build();
        return tipoCambioRepository.save(conDefaults);
    }
}
