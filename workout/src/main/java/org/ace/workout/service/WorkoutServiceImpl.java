package org.ace.workout.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.ace.workout.clients.ExerciseClient;
import org.ace.workout.dto.ExerciseDto;
import org.ace.workout.model.ExerciseStats;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class WorkoutServiceImpl implements WorkoutService {


    private final ExerciseClient exerciseClient;
    private final HashMap<ExerciseDto,ExerciseStats> testList = new HashMap<>();


    @Autowired  //prob bad idea to have this logic in contructor. but just trying to get this live
    public WorkoutServiceImpl(ExerciseClient exerciseClient){
        this.exerciseClient = exerciseClient;
        List<ExerciseDto> exercises = exerciseClient.getExercises();


        //try?
        for(ExerciseDto exerciseDto: exercises) {
            ExerciseStats stats = new ExerciseStats(0,0L,0,0);
            System.out.println("Exersice = " + exerciseDto + " | stats = " + stats);
            testList.put(exerciseDto, stats);
        }
        //catch?
    }

    public HashMap<ExerciseDto, ExerciseStats> getAll(){
        return testList;
    }
}
