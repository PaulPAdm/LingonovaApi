package io.github.paulpope.lingonova.learningcontent.entities;

import io.github.paulpope.lingonova.learningcontent.Language;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@RequiredArgsConstructor
@Entity
@Table(name = "dictionaries", schema = "library", uniqueConstraints = {@UniqueConstraint(columnNames = {"first_language", "second_language"})})
public class Dictionary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "first_language", nullable = false)
    private Language firstLanguage;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(name = "second_language", nullable = false)
    private Language secondLanguage;

    @OneToMany(mappedBy = "dictionary")
    private List<Translation> translations = new ArrayList<>();
}
