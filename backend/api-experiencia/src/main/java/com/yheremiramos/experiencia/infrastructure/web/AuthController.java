package com.yheremiramos.experiencia.infrastructure.web;

import com.yheremiramos.experiencia.application.usecase.AuthenticateUserUseCase;
import com.yheremiramos.experiencia.infrastructure.dto.ApiResponse;
import com.yheremiramos.experiencia.infrastructure.dto.LoginRequest;
import com.yheremiramos.experiencia.infrastructure.dto.LoginResponse;
import com.yheremiramos.experiencia.infrastructure.exception.UnauthorizedException;
import com.yheremiramos.experiencia.infrastructure.security.JwtTokenProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticateUserUseCase authenticateUserUseCase;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public Mono<ResponseEntity<ApiResponse<LoginResponse>>> login(@Valid @RequestBody LoginRequest request) {
        return authenticateUserUseCase.execute(request.getUsername())
                .filter(user -> user.getPassword().equals(request.getPassword()))
                .switchIfEmpty(Mono.error(new UnauthorizedException("Credenciales inválidas")))
                .map(user -> {
                    String token = jwtTokenProvider.generateToken(user.getUsername(), user.getUserId());
                    LoginResponse response = LoginResponse.builder()
                            .token(token)
                            .username(user.getUsername())
                            .userId(user.getUserId())
                            .expiresIn(3600)
                            .build();
                    return ResponseEntity.ok(ApiResponse.ok("Login exitoso", response));
                });
    }
}
