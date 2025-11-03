package org.ace.progress.eventdriven;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EventHandler {
    @RabbitListener(queues = "tracker.queue")
    public void handleEvent(String message) {
        log.info("Received message: {}", message);
    }
}
