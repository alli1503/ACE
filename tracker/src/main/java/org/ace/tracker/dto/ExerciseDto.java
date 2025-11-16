package org.ace.tracker.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ExerciseDto {
    private Long Id;
    private String Name;

    public ExerciseDto(Long id, String name) {
        Id = id;
        Name = name;
    }

    public ExerciseDto() {
    }

}
