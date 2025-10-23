package org.ace.workout.service;

import jakarta.annotation.PostConstruct;
import org.ace.workout.clients.ExerciseClient;
import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutDay;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutServiceImpl implements WorkoutService {


    private final ExerciseClient exerciseClient;
    private final Workout workout = new Workout();
    private final WorkoutDay workoutDay = new WorkoutDay();

    @Autowired
    public WorkoutServiceImpl(ExerciseClient exerciseClient) {
        this.exerciseClient = exerciseClient;
    }

    @PostConstruct
    public void init() {

        try {
            List<ExerciseDto> exercises = exerciseClient.getExercises();

            workout.setId(1L);
            workout.setName("Push/Pull/Legs");
            workout.setGoal("Hypertrophy");

            WorkoutDay pushDay = new WorkoutDay("Push");
            WorkoutDay pullDay = new WorkoutDay("Pull");
            WorkoutDay legDay = new WorkoutDay("Legs");

            for (ExerciseDto exerciseDto : exercises) {
                String name = exerciseDto.getName().toLowerCase();

                ExerciseStats stats = new ExerciseStats(0, 0, 4, 10);

                if (name.contains("pull-up") || (name.contains("curl"))) {
                    pullDay.addExercise(exerciseDto.getName(), stats);
                } else if (name.contains("squat")) {
                    legDay.addExercise(exerciseDto.getName(), stats);
                }
            }

            workout.addDay(pushDay);
            workout.addDay(pullDay);
            workout.addDay(legDay);


            /*workout.setId(1L);
            workout.setName("Push/Pull/Legs");
            workout.setGoal("Hypertrophy");
            for (ExerciseDto exerciseDto : exercises) {
                ExerciseStats stats = new ExerciseStats(0, 0L, 0, 0);
                System.out.println(exerciseDto.getName() + " |   | " + stats);

                workout.addExercise(exerciseDto.getName(), stats);
            }*/
            System.out.println("Exercises loaded successfully!");
        } catch (Exception e) {
            System.err.println("Error loading exercises: " + e.getMessage());
        }
    }

    @Override
    public Workout getWorkout(){
        return workout;
    }

}
