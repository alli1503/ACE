package org.ace.tracker.clients;

import org.ace.tracker.dto.ExerciseDto;
import org.ace.tracker.dto.ExerciseStatsDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExerciseClient {
    public final String url;
    private final RestTemplate restTemplate;

    public ExerciseClient(
            RestTemplateBuilder builder,
            @Value("${exercise.client.host}") final String url) {
        //this.url = "http:/localhost/api/exercise"
        this.url = url;
        this.restTemplate = builder.build();
    }
    public ExerciseDto getExerciseById(Long exerciseId) {
        ResponseEntity<ExerciseDto> response = restTemplate.exchange(
                url + "/" + exerciseId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<ExerciseDto>() {}

        );
        return response.getBody();
    }
    public List<ExerciseDto> getExercises() {

        ResponseEntity<List<ExerciseDto>> responseEntity1 = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ExerciseDto>>() {}
        );
        System.out.println("Succesfully connected to exercise!" + LocalDate.now());

        return responseEntity1.getBody();
    }
}
