package org.ace.tracker.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class WorkoutSessionDto {
    private Long id;
    private String day;
    private String sessionType;

    private List<ExerciseStatsDto> exercises = new ArrayList<>();

    public WorkoutSessionDto(Long id, String day, String sessionType, List<ExerciseStatsDto> exercises) {
        this.id = id;
        this.day = day;
        this.sessionType = sessionType;
        this.exercises = exercises;
    }

}
