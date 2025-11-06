package org.ace.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class WorkoutSessionDto {
    private Long id;
    private String day; // monday etc
    private String sessionType; //push, pull etc

    private List<ExerciseStatsDto> exercises = new ArrayList<>();

    public WorkoutSessionDto(Long id, String day, String sessionType, List<ExerciseStatsDto> exercises) {
        this.id = id;
        this.day = day;
        this.sessionType = sessionType;
        this.exercises = exercises;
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

    public List<ExerciseStatsDto> getExercises() {
        return exercises;
    }

    public void setExercises(List<ExerciseStatsDto> exercises) {
        this.exercises = exercises;
    }
}
