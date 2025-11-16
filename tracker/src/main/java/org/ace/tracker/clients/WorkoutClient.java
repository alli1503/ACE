package org.ace.tracker.clients;

import org.ace.tracker.dto.ExerciseStatsDto;
import org.ace.tracker.dto.WorkoutSessionDto;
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
public class WorkoutClient {
    public final String url;
    private final RestTemplate restTemplate;

    public WorkoutClient(
            RestTemplateBuilder builder,
            @Value("${workout.client.host}") final String url) {
        this.restTemplate = builder.build();
        this.url = url;
    }

    public WorkoutSessionDto getWorkoutSessionById(Long sessionId) {
        ResponseEntity<WorkoutSessionDto> response = restTemplate.exchange(
                url + "/session/" + sessionId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<WorkoutSessionDto>() {}

        );
        System.out.println(response.getBody());
        return response.getBody();
    }

    public List<WorkoutSessionDto> getWorkoutSessions() {

        ResponseEntity<List<WorkoutSessionDto>> responseEntity1 = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {
                }
        );
        System.out.println("Succesfully connected to workout!" + LocalDate.now());

        return responseEntity1.getBody();
    }

    public ExerciseStatsDto getExerciseStatsById(Long exerciseStatsId) {
        ResponseEntity<ExerciseStatsDto> response = restTemplate.exchange(
                url + "/stats/" + exerciseStatsId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<ExerciseStatsDto>() {}

        );
        return response.getBody();
    }

    public List<ExerciseStatsDto> getExerciseStats() {

        ResponseEntity<List<ExerciseStatsDto>> responseEntity1 = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {
                }
        );
        System.out.println("Succesfully connected to workout!" + LocalDate.now());

        return responseEntity1.getBody();
    }
}