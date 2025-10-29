package org.ace.workout.repository;

import org.ace.workout.model.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {

    //legger til denne så vi vet hva vi får med jpa
    // Methods provided by JpaRepository:

    // findAll() : List<Workout>
    // findById(Long id) : Optional<Workout>
    // save(Workout entity) : Workout
    // saveAll(Iterable<Workout> entities) : List<Workout>
    // deleteById(Long id) : void
    // delete(Workout entity) : void
    // deleteAll() : void
    // existsById(Long id) : boolean
    // count() : long
    // flush() : void
    // saveAndFlush(Workout entity) : Workout
    // getById(Long id) : Workout (lazy-loaded)
}
