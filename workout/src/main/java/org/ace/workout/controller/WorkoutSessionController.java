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
public class WorkoutSessionController {
    private final WorkoutService workoutService;

    @Autowired
    public WorkoutSessionController(WorkoutService workoutService) {this.workoutService = workoutService;}

    @GetMapping
    public ResponseEntity<List<WorkoutSession>> getAllSessions() {
        return ResponseEntity.ok(workoutService.findAllSessions());
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<SessionDto> getSessionById(@PathVariable Long sessionId) {
        SessionDto session = workoutService.findSessionDtoById(sessionId);
        return ResponseEntity.ok(session);
    }
    @PostMapping
    public ResponseEntity<String> addSession(@RequestBody SessionDto sessionDto) {
         workoutService.saveSessionDto(sessionDto);
        return ResponseEntity.ok("session added");
    }

    @DeleteMapping("/{sessionId}")
    public ResponseEntity<String> deleteSessionById(@PathVariable Long sessionId) {
        workoutService.deleteSessionById(sessionId);
        return ResponseEntity.ok("Session deleted.");
    }
}
