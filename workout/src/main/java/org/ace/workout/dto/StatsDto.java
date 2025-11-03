package org.ace.workout.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ace.workout.model.WorkoutSession;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class StatsDto {
    private Long exerciseId;
    private Long sessionId;
    private int minutes;
    private double kg;
    private int sets;
    private int reps;
}
