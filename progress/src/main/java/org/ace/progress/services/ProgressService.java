package org.ace.progress.services;

import java.time.LocalDate;

public interface ProgressService {
    void saveProgress(Long userId, Long exerciseId, LocalDate date,
                      int duration, double oneRepMax, double totalVolume);
}
