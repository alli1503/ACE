package org.ace.progress.eventdriven;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class EventHandler {

    @RabbitListener(queues = "tracker.queue")
    public void handleEventProgress(Map<String, Object> progress) {

        System.out.println("Information recieved: " + progress);
    }
    //String userId = (String) progress.get("userId");
    //String workoutType = (String) progress.get("workoutType");
    /*
    *     public void handleEvent(String message) {
        log.info("Received message: {}", message);
    }
*/
}
