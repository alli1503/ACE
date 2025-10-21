package org.ace.workout.model;
import java.util.HashMap;

public class Workout {
    private HashMap<Long ,ExerciseStats> workoutList = new HashMap<>();
    public Workout(){

    }

    public void addExercise(Long exerciseId, ExerciseStats stats) {
        workoutList.put(exerciseId, stats);
    }

    public HashMap<Long, ExerciseStats> getWorkoutList() {
        return workoutList;
    }

    public void setWorkoutList(HashMap<Long, ExerciseStats> workoutList) {
        this.workoutList = workoutList;
    }
}
