package org.ace.workout.service;

import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;

import java.util.HashMap;

public interface WorkoutService {

    public HashMap<ExerciseDto, ExerciseStats> getAll();
}
