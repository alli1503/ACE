package org.ace.tracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Tracker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long userId;

    private long sessionId;
    private LocalDate date;
    private int duration;

    public Tracker(long userId, long sessionId, LocalDate date, int duration) {
        this.userId = userId;
        this.sessionId = sessionId;
        this.date = date;
        this.duration = duration;
    }

    public Tracker() {
    }
}
