package io.github.paulpope.lingonova.library.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "courses", schema = "library")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @JoinColumn(name = "dictionary_id", nullable = false)
    @OneToOne(cascade = CascadeType.ALL)
    private Dictionary dictionary;

    @OneToMany(mappedBy = "course")
    private List<Lesson> lessons;
}
