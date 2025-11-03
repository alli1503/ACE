package org.ace.workout.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Entity
public class WorkoutSession {
    @Id
    @GeneratedValue
    private Long id;
    private String day; // monday etc
    private String sessionType; //push, pull etc

    @ManyToOne
    @JoinColumn(name = "workout_id")
    private Workout workout;
    @OneToMany(mappedBy = "workoutSession", cascade = CascadeType.ALL)
    private List<ExerciseStats> exercises = new ArrayList<>();

    public WorkoutSession() {}

    public WorkoutSession(Long id, String day, String sessionType, Workout workout, List<ExerciseStats> exercises) {
        this.id = id;
        this.day = day;
        this.sessionType = sessionType;
        this.workout = workout;
        this.exercises = exercises;
    }

    public void addExercise(ExerciseStats stats) {
        exercises.add(stats);
    }

    public List<ExerciseStats> getAllExercises() {
        return exercises;
    }

    public void setAllExercises(List<ExerciseStats> exercises) {
        this.exercises = exercises;
    }

    public void setWorkout(Workout workout) {
        this.workout = workout;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String dayName) {
        this.day = dayName;
    }

    public String getSessionType() {
        return sessionType;
    }

    public void setSessionType(String sessionType) {
        this.sessionType = sessionType;
    }

    public Workout getWorkout() {
        return workout;
    }
}
