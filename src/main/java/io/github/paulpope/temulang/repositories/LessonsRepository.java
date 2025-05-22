package io.github.paulpope.temulang.repositories;

import io.github.paulpope.temulang.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LessonsRepository extends JpaRepository<Lesson,Long> {
    List<Lesson> findByBookId(int bookId);
}
