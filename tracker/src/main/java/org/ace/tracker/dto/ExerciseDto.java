package org.ace.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class ExerciseDto {
    private Long Id;
    private String Name;

    public ExerciseDto(Long id, String name) {
        Id = id;
        Name = name;
    }

    public ExerciseDto() {
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }
}
