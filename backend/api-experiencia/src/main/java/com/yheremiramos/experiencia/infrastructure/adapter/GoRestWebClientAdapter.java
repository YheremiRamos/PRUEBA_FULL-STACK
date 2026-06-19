package com.yheremiramos.experiencia.infrastructure.adapter;

import com.yheremiramos.experiencia.domain.model.GoRestUser;
import com.yheremiramos.experiencia.domain.port.GoRestPort;
import com.yheremiramos.experiencia.infrastructure.dto.GoRestUserResponse;
import com.yheremiramos.experiencia.infrastructure.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class GoRestWebClientAdapter implements GoRestPort {

    private final WebClient goRestWebClient;

    @Override
    public Mono<GoRestUser> getUserById(long userId) {
        return goRestWebClient.get()
                .uri("/public/v2/users/{id}", userId)
                .retrieve()
                .bodyToMono(GoRestUserResponse.class)
                .map(r -> GoRestUser.builder()
                        .id(r.getId())
                        .name(r.getName())
                        .email(r.getEmail())
                        .gender(r.getGender())
                        .status(r.getStatus())
                        .build())
                .onErrorMap(
                        WebClientResponseException.NotFound.class,
                        e -> new NotFoundException("Usuario con ID " + userId + " no existe en GoRest")
                )
                .onErrorMap(
                        WebClientResponseException.Unauthorized.class,
                        e -> new RuntimeException("Token de GoRest inválido o expirado")
                )
                .doOnSuccess(u -> log.info("GoRest user encontrado: id={} name={}", u.getId(), u.getName()))
                .doOnError(e -> log.error("Error consultando GoRest userId={}: {}", userId, e.getMessage()));
    }
}
