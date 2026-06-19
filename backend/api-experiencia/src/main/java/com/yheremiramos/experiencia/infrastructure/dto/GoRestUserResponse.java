package com.yheremiramos.experiencia.infrastructure.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class GoRestUserResponse {
    private long id;
    private String name;
    private String email;
    private String gender;
    private String status;
}
