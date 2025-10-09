package io.github.paulpope.lingonova.learningcontent.repositories;

import io.github.paulpope.lingonova.learningcontent.entities.Word;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WordsRepository extends JpaRepository<Word, Long> {
    boolean existsByWord(String word);
}
