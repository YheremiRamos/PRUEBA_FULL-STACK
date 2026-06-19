package com.yheremiramos.experiencia.application.usecase;

import com.yheremiramos.experiencia.domain.model.GoRestUser;
import com.yheremiramos.experiencia.domain.port.GoRestPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class GetGoRestUserUseCase {

    private final GoRestPort goRestPort;

    public Mono<GoRestUser> execute(long userId) {
        return goRestPort.getUserById(userId);
    }
}
