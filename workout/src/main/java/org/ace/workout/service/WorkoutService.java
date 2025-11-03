package org.ace.workout.service;

import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutSession;

import java.util.HashMap;
import java.util.List;

public interface WorkoutService {

    // -------------------- Workout --------------------
    List<Workout> findAllWorkouts();
    Workout findWorkoutById(Long id);
    Workout saveWorkout(Workout workout);
    List<Workout> saveAllWorkouts(List<Workout> workouts);
    void deleteWorkoutById(Long id);
    void deleteAllWorkouts();

    // -------------------- WorkoutSession --------------------
    List<WorkoutSession> findAllSessions();
    WorkoutSession findSessionById(Long id);
    WorkoutSession saveSession(WorkoutSession session);
    List<WorkoutSession> saveAllSessions(List<WorkoutSession> sessions);
    void deleteSessionById(Long id);
    void deleteAllSessions();

    // -------------------- ExerciseStats --------------------
    List<ExerciseStats> findAllExerciseStats();
    ExerciseStats findExerciseStatsById(Long id);
    ExerciseStats saveExerciseStats(ExerciseStats stats);
    List<ExerciseStats> saveAllExerciseStats(List<ExerciseStats> statsList);
    void deleteExerciseStatsById(Long id);
    void deleteAllExerciseStats();
}
