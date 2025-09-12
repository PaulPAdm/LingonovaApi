package io.github.paulpope.lingonova.library.dto.mappers.responses;

import io.github.paulpope.lingonova.core.dto.responses.ResponseMapper;
import io.github.paulpope.lingonova.library.dto.responses.LessonResponse;
import io.github.paulpope.lingonova.library.entities.Lesson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LessonResponseMapper implements ResponseMapper<LessonResponse, Lesson> {
    private final ExerciseResponseMapper exerciseResponseMapper;

    @Autowired
    public LessonResponseMapper(ExerciseResponseMapper exerciseResponseMapper) {
        this.exerciseResponseMapper = exerciseResponseMapper;
    }

    @Override
    public LessonResponse from(Lesson lesson) {
        return new LessonResponse(
                lesson.getNumber(),
                lesson.getTitle(),
                lesson.getIconPath(),
                exerciseResponseMapper.fromList(lesson.getExercises())
        );
    }
}
