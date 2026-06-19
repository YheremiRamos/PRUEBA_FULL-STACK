package com.yheremiramos.experiencia.domain.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class User {
    String username;
    String password;
    long userId;
}
