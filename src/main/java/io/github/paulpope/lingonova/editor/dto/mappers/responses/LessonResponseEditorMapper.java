package io.github.paulpope.lingonova.editor.dto.mappers.responses;

import io.github.paulpope.lingonova.core.dto.responses.ResponseMapper;
import io.github.paulpope.lingonova.editor.dto.responses.LessonResponse;
import io.github.paulpope.lingonova.library.dto.mappers.responses.ExerciseResponseMapper;
import io.github.paulpope.lingonova.library.entities.Lesson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LessonResponseEditorMapper implements ResponseMapper<LessonResponse, Lesson> {
    private final ExerciseResponseMapper responseMapper;

    @Autowired
    public LessonResponseEditorMapper(ExerciseResponseMapper responseMapper){
        this.responseMapper = responseMapper;
    }

    @Override
    public LessonResponse from(Lesson lesson) {
        return new LessonResponse(
                lesson.getId(),
                lesson.getNumber(),
                lesson.getTitle(),
                lesson.getIconPath(),
                responseMapper.fromList(lesson.getExercises())
        );
    }
}
