package org.ace.exercise.config;

import org.ace.exercise.model.Exercise;
import org.ace.exercise.repository.ExerciseRepository;
import org.springframework.boot.CommandLineRunner;

import java.util.List;

public class ExerciseDataInitializer implements CommandLineRunner {

    private final ExerciseRepository exerciseRepo;

    public ExerciseDataInitializer(ExerciseRepository exerciseRepo) {
        this.exerciseRepo = exerciseRepo;
    }



    @Override
    public void run(String... args) throws Exception {
        var exercise = new Exercise();
        exercise.setName("Squats");
        exercise.setDescription("Light-weight");

        exerciseRepo.save(exercise);

        System.out.println("Seeded exercise: " + exercise.getName());
        System.out.println("Total exercises in DB: " + exerciseRepo.count());
    }
/*
*     @Override
    public void run(String... args) {
        if (exerciseRepo.count() > 0) return;

        Exercise squat = new Exercise();
        squat.setName("Squat");
        squat.setDescription("Lower body exercise");

        Exercise bench = new Exercise();
        bench.setName("Bench Press");
        bench.setDescription("Chest and triceps");

        Exercise curl = new Exercise();
        curl.setName("Bicep Curl");
        curl.setDescription("Arms workout");

        exerciseRepo.saveAll(List.of(squat, bench, curl));
        System.out.println("✅ Exercise data seeded.");
    }
* */
}
