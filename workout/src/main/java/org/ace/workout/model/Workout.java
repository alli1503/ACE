package org.ace.workout.model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Workout {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String goal;
    @OneToMany(mappedBy = "workout", cascade = CascadeType.ALL)
    private List<WorkoutSession> sessions = new ArrayList<>();
    public Workout(){

    }

    public Workout(Long id, String name, String goal) {
        this.id = id;
        this.name = name;
        this.goal = goal;
    }

    public void addSessions(WorkoutSession day) {
        sessions.add(day);
    }

    public List<WorkoutSession> getSessions() {
        return sessions;
    }

    public void setDays(List<WorkoutSession> days) {
        this.sessions = days;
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
}
