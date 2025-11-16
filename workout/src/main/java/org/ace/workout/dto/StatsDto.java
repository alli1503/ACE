package org.ace.workout.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatsDto {
    private Long id;
    private Long exerciseId;
    private Long sessionId;
    private int minutes;
    private double kg;
    private int sets;
    private int reps;

    public StatsDto(Long id,Long exerciseId, Long sessionId, int minutes, double kg, int sets, int reps) {
        this.id = id;
        this.exerciseId = exerciseId;
        this.sessionId = sessionId;
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public StatsDto(Long exerciseId, Long sessionId, int minutes, double kg, int sets, int reps) {
        this.exerciseId = exerciseId;
        this.sessionId = sessionId;
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public StatsDto(int minutes, double kg, int sets, int reps){
        this.minutes = minutes;
        this.kg = kg;
        this.sets = sets;
        this.reps = reps;
    }

    public StatsDto() {
    }
}
