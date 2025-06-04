package io.github.paulpope.temulang.library.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "words")
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "word", nullable = false, length = Integer.MAX_VALUE)
    private String word;

    @Column(name = "context", length = Integer.MAX_VALUE)
    private String context;

    @Column(name = "language_level", length = 2)
    private String languageLevel;

    @Column(name = "difficulty_score")
    private Float difficultyScore;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "language_id", nullable = false)
    private Language language;

    @OneToMany(mappedBy = "sourceWord", cascade =  CascadeType.ALL, orphanRemoval = true)
    private List<Translation> translationsFrom = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public String getLanguageLevel() {
        return languageLevel;
    }

    public void setLanguageLevel(String languageLevel) {
        this.languageLevel = languageLevel;
    }

    public Float getDifficultyScore() {
        return difficultyScore;
    }

    public void setDifficultyScore(Float difficultyScore) {
        this.difficultyScore = difficultyScore;
    }

    public Language getLanguage() {
        return language;
    }

    public void setLanguage(Language language) {
        this.language = language;
    }

    public List<Translation> getTranslationsFrom() {
        return translationsFrom;
    }

    public void setTranslationsFrom(List<Translation> translationsFrom) {
        this.translationsFrom = translationsFrom;
    }
}