package org.ace.exercise.service;

import groovy.util.logging.Slf4j;

import java.io.IOException;

@Slf4j //adds logger
public class ExerciseServiceImpl implements ExerciseService {


    public ExerciseServiceImpl() {
        ObjectMapper mapper = new ObjectMapper();
        //File jsonFile = new File("exercise/src/main/resources/exercise.json")  gotta make

        try (InputStream inputStream = new ClassPathResource("exercise.json").getInputStream()){
            List<Exercise> readExercise = mapper.readValue(inputStream, new TypeRefrence<List<Exercise>>() {});
            for(Exercise exercise: readExercise) {
                System.out.println(exercise)
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}