package com.yheremiramos.experiencia.domain.port;

import com.yheremiramos.experiencia.domain.model.GoRestUser;
import reactor.core.publisher.Mono;

public interface GoRestPort {
    Mono<GoRestUser> getUserById(long userId);
}
