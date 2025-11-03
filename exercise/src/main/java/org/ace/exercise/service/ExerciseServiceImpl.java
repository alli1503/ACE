package org.ace.exercise.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
//import org.ace.exercise.repository.ExerciseRepository;
import org.ace.exercise.model.Exercise;
import org.ace.exercise.model.ExerciseDto;
import org.ace.exercise.repository.ExerciseRepository;
import org.ace.exercise.service.ExerciseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Slf4j //adds logger
@Service
public class ExerciseServiceImpl implements ExerciseService {


    @Autowired
    private ExerciseRepository exerciseRepository;
    private final List<Exercise> testList = new ArrayList<>();

    public ExerciseServiceImpl() {
        ObjectMapper mapper = new ObjectMapper();
        //File jsonFile = new File("exercise/src/main/resources/exercise.json")  gotta make

        try (InputStream inputStream = new ClassPathResource("exercise.json").getInputStream()){
            List<Exercise> readExercise = mapper.readValue(inputStream, new TypeReference<List<Exercise>>() {});
            for(Exercise exercise: readExercise) {
                System.out.println(exercise);
                testList.add(exercise);
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
    @Override
    public List<Exercise> findAll(){
        return exerciseRepository.findAll();
    };
    @Override
    public List<Exercise> getAll(){

        System.out.println("Testing som stuff" + LocalDate.now().toString());
        return testList;

    }
    @Override
    public Exercise findById(Long id) {
        return exerciseRepository.findById(id).orElse(null);
    }
    @Override
    public Exercise addExercise(Exercise exercise){
        return exerciseRepository.save(exercise);
    }

    @Override
    public Exercise addExercise(ExerciseDto exerciseDto){
        return exerciseRepository.save(new Exercise(exerciseDto.getName(), exerciseDto.getDescription()));
    }


}