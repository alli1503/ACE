package org.ace.workout.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Workout {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String goal;
    @OneToMany(mappedBy = "workout", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<WorkoutSession> sessions = new ArrayList<>();

    public Workout(String name, String goal, List<WorkoutSession> sessions) {
        this.name = name;
        this.goal = goal;
        this.sessions = sessions;
    }
    public Workout() {
    }
}
