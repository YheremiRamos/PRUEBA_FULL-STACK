package com.yheremiramos.soporte.infrastructure.web;

import com.yheremiramos.soporte.application.usecase.ListarOperacionesUseCase;
import com.yheremiramos.soporte.application.usecase.RegistrarOperacionUseCase;
import com.yheremiramos.soporte.domain.model.OperacionCambio;
import com.yheremiramos.soporte.infrastructure.dto.ApiResponse;
import com.yheremiramos.soporte.infrastructure.dto.OperacionCambioRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/operaciones")
@RequiredArgsConstructor
public class OperacionCambioController {

    private final RegistrarOperacionUseCase registrarOperacionUseCase;
    private final ListarOperacionesUseCase listarOperacionesUseCase;

    @PostMapping
    public Mono<ResponseEntity<ApiResponse<OperacionCambio>>> registrar(
            @Valid @RequestBody OperacionCambioRequest request) {
        OperacionCambio operacion = OperacionCambio.builder()
                .userId(request.getUserId())
                .nombreUsuario(request.getNombreUsuario())
                .montoInicial(request.getMontoInicial())
                .montoFinal(request.getMontoFinal())
                .monedaOrigen(request.getMonedaOrigen())
                .monedaDestino(request.getMonedaDestino())
                .tipoCambio(request.getTipoCambio())
                .build();
        return registrarOperacionUseCase.execute(operacion)
                .map(op -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(ApiResponse.ok("Operación registrada", op)));
    }

    @GetMapping
    public Mono<ResponseEntity<ApiResponse<List<OperacionCambio>>>> listarTodas() {
        return listarOperacionesUseCase.executeAll()
                .collectList()
                .map(lista -> ResponseEntity.ok(ApiResponse.ok("Operaciones obtenidas", lista)));
    }

    @GetMapping("/usuario/{userId}")
    public Mono<ResponseEntity<ApiResponse<List<OperacionCambio>>>> listarPorUsuario(
            @PathVariable Long userId) {
        return listarOperacionesUseCase.executeByUser(userId)
                .collectList()
                .map(lista -> ResponseEntity.ok(ApiResponse.ok("Operaciones del usuario obtenidas", lista)));
    }
}
