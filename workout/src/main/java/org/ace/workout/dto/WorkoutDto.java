package org.ace.workout.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

public class WorkoutDto {
    private String name;
    private String goal;
    private List<Long> sessionIds;

    public WorkoutDto(String name, String goal, List<Long> sessionIds) {
        this.name = name;
        this.goal = goal;
        this.sessionIds = sessionIds;
    }

    public WorkoutDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public List<Long> getSessionIds() {
        return sessionIds;
    }

    public void setSessionIds(List<Long> sessionIds) {
        this.sessionIds = sessionIds;
    }
}
