package org.ace.exercise.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
public class Exercise {
    @Id
    @GeneratedValue
    private Long id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("description")
    private String description;

    public Exercise(String name, String description) {
        this.name = name;
        this.description = description;
    }
    public Exercise() {}

}
