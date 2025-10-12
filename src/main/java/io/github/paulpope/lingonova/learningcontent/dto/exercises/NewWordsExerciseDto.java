package io.github.paulpope.lingonova.learningcontent.dto.exercises;

import io.github.paulpope.lingonova.learningcontent.ExerciseType;
import io.github.paulpope.lingonova.learningcontent.dto.WordDto;

import java.util.List;

public record NewWordsExerciseDto(
        long id,
        ExerciseType exerciseType,
        List<WordDto> words
) implements ExerciseDto {
}
