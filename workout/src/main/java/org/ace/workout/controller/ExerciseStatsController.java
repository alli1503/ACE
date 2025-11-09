package org.ace.workout.controller;

import org.ace.workout.dto.StatsDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/stats")
@CrossOrigin(origins = "http://localhost:5176")
public class ExerciseStatsController {
    private final WorkoutService workoutService;

    @Autowired
    public ExerciseStatsController(WorkoutService workoutService) {this.workoutService = workoutService;}

    @GetMapping
    public ResponseEntity<List<ExerciseStats>> getAllStats() {
        return ResponseEntity.ok(workoutService.findAllExerciseStats());
    }
    @GetMapping("/{statsId}")
    public ResponseEntity<ExerciseStats> getExerciseStatsById(@PathVariable Long statsId) {
        ExerciseStats stats = workoutService.findExerciseStatsById(statsId);
        return ResponseEntity.ok(stats);
    }

    @PostMapping
    public ResponseEntity<ExerciseStats> addSession(@RequestBody StatsDto statsDto) {
        ExerciseStats savedStats = workoutService.saveExerciseStats(statsDto);
        return ResponseEntity.ok(savedStats);
    }

    @DeleteMapping("/{statsId}")
    public ResponseEntity<String> deleteExerciseStatsById(@PathVariable Long statsId) {
        workoutService.deleteExerciseStatsById(statsId);
        return ResponseEntity.ok("Stats deleted.");
    }
}
