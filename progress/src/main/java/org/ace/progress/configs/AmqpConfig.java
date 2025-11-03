package org.ace.progress.configs;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AmqpConfig {

    @Bean
    TopicExchange trackerExchange(
            @Value("${amqp.exchange.name}") final String exchangeName
    ) {
        return ExchangeBuilder
                .topicExchange(exchangeName)
                .durable(true)
                .build();
    }

    @Bean
    public Queue trackerQueue(
            @Value("${amqp.queue.name}") final String queueName
    ) {
        return QueueBuilder.durable(queueName).build();
    }

    public Binding trackerBinding(
            final TopicExchange exchange,
            final Queue trackerQueue
    ) {
        return BindingBuilder
                .bind(trackerQueue)
                .to(exchange)
                .with("tracker.event");
    }
}

