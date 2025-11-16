package org.ace.tracker.eventdriven;

import lombok.extern.slf4j.Slf4j;
import org.ace.tracker.clients.ExerciseClient;
import org.ace.tracker.clients.WorkoutClient;
import org.ace.tracker.dto.WorkoutSessionDto;
import org.ace.tracker.dto.ExerciseDto;
import org.ace.tracker.dto.ExerciseStatsDto;
import org.ace.tracker.model.Tracker;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ProgressPublisher {
    private final String exchangeName;
    private final AmqpTemplate amqpTemplate;
    private final ExerciseClient exerciseClient;
    private final WorkoutClient workoutClient;

    public ProgressPublisher(
            final AmqpTemplate amqpTemplate,
            @Value("${amqp.exchange.name}") final String exchangeName,
            ExerciseClient exerciseClient,
            WorkoutClient workoutClient
    ) {
        this.amqpTemplate = amqpTemplate;
        this.exchangeName = exchangeName;
        this.exerciseClient = exerciseClient;
        this.workoutClient = workoutClient;
    }

    public void publishEventUpdate(Tracker tracker) {
        String routingKey = "tracker.event";
        WorkoutSessionDto sessionDto = workoutClient.getWorkoutSessionById(tracker.getSessionId());
        System.out.println(sessionDto.getId());
        List<ExerciseStatsDto> statsDtos = workoutClient.getExerciseStatsBySessionId(sessionDto.getId());
        System.out.println(statsDtos.toString());
        for (ExerciseStatsDto statsDto : statsDtos) {
            ExerciseDto exDto = exerciseClient.getExerciseById(statsDto.getExerciseId());
            System.out.println("Exercise id= " + exDto.getId());
            statsDto.setExerciseId(exDto.getId());
        }

        Map<String, Object> sessionMap = new HashMap<>();
        sessionMap.put("id", sessionDto.getId());
        sessionMap.put("day", sessionDto.getDay());
        sessionMap.put("sessionType", sessionDto.getSessionType());
        sessionMap.put("exerciseStats", statsDtos);

        Map<String, Object> progressEvent = Map.of(
                "userId", tracker.getUserId(),
                "session", sessionMap,
                "date", tracker.getDate().toString(),
                "duration", tracker.getDuration()
        );

        amqpTemplate.convertAndSend(exchangeName, routingKey, progressEvent);
        log.info("progress event sent: {}", progressEvent);
    }
}
