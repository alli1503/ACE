package org.ace.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class ExerciseStatsDto {
    private Long id;
    private Long exerciseId;
    private Long sessionId;

    private int minutes;
    private double kg;
    private int sets;
    private int reps;

    public ExerciseStatsDto(Long id, Long exerciseId, Long sessionId, int minutes, double kg, int sets, int reps) {
        this.id = id;
        this.exerciseId = exerciseId;
        this.sessionId = sessionId;
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public ExerciseStatsDto() {
    }

    public Long getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Long exerciseId) {
        this.exerciseId = exerciseId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
