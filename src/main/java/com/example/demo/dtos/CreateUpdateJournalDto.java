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
public class CreateUpdateJournalDto {

    public CreateUpdateJournalDto(String content, Long date, User user) {
        this.content = content;
        this.date = date;
        this.user = user;
    }

    private String content;
    private Long date;
    private User user;
}
