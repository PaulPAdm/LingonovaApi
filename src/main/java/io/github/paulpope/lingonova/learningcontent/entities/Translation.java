package io.github.paulpope.lingonova.learningcontent.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PUBLIC)
@Entity
@Table(name = "translations", schema = "library")
public class Translation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_word_id", nullable = false)
    private Word sourceWord;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_word_id", nullable = false)
    private Word targetWord;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dictionary_id")
    private Dictionary dictionary;
}
