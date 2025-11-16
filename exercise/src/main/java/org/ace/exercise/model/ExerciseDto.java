package org.ace.exercise.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExerciseDto {

    private Long id;
    private String name;
    private String description;

    public ExerciseDto( String name, String description) {
        this.name = name;
        this.description = description;
    }

    public ExerciseDto( Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public ExerciseDto() {}

}


