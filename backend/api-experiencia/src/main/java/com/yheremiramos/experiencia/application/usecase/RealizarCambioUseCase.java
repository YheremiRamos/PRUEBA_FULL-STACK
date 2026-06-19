package com.yheremiramos.experiencia.application.usecase;

import com.yheremiramos.experiencia.domain.model.ResultadoCambio;
import com.yheremiramos.experiencia.domain.model.SolicitudCambio;
import com.yheremiramos.experiencia.domain.port.GoRestPort;
import com.yheremiramos.experiencia.domain.port.RegistrarOperacionPort;
import com.yheremiramos.experiencia.domain.port.TipoCambioPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class RealizarCambioUseCase {

    private final GoRestPort goRestPort;
    private final TipoCambioPort tipoCambioPort;
    private final RegistrarOperacionPort registrarOperacionPort;

    public Mono<ResultadoCambio> execute(SolicitudCambio solicitud) {
        // Intenta obtener el nombre del usuario desde GoRest; si no existe usa el nombre autenticado
        Mono<String> nombreMono = goRestPort.getUserById(solicitud.getUserId())
                .map(user -> user.getName())
                .onErrorResume(e -> {
                    log.warn("GoRest userId={} no encontrado ({}). Usando fallback: '{}'",
                            solicitud.getUserId(), e.getMessage(), solicitud.getFallbackNombre());
                    return Mono.just(solicitud.getFallbackNombre());
                });

        return Mono.zip(
                        nombreMono,
                        tipoCambioPort.obtenerTasa(solicitud.getMonedaOrigen(), solicitud.getMonedaDestino())
                )
                .flatMap(tuple -> {
                    String nombreUsuario = tuple.getT1();
                    BigDecimal tasa = tuple.getT2();
                    BigDecimal montoFinal = solicitud.getMonto()
                            .multiply(tasa)
                            .setScale(2, RoundingMode.HALF_UP);

                    log.info("Cambio: userId={} nombre='{}' {} {} → {} {}",
                            solicitud.getUserId(), nombreUsuario,
                            solicitud.getMonto(), solicitud.getMonedaOrigen(),
                            montoFinal, solicitud.getMonedaDestino());

                    ResultadoCambio resultado = ResultadoCambio.builder()
                            .userId(solicitud.getUserId())
                            .nombreUsuario(nombreUsuario)
                            .montoInicial(solicitud.getMonto())
                            .monedaOrigen(solicitud.getMonedaOrigen().toUpperCase())
                            .montoFinal(montoFinal)
                            .monedaDestino(solicitud.getMonedaDestino().toUpperCase())
                            .tipoCambio(tasa)
                            .fechaProceso(LocalDateTime.now())
                            .build();

                    return registrarOperacionPort.registrar(resultado);
                });
    }
}
