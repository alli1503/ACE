package org.ace.workout.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SessionDto {
    private String day;
    private String sessionType;
    private Long workoutId;
    private List<Long> exerciseIds; //exerciseStats?
}
