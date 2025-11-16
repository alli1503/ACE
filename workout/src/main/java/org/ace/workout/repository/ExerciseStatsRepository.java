package org.ace.workout.repository;

import org.ace.workout.model.ExerciseStats;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExerciseStatsRepository extends JpaRepository<ExerciseStats, Long> {

    List<ExerciseStats> findByWorkoutSession_Id(Long sessionId);
}
