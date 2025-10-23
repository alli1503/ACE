package org.ace.workout.model;

import java.util.HashMap;

public class WorkoutDay {
    private String dayName; // Push, Pull, Legs
    private HashMap<String, ExerciseStats> exercises = new HashMap<>();

    public WorkoutDay() {}

    public WorkoutDay(String dayName) {
        this.dayName = dayName;
    }

    public void addExercise(String exerciseName, ExerciseStats stats) {
        exercises.put(exerciseName, stats);
    }

    public HashMap<String, ExerciseStats> getExercises() {
        return exercises;
    }

    public void setExercises(HashMap<String, ExerciseStats> exercises) {
        this.exercises = exercises;
    }

    public String getDayName() {
        return dayName;
    }

    public void setDayName(String dayName) {
        this.dayName = dayName;
    }
}
