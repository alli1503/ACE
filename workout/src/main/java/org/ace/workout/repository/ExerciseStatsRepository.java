package org.ace.workout.repository;

import org.ace.workout.model.ExerciseStats;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExerciseStatsRepository extends JpaRepository<ExerciseStats, Long> {

    //legger til denne så vi vet hva vi får med jpa
    // Methods provided by JpaRepository:
    List<ExerciseStats> findByWorkoutSession_Id(Long sessionId);
    // findAll() : List<ExerciseStats>
    // findById(Long id) : Optional<ExerciseStats>
    // save(ExerciseStats entity) : ExerciseStats
    // saveAll(Iterable<ExerciseStats> entities) : List<ExerciseStats>
    // deleteById(Long id) : void
    // delete(ExerciseStats entity) : void
    // deleteAll() : void
    // existsById(Long id) : boolean
    // count() : long
    // flush() : void
    // saveAndFlush(ExerciseStats entity) : ExerciseStats
    // getById(Long id) : ExerciseStats (lazy-loaded)

}
