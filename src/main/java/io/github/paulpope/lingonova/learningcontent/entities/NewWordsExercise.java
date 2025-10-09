package io.github.paulpope.lingonova.learningcontent.entities;

import io.github.paulpope.lingonova.learningcontent.ExerciseType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "new_words_exercises", schema = "library")
public class NewWordsExercise extends Exercise {
    public NewWordsExercise(Long id, Lesson lesson) {
        super(id, lesson, ExerciseType.NEW_WORDS_EXERCISE, LocalDateTime.now());
    }

    protected NewWordsExercise() {
        super();
    }
}