package com.example.demo.dtos;

import com.example.demo.entities.User;

import lombok.Builder;
import lombok.Data;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Data
@Jacksonized
public class CreateUpdateActivityDto {

    public CreateUpdateActivityDto(String name, String description, Long time_created, Long duration, String type,
            User user) {
        this.name = name;
        this.description = description;
        this.time_created = time_created;
        this.duration = duration;
        this.user = user;
        this.type = type;
    }

    private String name;
    private String description;
    private Long time_created;
    private Long duration;
    private String type;
    private User user;
}
