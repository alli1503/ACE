package org.ace.workout.controller;

import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/workout")
@CrossOrigin(origins = "http://localhost:5176")
public class WorkoutController {

    private final WorkoutService workoutService;

    @Autowired
    public WorkoutController(WorkoutService workoutService) {this.workoutService = workoutService;}


    @GetMapping
    public ResponseEntity<List<Workout>> getWorkout() {  //HashMap<Long, ExerciseStats>
        List<Workout> workout = workoutService.getWorkout();
        return new ResponseEntity<>(workout, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Workout> addWorkout(@RequestBody Workout workout) {
        Workout savedWorkout = workoutService.addWorkout(workout);
        return new ResponseEntity<>(savedWorkout, HttpStatus.CREATED);
    }
}
