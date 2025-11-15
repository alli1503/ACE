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
        List<ExerciseStats> pullDayExercises = new ArrayList<>();
        ExerciseStats pullEx1 = new ExerciseStats(
                1L,
                0,
                15.0,
                3,
                12
        );
        pullDayExercises.add(pullEx1);

        ExerciseStats pullEx2 = new ExerciseStats(
                3L,
                0,
                100.0,
                4,
                8
        );
        pullDayExercises.add(pullEx2);

        ExerciseStats pullEx3 = new ExerciseStats(
                8L,
                0,
                55.0,
                3,
                10
        );
        pullDayExercises.add(pullEx3);

        ExerciseStats pullEx4 = new ExerciseStats(
                10L,
                0,
                50.0,
                4,
                10
        );
        pullDayExercises.add(pullEx4);

        List<ExerciseStats> legDayExercises = new ArrayList<>();

        ExerciseStats legEx1 = new ExerciseStats(
                3L,
                0,
                100.0,
                4,
                8
        );
        legDayExercises.add(legEx1);

        ExerciseStats legEx2 = new ExerciseStats(
                4L,
                0,
                80.0,
                4,
                10
        );
        legDayExercises.add(legEx2);

        ExerciseStats legEx3 = new ExerciseStats(
                5L,
                0,
                70.0,
                3,
                12
        );
        legDayExercises.add(legEx3);

        ExerciseStats legEx4 = new ExerciseStats(
                9L,
                0,
                20.0,
                3,
                10
        );
        legDayExercises.add(legEx4);

        List<ExerciseStats> pushDayExercises = new ArrayList<>();

        ExerciseStats pushEx1 = new ExerciseStats(
                6L,
                0,
                85,
                4,
                8
        );
        pushDayExercises.add(pushEx1);

        ExerciseStats pushEx2 = new ExerciseStats(
                2L,
                0,
                30,
                3,
                10
        );
        pushDayExercises.add(pushEx2);
        ExerciseStats pushEx3 = new ExerciseStats(
                7L,
                0,
                40,
                4,
                12
        );
        pushDayExercises.add(pushEx3);

        //Session
        List<WorkoutSession> sessions = new ArrayList<>();
        WorkoutSession session = new WorkoutSession(
                "Monday",
                "Pull day",
                pullDayExercises
        );
        sessions.add(session);

        WorkoutSession session2 = new WorkoutSession(
                "Thursday",
                "Leg day",
                legDayExercises
        );
        sessions.add(session2);

        WorkoutSession session3 = new WorkoutSession(
                "Friday",
                "Push day",
                pushDayExercises
        );
        sessions.add(session3);

        //Workout
        Workout workout = new Workout(
                "GetFit with TestoTestil",
                "Klin kokos bananas treningsprogram",
                sessions
        );
        workoutService.saveWorkout(workout);

        pullEx1.setWorkoutSession(session);
        workoutService.saveExerciseStats(pullEx1);
        pullEx2.setWorkoutSession(session);
        workoutService.saveExerciseStats(pullEx2);
        pullEx3.setWorkoutSession(session);
        workoutService.saveExerciseStats(pullEx3);
        pullEx4.setWorkoutSession(session);
        workoutService.saveExerciseStats(pullEx4);
        legEx1.setWorkoutSession(session2);
        workoutService.saveExerciseStats(legEx1);
        legEx2.setWorkoutSession(session2);
        workoutService.saveExerciseStats(legEx2);
        legEx3.setWorkoutSession(session2);
        workoutService.saveExerciseStats(legEx3);
        legEx4.setWorkoutSession(session2);
        workoutService.saveExerciseStats(legEx4);
        pushEx1.setWorkoutSession(session3);
        workoutService.saveExerciseStats(pushEx1);
        pushEx2.setWorkoutSession(session3);
        workoutService.saveExerciseStats(pushEx2);
        pushEx3.setWorkoutSession(session3);
        workoutService.saveExerciseStats(pushEx3);

        session.setWorkout(workout);
        workoutService.saveSession(session);
        session2.setWorkout(workout);
        workoutService.saveSession(session2);
        session3.setWorkout(workout);
        workoutService.saveSession(session3);
    }
}
