package org.ace.workout.model;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Workout {
    private Long id;
    private String name;
    private String goal;
    private List<WorkoutDay> days = new ArrayList<>();
    public Workout(){

    }

    public Workout(Long id, String name, String goal) {
        this.id = id;
        this.name = name;
        this.goal = goal;
    }

    public void addDay(WorkoutDay day) {
        days.add(day);
    }

    public List<WorkoutDay> getDays() {
        return days;
    }

    public void setDays(List<WorkoutDay> days) {
        this.days = days;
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
