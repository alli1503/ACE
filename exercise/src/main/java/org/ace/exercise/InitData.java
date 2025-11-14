package org.ace.exercise;

import org.ace.exercise.model.Exercise;
import org.ace.exercise.model.ExerciseDto;
import org.ace.exercise.service.ExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@ConditionalOnProperty(
        prefix = "command.line.runner",
        value = "enabled",
        havingValue = "true",
        matchIfMissing = true)
@Component
public class InitData implements CommandLineRunner {
    private final ExerciseService exerciseService;

    @Autowired
    public InitData(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    public void run(String... args) {
        ExerciseDto exerciseDto = new ExerciseDto(
                "Bicep curls",
                "For rock hard biceps"
        );
        exerciseService.addExercise(exerciseDto);
        ExerciseDto exerciseDto2 = new ExerciseDto(
                "Shoulder press",
                "Boulder shoulders coming your way"
        );
        exerciseService.addExercise(exerciseDto2);
        ExerciseDto exerciseDto3 = new ExerciseDto(
                "Deadlift",
                "Lives up to its name"
        );
        exerciseService.addExercise(exerciseDto3);
    }
}
