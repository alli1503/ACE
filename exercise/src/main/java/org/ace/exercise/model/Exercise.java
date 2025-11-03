package org.ace.exercise.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Exercise {
    @Id
    @GeneratedValue
    private Long Id;
    @JsonProperty("name")
    private String Name;
    @JsonProperty("description")
    private String Description;

    public Exercise(Long id, String name, String description) {
        Id = id;
        Name = name;
        Description = description;
    }

    public Exercise() {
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

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }
}
