package org.ace.workout.service;

import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.dto.SessionDto;
import org.ace.workout.dto.StatsDto;
import org.ace.workout.dto.WorkoutDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutSession;

import java.util.HashMap;
import java.util.List;

public interface WorkoutService {

    // -------------------- Workout --------------------
    List<WorkoutDto> findAllWorkouts();
    WorkoutDto findWorkoutDtoById(Long id);

    Workout findWorkoutById(Long id);
    Workout saveWorkout(Workout workout);
    WorkoutDto saveWorkoutDto (WorkoutDto workoutDto);
    List<Workout> saveAllWorkouts(List<Workout> workouts);
    void deleteWorkoutById(Long id);
    void deleteAllWorkouts();

    // -------------------- WorkoutSession --------------------
    List<WorkoutSession> findAllSessions();
    WorkoutSession findSessionById(Long id);
    SessionDto findSessionDtoById(Long id);
    WorkoutSession saveSession(WorkoutSession session);
    WorkoutSession saveSessionDto(SessionDto sessionDto);
    List<WorkoutSession> saveAllSessions(List<WorkoutSession> sessions);
    void deleteSessionById(Long id);
    void deleteAllSessions();

    // -------------------- ExerciseStats --------------------

    List<StatsDto> findAllStatsById(Long id);

    List<ExerciseStats> findAllExerciseStats();
    List<StatsDto> findAllExerciseStatDtos();
    ExerciseStats findExerciseStatsById(Long id);
    StatsDto findExerciseStatsDtoById(Long id);
    ExerciseStats saveExerciseStats(ExerciseStats stats);
    ExerciseStats saveExerciseStats(StatsDto statsDto);
    List<ExerciseStats> saveAllExerciseStats(List<ExerciseStats> statsList);
    void deleteExerciseStatsById(Long id);
    void deleteAllExerciseStats();
}
