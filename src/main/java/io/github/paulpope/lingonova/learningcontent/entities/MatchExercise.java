package io.github.paulpope.lingonova.learningcontent.entities;

import io.github.paulpope.lingonova.learningcontent.ExerciseType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "match_exercises", schema = "library")
@PrimaryKeyJoinColumn(name = "id")
public class MatchExercise extends Exercise {
    public MatchExercise(Long id, Lesson lesson) {
        super(id, lesson, ExerciseType.MATCH_WORDS, LocalDateTime.now());
    }

    protected MatchExercise() {
        super();
    }
}
