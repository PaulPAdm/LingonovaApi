package io.github.paulpope.lingonova.library.dto.responses.exercises;

import io.github.paulpope.lingonova.library.dto.responses.WordResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class NewWordsExerciseResponse implements ExerciseResponse {
    private List<WordResponse> words;
}
