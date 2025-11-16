package org.ace.workout.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


public class SessionDto {
    private Long id;
    private String day;
    private String sessionType;
    private Long workoutId;
    private List<StatsDto> exercisestats; //exerciseStats? //statsDto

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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getSessionType() {
        return sessionType;
    }

    public void setSessionType(String sessionType) {
        this.sessionType = sessionType;
    }

    public Long getWorkoutId() {
        return workoutId;
    }

    public void setWorkoutId(Long workoutId) {
        this.workoutId = workoutId;
    }

    public List<StatsDto> getExercisestats() {
        return exercisestats;
    }

    public void setExercisestats(List<StatsDto> exercisestats) {
        this.exercisestats = exercisestats;
    }

}
