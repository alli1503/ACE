package org.ace.tracker.model;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;

public class Tracker {
    /*
[ ] depends on workout service -> asynchronous communication RabbitMQ
[ ] endpoints: POST to log a workout, GET receive progress)*/
    private long id;
    private long userId;
    private LocalDate date;
    private Instant startTime;
    private Instant endTime;
    private Duration duration;

    public Tracker(long id, long userId, LocalDate date, Instant startTime, Instant endTime, Duration duration) {
        this.id = id;
        this.userId = userId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Instant getStartTime() {
        return startTime;
    }

    public void setStartTime(Instant startTime) {
        this.startTime = startTime;
    }

    public Instant getEndTime() {
        return endTime;
    }

    public void setEndTime(Instant endTime) {
        this.endTime = endTime;
    }

    public Duration getDuration() {
        return duration;
    }

    public void setDuration(Duration duration) {
        this.duration = duration;
    }
}
