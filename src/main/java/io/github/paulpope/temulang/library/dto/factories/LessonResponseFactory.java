package io.github.paulpope.temulang.library.dto.factories;

import io.github.paulpope.temulang.library.dto.responses.LessonResponse;
import io.github.paulpope.temulang.library.dto.responses.Response;
import io.github.paulpope.temulang.library.entities.Lesson;
import io.github.paulpope.temulang.library.repositories.LessonsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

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
                responseFactory.fromList(lesson.getExercises())
        );
    }

    @Override
    public List<LessonResponse> fromList(List<Lesson> exercises) {
        return List.of();
    }
}
