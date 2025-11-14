package org.ace.tracker;

import org.ace.tracker.dto.ExerciseDto;
import org.ace.tracker.dto.ExerciseStatsDto;
import org.ace.tracker.service.TrackerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class InitData implements CommandLineRunner {
    private final TrackerService trackerService;

    @Autowired
    public InitData(TrackerService trackerService) {
        this.trackerService = trackerService;
    }

    public void run(String... args) throws Exception {
/*    private long id;
    private long userId;
    private WorkoutSessionDto session;
    private LocalDate date;
    private int duration;*/
        /*
    Workoutsession:
        private Long id;
    private String day; // monday etc
    private String sessionType; //push, pull etc

    private List<ExerciseStatsDto> exercises = new ArrayList<>();
        */
    }
}
