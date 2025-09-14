package io.github.paulpope.lingonova.library.repositories;

import io.github.paulpope.lingonova.library.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursesRepository extends JpaRepository<Course, Long> {
}
