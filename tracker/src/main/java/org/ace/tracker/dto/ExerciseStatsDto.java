package org.ace.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ExerciseStatsDto {
    private Long id;
    private ExerciseDto exercise;
    private double kg;
    private int sets;
    private int reps;
}
