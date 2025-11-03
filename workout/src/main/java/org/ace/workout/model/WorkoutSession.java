package org.ace.workout.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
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

    public WorkoutSession(String day, String sessionType, Workout workout, List<ExerciseStats> exercises) {
        this.day = day;
        this.sessionType = sessionType;
        this.workout = workout;
        this.exercises = exercises;
    }
    public void addExercise(ExerciseStats stats) {
        exercises.add(stats);
    }

}
