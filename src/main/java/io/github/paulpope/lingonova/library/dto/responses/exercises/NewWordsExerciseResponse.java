package io.github.paulpope.lingonova.library.dto.responses.exercises;

import io.github.paulpope.lingonova.library.dto.responses.WordResponse;
import java.util.List;

public record NewWordsExerciseResponse(
        List<WordResponse> words
) implements ExerciseResponse {
}
