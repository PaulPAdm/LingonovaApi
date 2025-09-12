package io.github.paulpope.lingonova.library.dto.mappers.responses;

import io.github.paulpope.lingonova.core.dto.responses.ResponseMapper;
import io.github.paulpope.lingonova.library.dto.responses.exercises.ExerciseResponse;
import io.github.paulpope.lingonova.library.dto.responses.exercises.MatchExerciseResponse;
import io.github.paulpope.lingonova.library.dto.responses.exercises.NewWordsExerciseResponse;
import io.github.paulpope.lingonova.library.entities.Exercise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExerciseResponseMapper implements ResponseMapper<ExerciseResponse, Exercise> {
    private final WordResponseMapper wordResponseMapper;

    @Autowired
    public ExerciseResponseMapper(WordResponseMapper wordResponseMapper) {
        this.wordResponseMapper = wordResponseMapper;
    }

    @Override
    public ExerciseResponse from(Exercise exercise) {
        return switch (exercise.getType()) {
            case MATCH_WORDS ->
                    new MatchExerciseResponse(wordResponseMapper.fromList(exercise.getLesson().getNewWords()));

            case NEW_WORDS_EXERCISE ->
                    new NewWordsExerciseResponse(wordResponseMapper.fromList(exercise.getLesson().getNewWords()));

            default -> throw new UnsupportedOperationException("Not supported yet.");
        };
    }
}
