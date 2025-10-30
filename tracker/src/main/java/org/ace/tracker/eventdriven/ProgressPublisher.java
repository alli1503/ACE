package org.ace.tracker.eventdriven;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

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

    public void publishEventString(final String message) {
        String routingKey = "tracker.event";

        log.info("Publishing message to rabbitmq: {}", message);

        amqpTemplate.convertAndSend(exchangeName, routingKey, message);
    }
}
