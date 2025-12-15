package com.example.demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtos.CreateUpdateJournalDto;
import com.example.demo.entities.Journal;
import com.example.demo.services.JournalService;

import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("journal")
public class JournalController {
    private final JournalService journalService;

    public JournalController(JournalService journalService) {
        this.journalService = journalService;
    }

    @GetMapping("{id}/{start}/{end}")
    public Journal getJournal(@PathVariable("id") Long id, @PathVariable("start") Long start,
            @PathVariable("end") Long end) throws BadRequestException {
        return this.journalService.getJournal(id, start, end);
    }

    @PatchMapping("{id}")
    public Journal updateJournal(@RequestBody CreateUpdateJournalDto data, @PathVariable("id") Long id)
            throws BadRequestException {
        return this.journalService.update(data, id);
    }

}
