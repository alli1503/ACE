package org.ace.tracker.eventdriven;

import lombok.extern.slf4j.Slf4j;
import org.ace.tracker.clients.ExerciseClient;
import org.ace.tracker.clients.WorkoutClient;
import org.ace.tracker.dto.WorkoutSessionDto;
import org.ace.tracker.model.Tracker;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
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
        WorkoutSessionDto sessionDto = workoutClient.getWorkoutSessionById(tracker.getId());
        Map<String, Object> sessionMap = new HashMap<>();
        sessionMap.put("id", sessionDto.getId());
        sessionMap.put("day", sessionDto.getDay());
        sessionMap.put("sessionType", sessionDto.getSessionType());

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
