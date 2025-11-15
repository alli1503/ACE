package org.ace.exercise.controller;

import org.ace.exercise.model.Exercise;
import org.ace.exercise.model.ExerciseDto;
import org.ace.exercise.service.ExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercise")
public class ExerciseController {
    private final ExerciseService exerciseService;

    @Autowired
    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }


    @GetMapping
    public ResponseEntity<List<ExerciseDto>> getExercises() {
        List<ExerciseDto> exercises = exerciseService.findAllDto();
        return new ResponseEntity<>(exercises, HttpStatus.OK);
    }

    /*
    @GetMapping
    public ResponseEntity<List<Exercise>> getExercises() {
        List<Exercise> exercises = exerciseService.findAll();
        return new ResponseEntity<>(exercises, HttpStatus.OK);
    }
*/
    @GetMapping("/{exerciseId}")
    public ResponseEntity<ExerciseDto> getExerciseById(@PathVariable Long exerciseId) {
        ExerciseDto exerciseDto = exerciseService.findById(exerciseId);
        return ResponseEntity.ok(exerciseDto);
    }

    @PostMapping
    public ResponseEntity<ExerciseDto> addExercise(@RequestBody ExerciseDto exerciseDto ) {
        return ResponseEntity.ok(exerciseService.addExercise(exerciseDto));

    }
}
