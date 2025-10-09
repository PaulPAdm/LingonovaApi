package io.github.paulpope.lingonova.learningcontent.entities;

import io.github.paulpope.lingonova.learningcontent.Language;
import io.github.paulpope.lingonova.learningcontent.LanguageLevel;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor()
@Entity
@Table(name = "words", schema = "library")
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @Column(name = "word", nullable = false, length = Integer.MAX_VALUE)
    private String word;

    @Column(name = "image_id")
    private int imageId;

    @Column(name = "context", length = Integer.MAX_VALUE)
    private String context;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "language_level", nullable = false)
    private LanguageLevel languageLevel;

    @NonNull
    @Column(name = "difficulty_score", nullable = false)
    private Float difficultyScore;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "language", nullable = false)
    private Language language;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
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