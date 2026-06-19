package com.yheremiramos.experiencia.infrastructure.adapter;

import com.yheremiramos.experiencia.domain.model.User;
import com.yheremiramos.experiencia.domain.port.AuthPort;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class InMemoryAuthAdapter implements AuthPort {

    private static final Map<String, User> USERS = Map.of(
            "yheremir", User.builder().username("yheremir").password("Pichincha2024!").userId(8512080L).build(),
            "admin",    User.builder().username("admin").password("admin123").userId(8512076L).build()
    );

    @Override
    public Mono<User> findByUsername(String username) {
        User user = USERS.get(username);
        return user != null ? Mono.just(user) : Mono.empty();
    }
}
