package org.ace.progress.controller;

import org.ace.progress.model.Progress;
import org.ace.progress.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = "http://localhost:5173")
public class ProgressController {

    private final ProgressRepository progressRepository;

    @Autowired
    public ProgressController(ProgressRepository progressRepository) {
        this.progressRepository = progressRepository;
    }

    @GetMapping("/{userId}/{exerciseId}")
    public List<Progress> getProgressForExercise(@PathVariable Long userId, @PathVariable Long exerciseId) {
        return progressRepository.findAll().stream()
                .filter(p -> p.getUserId().equals(userId) && p.getExerciseId().equals(exerciseId))
                .toList();
    }
}
