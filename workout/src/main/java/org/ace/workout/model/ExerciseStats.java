package org.ace.workout.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
public class ExerciseStats {

    @Id
    @GeneratedValue
    private Long id;

    private Long exerciseId; //private exercise exercise
    private int minutes;
    private double kg;
    private int sets;
    private int reps;

    @ManyToOne
    @JoinColumn(name = "workout_session_id")
    @JsonBackReference
    private WorkoutSession workoutSession; //for jpa to map it to workoutsession

    public ExerciseStats(Long exerciseId, int minutes, double kg, int sets, int reps, WorkoutSession workoutSession) {
        this.exerciseId = exerciseId;
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
        this.workoutSession = workoutSession;
    }

    public ExerciseStats(Long exerciseId, int minutes, double kg, int sets, int reps) {
        this.exerciseId = exerciseId;
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public ExerciseStats(Long id, Long exerciseId, int minutes, double kg, int sets, int reps) {
        this.id = id;
        this.exerciseId = exerciseId;
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public ExerciseStats() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Long exerciseId) {
        this.exerciseId = exerciseId;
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

    public WorkoutSession getWorkoutSession() {
        return workoutSession;
    }

    public void setWorkoutSession(WorkoutSession workoutSession) {
        this.workoutSession = workoutSession;
    }
}
