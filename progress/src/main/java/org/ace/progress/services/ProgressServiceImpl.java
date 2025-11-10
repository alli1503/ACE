package org.ace.progress.services;

import org.ace.progress.model.Progress;
import org.ace.progress.repository.ProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ProgressServiceImpl implements ProgressService {

    private final ProgressRepository progressRepository;

    @Autowired
    public ProgressServiceImpl(ProgressRepository progressRepository) {
        this.progressRepository = progressRepository;
    }

    @Override
    public void saveProgress(Long userId, Long exerciseId, LocalDate date,
                             int duration, double oneRepMax, double totalVolume) {
        Progress p = new Progress(userId, exerciseId, date, duration, oneRepMax, totalVolume);
        progressRepository.save(p);

    }
}
