package org.ace.exercise.service;

import org.ace.exercise.model.Exercise;
import org.ace.exercise.model.ExerciseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ExerciseService {

    List<Exercise> findAll();
    public List<ExerciseDto> findAllDto();
    ExerciseDto findById(Long id);
    ExerciseDto addExercise(ExerciseDto exerciseDto);


}
