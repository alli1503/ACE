package org.ace.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutSessionDto {
    private Long id;
    private String day; // monday etc
    private String sessionType; //push, pull etc

    private List<ExerciseStatsDto> exercises = new ArrayList<>();
}
