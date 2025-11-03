package org.ace.tracker.model;

import lombok.Getter;
import lombok.Setter;
import org.ace.tracker.dto.WorkoutSessionDto;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
public class Tracker {
    private long id;
    private long userId;
    private WorkoutSessionDto session;
    private LocalDate date;
    //private Duration duration;
    private int duration;

    public Tracker(long id, long userId, WorkoutSessionDto session, LocalDate date, int duration) {
        this.id = id;
        this.userId = userId;
        this.session = session;
        this.date = date;
        this.duration = duration;
    }

    public Tracker() {

    }

}
