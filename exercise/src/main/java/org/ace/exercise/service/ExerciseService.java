package org.ace.exercise.service;

import org.ace.exercise.model.Exercise;
import org.ace.exercise.model.ExerciseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ExerciseService {

    List<Exercise> findAll();
    List<Exercise> getAll();
    Exercise findById(Long id);
    Exercise addExercise(Exercise exercise);
    Exercise addExercise(ExerciseDto exerciseDto);


}
