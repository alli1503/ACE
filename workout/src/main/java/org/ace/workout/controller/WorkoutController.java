package org.ace.workout.controller;

import org.ace.workout.dto.SessionDto;
import org.ace.workout.dto.StatsDto;
import org.ace.workout.dto.WorkoutDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutSession;
import org.ace.workout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//import java.util.HashMap;
//import java.util.List;

@RestController
@RequestMapping("/api/workout")
@CrossOrigin(origins = "http://localhost:5176")
public class WorkoutController {

    private final WorkoutService workoutService;

    @Autowired
    public WorkoutController(WorkoutService workoutService) {this.workoutService = workoutService;}

    @GetMapping
    public ResponseEntity<List<Workout>> getAllWorkouts() {
        return ResponseEntity.ok(workoutService.findAllWorkouts());
    }

    @GetMapping("/{workoutId}")
    public ResponseEntity<Workout> getWorkoutById(@PathVariable Long workoutId) {  //HashMap<Long, ExerciseStats>
        Workout workout = workoutService.findWorkoutById(workoutId);
        return ResponseEntity.ok(workout);
    }

    @PostMapping
    public ResponseEntity<Workout> addWorkout(@RequestBody WorkoutDto workoutDto) {
        Workout savedWorkout = workoutService.saveWorkout(workoutDto);
        return ResponseEntity.ok(savedWorkout);
    }

    @DeleteMapping("/{workoutId}")
    public ResponseEntity<String> deleteWorkoutById(@PathVariable Long workoutId) {
        workoutService.deleteWorkoutById(workoutId);
        return ResponseEntity.ok("Workout deleted.");
    }
}
