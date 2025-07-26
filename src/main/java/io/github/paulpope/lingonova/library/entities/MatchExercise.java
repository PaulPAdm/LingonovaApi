package io.github.paulpope.lingonova.library.entities;

import io.github.paulpope.lingonova.library.ExerciseType;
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
    public MatchExercise(Long id, Lesson lesson, ExerciseType exerciseType, LocalDateTime createdAt)  {
        super(id, lesson, exerciseType, createdAt);
    }

    protected MatchExercise() {
        super();
    }
}
