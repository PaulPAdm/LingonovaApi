package io.github.paulpope.lingonova.library.entities;

import io.github.paulpope.lingonova.library.Language;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PUBLIC)
@Entity
@Table(name = "dictionaries", schema = "library", uniqueConstraints = {@UniqueConstraint(columnNames = {"source_language", "translation_language"})})
public class Dictionary {
    @Id
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "source_language")
    private Language sourceLanguage;

    @Enumerated(EnumType.STRING)
    @Column(name = "translation_language")
    private Language translationLanguage;

    @OneToMany(mappedBy = "dictionary")
    private List<Translation> translations;
}
