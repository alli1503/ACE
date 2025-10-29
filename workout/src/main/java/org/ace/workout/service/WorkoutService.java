package org.ace.workout.service;

import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;

import java.util.HashMap;
import java.util.List;

public interface WorkoutService {

    List<Workout> getWorkout();
    Workout addWorkout(Workout workout);

}
