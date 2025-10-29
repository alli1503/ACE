package org.ace.workout.service;

import jakarta.annotation.PostConstruct;
import org.ace.workout.clients.ExerciseClient;
import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.ace.workout.model.WorkoutDay;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WorkoutServiceImpl implements WorkoutService {


    private final ExerciseClient exerciseClient;
    private final Workout workout = new Workout();
    private final WorkoutDay workoutDay = new WorkoutDay();

    private final Map<Long, Workout> workouts = new HashMap<>();

    @Autowired
    public WorkoutServiceImpl(ExerciseClient exerciseClient) {
        this.exerciseClient = exerciseClient;
    }

    @PostConstruct
    public void init() {

        try {
            List<ExerciseDto> exercises = exerciseClient.getExercises();

            Workout firstWorkout = new Workout(1L, "Push/Pull/Legs", "Hypertrophy");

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

            firstWorkout.addDay(pushDay);
            firstWorkout.addDay(pullDay);
            firstWorkout.addDay(legDay);

            workouts.put(firstWorkout.getId(), firstWorkout);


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
    public List<Workout> getWorkout(){
        return new ArrayList<>(workouts.values());
    }

    @Override
    public Workout addWorkout(Workout workout){
        if (workout.getId() == null) {
            workout.setId((long) (workouts.size() + 1));
        }
        workouts.put(workout.getId(), workout);
        return workout;

    }

}
