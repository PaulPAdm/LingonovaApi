package io.github.paulpope.lingonova.learningcontent.repositories;

import io.github.paulpope.lingonova.learningcontent.Language;
import io.github.paulpope.lingonova.learningcontent.entities.Dictionary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DictionaryRepository extends JpaRepository<Dictionary, Long> {
    boolean existsByFirstLanguageAndSecondLanguage(Language firstLanguage, Language secondLanguage);
}
