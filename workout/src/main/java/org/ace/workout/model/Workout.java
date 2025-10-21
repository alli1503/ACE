package org.ace.workout.model;

import org.ace.workout.dto.ExerciseDto;

import java.util.HashMap;

public class Workout {
    //HashMap<ExerciseDto,ExerciseStats> getWorkouts();
    HashMap<ExerciseDto,ExerciseStats> workoutList = new HashMap<>();
    public Workout(){

    }

    public void addExercise(ExerciseDto exercise, ExerciseStats stats) {
        workoutList.put(exercise, stats);
    }

    public HashMap<ExerciseDto, ExerciseStats> getWorkoutList() {
        return workoutList;
    }
}
