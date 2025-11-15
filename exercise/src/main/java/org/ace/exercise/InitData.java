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
        ExerciseDto dto1 = new ExerciseDto(
                "Bicep curls",
                "For rock hard biceps"
        );
        exerciseService.addExercise(dto1);

        ExerciseDto dto2 = new ExerciseDto(
                "Deadlift",
                "Lives up to its name"
        );
        exerciseService.addExercise(dto2);

        ExerciseDto dto3 = new ExerciseDto(
                "Lat pulldown",
                "Most beloved exercise"
        );
        exerciseService.addExercise(dto3);

        ExerciseDto dto4 = new ExerciseDto(
                "Barbell Row",
                "Work that back right"
        );
        exerciseService.addExercise(dto4);

        ExerciseDto dto5 = new ExerciseDto(
                "Back squat",
                "Knee pain coming your way"
        );
        exerciseService.addExercise(dto5);

        ExerciseDto dto6 = new ExerciseDto(
                "Hip thrust",
                "Get that pump"
        );
        exerciseService.addExercise(dto6);

        ExerciseDto dto7 = new ExerciseDto(
                "Bulgarian split squats",
                "Will make a grown man cry"
        );
        exerciseService.addExercise(dto7);

        ExerciseDto dto8 = new ExerciseDto(
                "Shoulder press",
                "Boulder shoulders coming your way"
        );
        exerciseService.addExercise(dto8);

        ExerciseDto dto9 = new ExerciseDto(
                "Dips",
                "To look cool in the gym"
        );
        exerciseService.addExercise(dto9);

        ExerciseDto dto10 = new ExerciseDto(
                "Bench press",
                "Grow them pecs"
        );
        exerciseService.addExercise(dto10);



    }

}
