package org.ace.workout.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Workout {
    //think ok
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String goal;
    @OneToMany(mappedBy = "workout", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JsonManagedReference
    //@JsonIgnoreProperties("workout")
    private List<WorkoutSession> sessions = new ArrayList<>();

    public Workout(String name, String goal, List<WorkoutSession> sessions) {
        this.name = name;
        this.goal = goal;
        this.sessions = sessions;
    }
    public void addSessions(WorkoutSession day) {
        sessions.add(day);
    }

    public Workout() {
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

    public List<WorkoutSession> getSessions() {
        return sessions;
    }

    public void setSessions(List<WorkoutSession> sessions) {
        this.sessions = sessions;
    }
}
