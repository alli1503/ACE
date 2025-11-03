package org.ace.exercise.service;

import org.ace.exercise.model.Exercise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ExerciseService {

    public List<Exercise> findAll();
    public List<Exercise> getAll();
    public Exercise addExercise(Exercise exercise);


}
