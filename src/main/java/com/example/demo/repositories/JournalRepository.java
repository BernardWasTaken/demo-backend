package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entities.Journal;

public interface JournalRepository extends JpaRepository<Journal, Long> {
    @Query("SELECT j FROM Journal j WHERE j.user.id=?1 AND j.date BETWEEN ?2 AND ?3")
    Journal findByIdAndDate(Long id, Long start, Long end);
}
