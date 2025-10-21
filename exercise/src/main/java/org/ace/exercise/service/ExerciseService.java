package org.ace.exercise.service;

import org.ace.exercise.model.Exercise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ExerciseService {


    //private final ExerciseRepository repo;

    //@Autowired
    //public ExerciseService(ExerciseRepository repo) {
    //    this.repo = repo;
    //}

    public List<Exercise> getAll();
    //    return repo.getExercises();


}
