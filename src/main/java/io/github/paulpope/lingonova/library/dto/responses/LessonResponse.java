package io.github.paulpope.lingonova.library.dto.responses;

import io.github.paulpope.lingonova.core.dto.responses.Response;
import io.github.paulpope.lingonova.library.dto.responses.exercises.ExerciseResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class LessonResponse implements Response {
    private int number;
    private String title;
    private String imageName;
    private List<ExerciseResponse> exercises;
}
