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
    //private final HashMap<ExerciseDto,ExerciseStats> testList = new HashMap<>();
    //private final List<Workout> workouts = new ArrayList<>();
    private final HashMap<Long , ExerciseStats> testListID = new HashMap<>();
    private final Workout workout = new Workout();


    @Autowired  //prob bad idea to have this logic in contructor. but just trying to get this live
    public WorkoutServiceImpl(ExerciseClient exerciseClient) {
        this.exerciseClient = exerciseClient;
    }


    @PostConstruct
    public void init() {

        try {
            List<ExerciseDto> exercises = exerciseClient.getExercises();
            System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
            System.out.println("   printer lista nå                       ");
            System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
            for (ExerciseDto exerciseDto : exercises) {
                ExerciseStats stats = new ExerciseStats(0, 0L, 0, 0);
                System.out.println(exerciseDto.getName() + " |   | " + stats);

                workout.addExercise(exerciseDto, stats);
                //testListID.put(exerciseDto.getId(), stats);
            }
            System.out.println("Exercises loaded successfully!");
        } catch (Exception e) {
            System.err.println("Error loading exercises: " + e.getMessage());
            // Handle or log error; maybe fallback or retry logic here
        }

        /*
        List<ExerciseDto> exercises = exerciseClient.getExercises();
        //try?
        for(ExerciseDto exerciseDto: exercises) {
            ExerciseStats stats = new ExerciseStats(0,0L,0,0);
            System.out.println("Exersice = " + exerciseDto + " | stats = " + stats);
            testList.put(exerciseDto, stats);
        }
        //catch?

         */
    }

    public Workout getWorkout(){
        return workout;
    }
    public HashMap<Long, ExerciseStats> getAllID(){
        return testListID;
    }
    /*public HashMap<ExerciseDto, ExerciseStats> getAll(){
        return testList;
    }

     */
}
