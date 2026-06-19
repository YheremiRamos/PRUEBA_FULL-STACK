package com.yheremiramos.experiencia.application.usecase;

import com.yheremiramos.experiencia.domain.model.User;
import com.yheremiramos.experiencia.domain.port.AuthPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthenticateUserUseCase {

    private final AuthPort authPort;

    public Mono<User> execute(String username) {
        return authPort.findByUsername(username);
    }
}
