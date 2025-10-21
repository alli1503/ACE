package org.ace.workout.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.ace.workout.clients.ExerciseClient;
import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.ace.workout.model.Workout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class WorkoutServiceImpl implements WorkoutService {


    private final ExerciseClient exerciseClient;
    private final Workout workout = new Workout();

    @Autowired
    public WorkoutServiceImpl(ExerciseClient exerciseClient) {
        this.exerciseClient = exerciseClient;
    }

    @PostConstruct
    public void init() {

        try {
            List<ExerciseDto> exercises = exerciseClient.getExercises();

            for (ExerciseDto exerciseDto : exercises) {
                ExerciseStats stats = new ExerciseStats(0, 0L, 0, 0);
                System.out.println(exerciseDto.getName() + " |   | " + stats);

                workout.addExercise(exerciseDto.getId(), stats);
            }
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
