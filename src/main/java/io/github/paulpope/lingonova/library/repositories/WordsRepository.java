package io.github.paulpope.lingonova.library.repositories;

import io.github.paulpope.lingonova.library.entities.Word;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WordsRepository extends JpaRepository<Word, Long> {

}
