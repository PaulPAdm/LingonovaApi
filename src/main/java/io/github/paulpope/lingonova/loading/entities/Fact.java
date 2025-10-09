package io.github.paulpope.lingonova.loading.entities;

import io.github.paulpope.lingonova.learningcontent.Language;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "facts")
public class Fact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fact", nullable = false)
    private String fact;

    @Enumerated(EnumType.STRING)
    @Column (nullable = false)
    private Language language;
}
