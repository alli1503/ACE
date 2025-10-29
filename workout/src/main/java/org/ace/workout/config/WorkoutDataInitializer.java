package org.ace.workout.config;

import jakarta.transaction.Transactional;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutSession;
import org.ace.workout.repository.WorkoutRepository;
import org.springframework.boot.CommandLineRunner;

public class WorkoutDataInitializer implements CommandLineRunner {
    private final WorkoutRepository workoutRepo;

    public WorkoutDataInitializer(WorkoutRepository workoutRepo) {
        this.workoutRepo = workoutRepo;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (workoutRepo.count() > 0) return; // skip if data already exists

        // Create a workout
        Workout workout = new Workout();
        workout.setName("Push Pull Legs");
        workout.setGoal("Strength");

        // Create a session
        WorkoutSession monday = new WorkoutSession();
        monday.setDay("Monday");
        monday.setSessionType("Push");
        monday.setWorkout(workout);
        workout.getSessions().add(monday); //what

        // Create exercise stats referencing exercise IDs from the Exercise microservice
        ExerciseStats benchPress = new ExerciseStats();
        benchPress.setExerciseId(1L); // corresponds to 'squats' or 'bench press' in Exercise service
        benchPress.setMinutes(30);
        benchPress.setKg(80);
        benchPress.setSets(4);
        benchPress.setReps(8);
        benchPress.setWorkoutSession(monday);

        monday.addExercise(benchPress);

        workoutRepo.save(workout);
        System.out.println("✅ Workout data seeded.");
    }
}
