package io.github.paulpope.lingonova.learningcontent.dto.exercises;

import io.github.paulpope.lingonova.learningcontent.ExerciseType;

public record ExerciseSummary(
        Long id,
        ExerciseType exerciseType
) implements ExerciseDto {
}
