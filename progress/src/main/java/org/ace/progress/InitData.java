package org.ace.progress;

import org.ace.progress.services.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Random;

@Component
public class InitData implements CommandLineRunner {
    private final ProgressService progressService;

    @Autowired
    public InitData(ProgressService progressService) {
        this.progressService = progressService;
    }

    @Override
    public void run(String... args) {
        Random random = new Random();

        for (int i = 0; i < 20; i++) {
            Long exerciseId = (long) ((i % 10) + 1);

            LocalDate date = LocalDate.now().minusDays(i * 3); // every 3 days

            int duration = 5 + random.nextInt(11);
            int oneRepMax = 10 + random.nextInt(150);        // 10–160
            int volume = duration * (10 + random.nextInt(50));

            progressService.saveProgress(
                    1L,
                    exerciseId,
                    date,
                    duration,
                    oneRepMax,
                    volume
            );
        }
    }
}
