package com.yheremiramos.experiencia.infrastructure.web;

import com.yheremiramos.experiencia.application.usecase.ListarOperacionesUseCase;
import com.yheremiramos.experiencia.domain.model.OperacionCambio;
import com.yheremiramos.experiencia.infrastructure.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/operaciones")
@RequiredArgsConstructor
public class OperacionController {

    private final ListarOperacionesUseCase listarOperacionesUseCase;

    @GetMapping
    public Mono<ResponseEntity<ApiResponse<List<OperacionCambio>>>> listarTodas() {
        return listarOperacionesUseCase.ejecutarTodas()
                .collectList()
                .map(lista -> ResponseEntity.ok(ApiResponse.ok("Operaciones obtenidas", lista)));
    }

    @GetMapping("/usuario/{userId}")
    public Mono<ResponseEntity<ApiResponse<List<OperacionCambio>>>> listarPorUsuario(
            @PathVariable Long userId) {
        return listarOperacionesUseCase.ejecutarPorUsuario(userId)
                .collectList()
                .map(lista -> ResponseEntity.ok(ApiResponse.ok("Operaciones del usuario obtenidas", lista)));
    }
}
