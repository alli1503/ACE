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
public class ExerciseStatsController {
    private final WorkoutService workoutService;

    @Autowired
    public ExerciseStatsController(WorkoutService workoutService) {this.workoutService = workoutService;}

    @GetMapping
    public ResponseEntity<List<StatsDto>> getAllStats() {
        return ResponseEntity.ok(workoutService.findAllExerciseStatDtos());
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<List<StatsDto>> getAllStatsBySessionId(@PathVariable Long sessionId) {
        return ResponseEntity.ok(workoutService.findAllStatsById(sessionId));
    }

    @GetMapping("/{statsId}")
    public ResponseEntity<StatsDto> getExerciseStatsById(@PathVariable Long statsId) {
        StatsDto stats = workoutService.findExerciseStatsDtoById(statsId);
        return ResponseEntity.ok(stats);
    }

    @PostMapping
    public ResponseEntity<ExerciseStats> addSession(@RequestBody StatsDto statsDto) {
        ExerciseStats savedStats = workoutService.saveExerciseStats(statsDto);
        return ResponseEntity.ok(savedStats);
    }

    @PutMapping("/{statsId}")
    public ResponseEntity<ExerciseStats> updateExerciseStats(@PathVariable Long statsId, @RequestBody StatsDto statsDto) {
        statsDto.setId(statsId);
        return ResponseEntity.ok(workoutService.updateExerciseStats(statsDto));
    }

    @DeleteMapping("/{statsId}")
    public ResponseEntity<String> deleteExerciseStatsById(@PathVariable Long statsId) {
        workoutService.deleteExerciseStatsById(statsId);
        return ResponseEntity.ok("Stats deleted.");
    }
}
