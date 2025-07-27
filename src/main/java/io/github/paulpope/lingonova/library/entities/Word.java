package io.github.paulpope.lingonova.library.entities;

import io.github.paulpope.lingonova.library.Language;
import io.github.paulpope.lingonova.library.LanguageLevel;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcType;
import org.hibernate.dialect.PostgreSQLEnumJdbcType;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PUBLIC)
@Entity
@Table(name = "words", schema = "library")
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "word", nullable = false, length = Integer.MAX_VALUE)
    private String word;

    @Column(name = "context", length = Integer.MAX_VALUE)
    private String context;

    @Enumerated(EnumType.STRING)
    @Column(name = "language_level", nullable = false) //TODO Когда буду использовать миграции сделать не нулабле
    private LanguageLevel languageLevel;

    @Column(name = "difficulty_score")
    private Float difficultyScore;

    @Enumerated(EnumType.STRING)
    @Column(name = "language", nullable = false) //TODO Когда буду использовать миграции сделать не нулабле
    private Language language;

    @OneToMany(cascade =  CascadeType.ALL, orphanRemoval = true)
    @JoinTable(
            name = "translations",
            schema = "library",
            joinColumns = @JoinColumn(name = "source_word_id"),
            inverseJoinColumns = @JoinColumn(name = "target_word_id")
    )
    private List<Word> translations = new ArrayList<>();

    public List<String> getTranslationsString() {
        List<String> translationsString = new ArrayList<>();
        for (Word word : translations) {
            translationsString.add(word.getWord());
        }
        return translationsString;
    }
}