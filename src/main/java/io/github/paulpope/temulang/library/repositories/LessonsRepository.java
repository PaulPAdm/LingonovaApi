package io.github.paulpope.temulang.library.repositories;

import io.github.paulpope.temulang.library.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonsRepository extends JpaRepository<Lesson, Long> {
    Lesson findLessonByNumber(int lessonId);
}
