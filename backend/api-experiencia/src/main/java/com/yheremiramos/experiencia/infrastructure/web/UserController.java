package com.yheremiramos.experiencia.infrastructure.web;

import com.yheremiramos.experiencia.application.usecase.GetGoRestUserUseCase;
import com.yheremiramos.experiencia.domain.model.GoRestUser;
import com.yheremiramos.experiencia.infrastructure.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final GetGoRestUserUseCase getGoRestUserUseCase;

    @GetMapping("/{userId}")
    public Mono<ResponseEntity<ApiResponse<GoRestUser>>> getUserById(@PathVariable long userId) {
        return getGoRestUserUseCase.execute(userId)
                .map(user -> ResponseEntity.ok(ApiResponse.ok("Usuario encontrado en GoRest", user)))
                .onErrorResume(e -> {
                    log.warn("GoRest userId={} no disponible: {}", userId, e.getMessage());
                    return ReactiveSecurityContextHolder.getContext()
                            .map(ctx -> ctx.getAuthentication().getName())
                            .defaultIfEmpty("usuario")
                            .map(username -> {
                                GoRestUser fallback = GoRestUser.builder()
                                        .id(userId)
                                        .name(username)
                                        .email(username + "@local.dev")
                                        .gender("N/A")
                                        .status("active")
                                        .build();
                                return ResponseEntity.ok(ApiResponse.ok("Perfil local (GoRest no disponible)", fallback));
                            });
                });
    }
}
