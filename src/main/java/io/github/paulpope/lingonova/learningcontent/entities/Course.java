package io.github.paulpope.lingonova.learningcontent.entities;

import io.github.paulpope.lingonova.learningcontent.Language;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "courses", schema = "library")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @NonNull
    @Column(name = "source_language", nullable = false)
    private Language sourceLanguage;

    @NonNull
    @Column(name = "target_language", nullable = false)
    private Language targetLanguage;

    @NonNull
    @JoinColumn(name = "dictionary_id", nullable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private Dictionary dictionary;

    @OneToMany(mappedBy = "course")
    private List<Lesson> lessons = new ArrayList<>();

    public Course(@NonNull String title, String description, @NonNull Language sourceLanguage, @NonNull Language targetLanguage, @NonNull Dictionary dictionary) {
        if(sourceLanguage != dictionary.getFirstLanguage() && sourceLanguage != dictionary.getSecondLanguage()) {
            throw new IllegalArgumentException("Dictionary haven't source language");
        }

        if(targetLanguage != dictionary.getFirstLanguage() && targetLanguage != dictionary.getSecondLanguage()) {
            throw new IllegalArgumentException("Dictionary haven't target language");
        }

        this.title = title;
        this.description = description;
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
        this.dictionary = dictionary;
    }
}
