package org.ace.workout.model;

import org.ace.workout.dto.ExerciseDto;

import java.util.HashMap;

public interface Workout {
    HashMap<ExerciseDto,ExerciseStats> getWorkouts();

}
