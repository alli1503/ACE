package org.ace.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class ExerciseStatsDto {
    private Long id;
    private ExerciseDto exercise;
    private double kg;
    private int sets;
    private int reps;

    public ExerciseStatsDto(Long id, ExerciseDto exercise, double kg, int sets, int reps) {
        this.id = id;
        this.exercise = exercise;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public ExerciseStatsDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ExerciseDto getExercise() {
        return exercise;
    }

    public void setExercise(ExerciseDto exercise) {
        this.exercise = exercise;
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
