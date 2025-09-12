package io.github.paulpope.lingonova.library.dto.responses;

import io.github.paulpope.lingonova.core.dto.responses.Response;
import io.github.paulpope.lingonova.library.dto.responses.exercises.ExerciseResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;


public record LessonResponse(
        int number,
        String title,
        String imageName,
        List<ExerciseResponse> exercises
) implements Response {
}
