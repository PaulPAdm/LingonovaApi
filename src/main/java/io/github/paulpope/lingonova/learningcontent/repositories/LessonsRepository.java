package io.github.paulpope.lingonova.learningcontent.repositories;

import io.github.paulpope.lingonova.learningcontent.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LessonsRepository extends JpaRepository<Lesson, Long> {
    Optional<Lesson> findLessonByNumberAndCourseId(int lessonNumber, long courseId);
    Optional<Lesson> findLessonById(long id);
    List<Lesson> findAllByCourseId(long courseId);
}
