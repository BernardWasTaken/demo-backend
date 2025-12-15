package com.example.demo.services;

import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import com.example.demo.dtos.CreateUpdateJournalDto;
import com.example.demo.entities.Journal;
import com.example.demo.repositories.JournalRepository;

@Service
public class JournalService {
    private final JournalRepository journalRepository;

    public JournalService(JournalRepository journalRepository) {
        this.journalRepository = journalRepository;
    }

    public Journal getJournal(Long id, Long start, Long end) throws BadRequestException {
        try {
            Journal journal = this.journalRepository.findByIdAndDate(id, start, end);
            if (journal == null) {
                return new Journal();
            }
            return journal;
        } catch (Exception e) {
            throw new BadRequestException("Error in getJournal");
        }
    }

    public Journal create(CreateUpdateJournalDto data) throws BadRequestException {
        try {
            Journal journal = new Journal(data.getContent(), data.getDate(), data.getUser());
            return this.journalRepository.save(journal);
        } catch (Exception e) {
            throw new BadRequestException("Error in createJournal");
        }
    }

    public Journal update(CreateUpdateJournalDto data, Long id) throws BadRequestException {
        try {
            Journal journal = this.journalRepository.findById(id).orElse(null);
            if (journal == null) {
                return this.create(data);
            }
            journal.setContent(data.getContent());
            return this.journalRepository.save(journal);
        } catch (Exception e) {
            throw new BadRequestException("Error in updateJournal");
        }
    }
}
