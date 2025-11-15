package org.ace.progress.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Progress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long exerciseId;
    private LocalDate date;

    private int duration;
    private double oneRepMaxEstimate;
    private double totalVolume;

    // 1RM = Weight * (1+0.0333 * Reps)

    public Progress(Long userId, Long exerciseId, LocalDate date, int duration, double weight, double totalVolume) {
        this.userId = userId;
        this.exerciseId = exerciseId;
        this.date = date;
        this.duration = duration;
        this.oneRepMaxEstimate = weight * (1+0.0333 * totalVolume); //reps
        this.totalVolume = totalVolume;
    }

    public Progress() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getExerciseId() {
        return exerciseId;
    }

    public void setExerciseId(Long exerciseId) {
        this.exerciseId = exerciseId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getOneRepMaxEstimate() {
        return oneRepMaxEstimate;
    }

    public void setOneRepMaxEstimate(double oneRepMaxEstimate) {
        this.oneRepMaxEstimate = oneRepMaxEstimate;
    }

    public double getTotalVolume() {
        return totalVolume;
    }

    public void setTotalVolume(double totalVolume) {
        this.totalVolume = totalVolume;
    }
}
