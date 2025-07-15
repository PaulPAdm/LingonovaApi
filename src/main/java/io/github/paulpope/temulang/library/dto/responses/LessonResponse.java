package io.github.paulpope.temulang.library.dto.responses;

import io.github.paulpope.temulang.library.dto.factories.ExerciseResponseFactory;
import io.github.paulpope.temulang.library.dto.responses.exercises.ExerciseResponse;
import io.github.paulpope.temulang.library.entities.Lesson;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class LessonResponse implements Response{
    private int number;
    private String title;
    private List<ExerciseResponse> exercises;
}
