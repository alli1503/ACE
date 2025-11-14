package org.ace.tracker.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.ace.tracker.clients.ExerciseClient;
import org.ace.tracker.clients.WorkoutClient;
import org.ace.tracker.dto.ExerciseDto;
import org.ace.tracker.dto.ExerciseStatsDto;
import org.ace.tracker.dto.WorkoutSessionDto;
import org.ace.tracker.eventdriven.ProgressPublisher;
import org.ace.tracker.model.Tracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TrackerServiceImpl implements TrackerService {

    private final ExerciseClient exerciseClient;
    private final WorkoutClient workoutClient;
    private final List<Tracker> trackers = new ArrayList<>();
    private final List<ExerciseStatsDto> exerciseStats = new ArrayList<>();
    private final ProgressPublisher progressPublisher;

    @Autowired
    public TrackerServiceImpl(ExerciseClient exerciseClient, WorkoutClient workoutClient, ProgressPublisher progressPublisher) {
        this.exerciseClient = exerciseClient;
        this.workoutClient = workoutClient;
        this.progressPublisher = progressPublisher;
    }
    @PostConstruct
    public void init() {
        try {
            //List<ExerciseDto> exercises = exerciseClient.getExercises();
            ExerciseDto exercise = new ExerciseDto(1L, "Shoulder press");
            ExerciseDto exercise2 = new ExerciseDto(2L, "Bicep curls");
            exerciseStats.add(new ExerciseStatsDto(
                    1L,
                    exercise,
                    12,
                    3,
                    10
            ));
            exerciseStats.add(new ExerciseStatsDto(
                    2L,
                    exercise2,
                    15,
                    3,
                    12
            ));
            //WorkoutSessionDto session = workoutClient.getWorkoutSessions().get(0);

            WorkoutSessionDto session = new WorkoutSessionDto(
                    1L,
                    "Monday",
                    "Push day",
                    exerciseStats
            );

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

        //progressPublisher.publishEventString("String sent");
        progressPublisher.publishEventUpdate(tracker);

        return tracker;
    }

    @Override
    public List<Tracker> findTrackersByUser(int userId){
        return trackers
                .stream()
                .filter(tracker -> tracker.getUserId() == userId)
                .toList();
    }
}
