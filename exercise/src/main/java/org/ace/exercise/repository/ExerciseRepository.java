package org.ace.exercise.repository;
import org.ace.exercise.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
}
