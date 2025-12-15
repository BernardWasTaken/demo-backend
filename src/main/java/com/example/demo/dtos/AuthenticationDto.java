package com.example.demo.dtos;

import com.example.demo.entities.User;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class AuthenticationDto {
    public AuthenticationDto(String token, User user) {
        this.token = token;
        this.user = user;
    }

    private final String token;
    private final User user;
}
