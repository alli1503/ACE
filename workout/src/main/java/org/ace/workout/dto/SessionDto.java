package org.ace.workout.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


public class SessionDto {
    private String day;
    private String sessionType;
    private Long workoutId;
    private List<Long> exerciseIds; //exerciseStats?

    public SessionDto(String day, String sessionType, Long workoutId, List<Long> exerciseIds) {
        this.day = day;
        this.sessionType = sessionType;
        this.workoutId = workoutId;
        this.exerciseIds = exerciseIds;
    }

    public SessionDto() {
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

    public List<Long> getExerciseIds() {
        return exerciseIds;
    }

    public void setExerciseIds(List<Long> exerciseIds) {
        this.exerciseIds = exerciseIds;
    }
}
