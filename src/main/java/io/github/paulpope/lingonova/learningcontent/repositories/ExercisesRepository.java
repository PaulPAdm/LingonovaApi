package io.github.paulpope.lingonova.learningcontent.repositories;

import io.github.paulpope.lingonova.learningcontent.entities.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExercisesRepository extends JpaRepository<Exercise, Long> {
}
