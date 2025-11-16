package org.ace.progress.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Progress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long exerciseId;
    private LocalDate date;

    private int duration;
    private double oneRepMaxEstimate; // 1RM = Weight * (1+0.0333 * Reps)
    private double totalVolume;

    public Progress(Long userId, Long exerciseId, LocalDate date, int duration, double oneRepMaxEstimate, double totalVolume) {
        this.userId = userId;
        this.exerciseId = exerciseId;
        this.date = date;
        this.duration = duration;
        this.oneRepMaxEstimate =  oneRepMaxEstimate;
        this.totalVolume = totalVolume;
    }

    public Progress() {
    }

}
