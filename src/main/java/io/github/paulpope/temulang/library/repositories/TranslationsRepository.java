package io.github.paulpope.temulang.library.repositories;

import io.github.paulpope.temulang.library.entities.Translation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranslationsRepository extends JpaRepository<Translation, Integer> {
}
