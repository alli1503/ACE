package org.ace.workout.model;

import jakarta.persistence.*;

@Entity
public class ExerciseStats {

    @Id
    @GeneratedValue
    private Long id;

    private Long exerciseId;
    private int minutes;
    private double kg;
    private int sets;
    private int reps;

    @ManyToOne
    @JoinColumn(name = "workout_session_id")
    private WorkoutSession workoutSession; //for jpa to map it to workoutsession
    public ExerciseStats(int minutes, double kg, int sets, int reps){
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public ExerciseStats(){

    }

    public Long getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Long exerciseId) {
        this.exerciseId = exerciseId;
    }

    public WorkoutSession getWorkoutSession() {
        return workoutSession;
    }

    public void setWorkoutSession(WorkoutSession workoutSession) {
        this.workoutSession = workoutSession;
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }

    public double getKg() {
        return kg;
    }

    public void setKg(double kg) {
        this.kg = kg;
    }

    public int getSets() {
        return sets;
    }

    public void setSets(int sets) {
        this.sets = sets;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }
}
