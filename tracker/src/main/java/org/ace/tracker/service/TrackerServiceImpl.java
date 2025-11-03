package org.ace.tracker.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.ace.tracker.eventdriven.ProgressPublisher;
import org.ace.tracker.model.Session;
import org.ace.tracker.model.Tracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrackerServiceImpl implements TrackerService {

    private final Tracker tracker = new Tracker();
    private final List<Tracker> trackers = new ArrayList<>();
    private final ProgressPublisher progressPublisher;

    @PostConstruct
    public void init() {
        try {
            Session session = new Session(1, "Workout");
            for (int i = 0; i < 5; i++) {
                trackers.add(new Tracker(
                        (long) i,
                        1,
                        session,
                        LocalDate.now(),
                        30

                ));
            }
        }catch (Exception e) {
            System.err.println("Error loading trackings: " + e.getMessage());
        }
    }

    @Override
    public List<Tracker> getAll() {
        return trackers;
    }

    @Override
    public Tracker addTracker(Tracker tracker) {
        trackers.add(tracker);

        progressPublisher.publishEventString("String sent");

        return tracker;
    }
}
