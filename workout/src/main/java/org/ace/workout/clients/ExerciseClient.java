package org.ace.workout.clients;

import org.ace.workout.dto.ExerciseDto;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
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


    public List<ExerciseDto> getExercises() {

        ResponseEntity<List<ExerciseDto>> responseEntity1 = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ExerciseDto>>() {}
        );
        System.out.println("Succesfully connected to exercise!" + LocalDate.now().toString());

        return responseEntity1.getBody();
    }

    public ExerciseDto getExercise(Long exerciseId) {
            return restTemplate.getForObject(
                    url + "/" + exerciseId,
                    ExerciseDto.class,
                    exerciseId
            );
    }

/*
* HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Round> entity = new HttpEntity<>(round, headers);

        ResponseEntity<Round> response = restTemplate.exchange(
                url + "/playCards",
                HttpMethod.POST,
                entity,
                new ParameterizedTypeReference<Round>(){}
        );

        Round responseRound = response.getBody();

        round.setAutomaCard(responseRound.getAutomaCard());
        round.setAutomaBid(responseRound.getAutomaBid());


        return round;*/
}
