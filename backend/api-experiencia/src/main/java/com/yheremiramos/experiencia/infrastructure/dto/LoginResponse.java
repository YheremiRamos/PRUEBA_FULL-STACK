package com.yheremiramos.experiencia.infrastructure.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class LoginResponse {
    String token;
    String username;
    long userId;
    long expiresIn;
}
