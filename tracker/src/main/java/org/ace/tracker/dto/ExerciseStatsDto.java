package org.ace.tracker.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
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

}
