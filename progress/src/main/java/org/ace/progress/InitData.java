package org.ace.progress;

import org.ace.progress.services.ProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class InitData implements CommandLineRunner {
    private final ProgressService progressService;

    @Autowired
    public InitData(ProgressService progressService) {
        this.progressService = progressService;
    }

    @Override
    public void run(String... args) throws Exception {
        progressService.saveProgress(
                1L,
                2L,
                LocalDate.of(2025,10,26),
                5,
                120,
                480
        );
        progressService.saveProgress(
                1L,
                1L,
                LocalDate.of(2025,10,26),
                10,
                12,
                36
        );
        progressService.saveProgress(
                1L,
                1L,
                LocalDate.of(2025,10,27),
                10,
                15,
                36
        );
    }
}
