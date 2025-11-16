package org.ace.exercise.service;

import lombok.extern.slf4j.Slf4j;
import org.ace.exercise.model.Exercise;
import org.ace.exercise.model.ExerciseDto;
import org.ace.exercise.repository.ExerciseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Slf4j //adds logger
@Service
public class ExerciseServiceImpl implements ExerciseService {

    private ExerciseRepository exerciseRepository;
    private final List<Exercise> testList = new ArrayList<>();
    @Autowired
    public ExerciseServiceImpl(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    @Override
    public List<ExerciseDto> findAll(){
        List<Exercise> exercises = exerciseRepository.findAll();
        List<ExerciseDto> exerciseDtos = new ArrayList<>();
        for (Exercise exercise: exercises) {
            ExerciseDto exerciseDto = new ExerciseDto(exercise.getId(), exercise.getName(),exercise.getDescription());
            exerciseDtos.add(exerciseDto);
        }
        return exerciseDtos;
    };

    @Override
    public ExerciseDto findById(Long id) {
        Exercise exercise = exerciseRepository.findById(id).orElse(null);
        ExerciseDto exerciseDto = new ExerciseDto();
        if(exercise == null) {
         exerciseDto.setName("");
         exerciseDto.setDescription("");
        }else {
            exerciseDto.setId(exercise.getId());
            exerciseDto.setName(exercise.getName());
            exerciseDto.setDescription(exercise.getDescription());
        }
        return exerciseDto;
    }
    @Override
    public ExerciseDto addExercise(ExerciseDto exerciseDto){
        Exercise exercise = new Exercise(exerciseDto.getName(), exerciseDto.getDescription());
        exerciseRepository.save(exercise);
        return exerciseDto;
    }
}