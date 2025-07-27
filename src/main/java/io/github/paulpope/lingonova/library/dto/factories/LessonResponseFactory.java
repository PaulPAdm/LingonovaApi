package io.github.paulpope.lingonova.library.dto.factories;

import io.github.paulpope.lingonova.library.dto.responses.LessonResponse;
import io.github.paulpope.lingonova.library.entities.Lesson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LessonResponseFactory implements ResponseFactory<LessonResponse, Lesson> {
    private final ExerciseResponseFactory responseFactory;

    @Autowired
    public LessonResponseFactory (ExerciseResponseFactory responseFactory){
        this.responseFactory = responseFactory;
    }

    @Override
    public LessonResponse from(Lesson lesson) {
        return new LessonResponse(
                lesson.getNumber(),
                lesson.getTitle(),
                lesson.getImageName(),
                responseFactory.fromList(lesson.getExercises())
        );
    }
}
