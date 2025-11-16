package org.ace.workout.dto;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Setter
@Getter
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
}
