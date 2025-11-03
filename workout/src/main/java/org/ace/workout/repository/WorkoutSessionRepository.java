package org.ace.workout.repository;

import org.ace.workout.model.WorkoutSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {

    //legger til denne så vi vet hva vi får med jpa
    // Methods provided by JpaRepository:

    // findAll() : List<WorkoutSession>
    // findById(Long id) : Optional<WorkoutSession>
    // save(WorkoutSession entity) : WorkoutSession
    // saveAll(Iterable<WorkoutSession> entities) : List<WorkoutSession>
    // deleteById(Long id) : void
    // delete(WorkoutSession entity) : void
    // deleteAll() : void
    // existsById(Long id) : boolean
    // count() : long
    // flush() : void
    // saveAndFlush(WorkoutSession entity) : WorkoutSession
    // getById(Long id) : WorkoutSession (lazy-loaded)
}
