package org.ace.exercise.service;

import org.ace.exercise.model.ExerciseDto;
import java.util.List;

public interface ExerciseService {
    List<ExerciseDto> findAll();
    ExerciseDto findById(Long id);
    ExerciseDto addExercise(ExerciseDto exerciseDto);


}
