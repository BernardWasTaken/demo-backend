package com.example.demo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "activities")
public class Activity {
    public Activity() {
    }

    public Activity(String name, String description, Long time_created, Long duration, String type, User user) {
        this.name = name;
        this.description = description;
        this.time_created = time_created;
        this.duration = duration;
        this.type = type;
        this.user = user;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @Column(name = "name", nullable = false, columnDefinition = "VARCHAR(255)")
    private String name;

    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "time_created", nullable = false, columnDefinition = "BIGINT")
    private Long time_created;

    @Column(name = "duration", nullable = false, columnDefinition = "BIGINT")
    private Long duration;

    @Column(name = "type", nullable = false, columnDefinition = "VARCHAR(255)")
    private String type;
}
