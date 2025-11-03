package org.ace.tracker.eventdriven;

import lombok.extern.slf4j.Slf4j;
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

    public ProgressPublisher(
            final AmqpTemplate amqpTemplate,
            @Value("${amqp.exchange.name}") final String exchangeName
    ) {
        this.amqpTemplate = amqpTemplate;
        this.exchangeName = exchangeName;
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

        Map<String, Object> progress = Map.of(
                "userId", tracker.getUserId(),
                "day", tracker.getSession().getDay(),
                "workoutType", tracker.getSession().getSessionType(),
                "duration", tracker.getDuration()
        );

        amqpTemplate.convertAndSend(exchangeName, routingKey, progress);

        System.out.println("Progress sent" + progress);
    }
}
