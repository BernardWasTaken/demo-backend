package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entities.Activity;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    @Query("SELECT a FROM Activity a WHERE a.user.id = ?1")
    List<Activity> findAllByUserId(Long id);

    @Query("SELECT a FROM Activity a WHERE a.user.id = ?1 AND a.time_created BETWEEN ?2 AND ?3")
    List<Activity> findAllForDate(Long id, Long start, Long finish);
}
