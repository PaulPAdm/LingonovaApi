package io.github.paulpope.lingonova.library.repositories;

import io.github.paulpope.lingonova.library.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonsRepository extends JpaRepository<Lesson, Long> {
    Lesson findLessonByNumber(int lessonId);
}
