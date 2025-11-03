package org.ace.exercise.repository;
import org.ace.exercise.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ExerciseRepository extends JpaRepository<Exercise, Long> {

    //legger til denne så vi vet hva vi får av jpa
    // Methods provided by JpaRepository:

    // findAll() : List<Exercise>
    // findById(Long id) : Optional<Exercise>
    // save(Exercise entity) : Exercise
    // saveAll(Iterable<Exercise> entities) : List<Exercise>
    // deleteById(Long id) : void
    // delete(Exercise entity) : void
    // deleteAll() : void
    // existsById(Long id) : boolean
    // count() : long
    // flush() : void
    // saveAndFlush(Exercise entity) : Exercise
    // getById(Long id) : Exercise (lazy-loaded)
}
