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
public class WorkoutController {

    private final WorkoutService workoutService;

    @Autowired
    public WorkoutController(WorkoutService workoutService) {this.workoutService = workoutService;}

    @GetMapping
    public ResponseEntity<List<WorkoutDto>> getAllWorkouts() {
        return ResponseEntity.ok(workoutService.findAllWorkouts());
    }

    //Change to Dto
    @GetMapping("/{workoutId}")
    public ResponseEntity<WorkoutDto> getWorkoutById(@PathVariable Long workoutId) {  //HashMap<Long, ExerciseStats>
        WorkoutDto workoutDto = workoutService.findWorkoutDtoById(workoutId);
        return ResponseEntity.ok(workoutDto);
    }

    @PostMapping
    public ResponseEntity<WorkoutDto> addWorkout(@RequestBody WorkoutDto workoutDto) {
        WorkoutDto savedWorkoutDto = workoutService.saveWorkoutDto(workoutDto);
        return ResponseEntity.ok(savedWorkoutDto);
    }

    @DeleteMapping("/{workoutId}")
    public ResponseEntity<String> deleteWorkoutById(@PathVariable Long workoutId) {
        workoutService.deleteWorkoutById(workoutId);
        return ResponseEntity.ok("Workout deleted.");
    }
}
