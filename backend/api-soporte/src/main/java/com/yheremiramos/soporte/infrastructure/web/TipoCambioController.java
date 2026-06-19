package com.yheremiramos.soporte.infrastructure.web;

import com.yheremiramos.soporte.application.usecase.*;
import com.yheremiramos.soporte.domain.model.TipoCambio;
import com.yheremiramos.soporte.infrastructure.dto.ActualizarTasaRequest;
import com.yheremiramos.soporte.infrastructure.dto.ApiResponse;
import com.yheremiramos.soporte.infrastructure.dto.TipoCambioRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/tipo-cambio")
@RequiredArgsConstructor
public class TipoCambioController {

    private final RegistrarTipoCambioUseCase registrarTipoCambioUseCase;
    private final ActualizarTipoCambioUseCase actualizarTipoCambioUseCase;
    private final BuscarTipoCambioUseCase buscarTipoCambioUseCase;
    private final ListarTiposCambioUseCase listarTiposCambioUseCase;

    @GetMapping
    public Mono<ResponseEntity<ApiResponse<List<TipoCambio>>>> listar() {
        return listarTiposCambioUseCase.execute()
                .collectList()
                .map(lista -> ResponseEntity.ok(ApiResponse.ok("Tasas obtenidas", lista)));
    }

    @GetMapping("/buscar")
    public Mono<ResponseEntity<ApiResponse<TipoCambio>>> buscar(
            @RequestParam String origen,
            @RequestParam String destino) {
        return buscarTipoCambioUseCase.execute(origen, destino)
                .map(tc -> ResponseEntity.ok(ApiResponse.ok("Tasa encontrada", tc)));
    }

    @PostMapping
    public Mono<ResponseEntity<ApiResponse<TipoCambio>>> registrar(
            @Valid @RequestBody TipoCambioRequest request) {
        TipoCambio tipoCambio = TipoCambio.builder()
                .monedaOrigen(request.getMonedaOrigen())
                .monedaDestino(request.getMonedaDestino())
                .tasa(request.getTasa())
                .build();
        return registrarTipoCambioUseCase.execute(tipoCambio)
                .map(tc -> ResponseEntity.status(HttpStatus.CREATED)
                        .body(ApiResponse.ok("Tasa registrada exitosamente", tc)));
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<ApiResponse<TipoCambio>>> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarTasaRequest request) {
        return actualizarTipoCambioUseCase.execute(id, request.getTasa())
                .map(tc -> ResponseEntity.ok(ApiResponse.ok("Tasa actualizada exitosamente", tc)));
    }
}
