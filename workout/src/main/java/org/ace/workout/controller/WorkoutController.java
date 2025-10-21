package org.ace.workout.controller;

import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/api/workout")
public class WorkoutController {

    private final WorkoutService workoutService;

    @Autowired
    public WorkoutController(WorkoutService workoutService) {this.workoutService = workoutService;}


    public ResponseEntity<HashMap<ExerciseDto, ExerciseStats>> getWorkout() {
        HashMap<ExerciseDto,ExerciseStats> workout = workoutService.getAll();
        return  new ResponseEntity<>(workout, HttpStatus.OK);
    }
}
