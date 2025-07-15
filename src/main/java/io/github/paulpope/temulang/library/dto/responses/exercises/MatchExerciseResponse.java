package io.github.paulpope.temulang.library.dto.responses.exercises;

import io.github.paulpope.temulang.library.dto.responses.WordResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class MatchExerciseResponse implements ExerciseResponse {
    private List<WordResponse> words;
}
