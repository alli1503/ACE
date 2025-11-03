package org.ace.tracker.model;

import lombok.Getter;
import lombok.Setter;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
public class Tracker {
    /*
[ ] depends on workout service -> asynchronous communication RabbitMQ
[ ] endpoints: POST to log a workout, GET receive progress)*/
    private long id;
    private long userId;
    private Session session;
    private LocalDate date;
    //private Duration duration;
    private int duration;

    public Tracker(long id, long userId, Session session, LocalDate date, int duration) {
        this.id = id;
        this.userId = userId;
        this.session = session;
        this.date = date;
        this.duration = duration;
    }

    public Tracker() {

    }
}
