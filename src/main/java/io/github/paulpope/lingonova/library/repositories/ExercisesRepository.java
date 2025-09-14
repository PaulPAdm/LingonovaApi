package io.github.paulpope.lingonova.library.repositories;

import io.github.paulpope.lingonova.library.entities.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExercisesRepository extends JpaRepository<Exercise, Long> {
}
