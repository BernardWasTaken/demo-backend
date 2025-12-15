package com.example.demo.dtos;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
public class CreateUpdateUserDto {
    public CreateUpdateUserDto(String username, String password) {
        this.username = username;
        this.password = password;
    }

    private final String username;
    private final String password;
}
