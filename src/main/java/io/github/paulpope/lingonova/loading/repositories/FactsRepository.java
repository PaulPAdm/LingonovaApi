package io.github.paulpope.lingonova.loading.repositories;

import io.github.paulpope.lingonova.loading.entities.Fact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FactsRepository extends JpaRepository<Fact, Long> {
    @Query(value = "SELECT * FROM facts WHERE language = CAST(:language AS language_enum) ORDER BY RANDOM() LIMIT 5", nativeQuery = true)
    List<Fact> find5RandomFactsByLanguage(@Param("language") String language);
}
