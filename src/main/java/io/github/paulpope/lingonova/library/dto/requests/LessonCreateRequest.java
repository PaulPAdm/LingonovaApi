package io.github.paulpope.lingonova.library.dto.requests;

import io.github.paulpope.lingonova.library.dto.requests.exerciseCreateRequests.ExerciseCreateRequest;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class LessonCreateRequest implements Request {
    private Long id;
    private int number;
    private String title;
    private List<WordCreateRequest> words;
    private List<ExerciseCreateRequest> exercises; //TODO Сделать редактирование картинок
}
