package io.github.paulpope.temulang.library.repositories;

import io.github.paulpope.temulang.library.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonsRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findAllByBookId(int bookId);
}
