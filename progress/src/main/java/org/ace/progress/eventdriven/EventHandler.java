package org.ace.progress.eventdriven;

import lombok.extern.slf4j.Slf4j;
import org.ace.progress.services.ProgressService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EventHandler {

    private final ProgressService progressService;

    @Autowired
    public EventHandler(ProgressService progressService) {
        this.progressService = progressService;
    }

    @RabbitListener(queues = "tracker.queue")
    public void handleEventProgress(Map<String, Object> event) {

        System.out.println("information received: " + event);

        try {
            Long userId = ((Number) event.get("userId")).longValue();
            LocalDate date = LocalDate.parse((String) event.get("date"));
            int duration = ((Number) event.get("duration")).intValue();

            Map<String, Object> session = (Map<String, Object>) event.get("session");
            if (session == null) {
                log.warn("no session info");
                return;
            }


            List<Map<String, Object>> exercises = (List<Map<String, Object>>) session.get("exerciseStats");
            if (exercises == null || exercises.isEmpty()) {
                log.warn("no exercises found in session");
                return;
            }

            //1RM = Weight * (1+0.0333 * Reps)
            for (Map<String, Object> ex : exercises) {
     /*
                Map<String, Object> exercise = (Map<String, Object>) ex.get("exercise");
                if (exercise == null) continue;
    */
                Long exerciseId = ((Number) ex.get("exerciseId")).longValue();
                double weight = ((Number) ex.get("kg")).doubleValue();
                int sets = ((Number) ex.get("sets")).intValue();
                int reps = ((Number) ex.get("reps")).intValue();

                double totalVolume = sets * reps * weight;
                double oneRepMax = weight * (1 + 0.0333 * reps);

                progressService.saveProgress(userId, exerciseId, date, duration, oneRepMax, totalVolume);

                log.info("saved progress: user={}, exId={}, volume={}, 1RM={}",
                        userId, exerciseId, totalVolume, oneRepMax);
            }

        } catch (Exception e) {
            log.error("Error parsing or saving progress event", e);
        }

    }
    //String userId = (String) progress.get("userId");
    //String workoutType = (String) progress.get("workoutType");
    /*
    *     public void handleEvent(String message) {
        log.info("Received message: {}", message);
    }
*/
}
