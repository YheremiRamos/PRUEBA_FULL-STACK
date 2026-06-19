package com.yheremiramos.soporte.application.usecase;

import com.yheremiramos.soporte.domain.model.OperacionCambio;
import com.yheremiramos.soporte.domain.port.OperacionCambioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RegistrarOperacionUseCase {

    private final OperacionCambioRepository operacionCambioRepository;

    public Mono<OperacionCambio> execute(OperacionCambio operacion) {
        OperacionCambio conFecha = OperacionCambio.builder()
                .userId(operacion.getUserId())
                .nombreUsuario(operacion.getNombreUsuario())
                .montoInicial(operacion.getMontoInicial())
                .montoFinal(operacion.getMontoFinal())
                .monedaOrigen(operacion.getMonedaOrigen())
                .monedaDestino(operacion.getMonedaDestino())
                .tipoCambio(operacion.getTipoCambio())
                .fechaProceso(LocalDateTime.now())
                .build();
        return operacionCambioRepository.save(conFecha);
    }
}
