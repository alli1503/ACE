package org.ace.tracker.model;

import lombok.Getter;
import lombok.Setter;
import org.ace.tracker.dto.WorkoutSessionDto;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;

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

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public WorkoutSessionDto getSession() {
        return session;
    }

    public void setSession(WorkoutSessionDto session) {
        this.session = session;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
