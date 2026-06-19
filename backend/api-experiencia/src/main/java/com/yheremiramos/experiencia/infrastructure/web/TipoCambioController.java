package com.yheremiramos.experiencia.infrastructure.web;

import com.yheremiramos.experiencia.application.usecase.RealizarCambioUseCase;
import com.yheremiramos.experiencia.domain.model.SolicitudCambio;
import com.yheremiramos.experiencia.infrastructure.dto.ApiResponse;
import com.yheremiramos.experiencia.infrastructure.dto.RealizarCambioRequest;
import com.yheremiramos.experiencia.infrastructure.dto.RealizarCambioResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/tipo-cambio")
@RequiredArgsConstructor
public class TipoCambioController {

    private final RealizarCambioUseCase realizarCambioUseCase;

    @PostMapping
    public Mono<ResponseEntity<ApiResponse<RealizarCambioResponse>>> realizarCambio(
            @Valid @RequestBody RealizarCambioRequest request) {

        return ReactiveSecurityContextHolder.getContext()
                .map(ctx -> ctx.getAuthentication().getName())
                .defaultIfEmpty("anonymous")
                .flatMap(authUsername -> {
                    SolicitudCambio solicitud = SolicitudCambio.builder()
                            .userId(request.getUserId())
                            .monto(request.getMonto())
                            .monedaOrigen(request.getMonedaOrigen())
                            .monedaDestino(request.getMonedaDestino())
                            .fallbackNombre(authUsername)
                            .build();
                    return realizarCambioUseCase.execute(solicitud);
                })
                .map(resultado -> {
                    RealizarCambioResponse response = RealizarCambioResponse.builder()
                            .userId(resultado.getUserId())
                            .nombreUsuario(resultado.getNombreUsuario())
                            .montoInicial(resultado.getMontoInicial())
                            .monedaOrigen(resultado.getMonedaOrigen())
                            .montoFinal(resultado.getMontoFinal())
                            .monedaDestino(resultado.getMonedaDestino())
                            .tipoCambio(resultado.getTipoCambio())
                            .fechaProceso(resultado.getFechaProceso())
                            .build();
                    return ResponseEntity.ok(ApiResponse.ok("Tipo de cambio realizado exitosamente", response));
                });
    }
}
