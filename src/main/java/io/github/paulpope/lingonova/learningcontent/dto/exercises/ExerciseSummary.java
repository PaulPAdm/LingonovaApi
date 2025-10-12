package io.github.paulpope.lingonova.learningcontent.dto.exercises;

import io.github.paulpope.lingonova.learningcontent.ExerciseType;

public record ExerciseSummary(
        long id,
        ExerciseType exerciseType
) implements ExerciseDto {
}
