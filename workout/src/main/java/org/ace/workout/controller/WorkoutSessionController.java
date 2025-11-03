package org.ace.workout.controller;

import org.ace.workout.dto.SessionDto;
import org.ace.workout.model.WorkoutSession;
import org.ace.workout.service.WorkoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/session")
@CrossOrigin(origins = "http://localhost:5173")
public class WorkoutSessionController {
    private final WorkoutService workoutService;

    @Autowired
    public WorkoutSessionController(WorkoutService workoutService) {this.workoutService = workoutService;}

    @GetMapping
    public ResponseEntity<List<WorkoutSession>> getAllSessions() {
        return ResponseEntity.ok(workoutService.findAllSessions());
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<WorkoutSession> getSessionById(@PathVariable Long sessionId) {
        WorkoutSession session = workoutService.findSessionById(sessionId);
        return ResponseEntity.ok(session);
    }
    @PostMapping
    public ResponseEntity<WorkoutSession> addSession(@RequestBody SessionDto sessionDto) {
        WorkoutSession savedSession = workoutService.saveSession(sessionDto);
        return ResponseEntity.ok(savedSession);
    }

    @DeleteMapping("/{sessionId}")
    public ResponseEntity<String> deleteSessionById(@PathVariable Long sessionId) {
        workoutService.deleteSessionById(sessionId);
        return ResponseEntity.ok("Session deleted.");
    }
}
