package com.yheremiramos.experiencia.domain.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class GoRestUser {
    long id;
    String name;
    String email;
    String gender;
    String status;
}
