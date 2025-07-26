package io.github.paulpope.lingonova.library.dto.requests.exerciseCreateRequests;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MatchWordsExerciseCreateRequest implements ExerciseCreateRequest {
    private Long id;
}
