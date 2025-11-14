package org.ace.workout.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.WorkoutSession;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class WorkoutDto {
    private Long id;
    private String name;
    private String goal;
    private List<SessionDto> sessions;

    public WorkoutDto(Long id, String name, String goal, List<SessionDto> sessionDtoList) {
        this.id = id;
        this.name = name;
        this.goal = goal;
        this.sessions = sessionDtoList;
    }

    public WorkoutDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<SessionDto> getSessions() {
        return sessions;
    }

    public void setSessions(List<SessionDto> sessions) {
        this.sessions = sessions;
    }
    /*
    public void setSessionIdsByList(List<WorkoutSession> sessionList){
        if(sessionList != null) {
            for (WorkoutSession session : sessionList) {
                sessionIds.add(session.getId());
            }
        }
    }
    */

}
