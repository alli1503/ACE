package org.ace.tracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.ace.tracker.dto.WorkoutSessionDto;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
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

}
