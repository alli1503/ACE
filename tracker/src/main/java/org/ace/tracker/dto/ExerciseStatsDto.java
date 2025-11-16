package org.ace.tracker.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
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

}
