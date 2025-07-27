package io.github.paulpope.lingonova.loading.repositories;

import io.github.paulpope.lingonova.library.Language;
import io.github.paulpope.lingonova.loading.entities.Fact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FactsRepository extends JpaRepository<Fact, Long> {

    @Query(value = "SELECT * FROM facts WHERE language = :language ORDER BY random() LIMIT 5", nativeQuery = true)
    List<Fact> find5RandomFactsByLanguage(@Param("language") String language);

    @Query(value = "SELECT * FROM facts WHERE language = :language ORDER BY random() LIMIT 1", nativeQuery = true)
    Fact findRandomFactByLanguage(@Param("language") String language);
}
