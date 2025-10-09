package io.github.paulpope.lingonova.editor.api.dto.requests;

import io.github.paulpope.lingonova.editor.api.dto.requests.exerciseCreateRequests.ExerciseCreateRequest;

import java.util.List;

public record LessonCreateRequest(
        Long id,
        int number,
        String title,
        List<WordCreateRequest> words,
        List<ExerciseCreateRequest> exercises, //TODO Сделать редактирование картинок
        Long courseId
) {
}
