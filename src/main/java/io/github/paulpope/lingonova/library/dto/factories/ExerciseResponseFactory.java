package io.github.paulpope.lingonova.library.dto.factories;

import io.github.paulpope.lingonova.library.dto.responses.exercises.ExerciseResponse;
import io.github.paulpope.lingonova.library.dto.responses.exercises.MatchExerciseResponse;
import io.github.paulpope.lingonova.library.dto.responses.exercises.NewWordsExerciseResponse;
import io.github.paulpope.lingonova.library.entities.Exercise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExerciseResponseFactory implements ResponseFactory<ExerciseResponse, Exercise> {
    private final WordResponseFactory responseFactory;

    @Autowired
    public ExerciseResponseFactory(WordResponseFactory responseFactory) {
        this.responseFactory = responseFactory;
    }

    @Override
    public ExerciseResponse from(Exercise exercise) {
        switch (exercise.getType()) {
            case MATCH_WORDS -> {
                return new MatchExerciseResponse(responseFactory.fromList(exercise.getLesson().getNewWords()));
            }
            case NEW_WORDS_EXERCISE -> {
                return new NewWordsExerciseResponse(responseFactory.fromList(exercise.getLesson().getNewWords()));
            }
            default -> throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}
