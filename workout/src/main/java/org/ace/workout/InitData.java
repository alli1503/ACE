package org.ace.workout;

import org.ace.workout.clients.ExerciseClient;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutSession;
import org.ace.workout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@ConditionalOnProperty(
        prefix = "command.line.runner",
        value = "enabled",
        havingValue = "true",
        matchIfMissing = true)
@Component
public class InitData implements CommandLineRunner {
    private final WorkoutService workoutService;
    private final ExerciseClient exerciseClient;

    @Autowired
    public InitData(WorkoutService workoutService, ExerciseClient exerciseClient) {
        this.workoutService = workoutService;
        this.exerciseClient = exerciseClient;
    }

    public void run(String... args) {

        //ExerciseStats
        List<ExerciseStats> exercises = new ArrayList<>();
        ExerciseStats exerciseStats = new ExerciseStats(
                1L,
                12,
                15.0,
                3,
                12
        );
        exercises.add(exerciseStats);

        ExerciseStats exerciseStats2 = new ExerciseStats(
                2L,
                15,
                18.0,
                4,
                8
        );
        exercises.add(exerciseStats2);

        ExerciseStats exerciseStats3 = new ExerciseStats(
                3L,
                12,
                100.0,
                3,
                8
        );
        exercises.add(exerciseStats3);

        //Session
        List<WorkoutSession> sessions = new ArrayList<>();
        WorkoutSession session = new WorkoutSession(
                "Monday",
                "Pull day",
                exercises
        );
        sessions.add(session);

        WorkoutSession session2 = new WorkoutSession(
                "Thursday",
                "Leg day",
                exercises
        );
        sessions.add(session2);

        //Workout
        Workout workout = new Workout(
                "GetFit with TestoEskil",
                "Klin kokos bananas treningsprogram",
                sessions
        );
        workoutService.saveWorkout(workout);

        exerciseStats.setWorkoutSession(session);
        workoutService.saveExerciseStats(exerciseStats);
        exerciseStats2.setWorkoutSession(session2);
        workoutService.saveExerciseStats(exerciseStats2);
        exerciseStats3.setWorkoutSession(session);
        workoutService.saveExerciseStats(exerciseStats3);
        session.setWorkout(workout);
        workoutService.saveSession(session);
        session2.setWorkout(workout);
        workoutService.saveSession(session2);
    }
}
