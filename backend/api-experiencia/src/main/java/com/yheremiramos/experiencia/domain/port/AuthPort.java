package com.yheremiramos.experiencia.domain.port;

import com.yheremiramos.experiencia.domain.model.User;
import reactor.core.publisher.Mono;

public interface AuthPort {
    Mono<User> findByUsername(String username);
}
