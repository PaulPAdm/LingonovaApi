package io.github.paulpope.temulang.library.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "lessons")
public class Lesson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "title")
    private String title;

    @Column(name = "number")
    private int number;

    @Column(name = "book_id")
    private int bookId;

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
