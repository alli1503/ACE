package org.ace.workout.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class SessionDto {
    private Long id;
    private String day;
    private String sessionType;
    private Long workoutId;
    private List<StatsDto> exercisestats;

    public SessionDto(String day, String sessionType, Long workoutId, List<StatsDto> exercisestats) {
        this.day = day;
        this.sessionType = sessionType;
        this.workoutId = workoutId;
        this.exercisestats = exercisestats;
    }

    public SessionDto(Long id, String day, String sessionType, Long workoutId, List<StatsDto> exercisestats) {
        this.id = id;
        this.day = day;
        this.sessionType = sessionType;
        this.workoutId = workoutId;
        this.exercisestats = exercisestats;
    }

    public SessionDto() {
    }
}
