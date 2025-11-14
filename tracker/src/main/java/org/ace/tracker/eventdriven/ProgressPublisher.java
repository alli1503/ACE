package org.ace.tracker.eventdriven;

import lombok.extern.slf4j.Slf4j;
import org.ace.tracker.clients.ExerciseClient;
import org.ace.tracker.clients.WorkoutClient;
import org.ace.tracker.dto.ExerciseDto;
import org.ace.tracker.dto.ExerciseStatsDto;
import org.ace.tracker.dto.WorkoutSessionDto;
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

    /*
        public void publishEventString(final String message) {
            String routingKey = "tracker.event";

            log.info("Publishing message to rabbitmq: {}", message);

            amqpTemplate.convertAndSend(exchangeName, routingKey, message);
        }


     */
    public void publishEventUpdate(Tracker tracker) {
        String routingKey = "tracker.event";
        WorkoutSessionDto sessionDto = workoutClient.getWorkoutSessionById(tracker.getId());
        Map<String, Object> sessionMap = new HashMap<>();
        sessionMap.put("id", sessionDto.getId());
        sessionMap.put("day", sessionDto.getDay());
        sessionMap.put("sessionType", sessionDto.getSessionType());

        List<ExerciseStatsDto> statsDto = workoutClient.getExerciseStats();
        //build exercises list
        var exerciseList = tracker.getSession().getExercises().stream().map(exerciseStat -> {
            Map<String, Object> exerciseMap = new HashMap<>();
            Map<String, Object> exerciseDetails = new HashMap<>();

            exerciseDetails.put("id", exerciseStat.getExercise().getId());
            exerciseDetails.put("name", exerciseStat.getExercise().getName());

            exerciseMap.put("exercise", exerciseDetails);
            exerciseMap.put("kg", exerciseStat.getKg());
            exerciseMap.put("sets", exerciseStat.getSets());
            exerciseMap.put("reps", exerciseStat.getReps());
            return exerciseMap;
        }).toList();

        sessionMap.put("exercises", exerciseList);

        Map<String, Object> progressEvent = Map.of(
                "userId", tracker.getUserId(),
                "session", sessionMap,
                "date", tracker.getDate().toString(),
                "duration", tracker.getDuration()
        );

        amqpTemplate.convertAndSend(exchangeName, routingKey, progressEvent);
        log.info("progress event sent: {}", progressEvent);
    }


        /*String routingKey = "tracker.event";

        Map<String, Object> progress = Map.of(
                "userId", tracker.getUserId(),
                "day", tracker.getSession().getDay(),
                "workoutType", tracker.getSession().getSessionType(),
                "duration", tracker.getDuration()
        );

        amqpTemplate.convertAndSend(exchangeName, routingKey, progress);

        System.out.println("Progress sent" + progress);*/
}
